import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-pillar-upper-elephant-tile", "1.0.0"))
        providerClass.set("artwork.thenali.models.pillar_upper_elephant_tile.UpperElephantReliefProvider")
        val reliefGeometry = GradleLibraries.project(":places:hampi:royal-palace:royal-court:pillars:elephant-carvings:relief-patterns", "components")
        apiLibraries.add(reliefGeometry)
        apiLibraries.add(GradleLibraries.project(":places:hampi:craft-and-finishes:stone:carved-stone:finish", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:craft-and-finishes:metals:gold:finish", "components"))
    }
}
