import aurora.dreamiverse.sarga.build.gradleplugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.build.gradleplugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.build.gradleplugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.components"
version = "1.0.0"

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "stone-grain-texture", "1.0.0"))
        providerClass.set("artwork.thenali.textures.stone_grain_texture.StoneGrainProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.textures.stone_grain_texture.StoneGrainLibrary", "artwork.thenali.stone-grain-texture", "1.0.0",
        ))
    }
}
