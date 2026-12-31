import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.components"
version = "1.0.0"

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-entry-door-portal", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.entry_door_portal.EntryDoorPortalProvider")
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:entrances:entry-portal-frame", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:entrances:door-leaf", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:entrances:door-hardware", "components"))
    }
}
