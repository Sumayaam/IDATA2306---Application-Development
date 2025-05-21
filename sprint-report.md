# Sprint Report - Backend

## Roles & Responsibilities
During this project, we’ve intentionally avoided strictly defined roles, as the primary goal has been to facilitate learning across various aspects of development. As a result, all team members have contributed in some way to all areas of the project. However, certain members have naturally taken more responsibility in specific areas, as outlined below:

### Chris
Chris served as the team leader, responsible for coordinating the group.
He organized meetings, set up the project structure and relevant documentation,
and ensured that everyone stayed aligned and up to date.

He also led the work on the database — setting it up, designing the schema,
and making changes as new requirements arose.

Chris handled most of the interaction with the server, setting up certificates for HTTPS, configuring
NGINX, setting up photo serving, etc.

He also set up everything related to filtering hotels, both backend and frontend, which included gathering
data, keeping data between pages, sending data to backend, building the query appropriately, and
displaying the results.

### Sumaya
Sumaya was in charge of implementing security. She created all necessary backend
components for a JWT-based authentication system, along with the corresponding
frontend integration.

Sumaya set up favorites and the folder system, allowing users to save their favorite hotels and
organize them into folders. She also did the currency conversion logic in both frontend and backend, and  did the
room implementations in both frontend and backend. She also helped with some styling and design choices for several
pages such as search overview, hotel overview.

### Hamdi

Hamdi took on the role of scrum master, overseeing sprint planning and sprint
reports for both the frontend and backend. She ensured that we were always on
track and avoided falling behind or facing last-minute stress.

She also implemented the login, signup, and forget password pages, except for the authentication logic. In addition, she developed the booking cart.

### Mona

Mona was responsible for the search bar, including both the frontend implementation
and its integration with backend filtering logic.

She also populated the database with data needed to simulate a realistic environment
— including hotels, room information, websites, and more.

In addition, Mona implemented the interactive map view, allowing users to visualize hotel locations geographically.
She handled the integration of the map with search results, ensuring markers updated dynamically based on
filters and user interactions.

## Project Plan Outline
| Sprint | Start Date    | End Date      | Plan                                           |
|:------:|---------------|---------------|------------------------------------------------|   
|   1    | January 16th  | February 6th  | Database Schema & Document Planning            |
|   2    | February 7th  | February 27th | Project Setup, Server Setup, Database Creation |
|   3    | February 28th | March 19th    | Develop Core Features & UI Interactivity       |
|   4    | March 20th    | April 9th     | Expand Features, Error Handling, Testing       |
|   5    | April 10th    | April 30th    | Final Features & Bug Fixes                     |
|   6    | May 1st       | May 23rd      | Deployment & Documentation Finalization        |


## Sprint 1
### Planning
-	Get an overview of project requirements
-	Create UseCase Diagram
-	Set up empty java-project using Spring Boot
-	Design an initial database schema.

### Review
We successfully created a use case diagram to outline system interactions. We also designed
an initial database schema, ensuring the structure aligns with project needs. Additionally,
we set up an empty Java project using the Spring framework, providing a solid foundation for development.

### Retrospective
Overall, the sprint went smoothly, and most tasks were completed efficiently.
However, there were some initial uncertainties regarding the database schema,
leading to multiple revisions as we refined our understanding of the project requirements.
Through discussions and collaboration, we resolved these challenges and aligned on a final schema design.

---

## Sprint 2

### Planning
- Create entity classes for the project
- Implement basic CRUD operations for the database
- Implement basic REST API endpoints for the project
- Set up database connection and configuration (On sever and UI on Datagrip)

### Review
We have created the entity classes, setting a solid foundation for our data structure.
The libraries were chosen early, ensuring smooth development.
Basic CRUD operations for the database are implemented and working well, with edge cases and validation
issues resolved.
We also set up basic REST API endpoints, following best practices for easy expansion and clear error
handling.

### Retrospective
In terms of progress, we’ve made great strides. The groundwork for our database structure,
CRUD functionality, and API endpoints is in place, and the system is functional with basic capabilities.
The biggest successes so far have been the consistency of our design, the smooth implementation of core
operations, and the clear structure of our API.
However, there are still challenges and areas for improvement.

---

## Sprint 3
- Connect the database to the project
- Integrate the database through repository classes
- Decide on how hotel rooms will be defined as booked or available (e.g. when to show a room as booked) (implementation is backend, design-part is frontend)

### Review
We partially worked on connecting the database to the project but didn’t fully implement it yet.
The integration of the database through repository classes was also started but not completed during
this sprint. Additionally, we didn’t fully finalize the logic for when a hotel room is shown as booked
or available.

### Retrospective
We didn’t accomplish everything we had planned for Sprint 3. Our focus shifted more toward
frontend development, so progress on backend tasks was slower than expected. In the next sprint,
the group plans to allocate more time to backend work and ensure a more balanced effort between frontend
and backend development.

---

## Sprint 4
- Connect the database to the project
- Integrate the database through repository classes
- Create more custom currency for the database
- Add data to database 
- Begin writing Postman tests 

### Review
We’ve completed the database connection, repository integration, custom currency creation, and added data.
The only remaining tasks are testing with Postman and creating more custom currencies.

### Retrospective
This sprint went well. We got most of the things done that we aimed for. We managed to get image display
working, created a table in the database to track which hotels users have viewed, and added data to it.
We also connected this to the frontend so viewed hotels are now displayed. Compared to last time,
where we mostly focused on frontend, it feels like we’ve made good progress and are off to a solid start
with the backend as well.

---

## Sprint 5
- Create more custom currency for the database.
- Implement the logic for custom currency using an API
- Make test while creating the custom currency
- Start creating endpoints for the hotel search filtering


### Review 
We  have completed most of the  tasks as planned. Custom currency has been added to the database. We were able
to test most of the API endpoints relating to the custom currency. We also just started the implementation of 
the logic for hotel search filtering, but this will be continued in the next sprint.

### Retrospective
The sprint went well, and the team is satisfied with the work. Even though we did get some issues with API for
currency not working, we were able to find a solution and implement it. 
The team is happy with the progress made in this sprint, and will continue to work on the hotel search filtering.

---

## Sprint 6
- Complete all Postman testing 
- Clean up the code
- Add proper JavaDoc
- Add proper Swagger Documentation.
- Deploy the project 
- Create a presentation video
- automatize the testing
- Fix checkstyle for the project
- Create a proper README file 
- fix the config file in Nginx server
- Deploy the project on the server
- Create a presentation video explaining the project
- Make general diagram of the database.
- Complete the filtering logic for the search bar
- change secret key for JWT
- Remove unnecessary debug logs

### Review
All planned tasks for this sprint were successfully completed. We have thoroughly documented the codebase using JavaDoc
and enhanced API visibility with comprehensive Swagger documentation. The project has been deployed on the server, and a presentation 
video has been created to explain its functionality and features. With all sprint goals achieved, the project is now ready for delivery.

### Retrospective
This sprint went smoothly, and the team is satisfied with both the process and the outcomes. Task completion aligned well
with our initial plan, and collaboration remained effective throughout. The team is pleased with the overall progress and 
confident in the quality of the final deliverable.

