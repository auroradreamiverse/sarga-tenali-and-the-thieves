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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-stage-surfaces", "1.0.0"))
        providerClass.set("artwork.thenali.materials.stage_surfaces_material.StageSurfacesMaterialProvider")
        apiLibraries.add(GradleLibraries.project(":components:textures:textiles:stage-brocade-texture", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:stone-and-minerals:floor-stone-material", "components"))
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.stage_surfaces_material.StageSurfacesMaterialLibrary", "artwork.thenali.court-stage-surfaces", "1.0.0",
        ))
    }
}
