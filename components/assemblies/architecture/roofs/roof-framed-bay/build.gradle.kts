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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-roof-framed-bay", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.roof_framed_bay.RoofFramedBayProvider")
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:roofs:roof-longitudinal-beam", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:roofs:roof-transverse-beam", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:roofs:roof-red-panel", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:roofs:roof-blue-panel", "components"))
        apiLibraries.add(GradleLibraries.project(":components:support:reference-images", "components"))
        extensions.add(GradleExtensions.project("artwork.thenali.assemblies.roof_framed_bay.RoofFramedBayLibrary",
            "artwork.thenali.court-roof-framed-bay", "1.0.0"))
    }
}
