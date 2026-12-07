import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        apiLibraries.add(GradleLibraries.project(":components:textures:lighting:lamp-wick-texture", "components"))
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-lamp-oil-wick-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.lamp_oil_wick_material.LampOilWickMaterialProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.lamp_oil_wick_material.LampOilWickMaterialLibrary",
            "artwork.thenali.court-lamp-oil-wick-material", "1.0.0",
        ))
    }
}
