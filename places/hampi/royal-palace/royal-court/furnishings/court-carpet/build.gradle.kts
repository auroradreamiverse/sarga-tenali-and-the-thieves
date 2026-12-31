import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-carpet", "1.0.0"))
        providerClass.set("artwork.thenali.models.carpet.CarpetProvider")
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:furnishings:finishes:cloth:carpet-textile:finish", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:craft-and-finishes:cloth:carpet:surface-pattern", "components"))
    }
}
