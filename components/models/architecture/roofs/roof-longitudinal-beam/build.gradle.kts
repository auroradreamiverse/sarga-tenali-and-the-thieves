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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-roof-longitudinal-beam", "1.0.0"))
        providerClass.set("artwork.thenali.models.roof_longitudinal_beam.RoofLongitudinalBeamProvider")
        apiLibraries.add(GradleLibraries.project(":components:materials:timber:roof-timber-material", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:metals:roof-gilt-material", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:timber:roof-painted-timber-material", "components"))
        extensions.add(GradleExtensions.project(
            "artwork.thenali.models.roof_longitudinal_beam.RoofLongitudinalBeamLibrary", "artwork.thenali.court-roof-longitudinal-beam", "1.0.0",
        ))
    }
}
