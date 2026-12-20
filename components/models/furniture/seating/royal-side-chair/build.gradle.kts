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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-royal-side-chair", "1.0.0"))
        providerClass.set("artwork.thenali.models.royal_side_chair.RoyalSideChairProvider")
        implementationLibraries.add(GradleLibraries.project(":components:support:saved-assemblies", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:metals:furnishing-metal-material", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:textiles:seating-upholstery-material", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:stone-and-minerals:seating-gem-material", "components"))
        extensions.add(GradleExtensions.project(
            "artwork.thenali.models.royal_side_chair.RoyalSideChairLibrary", "artwork.thenali.court-royal-side-chair", "1.0.0",
        ))
    }
}
