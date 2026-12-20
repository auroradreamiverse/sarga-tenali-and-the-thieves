import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        apiLibraries.add(GradleLibraries.project(":components:textures:stone-and-minerals:stone-grain-texture", "components"))
        apiLibraries.add(GradleLibraries.project(":components:textures:stone-and-minerals:stone-vein-texture", "components"))
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "stone-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.stone_material.StoneMaterialProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.stone_material.StoneMaterialLibrary",
            "artwork.thenali.stone-material", "1.0.0",
        ))
    }
}
