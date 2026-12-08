import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.components"
version = "1.0.0"

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "roof-gilt-microfinish-texture", "1.0.0"))
        providerClass.set("artwork.thenali.textures.roof_gilt_microfinish_texture.RoofGiltMicrofinishProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.textures.roof_gilt_microfinish_texture.RoofGiltMicrofinishLibrary",
            "artwork.thenali.court-roof-gilt-microfinish-texture", "1.0.0",
        ))
    }
}
