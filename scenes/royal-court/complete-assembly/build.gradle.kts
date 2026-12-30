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
        apiLibraries.add(GradleLibraries.project(":assemblies:architecture:floors:floor", "components"))
        apiLibraries.add(GradleLibraries.project(":assemblies:architecture:pillars:pillar-colonnade", "components"))
        apiLibraries.add(GradleLibraries.project(":assemblies:architecture:roofs:roof-complete-ceiling", "components"))
        val enclosureSchema = GradleLibraries.project(":assemblies:architecture:walls:enclosure", "components")
        apiLibraries.add(enclosureSchema)
    }
}
