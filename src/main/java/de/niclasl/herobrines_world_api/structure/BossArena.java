package de.niclasl.herobrines_world_api.structure;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

import java.util.List;

public class BossArena {
    private final BoundingBox bounds;
    private final List<BlockPos> entrancePositions;
    private boolean active;

    public BossArena(BoundingBox bounds, List<BlockPos> entrancePositions, boolean active) {
        this.bounds = bounds;
        this.entrancePositions = entrancePositions;
        this.active = active;
    }

    public static final Codec<BossArena> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    Codec.INT.fieldOf("min_x")
                            .forGetter(arena -> arena.bounds.minX()),
                    Codec.INT.fieldOf("min_y")
                            .forGetter(arena -> arena.bounds.minY()),
                    Codec.INT.fieldOf("min_z")
                            .forGetter(arena -> arena.bounds.minZ()),
                    Codec.INT.fieldOf("max_x")
                            .forGetter(arena -> arena.bounds.maxX()),
                    Codec.INT.fieldOf("max_y")
                            .forGetter(arena -> arena.bounds.maxY()),
                    Codec.INT.fieldOf("max_z")
                            .forGetter(arena -> arena.bounds.maxZ()),
                    BlockPos.CODEC.listOf()
                            .fieldOf("entrance_positions")
                            .forGetter(BossArena::getEntrancePositions),
                    Codec.BOOL.fieldOf("active")
                            .forGetter(BossArena::isActive)
            ).apply(instance, (minX, minY, minZ, maxX, maxY, maxZ,
                               entrancePositions, active) ->
                    new BossArena(
                            new BoundingBox(minX, minY, minZ, maxX, maxY, maxZ),
                            entrancePositions,
                            active
                    )
            ));

    public BoundingBox bounds() {
        return bounds;
    }

    public List<BlockPos> getEntrancePositions() {
        return entrancePositions;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean contains(BlockPos pos) {
        return bounds.isInside(pos);
    }
}