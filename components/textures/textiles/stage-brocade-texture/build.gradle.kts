import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-stage-brocade-texture", "1.0.0"))
        providerClass.set("artwork.thenali.textures.stage_brocade_texture.StageBrocadeTextureProvider")
        extensions.add(GradleExtensions.project("artwork.thenali.textures.stage_brocade_texture.StageBrocadeTextureLibrary",
            "artwork.thenali.court-stage-brocade-texture", "1.0.0"))
    }
}
