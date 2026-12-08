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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-pillar", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.pillar.PillarCompleteProvider")
        apiLibraries.add(GradleLibraries.project(":components:assemblies:architecture:pillars:pillar-lower-stone", "components"))
        apiLibraries.add(GradleLibraries.project(":components:assemblies:architecture:pillars:pillar-wooden-shaft", "components"))
        apiLibraries.add(GradleLibraries.project(":components:assemblies:architecture:pillars:pillar-upper-stone", "components"))
        extensions.add(GradleExtensions.project("artwork.thenali.assemblies.pillar.PillarCompleteLibrary",
            "artwork.thenali.court-pillar", "1.0.0"))
    }
}
