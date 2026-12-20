import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        apiLibraries.add(GradleLibraries.project(":components:textures:metals:roof-gilt-microfinish-texture", "components"))
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-roof-gilt-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.roof_gilt_material.RoofGiltMaterialProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.roof_gilt_material.RoofGiltMaterialLibrary",
            "artwork.thenali.court-roof-gilt-material", "1.0.0",
        ))
    }
}
