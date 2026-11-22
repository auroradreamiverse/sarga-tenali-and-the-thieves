import aurora.dreamiverse.sarga.build.gradleplugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.build.gradleplugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.build.gradleplugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.components"
version = "1.0.0"

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "pillar-shaft-core", "1.0.0"))
        providerClass.set("artwork.thenali.models.pillar_shaft_core.PillarShaftCoreProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.models.pillar_shaft_core.PillarShaftCoreLibrary", "artwork.thenali.pillar-shaft-core", "1.0.0",
        ))
    }
}
