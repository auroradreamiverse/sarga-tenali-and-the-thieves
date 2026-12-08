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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-enclosure", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.enclosure.CourtEnclosureProvider")
        apiLibraries.add(GradleLibraries.project(":components:assemblies:architecture:entries:entry-walls", "components"))
        apiLibraries.add(GradleLibraries.project(":components:assemblies:architecture:walls:wall-side-walls", "components"))
        extensions.add(GradleExtensions.project("artwork.thenali.assemblies.enclosure.CourtEnclosureLibrary",
            "artwork.thenali.court-enclosure", "1.0.0"))
    }
}
