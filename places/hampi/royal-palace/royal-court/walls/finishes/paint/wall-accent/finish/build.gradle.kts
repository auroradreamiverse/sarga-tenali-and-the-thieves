import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.components"
version = "1.0.0"

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-wall-accent-material", "1.0.0"))
        providerClass.set("artwork.thenali.materials.wall_accent_material.WallAccentProvider")
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:walls:finishes:paint:wall-floral-border:surface-pattern", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:walls:finishes:stone:wall-stone-grain:surface-pattern", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:painted-ceiling:finishes:metals:roof-gilt:finish", "components"))
    }
}
