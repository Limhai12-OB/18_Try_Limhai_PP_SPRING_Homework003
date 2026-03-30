CREATE DATABASE spring_hw_3;

CREATE TABLE venues (
                        venue_id SERIAL PRIMARY KEY,
                        venue_name VARCHAR(255) NOT NULL,
                        location VARCHAR(255) NOT NULL
);

CREATE TABLE events (
                        event_id SERIAL PRIMARY KEY ,
                        event_name VARCHAR(255) NOT NULL,
                        event_date DATE NOT NULL,
                        venue_id INT,
                        FOREIGN KEY (venue_id) REFERENCES venues(venue_id)
                            ON DELETE SET NULL
                            ON UPDATE CASCADE
);

CREATE TABLE attendees (
                           attendee_id SERIAL PRIMARY KEY ,
                           attendee_name VARCHAR(255) NOT NULL,
                           email VARCHAR(255) UNIQUE NOT NULL
);


CREATE TABLE events (
                        event_id SERIAL PRIMARY KEY,
                        event_name VARCHAR(255) NOT NULL,
                        event_date DATE NOT NULL,
                        venue_id INTEGER REFERENCES venues(venue_id)
);

CREATE TABLE event_attendees (
                                 event_id INTEGER REFERENCES events(event_id) ON DELETE CASCADE,
                                 attendee_id INTEGER REFERENCES attendees(attendee_id) ON DELETE CASCADE,
                                 PRIMARY KEY (event_id, attendee_id)
);