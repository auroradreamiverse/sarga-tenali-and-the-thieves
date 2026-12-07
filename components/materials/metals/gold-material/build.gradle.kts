import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        apiLibraries.add(GradleLibraries.project(":components:textures:metals:gold-scratch-texture", "components"))
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "gold-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.gold_material.GoldMaterialProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.gold_material.GoldMaterialLibrary",
            "artwork.thenali.gold-material", "1.0.0",
        ))
    }
}
