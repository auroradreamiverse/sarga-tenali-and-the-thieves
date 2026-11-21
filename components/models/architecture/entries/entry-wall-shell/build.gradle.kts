import aurora.dreamiverse.sarga.build.gradleplugin.dsl.TargetKind

// Tentative SDK authoring; no build or native execution is claimed.
plugins { id("aurora.dreamiverse.sarga") }

dependencies {
    api(project(":components:support:architecture"))
    api(project(":components:support:geometry:architecture"))
    api(project(":components:support:geometry:ceremonial-stages"))
}

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
    }
}
