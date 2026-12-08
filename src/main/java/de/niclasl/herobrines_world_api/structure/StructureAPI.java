package de.niclasl.herobrines_world_api.structure;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

public interface StructureAPI {

    void spawnStructure(ServerLevelAccessor level, Identifier structureId, BlockPos position, BoundingBox bounds);
}