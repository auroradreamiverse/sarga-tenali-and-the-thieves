import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

// Tentative SDK authoring; no build or native execution is claimed.
plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-stage-geometry-util", "1.0.0"))
        providerClass.set("artwork.thenali.geometry.StageGeometryProvider")
    }
}
