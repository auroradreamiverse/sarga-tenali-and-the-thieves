// Authored leaves own their Sarga declarations and storyboard catalogues.
plugins {
    base
    id("aurora.dreamiverse.sarga")
}

sarga {
    // Allow room for the authored court configuration in Gradle's Sarga validation worker.
    jvmSettings.put("validation.maxHeapMiB", "4096")
}
