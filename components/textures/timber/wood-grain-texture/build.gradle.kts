import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.components"
version = "1.0.0"

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "wood-grain-texture", "1.0.0"))
        providerClass.set("artwork.thenali.textures.wood_grain_texture.WoodGrainProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.textures.wood_grain_texture.WoodGrainLibrary", "artwork.thenali.wood-grain-texture", "1.0.0",
        ))
    }
}
