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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-royal-stage-group", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.royal_stage_group.CourtRoyalStageGroupProvider")
        apiLibraries.add(GradleLibraries.project(":components:models:furniture:ceremonial-stages:king-stage", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:furniture:ceremonial-stages:queen-stage", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:furniture:ceremonial-stages:priest-stage", "components"))
        extensions.add(GradleExtensions.project("artwork.thenali.assemblies.royal_stage_group.CourtRoyalStageGroupLibrary",
            "artwork.thenali.court-royal-stage-group", "1.0.0"))
    }
}
