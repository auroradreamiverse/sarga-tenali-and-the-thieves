import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        apiLibraries.add(GradleLibraries.project(":components:textures:metals:furnishing-metal-texture", "components"))
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-furnishing-metal-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.furnishing_metal_material.FurnishingMetalMaterialProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.furnishing_metal_material.FurnishingMetalMaterialLibrary",
            "artwork.thenali.court-furnishing-metal-material", "1.0.0",
        ))
    }
}
