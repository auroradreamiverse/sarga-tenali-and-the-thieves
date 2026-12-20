import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-roof-beam-floral-texture", "1.0.0"))
        providerClass.set("artwork.thenali.textures.roof_beam_floral_texture.RoofBeamFloralTextureProvider")
        extensions.add(GradleExtensions.project("artwork.thenali.textures.roof_beam_floral_texture.RoofBeamFloralTextureLibrary",
            "artwork.thenali.court-roof-beam-floral-texture", "1.0.0"))
    }
}
