import aurora.dreamiverse.sarga.build.gradleplugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.build.gradleplugin.dsl.TargetKind

// Tentative SDK authoring; no build or native execution is claimed.
plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        apiLibraries.add(GradleLibraries.project(":components:support:geometry:ceremonial-stages", "components"))
        apiLibraries.add(GradleLibraries.project(":components:support:reference-images", "components"))
        apiLibraries.add(GradleLibraries.project(":components:textures:metals:furnishing-metal-texture", "components"))
        apiLibraries.add(GradleLibraries.project(":components:textures:textiles:flag-texture", "components"))
        apiLibraries.add(GradleLibraries.project(":components:textures:textiles:seating-textile-texture", "components"))
    }
}
