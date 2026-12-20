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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-wall-accent-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.wall_accent_material.WallAccentProvider")
        apiLibraries.add(GradleLibraries.project(":components:textures:paint:wall-floral-border-texture", "components"))
        apiLibraries.add(GradleLibraries.project(":components:textures:stone-and-minerals:wall-stone-grain-texture", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:metals:roof-gilt-material", "components"))
        extensions.add(GradleExtensions.project(
            "artwork.thenali.materials.wall_accent_material.WallAccentLibrary", "artwork.thenali.court-wall-accent-material", "1.0.0",
        ))
    }
}
