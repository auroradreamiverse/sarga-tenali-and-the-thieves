import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-stage-geometry-util", "1.0.0"))
        providerClass.set("artwork.thenali.geometry.StageGeometryProvider")
    }

    targets.register("stage-components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-stage-artwork", "1.0.0"))
        providerClass.set("artwork.thenali.stages.CeremonialStageArtworkProvider")
        extensions.add(GradleExtensions.project("artwork.thenali.stages.CeremonialStageArtworkLibrary", "artwork.thenali.ceremonial-stage-artwork", "1.0.0"))
        sourceRoots.pair("ceremonial-stage-artwork", "src/main/sarga/artwork/thenali/stages", "src/main/kotlin")
    }
}
