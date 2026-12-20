import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        apiLibraries.add(GradleLibraries.project(":components:textures:timber:wood-grain-texture", "components"))
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "wood-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.wood_material.WoodMaterialProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.wood_material.WoodMaterialLibrary",
            "artwork.thenali.wood-material", "1.0.0",
        ))
    }
}
