package net.jace007.jacesmegamod.worldgen.tree;

import net.jace007.jacesmegamod.JacesMegaMod;
import net.jace007.jacesmegamod.worldgen.JacesMMFeatures;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class JacesMMTreeGrower {

    public static final TreeGrower ATOWN_TRUMPHWOOD =
            new TreeGrower(
                    JacesMegaMod.MOD_ID + ":atown_trumphwood",
                    WeightedList.of(JacesMMFeatures.ATOWN_TRUMPHWOOD_KEY),
                    WeightedList.of(),
                    WeightedList.of(),
                    null);
    public static final TreeGrower AARON_MULBERRY =
            new TreeGrower(
                    JacesMegaMod.MOD_ID + ":aaron_mulberry",
                    WeightedList.of(JacesMMFeatures.AARON_MULBERRY_KEY),
                    WeightedList.of(),
                    WeightedList.of(),
                    null);
    public static final TreeGrower ABBY_CHERRY =
            new TreeGrower(
                    JacesMegaMod.MOD_ID + ":abby_cherry",
                    WeightedList.of(JacesMMFeatures.ABBY_CHERRY_KEY),
                    WeightedList.of(),
                    WeightedList.of(),

                    null);
    public static final TreeGrower ABYSSAL_MANGROVE =
            new TreeGrower(
                    JacesMegaMod.MOD_ID + ":abyssal_mangrove",
                    WeightedList.of(JacesMMFeatures.ABBY_CHERRY_KEY),
                    WeightedList.of(),
                    WeightedList.of(),
                    null);
    public static final TreeGrower AGRABAH_CEDAR =
            new TreeGrower(
                    JacesMegaMod.MOD_ID + ":agrabah_cedar",
                    WeightedList.of(JacesMMFeatures.AGRABAH_CEDAR_KEY),
                    WeightedList.of(),
                    WeightedList.of(),
                    null);
}

