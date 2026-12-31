import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-pillar-shaft-bead-ring", "1.0.0"))
        providerClass.set("artwork.thenali.models.pillar_shaft_bead_ring.ShaftCollarProvider")
        apiLibraries.add(GradleLibraries.project(":places:hampi:craft-and-finishes:timber:wood:finish", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:craft-and-finishes:metals:gold:finish", "components"))
    }
}
