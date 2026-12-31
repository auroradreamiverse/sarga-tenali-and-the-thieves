import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.components"
version = "1.0.0"

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-floor", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.floor.FloorCompleteProvider")
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:floor:stone-floor", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:floor:floor-panels", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:floor:floor-inlay", "components"))
    }
}
