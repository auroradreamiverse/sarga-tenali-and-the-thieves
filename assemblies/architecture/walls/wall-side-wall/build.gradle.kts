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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-wall-side-wall", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.wall_side_wall.WallSideWallProvider")
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:walls:wall-shell", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:walls:wall-window-screen", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:walls:wall-mural-panel", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:walls:wall-frieze-register", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:walls:wall-decorative-trim", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:entries:entry-wall-trim", "components"))
        extensions.add(GradleExtensions.project("artwork.thenali.assemblies.wall_side_wall.WallSideWallLibrary",
            "artwork.thenali.court-wall-side-wall", "1.0.0"))
    }
}
