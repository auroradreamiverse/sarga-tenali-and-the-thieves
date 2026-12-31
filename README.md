# Thenali and the Thieves

This standalone Sarga project carries the Royal Court components and production workflows, plus the complete authored storyboard library. The Aurora/Blender source snapshot is at `/Volumes/Mac-SSD/Source-bpy-projects/Thenali_and_the_thieves`.

## Project layout

- `components/` contains the model, material, texture, and support libraries, with authored source, local measurements, and resource bindings. The original 118 component presets match the SSD source copy byte for byte. Eight preview settings and defaults complete the 126 JSON/YAML pairs. Each of the 207 recorded image bindings resolves to the expected asset digest.
- `assemblies/` contains the architecture and furnishing libraries. Floor, colonnade, ceiling, enclosure, royal stages, and furnishings each have a pipeline with a retained Blender output.
- `scenes/royal-court/` contains the structural, staged, and furnished court modules. The furnished court pipeline uses the declared component producers in its graph and retains the both-open scene. Its graph and preview references preserve the original builder inputs.
- `scenes/royal-court/interior-tour/rendering/` owns the camera tour and the pipeline that renders the saved scene. It retains the frame bundle.
- `scenes/royal-court/interior-tour/video/` imports the retained frame bundle and composes and encodes the MP4 using the shared media model.
- `shared/support/` holds reusable geometry and references. `tools/preview/` owns the preview utility.
- Components, assemblies, and scenes keep their boards and panel media in owner-local `storyboards/` directories.
- The workspace Presentation catalogue describes the same 510 board versions in 217 logical groups. The SDK opens `src/main/storyboards/library.yaml` through the workspace alias to `library.yaml`, where board paths are relative to the repository root.
- `PHASE2-NOTES.md` and `PHASE2-STATUS.json` record the original design-example history.

Use a Git LFS checkout for the source images and storyboard media. If the checkout contains LFS pointers, run `git lfs pull` with Git LFS enabled.

Create the frame output parent with `mkdir -p build/royal-court` in a fresh checkout. Run `sarga run -pipeline :tenali-court-interior-video` from the project root to build the court, render the frames, and publish `video/preview-tenali-component-util.mp4`. Sarga follows the declared producer pipelines and reuses their current cached outputs. For a cold timing, use `time sarga --refresh run -pipeline :tenali-court-interior-video`.

## Verification status

One installed Presentation viewer session opened all 510 versions and verified 3,870 ordered panels, 3,578 groups, their covers and all 12 authored timelines. A seek across an authored hold selected the expected panel. A reviewed 24-frame animatic reopened from its receipt. All 4,022 AVIF files retain the exact decoded RGBA8 samples of the original media. Two references to the Hampi boulder-scree frame request an older SHA-256 than the retained source.

The component source was reconciled where the current API provides equivalent spelling for optional fields, bounded lists, exact Int64 values and finite rounded Binary64. The reference still has unresolved component source-envelope and author identity/default bindings. Retain the original schema constraints until an equivalent implementation is available.

Runtime work requires the verified M1 local Sarga distribution and a runnable Aurora/Blender reference. It includes initializing the target with that distribution's pinned Gradle support, compiling and binding the component catalogue, and running the selected Royal Court pipelines in dependency order. Open the project root in the installed Sarga Presentation viewer. The viewer reads authored YAML and media directly from the workspace. Compare Sarga and Aurora native Blender objects, dimensions, transforms, materials, saved output inventory and render results against the same source measurements and tool versions.
