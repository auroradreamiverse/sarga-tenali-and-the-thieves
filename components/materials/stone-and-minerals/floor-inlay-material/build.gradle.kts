import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-floor-inlay-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.floor_inlay_material.FloorInlayMaterialProvider")
        apiLibraries.add(GradleLibraries.project(":components:textures:stone-and-minerals:floor-inlay-pattern-texture", "components"))
        apiLibraries.add(GradleLibraries.project(":components:textures:stone-and-minerals:floor-stone-microfinish-texture", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:stone-and-minerals:floor-stone-material", "components"))
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.floor_inlay_material.FloorInlayMaterialLibrary", "artwork.thenali.court-floor-inlay-material", "1.0.0",
        ))
    }
}
