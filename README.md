# Thenali and the Thieves

This standalone Sarga project carries the Royal Court components and production workflows, plus the complete authored storyboard library. The Aurora/Blender source snapshot is at `/Volumes/Mac-SSD/Source-bpy-projects/Thenali_and_the_thieves`.

## Project layout

- `components/` contains the model, material, texture, and support libraries, with authored source, local measurements, and resource bindings. The original 118 component presets match the SSD source copy byte for byte. Eight preview settings and defaults complete the 126 JSON/YAML pairs. Each of the 207 recorded image bindings resolves to the expected asset digest.
- `assemblies/` contains the architecture and furnishing libraries. Floor, colonnade, ceiling, enclosure, royal stages, and furnishings each have a pipeline with a retained Blender output.
- `scenes/royal-court/` contains the structural, staged, and furnished court modules. The furnished court pipeline uses the declared component producers in its graph and retains the both-open scene. Its graph and preview references preserve the original builder inputs.
- `rendering/royal-court-interior/` owns the camera tour and the pipeline that renders the saved scene. It retains the frame bundle.
- `video/royal-court-interior/` imports the retained frame bundle and composes and encodes the MP4 using the shared media model.
- `src/main/storyboards/` contains the standalone Presentation catalogue and 510 board versions in 217 logical modules. Each version has a `storyboard.yaml` and its own `media/` folder. AVIF image samples were verified against the original PNGs. Authored covers, panel order, groups, cross-board references and exact local attachments stay with the selection. Twelve boards retain their authored timed holds.
- `migration/` contains the [workspace summary](migration/workspace-verification.json), [board coverage](migration/storyboard-coverage.json) and [component and pipeline mapping](migration/component-and-pipeline-coverage.json). `PHASE2-NOTES.md` and `PHASE2-STATUS.json` are the inherited design-example history.

## Verification status

One installed Presentation viewer session opened all 510 versions and verified 3,870 ordered panels, 3,578 groups, their covers and all 12 authored timelines. A seek across an authored hold selected the expected panel. A reviewed 24-frame animatic reopened from its receipt. All 4,022 AVIF files retain the exact decoded RGBA8 samples of the original media. Two references to the Hampi boulder-scree frame request an older SHA-256 than the retained source. Their original requests and current target identities are recorded in the board coverage.

The component source was reconciled where the current API provides equivalent spelling for optional fields, bounded lists, exact Int64 values and finite rounded Binary64. The reference still has unresolved component source-envelope and author identity/default bindings. The source review lists affected files and API imports. Retain the original schema constraints until an equivalent implementation is available.

Runtime work requires the verified M1 local Sarga distribution and a runnable Aurora/Blender reference. It includes initializing the target with that distribution's pinned Gradle support, compiling and binding the component catalogue, and running the selected Royal Court pipelines in dependency order. Open the project root in the installed Sarga Presentation viewer. The viewer reads authored YAML and media directly from the workspace. Compare Sarga and Aurora native Blender objects, dimensions, transforms, materials, saved output inventory and render results against the same source measurements and tool versions.
