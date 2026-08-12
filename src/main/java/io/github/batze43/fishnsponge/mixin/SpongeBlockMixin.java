package io.github.batze43.fishnsponge.mixin;

import net.minecraft.block.Block;
import net.minecraft.block.SpongeBlock;
import net.minecraft.block.entity.NoteBlockBlockEntity;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(SpongeBlock.class)
public class SpongeBlockMixin extends Block{
    public SpongeBlockMixin(int id, int textureId, Material material) {
        super(id, textureId, material);
    }

    @Inject(method = "onPlaced", at = @At("HEAD"))
    private void waterBreaker(World world, int x, int y, int z, CallbackInfo ci){
        evaporateNeighbors(world, x, y, z, x, z);
    }

    @Unique
    void evaporateNeighbors(World world, int x, int y, int z, int tempX, int tempZ){
        if(inBounds(x,z,tempX+1,tempZ)) {
            if (world.getMaterial(tempX + 1, y, tempZ) == Material.WATER) {
                world.setBlock(tempX+1,y,tempZ,0);
                evaporateNeighbors(world, x, y, z,tempX+1,tempZ);
            }
        }
        if(inBounds(x,z,tempX-1,tempZ)) {
            if (world.getMaterial(tempX -1, y, tempZ) == Material.WATER) {
                world.setBlock(tempX-1,y,tempZ,0);
                evaporateNeighbors(world, x, y, z,tempX-1,tempZ);
            }
        }
        if(inBounds(x,z,tempX,tempZ+1)) {
            if (world.getMaterial(tempX, y, tempZ+1) == Material.WATER) {
                world.setBlock(tempX,y,tempZ+1,0);
                evaporateNeighbors(world, x, y, z,tempX,tempZ+1);
            }
        }
        if(inBounds(x,z,tempX,tempZ-1)) {
            if (world.getMaterial(tempX, y, tempZ-1) == Material.WATER) {
                world.setBlock(tempX,y,tempZ-1,0);
                evaporateNeighbors(world, x, y, z,tempX,tempZ-1);
            }
        }
    }
    @Unique
    boolean inBounds(int x, int z, int tempX, int tempZ){
        if(Math.abs(x-tempX) > 4){
            return false;
        }
        if(Math.abs(z-tempZ) > 4){
            return false;
        }
        return true;
    }

}
