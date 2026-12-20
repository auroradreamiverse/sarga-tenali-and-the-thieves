import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-pillar-relief-geometry", "1.0.0"))
        providerClass.set("artwork.thenali.models.pillar_reliefs.PillarReliefSupportProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.models.pillar_reliefs.PillarReliefSupportLibrary", "artwork.thenali.court-pillar-relief-geometry", "1.0.0",
        ))
    }
}
