import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

sarga {
    targets.register("render-model") {
        kind.set(TargetKind.MODEL)
        providerClass.set("artwork.thenali.preview.RoyalCourtVideoModel")
    }
}
