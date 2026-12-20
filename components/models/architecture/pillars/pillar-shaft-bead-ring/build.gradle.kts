import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-pillar-shaft-bead-ring", "1.0.0"))
        providerClass.set("artwork.thenali.models.pillar_shaft_bead_ring.ShaftCollarProvider")
        apiLibraries.add(GradleLibraries.project(":components:materials:timber:wood-material", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:metals:gold-material", "components"))
        extensions.add(GradleExtensions.project(
            "artwork.thenali.models.pillar_shaft_bead_ring.ShaftCollarLibrary",
            "artwork.thenali.court-pillar-shaft-bead-ring", "1.0.0",
        ))
    }
}
