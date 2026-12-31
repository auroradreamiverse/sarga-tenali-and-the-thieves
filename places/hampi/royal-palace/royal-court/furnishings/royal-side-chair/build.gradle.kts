import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.components"
version = "1.0.0"

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-royal-side-chair", "1.0.0"))
        providerClass.set("artwork.thenali.models.royal_side_chair.RoyalSideChairProvider")
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:furnishings:finishes:metals:furnishing-metal:finish", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:furnishings:finishes:cloth:seating-upholstery:finish", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:furnishings:finishes:stone:seating-gem:finish", "components"))
    }
}
