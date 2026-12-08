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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-pillar-wooden-shaft", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.pillar_wooden_shaft.PillarWoodenShaftProvider")
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:pillars:pillar-shaft-core", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:pillars:pillar-wood-pattern-sleeve", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:pillars:pillar-shaft-bead-ring", "components"))
        extensions.add(GradleExtensions.project("artwork.thenali.assemblies.pillar_wooden_shaft.PillarWoodenShaftLibrary",
            "artwork.thenali.court-pillar-wooden-shaft", "1.0.0"))
    }
}
