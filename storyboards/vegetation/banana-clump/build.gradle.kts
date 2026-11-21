import aurora.dreamiverse.sarga.build.gradleplugin.dsl.GradleConfigurationFormat
import aurora.dreamiverse.sarga.build.gradleplugin.dsl.GradleResourceRoot
import aurora.dreamiverse.sarga.build.gradleplugin.dsl.GradleStoryboardCatalogueSelector
import aurora.dreamiverse.sarga.build.gradleplugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.build.gradleplugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.storyboards"
version = "1.0.0"

sarga {
    targets.register("storyboards") {
        kind.set(TargetKind.LIBRARY)
        resourceOnly.set(true)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.storyboards", "vegetation--banana-clump", "1.0.0"))
        resourceRoots.root("board-sources", "src/main/storyboards")
    }
    targets.register("review") {
        providerClass.set("artwork.thenali.story.BananaMaterialsProvider")
        validationTimeoutSeconds.set(1800)
        val boardSources = GradleResourceRoot("board-sources", "src/main/storyboards")
        resourceRoots.root(boardSources.id, boardSources.path)
        storyboardCatalogues.add(GradleStoryboardCatalogueSelector(
            "boards", boardSources.id, "review-library.json", GradleConfigurationFormat.JSON,
            projectResourceRoot = boardSources,
        ))
    }
}
