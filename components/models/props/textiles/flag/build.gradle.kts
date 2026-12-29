import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-flag", "1.0.0"))
        providerClass.set("artwork.thenali.models.flag.FlagProvider")
        apiLibraries.add(GradleLibraries.project(":components:textures:textiles:flag-texture", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:textiles:flag-textile-material", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:metals:furnishing-metal-material", "components"))
        extensions.add(GradleExtensions.project(
            "artwork.thenali.models.flag.FlagLibrary", "artwork.thenali.court-flag", "1.0.0",
        ))
    }
}
