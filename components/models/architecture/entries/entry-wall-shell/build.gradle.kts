import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "entry-wall-shell", "1.0.0"))
        providerClass.set("artwork.thenali.models.entry_wall_shell.EntryWallShellProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.models.entry_wall_shell.EntryWallShellLibrary", "artwork.thenali.entry-wall-shell", "1.0.0",
        ))
    }
}
