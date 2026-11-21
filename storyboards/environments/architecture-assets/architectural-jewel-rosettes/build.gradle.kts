import aurora.dreamiverse.sarga.build.gradleplugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.build.gradleplugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("storyboards") {
        kind.set(TargetKind.LIBRARY)
        resourceOnly.set(true)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.storyboards", "environments--architecture-assets--architectural-jewel-rosettes", "1.0.0"))
        resourceRoots.root("board-sources", "src/main/storyboards")
    }
}
