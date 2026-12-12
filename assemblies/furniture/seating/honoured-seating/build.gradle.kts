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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-honoured-seating", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.honoured_seating.CourtHonouredSeatingProvider")
        apiLibraries.add(GradleLibraries.project(":components:models:furniture:seating:minister-chair", "components"))
        extensions.add(GradleExtensions.project("artwork.thenali.assemblies.honoured_seating.CourtHonouredSeatingLibrary",
            "artwork.thenali.court-honoured-seating", "1.0.0"))
    }
}
