import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.components"
version = "1.0.0"

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-stage-surfaces", "1.0.0"))
        providerClass.set("artwork.thenali.materials.stage_surfaces_material.StageSurfacesMaterialProvider")
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:royal-pavilions:finishes:cloth:stage-brocade:surface-pattern", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:floor:finishes:stone:floor-stone:finish", "components"))
    }
}
