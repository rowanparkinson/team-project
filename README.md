# Ctrl Collage
## Team Information
### Team Members
- Rowan Parkinson
- Niki Zhang
- Elya Fan
- Gwen Gao
- Alex Heo
- Kyra Park
---
## Project Description
A digital collage app that supporting creation, customization, and project sharing. 

---
## User Stories
| # | User Story                                                                                                                                        |
|---|---------------------------------------------------------------------------------------------------------------------------------------------------|
| 1 | As a user, I want to draw on the canvas with a chosen colour and stroke thickness, so that I can add my own artwork to the collage.                   |
| 2 | As a user, I want to generate a colour palette from a base colour and save it with my project so I can keep my artwork visually consistent.       |
| 3 | As a user, I want to reorder layers and control their visibility so that I can manage the arrangement of my collage.                              |
| 4 | As a user, I want to undo or redo recent changes so that I can correct mistakes.                                                                  |
| 5 | As a user, I want to import an image from my computer and adjust its size and shape (i.e. crop and cut out) so that I can personalize my collage. |
| 6 | As a user, I want to search for external images and add them to my canvas so that I can find my material for my collage without leaving the app.  |
| 7 | As a user, I want to save and reopen my project so that I can continue editing my work.                                                           |
| 8 | As a user, I want to export my project as a PNG so that I can share my finished artwork.                                                     |
| 9 | As a user, I want to publish my work to the community and comment on others’ projects.                                                            |


---
## Use Cases
### Use Case 1: Free Draw
Primary Actor: User 

Preconditions: User has created or opened a Canvas

Trigger: User selects the drawing tool

Main Success Scenario:
1. User selects the drawing tool and adjusts the stroke colour and stroke thickness.
2. User clicks and drags on the canvas to free draw.
3. System displays the user's stroke on the canvas.
4. User continues to draw or selects a different tool.

Alternative Flows:
- 1a. User selects a colour from their created palette instead of choosing a custom colour.
- 1b. User uses the default stroke thickness.

Outcome: The user's drawing is added to the canvas as a new layer.

### Use Case 2: Draw a Shape
Primary Actor: User

Preconditions: User has created or opened a Canvas

Trigger: User selects the shape tool

Main Success Scenario:
1. User chooses a shape (circle, square, star) and adjusts the colour and width.
2. User clicks the canvas to place the center of the shape.
3. System stamps the shape on the canvas.
4. User selects the shape and drags to adjust its position.
5. System updates the canvas accordingly. 

Alternative Flows:
- 1a. User chooses a different shape without stamping.
- 1b. User inputs an invalid width. System displays an error message.

Outcome: The chosen shape appears on the canvas in the selected colour and width, at the position the user placed or moved it to. The shape is saved as part of the canvas, so it can be selected and moved again later.

### Use Case 3: Generate Colour Palette
Primary Actor: User

Preconditions: User has created or opened a Canvas.

Trigger: User opens the colour panel. 

Main Success Scenario:
1. User selects or inputs a base colour.
2. User specifies a type of colour scheme from a dropdown menu.
3. System calls The Color API to generate a custom colour palette. 
4. System displays the generated colours. 
5. User saves the palette to their project.
6. System makes the saved colour swatches available in the colour window.

Alternative Flows:
- 1a. User chooses a different base colour and generates a new palette
- 2a. User selects a different colour scheme type and generates a new palette
- 5a. User does not save the palette

Outcome: The generated colour palette is saved to the project and can be used while creating.

### Use Case 4: Manage Layers
Primary Actor: User

Preconditions: User has created or opened a Canvas containing at least one Layer. 

Trigger: The user opens the layer management panel.

Main Success Scenario:
1. System displays the Project's layers in their current stacking order.
2. User selects a layer
3. User reorders the layer by dragging it to a different position.
4. System updates the stacking order.
5. User toggles layer visibility.
6. System hides or displays the corresponding layer.
7. User deletes a layer.
8. System removes the layer from the canvas.

Alternative Flows:
- 2a. User selects a different layer. 
- 3a. User cancels the reorder.

Outcome: The project's layer order and visibility are updated.

### Use Case 5: Undo & Redo
Primary Actor: User

Preconditions: User has an open project. At least one action is
available in the undo history to undo, or in the redo history to redo.

Trigger: User clicks the Undo or Redo button.

Main Success Scenario:
1. User clicks the Undo button.
2. System reverses the most recent reversible editing action.
3. System updates the canvas and makes the undone action available for redo.
4. User clicks the Redo button to restore the undone action.
5. System reapplies the most recently undone action.
6. System updates the canvas and makes the action available for undo again.

Alternative Flows:
- 1a. No actions are available to undo. System disables the Undo button.
- 1b. User clicks Redo directly when redo history is available.
  The flow continues at step 5.
- 4a. No actions are available to redo. System disables the Redo button.
- 4b. User performs a new editing action after undoing.
  System clears the redo history and records the new action in the undo history.
- 4c. User continues editing without redoing. The undone change remains reversed.

Outcome: The canvas reflects the undone or redone action, and the
editing history is updated.
Outcome: The canvas reflects the user's desired editing state.

### Use Case 6: Import Image
Primary Actor: User

Preconditions: User has created or opened a Canvas and an image file is available on their computer.

Trigger: User clicks the import image button.

Main Success Scenario:
1. User selects the import image button.
2. System opens the computer's file browser.
3. User selects the desired image file.
4. System imports and displays the image on the canvas.

Alternative Flows:
- 3a. User selects an unsupported file format. System displays an error message.
- 3b. User cancels the file selection.

Outcome: The imported image is added to the Canvas as a new layer.

### Use Case 7: Search for Image
Primary Actor: User

Preconditions: User has created or opened a Canvas.

Trigger: User clicks the image search button.

Main Success Scenario:
1. User enters a search term in the image search panel.
2. System retrieves relevant images using an API call.
3. System displays the top search results.
4. User selects an image.
5. System imports the selected image onto the canvas.

Alternative Flows:
- 2a. No matching images are found
- 4a. User decides not to select any of the displayed images

Outcome: The external image is added to the Canvas as a new layer.

### Use Case 8: Edit Image
Primary Actor: User

Preconditions: User has selected an imported image on their Canvas.

Trigger: User clicks and drags to move the image OR user clicks drags the bottom right corner to resize.

Main Success Scenario:
1. User clicks on an image and begins dragging it to a new location within the canvas.
2. System consistently refreshes the canvas so the user sees the image moving while dragging it.
3. User clicks on an image's bottom right corner and begins dragging to resize. 
4. System consistently refreshes the canvas so the user sees the image scaling in real time.


Alternative Flows:
- 1a. User drags the image beyond the canvas boundaries. System returns an error message and returns the image to its previous location.
- 3a. User attempts to scale the image beyond the canvas boundaries. System returns an error message and does not scale the image.
- 3b. User attempts to scale the image to a negative width/height. System returns an error message and does not scale the image.

Outcome: The canvas reflects the updated image within its original layer.

### Use Case 9: Create Project
Primary Actor: User

Preconditions: User has logged into the app.

Trigger: User clicks create new project button.

Main Success Scenario:
1. System prompts the user to input canvas dimensions and a project name.
2. User enters the requested information and confirms.
3. System validates the input and creates a new, blank canvas of the specified size.
4. System opens the project in the editing view.

Alternative Flows:
- 3a. User inputs unsupported dimensions. System reports an error.
- 2a. User cancels. System does not create a project.

Outcome: A new project is created and ready for editing.

### Use Case 10: Open Project
Primary Actor: User

Preconditions: User is logged into the app.

Trigger: User chooses to open a saved project.

Main Success Scenario:
1. System displays the user's available projects.
2. User selects a project.
3. System retrieves the project's saved data. 
4. System loads the project onto the canvas.
5. User resumes editing.

Alternative Flows:
- 1a. User has no saved projects. System displays an empty project list.
- 2a. User cancels. System leaves the current view unchanged.

Outcome: The selected project is open and ready for editing.

### Use Case 11: Save Project
Primary Actor: User

Preconditions: User is logged in and has an open project.

Trigger: User clicks the Save Project button.

Main Success Scenario:
1. System checks whether the project is new or has unsaved changes.
2. System saves the project's current data to the user's project bank.
3. System marks the project as having no unsaved changes.
4. System confirms that the project has been saved.

Alternative Flows:
- 1a. The project has already been saved and has no new changes. System does not update the saved data.
- 1b. User tries to exit the app without saving. System shows a warning message reminding the user to save their work.
- 2a. System cannot save the project. System displays an error and keeps the project marked as having unsaved changes. 

Outcome: The project's current state is saved to the user's project bank.

### Use Case 12: Export Project
Primary Actor: User

Preconditions: User has an open project. 

Trigger: User clicks the Export Project button.

Main Success Scenario:
1. System renders the canvas as a PNG image. 
2. System prompts the user to download the image.
3. User downloads the image to their computer.

Alternative Flows:
- 3a. User cancels the download.

Outcome:

### Use Case 13:  Publish Project
Primary Actor: User

Preconditions: User has an open project. 

Trigger: User clicks the Publish Project button.

Main Success Scenario:
1. System prompts the user to enter a description and edit the title, if needed.
2. User provides the requested information.
3. System displays a preview of the project as it will appear on the community explore page.
4. User confirms publication.
5. System uploads the project to the community explore tab.

Alternative Flows:
- 2a. User leaves title field blank. System prompts the user to complete the field. 
- 4a. User cancels publication
- 5a. User attempts to publish a project that is already published. System offers to Unpublish or Update the existing publication instead.

Outcome: The project is published to the community explore tab and available for other users to view.


### Use Case 14: Explore Other Projects
Primary Actor: User

Preconditions: User is logged in and on the home page.

Trigger: User navigates to the community explore tab.

Main Success Scenario:
1. System displays published projects from other users.
2. User browses the displayed projects.
3. User selects a project to view.
4. System displays the selected project and its details.
5. User writes and submits a comment.
6. System publishes the comment beneath the project.
7. User continues browsing projects or returns Home.

Alternative Flows:
- 1a. No projects are currently published. System displays an empty gallery message.
- 5a. User attempts to submit an empty comment. System prompts the user to enter text.

Outcome:

### Use Case 15: Sign up / Login / Logout
Primary Actor: Guest / Registered User

Preconditions:
- Sign up: The guest is not logged in.
- Login: The user is not logged in and has an existing account.
- Logout: The user is currently logged in.

Trigger: The guest or user clicks Sign Up, Login, or Logout.

Main Success Scenario:

Sign Up:
1. Guest clicks the Sign Up button.
2. System displays a registration form.
3. Guest enters a display name, email, password, and password confirmation.
4. System validates the input and checks that the email is not already registered.
5. System creates a user account with a unique user ID and securely
   stores the password hash.
6. System confirms successful registration and displays the login form.

Login:
1. User clicks the Login button.
2. System displays the login form.
3. User enters their email and password.
4. System verifies the credentials.
5. System establishes the user's logged-in session.
6. System displays the home page with the user's project list.

Logout:
1. User clicks the Logout button.
2. System asks the user to confirm logout.
3. User confirms.
4. System ends the user's session and returns to the login page.

Alternative Flows:
- Sign Up 4a. A required field is blank, the email format is invalid,
  or the passwords do not match. System displays an error and allows correction.
- Sign Up 4b. The email is already registered. System asks the guest
  to use another email or log in.
- Login 4a. The credentials are incorrect. System displays an error
  and allows the user to retry.
- Logout 2a. The open project has unsaved changes. System offers
  Save and Log Out, Discard and Log Out, or Cancel.
  If saving fails, the user remains logged in and can retry or cancel.
- Logout 3a. User cancels logout. System keeps the current session active.

Outcome: A new account is created, an existing user is logged in,
or the current session is ended, depending on the selected action.

---
## Minimal Viable Product (MVP)
| Team Member     | Use Cases           |
|-----------------|---------------------|
| Rowan Parkinson | Use Cases 6, 7, 8   |
| Niki Zhang      | Use Cases 1, 2, 3   |
| Elya Fan        | Use Cases 5, 15     |
| Gwen Gao        | Use Cases 9, 10, 11 |
| Alex Heo        | Use Cases 13, 14    |
| Kyra Park       | Use Cases 4, 12     |
---

## Entities
- **Project:** `id`, `name`, `isPublished`, `Canvas`, `ColourPalette`.
- **Canvas:** `width`, `height`, `backgroundColor`, ordered list of `Layer`s. Adds, removes and reorders layers.
- **Layer** (abstract): `layerId`, `name`, `x`, `y`, `visible`, `transparency`. Extended by `Drawing`, `Shape` and `Image`.
- **Drawing:** list of `Stroke`s.
  - **Stroke:** `strokeId`, `colour`, `width`, list of points.
- **Shape:** `ShapeType` (`CIRCLE`, `SQUARE`, `STAR`, `HEART`), `colour`, `width`, `size`.
- **Image:** `originalImage`, `originalImagePath`, `editedImage`.
- **ColourPalette:** `name`, `baseColour`, `schemeType`, list of hex `colours`.
- **User:** `userId`, `displayName`, `email`, `passwordHash`, list of projects.
- **CommunityPost:** `projectId`, `title`, `description`, canvas image URL, author ID and name, likes, comments.

---
## API Usage

### 1. The Color API
**API Name:** The Color API

**Documentation:** [https://www.thecolorapi.com/docs](https://www.thecolorapi.com/docs)

**How it is used in the program:**
- Used by the **Generate Colour Palette** use case (`ColorApiDataAccessObject`).
- Calls the `/scheme` endpoint with a base hex colour, a scheme `mode` and `count=6`, and reads the six hex codes from the JSON response.
- Users can choose from 8 scheme types: monochrome, monochrome-dark, monochrome-light, analogic, complement, analogic-complement, triad and quad.
- Free to use, with no API key or account needed.
- Requires an internet connection.

### 2. Unsplash API
**API Name:** Unsplash API

**Documentation:** [https://unsplash.com/documentation](https://unsplash.com/documentation)

**How it is used in the program:**
- Used by the **Search for Image** and **Import Image** use cases (`SearchForImageDataAccessObject`).
- `GET /search/photos` searches for photos by keyword (10 results per search).
- `GET /photos/{id}` gets the chosen photo's image URL and download link.
- The photo's `download_location` is called when an image is imported, as Unsplash's API guidelines require.
- Requires an Unsplash access key, stored in the environment variable `access_key` (see [How to Run](#how-to-run)).
- Every search result credits its photographer, with their name and a link to their Unsplash profile, as the Unsplash guidelines require.

### 3. Supabase API
**API Name:** Supabase (REST API + Storage)

**Documentation:** [https://supabase.com/docs/guides/api](https://supabase.com/docs/guides/api) (REST) and [https://supabase.com/docs/guides/storage](https://supabase.com/docs/guides/storage) (Storage)

**How it is used in the program:**
- Used by the **Publish Project** and **Explore Other Projects** use cases (`CommunitySaveDataAccess`).
- Published projects are stored as rows in the `posts` table, through `/rest/v1/posts`. Each row holds the name, description, author, likes and comments.
- The canvas image of each published project is uploaded as a PNG to the `project-image` Storage bucket, through `/storage/v1/object/...`.
- Requires the project URL and the anon (publishable) key, stored in the environment variables `SUPABASE_URL` and `SUPABASE_KEY`.

---
## Design Diagrams
### UML Class Diagram
**E.g. Import Image use case**

![Import Image UML class diagram](docs/ImportImageUML.png)

The diagram shows how the use case follows Clean Architecture:
- The controller only depends on the `ImportImageInputBoundary`.
- The presenter implements the `ImportImageOutputBoundary`.
- The `ImportImageInteractor` only depends on data access *interfaces*: `ImportImageDataAccessInterface`, `LoadedProjectDataAccessInterface` and `SearchForImageDataAccessInterface`. The data access objects in the outer layer implement them.
- New images are added to the canvas through `CreateLayerCommand` and `EditHistory`, so importing can be undone.

### Sequence Diagram
**E.g. Free Draw use case**

![Free Draw sequence diagram](docs/FreeDrawSequence.png)

When the user releases the mouse, the `DrawingPanel` sends the stroke's points to the `FreeDrawController`, which packages them into `FreeDrawInputData` and calls the `FreeDrawInteractor`. The interactor:
- gets the current project through the `FreeDrawDataAccessInterface`;
- creates a `Stroke` entity, which rejects an invalid colour or a width of 0 or less;
- either starts a new `Drawing` layer (`CreateLayerCommand`) or adds the stroke to the active layer (`AddStrokeCommand`). Both commands run through `EditHistory`, so the stroke can be undone.

The `FreeDrawPresenter` then updates the view models, and the view repaints with the new stroke. 

---
## How to Run
1. **Requirements:** Java 11 or newer, and Maven. IntelliJ IDEA is recommended.
2. **Clone the repository:**
   ```bash
   git clone https://github.com/rowanparkinson/team-project.git
   ```
3. **Open the project in IntelliJ** as a Maven project, and let it download the dependencies (OkHttp, org.json and JUnit 5).
4. **Set the environment variables.** In IntelliJ, go to *Run → Edit Configurations → Main → Environment variables* and add:

   | Variable | Value | Needed for |
   |---|---|---|
   | `access_key` | Your Unsplash access key | Searching for and importing online images |
   | `SUPABASE_URL` | Your Supabase project URL | Publishing to and browsing the community |
   | `SUPABASE_KEY` | Your Supabase anon (publishable) key | Publishing to and browsing the community |

   Never put these keys in a `.java` file or commit them to GitHub.
5. **Run** `src/main/java/app/Main.java`.
6. **Sign up** for an account, then log in to create a new project or open a saved one.

**Running the tests:** right-click `src/test/java` → *Run 'All Tests'*, or run:
```bash
mvn test
```

---
## Notes
- User accounts and saved projects are stored in the `local_data/` folder. This folder is in `.gitignore`, so each person's saved work stays on their own computer.
- Drawing, shapes, colour palettes, layers, undo/redo, saving, opening and exporting all work. Image search and the community features need the keys above.
- The Color API, Unsplash and Supabase all need an internet connection.
- The project uses Checkstyle; the configuration is in the `checkstyle/` folder.
- Each use case's interactor has unit tests in `src/test/java`, using fake data access objects so the tests don't need the internet or real files.
