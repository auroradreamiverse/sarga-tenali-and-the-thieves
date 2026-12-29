import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-carpet-textile-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.carpet_textile_material.CarpetTextileMaterialProvider")
        apiLibraries.add(GradleLibraries.project(":components:textures:textiles:carpet-texture", "components"))
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.carpet_textile_material.CarpetTextileMaterialLibrary",
            "artwork.thenali.court-carpet-textile-material", "1.0.0",
        ))
    }
}
