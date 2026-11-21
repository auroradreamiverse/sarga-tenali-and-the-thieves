import aurora.dreamiverse.sarga.build.gradleplugin.dsl.TargetKind

// Tentative SDK authoring; no build or native execution is claimed.
plugins { id("aurora.dreamiverse.sarga") }

dependencies {
    api(project(":components:support:geometry:ceremonial-stages"))
    api(project(":components:support:reference-images"))
    api(project(":components:textures:metals:furnishing-metal-texture"))
    api(project(":components:textures:textiles:flag-texture"))
    api(project(":components:textures:textiles:seating-textile-texture"))
}

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
    }
}
