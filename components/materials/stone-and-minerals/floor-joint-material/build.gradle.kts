import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        apiLibraries.add(GradleLibraries.project(":components:textures:stone-and-minerals:floor-stone-microfinish-texture", "components"))
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-floor-joint-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.floor_joint_material.FloorJointMaterialProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.floor_joint_material.FloorJointMaterialLibrary",
            "artwork.thenali.court-floor-joint-material", "1.0.0",
        ))
    }
}
