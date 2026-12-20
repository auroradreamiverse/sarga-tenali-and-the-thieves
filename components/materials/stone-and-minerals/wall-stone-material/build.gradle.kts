import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        apiLibraries.add(GradleLibraries.project(":components:textures:stone-and-minerals:wall-stone-grain-texture", "components"))
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-wall-stone-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.wall_stone_material.WallStoneMaterialProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.wall_stone_material.WallStoneMaterialLibrary",
            "artwork.thenali.court-wall-stone-material", "1.0.0",
        ))
    }
}
