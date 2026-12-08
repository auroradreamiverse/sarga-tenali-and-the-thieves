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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-floor-inlay-network", "1.0.0"))
        providerClass.set("artwork.thenali.models.floor_inlay_network.FloorInlayNetworkProvider")
        apiLibraries.add(GradleLibraries.project(":components:materials:stone-and-minerals:floor-inlay-material", "components"))
        extensions.add(GradleExtensions.project(
            "artwork.thenali.models.floor_inlay_network.FloorInlayNetworkLibrary", "artwork.thenali.court-floor-inlay-network", "1.0.0",
        ))
    }
}
