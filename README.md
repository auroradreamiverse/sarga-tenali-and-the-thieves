# Thenali and the Thieves

This standalone Sarga project carries the Royal Court components and production workflows, plus the complete authored storyboard library. The Aurora/Blender source snapshot is at `/Volumes/Mac-SSD/Source-bpy-projects/Thenali_and_the_thieves`.

## Project layout

- `components/` contains 104 component identities with authored source, local measurements, and resource bindings. The original 118 component presets match the SSD source copy byte for byte. Eight preview settings and defaults complete the 126 JSON/YAML pairs. Each of the 207 recorded image bindings resolves to the expected asset digest.
- `pipelines/` contains six Royal Court workflows. Each YAML definition and Sarga declaration retains the ordered stages, exact component selections, measurement references, dependencies, bindings, and outputs. Each `reference/preview-binding.json` retains the original turntable or environment export contract for the project-owned preview adapter.
- `storyboards/` contains 510 document versions organized into 217 named-owner modules. Each owner catalogue selects a Sarga v2 JSON document and offers equivalent YAML. The source formats carry explicit reading order, group membership, typed family, notes and authored holds. The owner resources keep the unmodified full-frame images and a `source-context.json` with the original authored measurements, provenance, narrative annotations, source relations, cover/reference rows and native preview offsets. Storyboarder files live in the Aurora source snapshot.
- `migration/` contains the [workspace summary](migration/workspace-verification.json), [board coverage](migration/storyboard-coverage.json) and [component and pipeline mapping](migration/component-and-pipeline-coverage.json). `PHASE2-NOTES.md` and `PHASE2-STATUS.json` are the inherited design-example history.

## Verification status

The storyboard and configuration checks were static. The storyboard comparison accounted for 3,870 ordered source panels and seven cover/reference rows and verified their copied frame bytes. Two references to the Hampi boulder-scree frame request an older SHA-256 than the retained source. Their original requests and current target identities are recorded in the board coverage.

The component source was reconciled where the current API provides equivalent spelling for optional fields, bounded lists, exact Int64 values and finite rounded Binary64. The reference still has unresolved component source-envelope and author identity/default bindings. The source review lists affected files and API imports. Retain the original schema constraints until an equivalent implementation is available.

Runtime work requires the verified M1 local Sarga distribution and a runnable Aurora/Blender reference. It includes initializing the target with that distribution's pinned Gradle support, compiling and binding the component catalogue, registering both project-owned preview exports, and running each pipeline. The storyboard libraries require installed catalogue discovery, source capture/validation and a representative presentation run. Compare Sarga and Aurora native Blender objects, dimensions, transforms, materials, saved output inventory and render results against the same source measurements and tool versions.
