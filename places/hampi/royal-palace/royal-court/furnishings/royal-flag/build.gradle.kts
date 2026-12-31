import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-flag", "1.0.0"))
        providerClass.set("artwork.thenali.models.flag.FlagProvider")
        apiLibraries.add(GradleLibraries.project(":places:hampi:craft-and-finishes:cloth:flag:surface-pattern", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:furnishings:finishes:cloth:flag-textile:finish", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:furnishings:finishes:metals:furnishing-metal:finish", "components"))
    }
}
