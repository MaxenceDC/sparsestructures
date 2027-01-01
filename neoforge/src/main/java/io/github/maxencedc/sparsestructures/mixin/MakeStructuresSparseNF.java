package io.github.maxencedc.sparsestructures.mixin;

import com.google.gson.JsonElement;
import com.mojang.serialization.Decoder;
import io.github.maxencedc.sparsestructures.StructureSpreader;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.resources.Resource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
//? if >=26.1 {
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.datafixers.util.Either;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//?} else if >=1.20.5 {
/*import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.RegistrationInfo;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.RegistryDataLoader;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
*///?}

//? if >=26.1 {
@Mixin(targets = "net.minecraft.resources.RegistryLoadTask$PendingRegistration")
//?} else {
/*@Mixin(RegistryDataLoader.class)
*///?}
public class MakeStructuresSparseNF {

    //? if >=26.1 {
    @Inject(method = "loadFromResource", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/common/util/NeoForgeExtraCodecs;decodeOnly(Lcom/mojang/serialization/Decoder;)Lcom/mojang/serialization/Codec;"))
    private static <T> void loadFromResource(Decoder<T> elementDecoder, RegistryOps<JsonElement> ops, ResourceKey<T> elementKey, Resource thunk, CallbackInfoReturnable<Either<T, Exception>> cir, @Local(name = "json") JsonElement json) {
        StructureSpreader.spread(elementKey, json);
    }
    //?} else if >=1.20.5 {
    /*@Inject(method = "loadElementFromResource", at = @At(value = "INVOKE", target = "Lcom/mojang/serialization/Decoder;parse(Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;"))
    private static <E> void loadElementFromResource(WritableRegistry<E> registry, Decoder<E> codec, RegistryOps<JsonElement> ops, ResourceKey<E> resourceKey, Resource resource, RegistrationInfo registrationInfo, CallbackInfo ci, @Local JsonElement jsonElement) {
        StructureSpreader.spread(resourceKey, jsonElement);
    }
    *///?}
}
