import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.components"
version = "1.0.0"

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-roof-longitudinal-beam", "1.0.0"))
        providerClass.set("artwork.thenali.models.roof_longitudinal_beam.RoofLongitudinalBeamProvider")
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:painted-ceiling:finishes:timber:roof-timber:finish", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:painted-ceiling:finishes:metals:roof-gilt:finish", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:painted-ceiling:finishes:timber:roof-painted-timber:finish", "components"))
    }
}
