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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-furnished-assembly", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.furnished_assembly.CourtFurnishedAssemblyProvider")
        val stagedCourtSchema = GradleLibraries.project(":components:assemblies:furniture:ceremonial-stages:stages-in-court", "components")
        apiLibraries.add(stagedCourtSchema)
        extensions.add(GradleExtensions.library(
            stagedCourtSchema, "artwork.thenali.assemblies.stages_in_court.CourtStagesInCourtLibrary", "artwork.thenali.court-stages-in-court", "1.0.0",
        ))
        apiLibraries.add(GradleLibraries.project(":components:assemblies:scenes:court:furnishings", "components"))
        extensions.add(GradleExtensions.project("artwork.thenali.assemblies.furnished_assembly.CourtFurnishedAssemblyLibrary",
            "artwork.thenali.court-furnished-assembly", "1.0.0"))
    }
}
