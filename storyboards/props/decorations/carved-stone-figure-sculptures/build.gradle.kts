import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("storyboards") {
        kind.set(TargetKind.LIBRARY)
        resourceOnly.set(true)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.storyboards", "props--decorations--carved-stone-figure-sculptures", "1.0.0"))
        resourceRoots.root("board-sources", "src/main/storyboards")
    }
}
