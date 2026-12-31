import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:painted-ceiling:finishes:timber:roof-timber-grain:surface-pattern", "components"))
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-roof-timber-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.roof_timber_material.RoofTimberMaterialProvider")
    }
}
