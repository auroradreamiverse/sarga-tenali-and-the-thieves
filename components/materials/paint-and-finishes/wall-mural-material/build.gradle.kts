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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-wall-mural-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.wall_mural_material.WallMuralMaterialProvider")
        apiLibraries.add(GradleLibraries.project(":components:textures:paint:wall-mural-painting-texture", "components"))
        apiLibraries.add(GradleLibraries.project(":components:textures:stone-and-minerals:wall-stone-grain-texture", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:metals:roof-gilt-material", "components"))
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.wall_mural_material.WallMuralMaterialLibrary", "artwork.thenali.court-wall-mural-material", "1.0.0",
        ))
    }
}
