import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        apiLibraries.add(GradleLibraries.project(":components:textures:stone-and-minerals:gallery-stone-texture", "components"))
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-gallery-stone-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.gallery_stone_material.GalleryStoneMaterialProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.gallery_stone_material.GalleryStoneMaterialLibrary",
            "artwork.thenali.court-gallery-stone-material", "1.0.0",
        ))
    }
}
