import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-general-seating", "1.0.0"))
        providerClass.set("artwork.thenali.models.general_seating.GeneralSeatingProvider")
        implementationLibraries.add(GradleLibraries.project(":components:support:saved-assemblies", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:stone-and-minerals:gallery-stone-material", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:timber:gallery-rosewood-material", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:textiles:seating-upholstery-material", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:metals:furnishing-metal-material", "components"))
        extensions.add(GradleExtensions.project(
            "artwork.thenali.models.general_seating.GeneralSeatingLibrary", "artwork.thenali.court-general-seating", "1.0.0",
        ))
    }
}
