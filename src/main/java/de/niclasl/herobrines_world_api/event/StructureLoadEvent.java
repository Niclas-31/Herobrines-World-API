package de.niclasl.herobrines_world_api.event;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.Event;

public class StructureLoadEvent extends Event {

    private final Identifier structureId;
    private final BlockPos position;

    public StructureLoadEvent(Identifier structureId, BlockPos position) {
        this.structureId = structureId;
        this.position = position;
    }

    public Identifier getStructureId() {
        return structureId;
    }

    public BlockPos getPosition() {
        return position;
    }

    public static class Pre extends StructureLoadEvent {
        public Pre(Identifier structureId, BlockPos position) {
            super(structureId, position);
        }
    }

    public static class Post extends StructureLoadEvent {
        public Post(Identifier structureId, BlockPos position) {
            super(structureId, position);
        }
    }
}