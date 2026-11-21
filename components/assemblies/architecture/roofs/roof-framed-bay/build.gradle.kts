import aurora.dreamiverse.sarga.build.gradleplugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.build.gradleplugin.dsl.TargetKind

// Tentative SDK authoring; no build or native execution is claimed.
plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        apiLibraries.add(GradleLibraries.project(":components:support:geometry:architecture", "components"))
        apiLibraries.add(GradleLibraries.project(":components:support:geometry:roofing", "components"))
        apiLibraries.add(GradleLibraries.project(":components:support:reference-images", "components"))
        apiLibraries.add(GradleLibraries.project(":components:textures:paint:roof-blue-painting-texture", "components"))
        apiLibraries.add(GradleLibraries.project(":components:textures:paint:roof-red-painting-texture", "components"))
        apiLibraries.add(GradleLibraries.project(":components:textures:timber:roof-timber-grain-texture", "components"))
    }
}
