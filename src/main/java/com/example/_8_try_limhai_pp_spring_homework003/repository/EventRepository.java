package com.example._8_try_limhai_pp_spring_homework003.repository;

import com.example._8_try_limhai_pp_spring_homework003.model.response.AttendeeResponse;
import com.example._8_try_limhai_pp_spring_homework003.model.response.EventResponse;
import com.example._8_try_limhai_pp_spring_homework003.model.response.VenueResponse;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Optional;

@Mapper
public interface EventRepository {
    @Results(id = "eventListResultMap", value = {
            @Result(property = "eventId", column = "event_id"),
            @Result(property = "eventName", column = "event_name"),
            @Result(property = "eventDate", column = "event_date"),
            @Result(property = "venue", column = "venue_id",
                    javaType = VenueResponse.class,
                    one = @One(select = "getVenueById"))
    })
    @Select("""
            SELECT e.event_id, e.event_name, e.event_date, e.venue_id
            FROM events e
            ORDER BY e.event_date DESC
            LIMIT #{size}
            OFFSET (#{page} - 1) * #{size}
            """)
    List<EventResponse> getAllEvents(@Param("page") Integer page,
                                     @Param("size") Integer size);

    @Results(id = "eventResultMap", value = {
            @Result(property = "eventId", column = "event_id"),
            @Result(property = "eventName", column = "event_name"),
            @Result(property = "eventDate", column = "event_date"),
            @Result(property = "venue", column = "venue_id",
                    javaType = VenueResponse.class,
                    one = @One(select = "getVenueById"))
    })
    @Select("""
            SELECT e.event_id, e.event_name, e.event_date, e.venue_id
            FROM events e
            WHERE e.event_id = #{eventId}
            """)
    Optional<EventResponse> getEventById(Integer eventId);


    @Select("""
            SELECT venue_id, venue_name, location
            FROM venues
            WHERE venue_id = #{venueId}
            """)
    @Results(id = "venueResultMap", value = {
            @Result(property = "venueId", column = "venue_id"),
            @Result(property = "venueName", column = "venue_name"),
            @Result(property = "location", column = "location")
    })
    VenueResponse getVenueById(Integer venueId);

    @Select("""
            SELECT a.attendee_id, a.attendee_name, a.email
            FROM attendees a
            JOIN event_attendees ea ON a.attendee_id = ea.attendee_id
            WHERE ea.event_id = #{eventId}
            """)
    @Results(id = "attendeeResultMap", value = {
            @Result(property = "attendeeId", column = "attendee_id"),
            @Result(property = "attendeeName", column = "attendee_name"),
            @Result(property = "email", column = "email")
    })
    List<AttendeeResponse> getAttendeesByEventId(Integer eventId);

}
