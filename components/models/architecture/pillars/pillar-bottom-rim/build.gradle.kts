import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-pillar-bottom-rim", "1.0.0"))
        providerClass.set("artwork.thenali.models.pillar_bottom_rim.PillarBottomBandProvider")
        val rimGeometry = GradleLibraries.project(":components:support:geometry:pillar-rims", "components")
        apiLibraries.add(rimGeometry)
        extensions.add(GradleExtensions.library(
            rimGeometry, "artwork.thenali.models.pillar_rims.PillarRimSupportLibrary", "artwork.thenali.court-pillar-rim-geometry", "1.0.0",
        ))
        apiLibraries.add(GradleLibraries.project(":components:materials:stone-and-minerals:stone-material", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:metals:gold-material", "components"))
        extensions.add(GradleExtensions.project(
            "artwork.thenali.models.pillar_bottom_rim.PillarBottomBandLibrary", "artwork.thenali.court-pillar-bottom-rim", "1.0.0",
        ))
    }
}
