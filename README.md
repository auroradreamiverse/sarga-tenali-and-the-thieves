# Tenali Raman and the Thieves

`story/` keeps the film treatment. The cast lives in `characters/`, Hampi and the Royal Court in `places/`, and objects such as the royal reward and wooden bait box in `props/`. The 24 scene plans follow the Scene Treatment in `film/sequences/`. Scenes, acting profiles, and proposed shots can exist as authored planning alongside the existing Royal Court Sarga project.

Each owner keeps its own storyboard catalogue, versioned media, and measurement sets. Existing board IDs and versions stay intact. The approved scene order is recorded in `film/edit/scene-order.yaml`. The storyboard, shot, performance, and lighting plans in the film are planning documents.

## Run the Royal Court walkthrough

Use the installed Sarga SDK from a workspace outside the source checkout. Start with a separate copy of the source tree. Reuse that workspace and its cache for repeat runs. Source images and storyboard media use Git LFS.

```sh
workspace="$HOME/sarga-workspaces/tenali"
mkdir -p "$workspace"
rsync -a --exclude=.git/ --exclude=.gradle/ --exclude=build/ --exclude=out/ ./ "$workspace/"
cd "$workspace"
sarga run -pipeline :tenali-court-interior-video
```

The existing walkthrough writes its MP4 under `video/` in that workspace. Full film delivery will use the separate scene, edit, and sound work defined under `film/`.

## Review owner storyboards

Open the owning domain module to review its catalogue at `src/main/storyboards/library.yaml`. The catalogue resolves its documents and media relative to that directory. Scene plans link to the owner’s board or to a Scene Treatment section.
