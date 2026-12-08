import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.components"
version = "1.0.0"

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-stages-in-court", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.stages_in_court.CourtStagesInCourtProvider")
        apiLibraries.add(GradleLibraries.project(":components:assemblies:furniture:ceremonial-stages:royal-stage-group", "components"))
        apiLibraries.add(GradleLibraries.project(":components:assemblies:scenes:court:complete-assembly", "components"))
        extensions.add(GradleExtensions.project("artwork.thenali.assemblies.stages_in_court.CourtStagesInCourtLibrary",
            "artwork.thenali.court-stages-in-court", "1.0.0"))
    }
}
