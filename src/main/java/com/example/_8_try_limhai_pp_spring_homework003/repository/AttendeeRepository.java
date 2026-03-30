package com.example._8_try_limhai_pp_spring_homework003.repository;

import com.example._8_try_limhai_pp_spring_homework003.model.request.AttendeeRequest;
import com.example._8_try_limhai_pp_spring_homework003.model.response.AttendeeResponse;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AttendeeRepository {

    @Results(id ="attendeeResultMap",value = {
        @Result(property = "attendeeId", column = "attendee_id"),
        @Result(property = "attendeeName", column = "attendee_name"),
    })
    @Select("""
        SELECT * FROM attendees
        LIMIT #{size}
        OFFSET (#{page} - 1) * #{size}
        """)
    List<AttendeeResponse> getAllAttendee(@Param("page") Integer page,
                                          @Param("size") Integer size);

    @ResultMap("attendeeResultMap")
    @Select("""
        SELECT * FROM attendees
        WHERE attendee_id = #{attendeeId}
        
        """)
    AttendeeResponse getAttendeeById( Integer attendeeId);

    @ResultMap("attendeeResultMap")
    @Select("""
        INSERT INTO attendees(attendee_name, email) 
        VALUES (#{attendeeName}, #{email}) 
        RETURNING *
    """)
    AttendeeResponse addAttendee(AttendeeRequest attendeeRequest);
    @Select("SELECT COUNT(*) FROM attendees WHERE attendee_name = #{attendeeName}")
    int countByAttendeeName(String attendeeName);

    @ResultMap("attendeeResultMap")
    @Select("""
        UPDATE attendees
        SET attendee_name = #{req.attendeeName},
            email = #{req.email}
        WHERE attendee_id = #{attendeeId}
        RETURNING *
        """)
    AttendeeResponse updateAttendee(Integer attendeeId,@Param("req") AttendeeRequest attendeeRequest);


    @ResultMap("attendeeResultMap")
    @Select("""
        DELETE FROM attendees
        WHERE attendee_id = #{attendeeId}
        """)
    AttendeeResponse deleteAttendee(Integer attendeeId);
}
