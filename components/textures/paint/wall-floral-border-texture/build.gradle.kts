import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-wall-floral-border-texture", "1.0.0"))
        providerClass.set("artwork.thenali.textures.wall_floral_border_texture.WallFloralBorderTextureProvider")
        extensions.add(GradleExtensions.project("artwork.thenali.textures.wall_floral_border_texture.WallFloralBorderTextureLibrary",
            "artwork.thenali.court-wall-floral-border-texture", "1.0.0"))
    }
}
