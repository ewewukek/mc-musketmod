package ewewukek.musketmod.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import ewewukek.musketmod.ILootTableId;
import net.minecraft.world.level.storage.loot.LootDataId;
import net.minecraft.world.level.storage.loot.LootDataManager;

@Mixin(LootDataManager.class)
abstract class LootDataManagerMixin {
    @Inject(method = "getElement", at = @At("RETURN"))
    private void getElement(LootDataId<?> id, CallbackInfoReturnable<?> ci) {
        if (ci.getReturnValue() instanceof ILootTableId table) {
            table.setLocation(id.location());
        }
    }
}
