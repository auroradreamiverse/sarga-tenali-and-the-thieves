import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-drapes-textile-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.drapes_textile_material.DrapesTextileMaterialProvider")
        apiLibraries.add(GradleLibraries.project(":components:textures:textiles:drapes-texture", "components"))
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.drapes_textile_material.DrapesTextileMaterialLibrary",
            "artwork.thenali.court-drapes-textile-material", "1.0.0",
        ))
    }
}
