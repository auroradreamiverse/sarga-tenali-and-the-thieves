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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-pillar-wood-pattern-sleeve", "1.0.0"))
        providerClass.set("artwork.thenali.models.pillar_wood_pattern_sleeve.PillarWoodPatternSleeveProvider")
        apiLibraries.add(GradleLibraries.project(":components:materials:timber:wood-material", "components"))
        extensions.add(GradleExtensions.project(
            "artwork.thenali.models.pillar_wood_pattern_sleeve.PillarWoodPatternSleeveLibrary", "artwork.thenali.court-pillar-wood-pattern-sleeve", "1.0.0",
        ))
    }
}
