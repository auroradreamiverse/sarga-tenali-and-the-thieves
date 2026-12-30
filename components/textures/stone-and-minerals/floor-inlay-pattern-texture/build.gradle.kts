import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-floor-inlay-pattern-texture", "1.0.0"))
        providerClass.set("artwork.thenali.textures.floor_inlay_pattern_texture.FloorInlayPatternTextureProvider")
    }
}
