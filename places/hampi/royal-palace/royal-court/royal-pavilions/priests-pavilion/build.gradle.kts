import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "priest-stage", "1.0.0"))
        providerClass.set("artwork.thenali.models.priest_stage.PriestStageProvider")
        val stageArtwork = GradleLibraries.project(":places:hampi:royal-palace:royal-court:royal-pavilions:carved-pavilion-frames", "stage-components")
        apiLibraries.add(stageArtwork)
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:royal-pavilions:finishes:paint:stage-surfaces:finish", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:painted-ceiling:finishes:metals:roof-gilt:finish", "components"))
    }
}
