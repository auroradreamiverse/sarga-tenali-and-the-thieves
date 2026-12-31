import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-carpet-textile-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.carpet_textile_material.CarpetTextileMaterialProvider")
        apiLibraries.add(GradleLibraries.project(":places:hampi:craft-and-finishes:cloth:carpet:surface-pattern", "components"))
    }
}
