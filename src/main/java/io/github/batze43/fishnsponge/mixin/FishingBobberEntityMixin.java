package io.github.batze43.fishnsponge.mixin;

import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FishingBobberEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Random;

@Mixin(FishingBobberEntity.class)
public class FishingBobberEntityMixin{
    @Shadow
    public Entity hookedEntity;

    @Shadow
    private int hookCountdown;

    @Shadow
    public PlayerEntity owner;

    @Shadow
    private boolean inGround;

    @Inject(method = "use", at = @At("HEAD"), cancellable = true)
    private void fancyFishing(CallbackInfoReturnable<Integer> cir){

        if(this.hookedEntity == null && this.hookCountdown > 0){
            Random random = new Random();
            int ranNum = random.nextInt(1000);
            Item item;
            if(ranNum < 510){
                return;
            } else if(ranNum < 511){
                item =   Item.RECORD_CAT;
            } else if (ranNum < 512){
                item =   Item.RECORD_THIRTEEN;
            } else if(ranNum < 535){
                item =   Item.GOLD_INGOT;
            } else if(ranNum < 560) {
                item =   Item.SLIMEBALL;
            } else if(ranNum < 660){
                item =   Item.CLAY;
            } else if(ranNum < 760){
                item =  Block.SPONGE.asItem();
            } else if(ranNum < 820){
                item =   Item.STICK;
            } else if (ranNum < 880){
                item =   Item.STRING;
            } else if (ranNum < 940){
                item =   Item.DYE;
            } else {
                item =   Item.SUGAR_CANE;
            }

            FishingBobberEntity instanze = (FishingBobberEntity) (Object) this;
            ItemEntity var13 = new ItemEntity(instanze.world, instanze.x, instanze.y, instanze.z, new ItemStack(item));
            byte var1;
            double var3 = this.owner.x - instanze.x;
            double var5 = this.owner.y - instanze.y;
            double var7 = this.owner.z - instanze.z;
            double var9 = MathHelper.sqrt(var3 * var3 + var5 * var5 + var7 * var7);
            double var11 = 0.1;
            var13.velocityX = var3 * var11;
            var13.velocityY = var5 * var11 + MathHelper.sqrt(var9) * 0.08;
            var13.velocityZ = var7 * var11;
            instanze.world.spawnEntity(var13);
            var1 = 1;
            if (this.inGround) {
                var1 = 2;
            }

            instanze.markDead();
            instanze.owner.fishHook = null;
            cir.setReturnValue((int) var1);
        }
    }
}
