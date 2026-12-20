import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        apiLibraries.add(GradleLibraries.project(":components:textures:timber:roof-timber-grain-texture", "components"))
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-roof-timber-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.roof_timber_material.RoofTimberMaterialProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.roof_timber_material.RoofTimberMaterialLibrary",
            "artwork.thenali.court-roof-timber-material", "1.0.0",
        ))
    }
}
