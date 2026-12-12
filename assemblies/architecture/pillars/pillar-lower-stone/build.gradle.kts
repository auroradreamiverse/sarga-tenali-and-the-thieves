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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-pillar-lower-stone", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.pillar_lower_stone.PillarLowerStoneProvider")
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:pillars:pillar-stone-body", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:pillars:pillar-top-rim", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:pillars:pillar-bottom-rim", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:pillars:pillar-lower-elephant-tile", "components"))
        extensions.add(GradleExtensions.project("artwork.thenali.assemblies.pillar_lower_stone.PillarLowerStoneLibrary",
            "artwork.thenali.court-pillar-lower-stone", "1.0.0"))
    }
}
