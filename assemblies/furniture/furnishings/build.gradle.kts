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
        apiLibraries.add(GradleLibraries.project(":components:props:textiles:flag", "components"))
        apiLibraries.add(GradleLibraries.project(":components:props:textiles:carpet", "components"))
        apiLibraries.add(GradleLibraries.project(":components:props:textiles:tied-drapes", "components"))
        apiLibraries.add(GradleLibraries.project(":components:props:lighting:lamps", "components"))
        apiLibraries.add(GradleLibraries.project(":assemblies:furniture:honoured-seating", "components"))
        apiLibraries.add(GradleLibraries.project(":components:furniture:seating:general-seating", "components"))
        apiLibraries.add(GradleLibraries.project(":components:furniture:seating:throne", "components"))
        apiLibraries.add(GradleLibraries.project(":components:furniture:seating:royal-side-chair", "components"))
    }
}
