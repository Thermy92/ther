# ther
# Project 1 - *Tomone Todo App*

**Tomone Todo App** is an Android application that allows users to create, manage, and persist a personal to-do list.
It supports adding, editing, and deleting tasks with a clean and simple user interface.

Submitted by: **Jean Calvin Augustin and Thermy Lamisere**

Time spent: **10 hours** in total
Email: thermylamisere@gmail.com
## User Stories

The following **required** functionality is completed:

* [x] User can **view a list of todo items**
* [x] User can **successfully add and remove items** from the todo list
* [x] User's **list of items persisted** upon modification and retrieved properly on app restart

The following **optional** features are implemented:

* [x] User can **tap a todo item in the list and bring up an edit screen** for the todo item, then have any changes reflected in the todo list
* [x] User can **mark items as completed** using a checkbox
* [x] Improved UI using **Material Design components**


The following **additional** features are implemented:

* [x] Added a **timestamp** for each created task
* [x] Custom **RecyclerView Adapter** for dynamic list updates
* [x] Implemented **data persistence** using `Room Database`
* [x] Animated transitions for adding/removing tasks

## Video Walkthrough

Here's a walkthrough of implemented user stories:

<img src='https://imgur.com/a/NRRjyWM' title='Video Walkthrough' width='300' alt='Video Walkthrough' />
https://imgur.com/a/NRRjyWM


## Notes

During development, I encountered challenges with:
- Handling RecyclerView item updates after edits
- Managing database operations on a background thread
- Ensuring UI state persists properly after configuration changes (screen rotation)

These issues were resolved using `LiveData`, `ViewModel`, and `Room` architecture components.

## License

    Copyright 2025 Jean-Calvin Augustin

    Licensed under the Apache License, Version 2.0 (the "License");
    you may not use this file except in compliance with the License.
    You may obtain a copy of the License at

        http://www.apache.org/licenses/LICENSE-2.0

    Unless required by applicable law or agreed to in writing, software
    distributed under the License is distributed on an "AS IS" BASIS,
    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    See the License for the specific language governing permissions and
    limitations under the License.
