// The root hosts the standalone storyboard files. Component leaves own their native declarations.
plugins {
    base
    id("aurora.dreamiverse.sarga")
}

sarga {
    // Allow room for the authored court configuration in Gradle's Sarga validation worker.
    jvmSettings.put("validation.maxHeapMiB", "4096")
}
