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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-entry-portal-frame", "1.0.0"))
        providerClass.set("artwork.thenali.models.entry_portal_frame.EntryPortalFrameProvider")
        apiLibraries.add(GradleLibraries.project(":components:materials:stone-and-minerals:wall-stone-material", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:paint-and-finishes:wall-accent-material", "components"))
        apiLibraries.add(GradleLibraries.project(":components:materials:metals:roof-gilt-material", "components"))
        extensions.add(GradleExtensions.project(
            "artwork.thenali.models.entry_portal_frame.EntryPortalFrameLibrary", "artwork.thenali.court-entry-portal-frame", "1.0.0",
        ))
    }
}
