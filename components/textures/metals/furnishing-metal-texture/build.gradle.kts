import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-furnishing-metal-texture", "1.0.0"))
        providerClass.set("artwork.thenali.textures.furnishing_metal_texture.FurnishingMetalTextureProvider")
        extensions.add(GradleExtensions.project("artwork.thenali.textures.furnishing_metal_texture.FurnishingMetalTextureLibrary",
            "artwork.thenali.court-furnishing-metal-texture", "1.0.0"))
    }
}
