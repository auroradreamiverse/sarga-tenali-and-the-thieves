import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-flag-texture", "1.0.0"))
        providerClass.set("artwork.thenali.textures.flag_texture.FlagTextureProvider")
        extensions.add(GradleExtensions.project("artwork.thenali.textures.flag_texture.FlagTextureLibrary",
            "artwork.thenali.court-flag-texture", "1.0.0"))
    }
}
