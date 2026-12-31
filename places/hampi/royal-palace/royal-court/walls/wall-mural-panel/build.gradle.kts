import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.components"
version = "1.0.0"

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-wall-mural-panel", "1.0.0"))
        providerClass.set("artwork.thenali.models.wall_mural_panel.WallMuralPanelProvider")
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:walls:finishes:paint:wall-mural:finish", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:walls:finishes:stone:wall-stone:finish", "components"))
    }
}
