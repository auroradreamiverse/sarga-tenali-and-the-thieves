import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        apiLibraries.add(GradleLibraries.project(":components:textures:textiles:seating-textile-texture", "components"))
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-seating-upholstery-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.seating_upholstery_material.SeatingUpholsteryMaterialProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.seating_upholstery_material.SeatingUpholsteryMaterialLibrary",
            "artwork.thenali.court-seating-upholstery-material", "1.0.0",
        ))
    }
}
