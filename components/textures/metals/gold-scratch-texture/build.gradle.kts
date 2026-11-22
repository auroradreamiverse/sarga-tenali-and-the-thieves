import aurora.dreamiverse.sarga.build.gradleplugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.build.gradleplugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.build.gradleplugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.components"
version = "1.0.0"

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "gold-scratch-texture", "1.0.0"))
        providerClass.set("artwork.thenali.textures.gold_scratch_texture.GoldScratchProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.textures.gold_scratch_texture.GoldScratchLibrary", "artwork.thenali.gold-scratch-texture", "1.0.0",
        ))
    }
}
