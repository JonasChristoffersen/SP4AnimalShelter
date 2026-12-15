# SP4 - Gruppe E #
Mathias, Selina, Andreas & Jonas

---
### Functional spec ###
Below here is a list of the functional specs for this project:

- Everything should be wrapped in a GUI (Using JavaFX)
- User should be presented with a login screen when opening the program.
  - Login information will be handed out by "IT" department (In this project it is us self)
  - *Different permissions based on title (such as manager vs normal worker)
  - Users data is saved to database and the password gets hashed
- When user is logged in, user should be shown the following:
  - A menulist
  - The company name
  - User information/profile
    - See user information such as:
      - Email address
      - Full name
      - Employee ID
    - Logout
  - User should see chosen elements in 4 different "boxes" showing relevant information for animal shelter
- The user is able to choose be able to choose between the following:
  - List of animals
    - Create animal
      - Use of API to get information about breed, race and pictures
    - *User can filter in the list
    - User is able to click on an animal and see the profile
  - List of all cages
  - See the shift schedule
    - *If permissions is set up, manager should be able to edit shift schedule
  - See a list of all reminders
  - See stock of animal shelter
    - User can order items
    - *Order history
    - *AI agent to handle ordering when stock is running low
  - See list of foster families
    - Option to click and see profile

--- 
### MVP ###

- GUI (JavaFX)
- org.animalshelter.Animal
  - Create profile
  - View profile
  - See list of animals/cages
  - org.animalshelter.Journal
- org.animalshelter.Employee
  - See profile
    - Log out
- Login
  - Hash passwords
- Data saved in DB

---
### Features ###

- org.animalshelter.Employee
  - Different user permissions based on title
    - Change shift schedule if right premission
- Menu list
  - Main menu
  - org.animalshelter.Animal list
    - Filtering
  - org.animalshelter.Cage list
    - Filtering
  - Shift schedule
    - Calendar view
    - Filter on own and all employees shifts
  - Reminders list
  - Storage
    - Stock
    - Order items
    - See order history
    - AI agent
  - Foster family list
    - Create foster family
    - See profile
    - Edit information

---

### Tech ###
Below here is a list of tech we have planned to use, during the project:

- API (To receive information about animals and pictures)
- Password hashing
- Database usages (PostGres)
- GUI (JavaFX)
- Azure (For notifications)
- AI agent (For storage management)
