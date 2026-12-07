import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-floor-stone-microfinish-texture", "1.0.0"))
        providerClass.set("artwork.thenali.textures.floor_stone_microfinish_texture.FloorStoneMicrofinishTextureProvider")
        extensions.add(GradleExtensions.project("artwork.thenali.textures.floor_stone_microfinish_texture.FloorStoneMicrofinishTextureLibrary",
            "artwork.thenali.court-floor-stone-microfinish-texture", "1.0.0"))
    }
}
