import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-wall-mural-painting-texture", "1.0.0"))
        providerClass.set("artwork.thenali.textures.wall_mural_painting_texture.WallMuralPaintingTextureProvider")
        extensions.add(GradleExtensions.project("artwork.thenali.textures.wall_mural_painting_texture.WallMuralPaintingTextureLibrary",
            "artwork.thenali.court-wall-mural-painting-texture", "1.0.0"))
    }
}
