import aurora.dreamiverse.sarga.build.gradleplugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.build.gradleplugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.build.gradleplugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.build.gradleplugin.dsl.TargetKind

// Tentative SDK authoring; no build or native execution is claimed.
plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        apiLibraries.add(GradleLibraries.project(":components:support:architecture", "components"))
        apiLibraries.add(GradleLibraries.project(":components:support:geometry:architecture", "components"))
    }
    targets.register("hardware") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "entry-door-hardware", "1.0.0"))
        providerClass.set("artwork.thenali.entries.DoorHardwareProvider")
        sourceRoots.pair("hardware", "src/hardware/sarga", "src/hardware/kotlin")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.entries.DoorHardwareLibrary", "artwork.thenali.entry-door-hardware", "1.0.0",
        ))
    }
}
