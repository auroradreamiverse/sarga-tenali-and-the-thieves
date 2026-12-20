import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-lamps", "1.0.0"))
        providerClass.set("artwork.thenali.models.lamps.CourtLampsProvider")
        apiLibraries.add(GradleLibraries.project(":components:materials:metals:furnishing-metal-material", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:lighting:lamp-oil-wick-material", "components"))
        extensions.add(GradleExtensions.project(
            "artwork.thenali.models.lamps.CourtLampsLibrary", "artwork.thenali.court-lamps", "1.0.0",
        ))
    }
}
