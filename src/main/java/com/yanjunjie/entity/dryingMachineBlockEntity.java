package com.yanjunjie.entity;

import com.google.common.collect.ImmutableMap;
import com.yanjunjie.block.modBlocks;
import com.yanjunjie.item.yjjitems;
import com.yanjunjie.screen.dryingMachineScreenHander;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Implements;

import java.util.Map;

public class dryingMachineBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory, ImplementedInventory {
    private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(3, ItemStack.EMPTY);
    private boolean isFuel(ItemStack stack) {
        // 从 FuelRegistry 中获取物品的燃烧时间（返回 OptionalInt，需判空）
        Integer burnTime = FuelRegistry.INSTANCE.get(stack.getItem());
        // 若燃烧时间存在且 > 0，则为有效燃料
        return burnTime != null && burnTime > 0;
    }

    private static final int INPUT_SLOT = 0;
    private static final int OUTPUT_SLOT = 1;

    private static final int FUEL_SLOT = 2; // 燃料槽的索引（输入=0，输出=1，燃料=2）
    private int currentFuelTime = 0;       // 当前燃料剩余燃烧时间
    private int totalFuelTime = 0;         // 燃料的总燃烧时间

    protected final PropertyDelegate propertyDelegate;

    private int progress = 0;
    private int maxProgress = 36;

    public dryingMachineBlockEntity(BlockPos pos, BlockState state) {
        super(modEntity.DRYING_MACHINE_BLOCK_ENTITY, pos, state);

//        this.propertyDelegate = new PropertyDelegate() {
//
//            @Override
//            public int get(int index) {
//                return switch (index) {
//                    case 0 -> dryingMachineBlockEntity.this.progress;
//                    case 1 -> dryingMachineBlockEntity.this.maxProgress;
//                    default -> 0;
//                };
//            }
//
//            @Override
//            public void set(int index, int value) {
//                switch (index) {
//                    case 0 -> dryingMachineBlockEntity.this.progress = value;
//                    case 1 -> dryingMachineBlockEntity.this.maxProgress = value;
//                }
//            }
//
//            @Override
//            public int size() {
//                return 2;
//            }
//        };
        this.propertyDelegate = new PropertyDelegate() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case 0 -> dryingMachineBlockEntity.this.progress;       // 加工进度
                    case 1 -> dryingMachineBlockEntity.this.maxProgress;    // 加工总进度
                    case 2 -> dryingMachineBlockEntity.this.currentFuelTime; // 燃料当前时间
                    case 3 -> dryingMachineBlockEntity.this.totalFuelTime;   // 燃料总时间
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
                switch (index) {
                    case 0 -> dryingMachineBlockEntity.this.progress = value;
                    case 1 -> dryingMachineBlockEntity.this.maxProgress = value;
                    case 2 -> dryingMachineBlockEntity.this.currentFuelTime = value;
                    case 3 -> dryingMachineBlockEntity.this.totalFuelTime = value;
                }
            }

            @Override
            public int size() {
                return 4; // 原大小为2，新增燃料相关属性后改为4
            }
        };
    }

    @Override
    public void writeScreenOpeningData(ServerPlayerEntity serverPlayerEntity, PacketByteBuf packetByteBuf) {
        packetByteBuf.writeBlockPos(this.pos);

    }

    @Override
    public DefaultedList<ItemStack> getItems() {
        return inventory;
    }

    @Override
    public Text getDisplayName() {
        return Text.literal("Drying Machine");
    }

    @Override
    protected void writeNbt(NbtCompound nbt) {
        super.writeNbt(nbt);
        Inventories.writeNbt(nbt, inventory);
        nbt.putInt("polishing_machine", progress);
    }

    @Override
    public void readNbt(NbtCompound nbt) {
        super.readNbt(nbt);
        Inventories.readNbt(nbt, inventory);
        progress = nbt.getInt("polishing_machine");
    }

//    public void tick(World world1, BlockPos pos, BlockState state1) {
//        if (world1.isClient()) {
//            return;
//        }
//        if (isOutputSlotAvailable()) {
//            if (this.hasRecipe()) {
//                this.increaseCraftProgress();
//                markDirty(world1, pos, state1);
//                if (hasCraftingFinished()) {
//                    this.craftItem();
//                    this.resetProgress();
//                }
//            } else {
//                this.resetProgress();
//            }
//        } else {
//            this.resetProgress();
//            markDirty(world1, pos, state1);
//        }
//    }
public void tick(World world, BlockPos pos, BlockState state) {
    if (world.isClient()) return; // 客户端不处理逻辑

    // ========== 燃料逻辑：燃烧、补充 ==========
    if (currentFuelTime <= 0&&isOutputSlotAvailable()&&hasRecipe()) { // 燃料耗尽，尝试从“燃料槽”取新燃料
        ItemStack fuelStack = getStack(FUEL_SLOT);
        if (!fuelStack.isEmpty() && isFuel(fuelStack)) {
            currentFuelTime = FuelRegistry.INSTANCE.get(fuelStack.getItem()); // 获取燃料的总燃烧时间
            totalFuelTime = currentFuelTime;
            // 消耗燃料（这里简化为“减少1个物品”，也可像熔炉那样按耐久消耗）
            fuelStack.decrement(1);
            if (fuelStack.isEmpty()) setStack(FUEL_SLOT, ItemStack.EMPTY);
            markDirty(world, pos, state); // 标记方块实体数据变更
        } else {
            resetProgress(); // 无燃料，停止加工
            return;
        }
    }
    currentFuelTime--; // 燃料燃烧，时间减1


    // ========== 原加工逻辑：仅在有燃料时执行 ==========
    if (isOutputSlotAvailable()) {
        if (hasRecipe()) {
            increaseCraftProgress();
            markDirty(world, pos, state);
            if (hasCraftingFinished()) {
                craftItem();
                resetProgress();
            }
        } else {
            resetProgress();
        }
    } else {
        resetProgress();
        markDirty(world, pos, state);
    }
}

    private void resetProgress() {
        this.progress=0;
    }

    @Override
    public @Nullable ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
        return  new dryingMachineScreenHander(syncId, playerInventory, this, this.propertyDelegate);
    }


    private static final ImmutableMap<Item,Item> resultlist=(new ImmutableMap.Builder<Item,Item>())
            .put(modBlocks.ice_ore.asItem(),yjjitems.ice)
            .put(Items.ROTTEN_FLESH,Items.LEATHER)
            .put(Items.ICE,yjjitems.ice).build();
    private Item result = yjjitems.ice;
    private void craftItem() {
        this.removeStack(INPUT_SLOT, 1);
        this.setStack(OUTPUT_SLOT, new ItemStack(result, getStack(OUTPUT_SLOT).getCount() + 1));
    }

    private boolean hasCraftingFinished() {
        return progress >= maxProgress;
    }

    private void increaseCraftProgress() {
        progress++;
    }

    private boolean hasRecipe() {
        
        for(Map.Entry<Item,Item> entry:resultlist.entrySet()){
            if(getStack(INPUT_SLOT).getItem()==entry.getKey()&&(getStack(OUTPUT_SLOT).isEmpty()||getStack(OUTPUT_SLOT).getItem()==entry.getValue())) {
                result=entry.getValue();
                return true;
            }
        }

        return false;
    }

    private boolean canInsertAmountIntoOutputSlot(ItemStack result) {
        return this.getStack(OUTPUT_SLOT).getCount() + result.getCount() <= getStack(OUTPUT_SLOT).getMaxCount();
    }

    private boolean canInsertItemIntoOutputSlot(Item item) {
        return this.getStack(OUTPUT_SLOT).getItem() == item || this.getStack(OUTPUT_SLOT).isEmpty();
    }

    private boolean isOutputSlotAvailable() {

        return this.getStack(OUTPUT_SLOT).isEmpty() || this.getStack(OUTPUT_SLOT).getCount() < this.getStack(OUTPUT_SLOT).getMaxCount();
    }
}
