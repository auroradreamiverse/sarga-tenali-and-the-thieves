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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-roof-complete-ceiling", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.roof_complete_ceiling.RoofCompleteCeilingProvider")
        apiLibraries.add(GradleLibraries.project(":components:assemblies:architecture:roofs:roof-framed-bay", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:roofs:roof-transverse-beam", "components"))
        apiLibraries.add(GradleLibraries.project(":components:support:reference-images", "components"))
        extensions.add(GradleExtensions.project("artwork.thenali.assemblies.roof_complete_ceiling.RoofCompleteCeilingLibrary",
            "artwork.thenali.court-roof-complete-ceiling", "1.0.0"))
    }
}
