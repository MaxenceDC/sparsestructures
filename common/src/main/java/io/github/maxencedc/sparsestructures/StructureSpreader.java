package io.github.maxencedc.sparsestructures;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceKey;

/**
 * Applies the config to the structure sets. Called by the MakeStructuresSparse mixin of each loader.
 */
public class StructureSpreader {

    /**
     * Modifies the placement of a structure set, right before Minecraft parses it.
     *
     * @param elementKey The key of the registry element being loaded. Ignored if it isn't a structure set.
     * @param json The content of its file, modified in place.
     */
    public static void spread(ResourceKey<?> elementKey, JsonElement json) {
        if (!elementKey.registry().getPath().equals("worldgen/structure_set")) return;

        JsonObject jsonObject = json.getAsJsonObject();
        JsonObject placement = jsonObject.getAsJsonObject("placement");
        if (placement.get("type").getAsString().equals("minecraft:concentric_rings")) return;

        String id = elementKey.identifier().toString();
        StructureSetsSet.addStructureSet(id);

        double factor = SparseStructuresCommon.config.getSpreadFactor(elementKey, jsonObject);

        if (factor == 0) {
            placement.addProperty("frequency", 0.0);
            return;
        }

        int spacing = (placement.get("spacing") == null) ? 1 : (int)(placement.get("spacing").getAsDouble() * factor);
        int separation = (placement.get("separation") == null) ? 1 : (int)(placement.get("separation").getAsDouble() * factor);
        if (separation >= spacing) {
            spacing = Math.max(1, spacing);
            separation = spacing - 1;
        }

        placement.addProperty("spacing", spacing);
        placement.addProperty("separation", separation);

        if (SparseStructuresCommon.config.idBasedSalt()) {
            placement.addProperty("salt", IdBasedSalt.getSalt(id));
        }
    }
}
