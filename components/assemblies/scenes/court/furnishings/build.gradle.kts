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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-furnishings", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.furnishings.CourtFurnishingsProvider")
        apiLibraries.add(GradleLibraries.project(":components:models:props:textiles:flag", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:props:textiles:carpet", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:props:textiles:tied-drapes", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:props:lighting:lamps", "components"))
        apiLibraries.add(GradleLibraries.project(":components:assemblies:furniture:seating:honoured-seating", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:furniture:seating:general-seating", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:furniture:seating:throne", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:furniture:seating:royal-side-chair", "components"))
        extensions.add(GradleExtensions.project("artwork.thenali.assemblies.furnishings.CourtFurnishingsLibrary",
            "artwork.thenali.court-furnishings", "1.0.0"))
    }
}
