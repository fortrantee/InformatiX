/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.infomatixmod.informatix.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.Block;

import net.infomatixmod.informatix.block.InformMEMORYBUSBlock;
import net.infomatixmod.informatix.InformatixMod;

public class InformatixModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(InformatixMod.MODID);
	public static final DeferredBlock<Block> INFORM_MEMORYBUS = REGISTRY.register("inform_memorybus", InformMEMORYBUSBlock::new);
	// Start of user code block custom blocks
	// End of user code block custom blocks
}