package dev.mgcode.dontbreaksable;

import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.List;

public final class DontBreakSableConfig {
    static final ModConfigSpec COMMON_SPEC;
    public static final Common COMMON;

    static {
        final ModConfigSpec.Builder commonBuilder = new ModConfigSpec.Builder();
        COMMON = new Common(commonBuilder);
        COMMON_SPEC = commonBuilder.build();
    }

    private DontBreakSableConfig() {
    }

    public static final class Common {
        private final ModConfigSpec.BooleanValue allowBreaking;
        private final ModConfigSpec.ConfigValue<List<? extends String>> breakWhitelist;
        private final ModConfigSpec.BooleanValue allowInteracting;
        private final ModConfigSpec.BooleanValue allowPlacing;

        private Common(final ModConfigSpec.Builder builder) {
            builder.comment("Sable Sub-Level Protection Settings").push("protection");

            allowBreaking = builder
                    .comment("Allow breaking blocks on sub-levels. Default: false.")
                    .define("allowBreaking", false);

            breakWhitelist = builder
                    .comment("List of blocks that can be broken even if allowBreaking is false. Example: [\"minecraft:glass\"]")
                    .defineList("breakWhitelist", List.of(), o -> o instanceof String);

            allowInteracting = builder
                    .comment("Allow interacting with blocks (doors, levers, etc.) on sub-levels. Default: true.")
                    .define("allowInteracting", true);

            allowPlacing = builder
                    .comment("Allow placing blocks on sub-levels. Default: false.")
                    .define("allowPlacing", false);

            builder.pop();
        }

        public boolean allowBreaking() {
            return allowBreaking.get();
        }

        public List<? extends String> breakWhitelist() {
            return breakWhitelist.get();
        }

        public boolean allowInteracting() {
            return allowInteracting.get();
        }

        public boolean allowPlacing() {
            return allowPlacing.get();
        }
    }
}
