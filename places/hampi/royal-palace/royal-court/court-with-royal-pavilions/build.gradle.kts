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
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:royal-pavilions:royal-pavilions-together", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:empty-court", "components"))
    }
}
