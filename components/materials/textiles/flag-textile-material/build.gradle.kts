import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        apiLibraries.add(GradleLibraries.project(":components:textures:textiles:flag-texture", "components"))
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-flag-textile-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.flag_textile_material.FlagTextileMaterialProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.flag_textile_material.FlagTextileMaterialLibrary",
            "artwork.thenali.court-flag-textile-material", "1.0.0",
        ))
    }
}
