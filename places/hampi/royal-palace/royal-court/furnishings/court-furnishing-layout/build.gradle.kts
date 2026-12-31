import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.components"
version = "1.0.0"

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-furnishings", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.furnishings.CourtFurnishingsProvider")
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:furnishings:royal-flag", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:furnishings:court-carpet", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:furnishings:tied-drapes", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:furnishings:oil-lamps", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:furnishings:honoured-seating", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:furnishings:audience-seating", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:furnishings:throne", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:furnishings:royal-side-chair", "components"))
    }
}
