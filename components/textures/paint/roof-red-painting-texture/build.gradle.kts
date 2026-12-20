import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-roof-red-painting-texture", "1.0.0"))
        providerClass.set("artwork.thenali.textures.roof_red_painting_texture.RoofRedPaintingTextureProvider")
        extensions.add(GradleExtensions.project("artwork.thenali.textures.roof_red_painting_texture.RoofRedPaintingTextureLibrary",
            "artwork.thenali.court-roof-red-painting-texture", "1.0.0"))
    }
}
