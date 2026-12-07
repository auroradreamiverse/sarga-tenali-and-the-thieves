import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-wall-stone-grain-texture", "1.0.0"))
        providerClass.set("artwork.thenali.textures.wall_stone_grain_texture.WallStoneGrainTextureProvider")
        extensions.add(GradleExtensions.project("artwork.thenali.textures.wall_stone_grain_texture.WallStoneGrainTextureLibrary",
            "artwork.thenali.court-wall-stone-grain-texture", "1.0.0"))
    }
}
