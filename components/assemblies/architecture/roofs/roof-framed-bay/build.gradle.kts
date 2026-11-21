import aurora.dreamiverse.sarga.build.gradleplugin.dsl.TargetKind

// Tentative SDK authoring; no build or native execution is claimed.
plugins { id("aurora.dreamiverse.sarga") }

dependencies {
    api(project(":components:support:geometry:architecture"))
    api(project(":components:support:geometry:roofing"))
    api(project(":components:support:reference-images"))
    api(project(":components:textures:paint:roof-blue-painting-texture"))
    api(project(":components:textures:paint:roof-red-painting-texture"))
    api(project(":components:textures:timber:roof-timber-grain-texture"))
}

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
    }
}
