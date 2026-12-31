import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.components"
version = "1.0.0"

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-complete-assembly", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.complete_assembly.CourtCompleteAssemblyProvider")
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:floor:finished-floor", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:pillars:colonnade", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:painted-ceiling:complete-ceiling", "components"))
        val enclosureSchema = GradleLibraries.project(":places:hampi:royal-palace:royal-court:walls:complete-enclosure", "components")
        apiLibraries.add(enclosureSchema)
    }
}
