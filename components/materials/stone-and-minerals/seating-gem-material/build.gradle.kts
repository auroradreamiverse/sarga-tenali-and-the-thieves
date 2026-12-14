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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-seating-gem-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.seating_gem_material.SeatingGemMaterialProvider")
        apiLibraries.add(GradleLibraries.project(":components:materials:paint-and-finishes:stage-surfaces-material", "components"))
        implementationLibraries.add(GradleLibraries.project(":components:support:saved-assemblies", "components"))
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.seating_gem_material.SeatingGemMaterialLibrary", "artwork.thenali.court-seating-gem-material", "1.0.0",
        ))
    }
}
