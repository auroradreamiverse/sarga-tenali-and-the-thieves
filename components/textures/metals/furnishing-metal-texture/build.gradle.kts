import aurora.dreamiverse.sarga.build.gradleplugin.dsl.TargetKind

// Tentative SDK authoring; no build or native execution is claimed.
plugins { id("aurora.dreamiverse.sarga") }

dependencies {
    api(project(":components:support:materials"))
    api(project(":components:support:textures:image-fields"))
    api(project(":components:support:textures:roof-paint"))
}

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
    }
}
