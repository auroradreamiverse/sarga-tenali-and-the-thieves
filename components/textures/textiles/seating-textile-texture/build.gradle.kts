import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-seating-textile-texture", "1.0.0"))
        providerClass.set("artwork.thenali.textures.seating_textile_texture.SeatingTextileTextureProvider")
        extensions.add(GradleExtensions.project("artwork.thenali.textures.seating_textile_texture.SeatingTextileTextureLibrary",
            "artwork.thenali.court-seating-textile-texture", "1.0.0"))
    }
}
