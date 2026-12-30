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
        val stagedCourtSchema = GradleLibraries.project(":scenes:royal-court:stages-in-court", "components")
        apiLibraries.add(stagedCourtSchema)
        apiLibraries.add(GradleLibraries.project(":assemblies:furniture:furnishings", "components"))
    }
}
