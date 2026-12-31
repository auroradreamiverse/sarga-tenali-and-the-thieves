import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.components"
version = "1.0.0"

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-entry-wall", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.entry_wall.EntryWallProvider")
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:entrances:entry-wall-shell", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:entrances:entry-wall-trim", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:entrances:entry-door-portal", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:walls:wall-window-screen", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:walls:wall-mural-panel", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:walls:painted-frieze", "components"))
    }
}
