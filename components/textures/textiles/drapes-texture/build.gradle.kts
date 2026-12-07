import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-drapes-texture", "1.0.0"))
        providerClass.set("artwork.thenali.textures.drapes_texture.DrapesTextureProvider")
        extensions.add(GradleExtensions.project("artwork.thenali.textures.drapes_texture.DrapesTextureLibrary",
            "artwork.thenali.court-drapes-texture", "1.0.0"))
    }
}
