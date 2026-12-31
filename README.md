# Thenali and the Thieves

This Sarga project contains the Royal Court components, assemblies, production pipelines, and authored storyboards. The Aurora/Blender source snapshot is at `/Volumes/Mac-SSD/Source-bpy-projects/Thenali_and_the_thieves`.

## Project layout

- `components/` holds individual assets, including architecture, furniture, characters, materials, and textures.
- `assemblies/` holds composed assets, including the floor, colonnade, ceiling, enclosure, royal stages, and furnishings.
- `scenes/royal-court/` holds the structural, staged, and furnished court modules. Its `interior-tour/` module owns the camera, frame, and movie authoring and the render and video pipeline YAML.
- `shared/` holds reusable geometry, materials, and other supporting modules. `tools/preview/` holds the preview utility.

Each leaf keeps its Sarga source and measurements in `src/main/`, its pipeline YAML in `pipeline/` when applicable, and its boards and panel media in `storyboards/`. The storyboard catalogues are maintained at their owners. Use Git LFS for source images and storyboard media. Run `git lfs pull` if the checkout contains pointers.

## Run the Royal Court video

Prepare a project outside the checkout with the installed Sarga SDK. Prepare again after editing the authored files. Reuse the same workspace to retain the run cache and generated files.

```sh
workspace="$HOME/sarga-workspaces/tenali"
mkdir -p "$workspace"
project=$(ruby tools/prepare-workspace.rb run "$workspace")
sarga -C "$project" run -pipeline :tenali-court-interior-video
```

The video pipeline writes `video/preview-tenali-component-util.mp4` under that project. To run with a fresh cache, pass `--refresh` to Sarga.

## Open the storyboard library

```sh
presentation=$(ruby tools/prepare-workspace.rb presentation "$workspace")
```

Open the printed workspace in Sarga Presentation. It contains the catalogue used by the installed SDK and the owner-local storyboard documents and media. The catalogue is generated from the source catalogues.
