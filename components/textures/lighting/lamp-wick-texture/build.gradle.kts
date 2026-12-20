import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-lamp-wick-texture", "1.0.0"))
        providerClass.set("artwork.thenali.textures.lamp_wick_texture.LampWickTextureProvider")
        extensions.add(GradleExtensions.project("artwork.thenali.textures.lamp_wick_texture.LampWickTextureLibrary",
            "artwork.thenali.court-lamp-wick-texture", "1.0.0"))
    }
}
