package io.github.maxencedc.sparsestructures;

import java.util.SortedSet;
import java.util.concurrent.ConcurrentSkipListSet;

public class StructureSetsSet {
    // Registry loading runs concurrently on worker threads, so this set must be thread-safe.
    public static SortedSet<String> structureSets = new ConcurrentSkipListSet<>();

    public static void addStructureSet(String structureSet) {
        structureSets.add(structureSet);
    }
}
