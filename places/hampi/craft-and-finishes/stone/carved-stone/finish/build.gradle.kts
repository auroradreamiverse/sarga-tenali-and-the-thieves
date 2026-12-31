import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        apiLibraries.add(GradleLibraries.project(":places:hampi:craft-and-finishes:stone:stone-grain:surface-pattern", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:craft-and-finishes:stone:stone-vein:surface-pattern", "components"))
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "stone-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.stone_material.StoneMaterialProvider")
    }
}
