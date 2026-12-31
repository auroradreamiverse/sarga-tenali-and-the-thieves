import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.components"
version = "1.0.0"

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-pillar-lower-stone", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.pillar_lower_stone.PillarLowerStoneProvider")
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:pillars:pillar-stone-body", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:pillars:upper-carved-rim", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:pillars:lower-carved-rim", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:pillars:lower-elephant-carving", "components"))
    }
}
