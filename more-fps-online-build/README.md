# More FPS — Fabric 1.21.4

This project is a **local Player Head click tracker**, not an FPS-boosting mod and not a server cooldown bypass.

- Tracks local clicks on player-head blocks.
- Press Space to clear the local tracker.
- The key can be changed in Minecraft Controls.

**Important:** this does not reset DriftMC.pl's server-side collectible record or grant another reward.

## Build a JAR online without installing Gradle on your PC

1. Sign in to GitHub and create a new repository (for example `more-fps`).
2. On the repository page choose **Add file → Upload files**.
3. Open this project folder and upload its contents (including the hidden `.github` folder).
4. Commit the uploaded files to the `main` branch.
5. Open the repository's **Actions** tab.
6. Select **Build More FPS mod** and press **Run workflow** (or wait for the first push build).
7. Open the completed workflow run, scroll to **Artifacts**, and download **More-FPS-JAR**.
8. Extract the downloaded artifact ZIP. Put the `.jar` inside your Minecraft `mods` folder.

You do not need to install Gradle locally. GitHub performs the build online.

If GitHub's upload page does not show the `.github` folder, use GitHub's web editor to create `.github/workflows/build.yml` with the workflow contents from this project.

The generated JAR is built by GitHub Actions; this source archive itself is not a JAR.
