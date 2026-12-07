import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "entry-door-leaf", "1.0.0"))
        providerClass.set("artwork.thenali.entries.DoorLeafProvider")
        extensions.add(GradleExtensions.project(
            "artwork.thenali.entries.DoorLeafLibrary", "artwork.thenali.entry-door-leaf", "1.0.0",
        ))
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
