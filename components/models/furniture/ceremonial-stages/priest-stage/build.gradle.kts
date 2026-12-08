import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "priest-stage", "1.0.0"))
        providerClass.set("artwork.thenali.models.priest_stage.PriestStageProvider")
        extensions.add(GradleExtensions.project("artwork.thenali.models.priest_stage.PriestStageLibrary", "artwork.thenali.priest-stage", "1.0.0"))
        val stageArtwork = GradleLibraries.project(":components:support:geometry:ceremonial-stages", "stage-components")
        apiLibraries.add(stageArtwork)
        apiLibraries.add(GradleLibraries.project(":components:materials:paint-and-finishes:stage-surfaces-material", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:metals:roof-gilt-material", "components"))
        extensions.add(GradleExtensions.library(stageArtwork, "artwork.thenali.stages.CeremonialStageArtworkLibrary", "artwork.thenali.ceremonial-stage-artwork", "1.0.0"))
    }
}
