import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.components"
version = "1.0.0"

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-wall-decorative-trim", "1.0.0"))
        providerClass.set("artwork.thenali.models.wall_decorative_trim.WallDecorativeTrimProvider")
        val trimSchema = GradleLibraries.project(":places:hampi:royal-palace:royal-court:entrances:entry-wall-trim", "components")
        apiLibraries.add(trimSchema)
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:walls:finishes:paint:wall-accent:finish", "components"))
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:painted-ceiling:finishes:metals:roof-gilt:finish", "components"))
    }
}
