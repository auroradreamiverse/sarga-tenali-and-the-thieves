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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-pillar-upper-stone", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.pillar_upper_stone.PillarUpperStoneProvider")
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:pillars:pillar-stone-body", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:pillars:pillar-top-rim", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:pillars:pillar-bottom-rim", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:pillars:pillar-lion-seat", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:pillars:pillar-lion", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:pillars:pillar-upper-elephant-tile", "components"))
        extensions.add(GradleExtensions.project("artwork.thenali.assemblies.pillar_upper_stone.PillarUpperStoneLibrary",
            "artwork.thenali.court-pillar-upper-stone", "1.0.0"))
    }
}
