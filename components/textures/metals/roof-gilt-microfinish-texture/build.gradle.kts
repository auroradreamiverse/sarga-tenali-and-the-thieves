import aurora.dreamiverse.sarga.build.gradleplugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.build.gradleplugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.build.gradleplugin.dsl.TargetKind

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
            "artwork.thenali.roof-gilt-microfinish-texture", "1.0.0",
        ))
    }
}
