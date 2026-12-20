import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-pillar-lower-elephant-tile", "1.0.0"))
        providerClass.set("artwork.thenali.models.pillar_lower_elephant_tile.LowerElephantReliefProvider")
        val reliefGeometry = GradleLibraries.project(":components:support:geometry:pillar-reliefs", "components")
        apiLibraries.add(reliefGeometry)
        extensions.add(GradleExtensions.library(
            reliefGeometry, "artwork.thenali.models.pillar_reliefs.PillarReliefSupportLibrary", "artwork.thenali.court-pillar-relief-geometry", "1.0.0",
        ))
        apiLibraries.add(GradleLibraries.project(":components:materials:stone-and-minerals:stone-material", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:metals:gold-material", "components"))
        extensions.add(GradleExtensions.project(
            "artwork.thenali.models.pillar_lower_elephant_tile.LowerElephantReliefLibrary",
            "artwork.thenali.court-pillar-lower-elephant-tile", "1.0.0",
        ))
    }
}
