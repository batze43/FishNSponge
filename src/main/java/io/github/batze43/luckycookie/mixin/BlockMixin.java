package io.github.batze43.luckycookie.mixin;

import net.minecraft.block.Block;
import net.minecraft.block.StoneBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Random;

@Mixin(Block.class)
public abstract class BlockMixin {

    @Shadow
    protected abstract void dropStack(World world, int x, int y, int z, ItemStack itemStack);

    @Inject(method = "afterBreak", at = @At("HEAD"))
    private void cookieDrop(World world, PlayerEntity player, int x, int y, int z, int meta, CallbackInfo ci){
        Block instanze = (Block) (Object) this;
        if(instanze instanceof StoneBlock){
            if(cookieRollSuccessful()){
                ItemStack cookie = new ItemStack(Item.COOKIE, 1);
                dropStack(world,x,y,z, cookie);
            }
        }
    }
    @Unique
    boolean cookieRollSuccessful (){
        Random random = new Random();
        return Math.floor(random.nextFloat(1000)) == 0;
    }
}