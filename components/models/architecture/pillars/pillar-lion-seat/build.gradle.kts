import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-pillar-lion-seat", "1.0.0"))
        providerClass.set("artwork.thenali.models.pillar_lion_seat.PillarLionSeatProvider")
        apiLibraries.add(GradleLibraries.project(":components:materials:stone-and-minerals:stone-material", "components"))
        extensions.add(GradleExtensions.project(
            "artwork.thenali.models.pillar_lion_seat.PillarLionSeatLibrary", "artwork.thenali.court-pillar-lion-seat", "1.0.0",
        ))
    }
}
