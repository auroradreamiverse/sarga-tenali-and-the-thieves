import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        apiLibraries.add(GradleLibraries.project(":components:textures:timber:roof-timber-grain-texture", "components"))
        apiLibraries.add(GradleLibraries.project(":components:textures:paint:roof-blue-painting-texture", "components"))
        apiLibraries.add(GradleLibraries.project(":components:textures:paint:roof-red-painting-texture", "components"))
        apiLibraries.add(GradleLibraries.project(":components:textures:paint:roof-beam-floral-texture", "components"))
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-roof-painted-timber-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.roof_painted_timber_material.RoofPaintedTimberMaterialProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.roof_painted_timber_material.RoofPaintedTimberMaterialLibrary",
            "artwork.thenali.court-roof-painted-timber-material", "1.0.0",
        ))
    }
}
