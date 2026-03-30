package com.example._8_try_limhai_pp_spring_homework003.repository;

import com.example._8_try_limhai_pp_spring_homework003.model.Venue;
import com.example._8_try_limhai_pp_spring_homework003.model.response.VenueResponse;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface VenueRepository {

    @Results(id = "venueResultMap", value = {
            @Result(property = "venueId", column = "venue_id"),
            @Result(property = "venueName", column = "venue_name"),
            @Result(property = "location", column = "location")
    })
    @Select("""
        SELECT * FROM venues 
        WHERE venue_id = #{venueId}
        """)
    VenueResponse getVenueById(Integer venueId);


    @ResultMap("venueResultMap")
    @Select("""
        SELECT * FROM venues
        LIMIT #{size}
        OFFSET (#{page} - 1) * #{size}
        """)
    List<VenueResponse> getAllVenue(@Param("page") Integer page,
                                    @Param("size") Integer size);

    @Insert("""
        INSERT INTO venues (venue_name, location)
        VALUES (#{venueName}, #{location})
    """)
    @Options(useGeneratedKeys = true, keyProperty = "venueId")
    int addVenue(Venue venue);

    @Select("""
    SELECT * FROM venues
    WHERE LOWER(venue_name) = LOWER(#{name})
""")
    Venue findByName(@Param("name") String name);

    @Update("""
    UPDATE venues
    SET venue_name = #{venueName},
        location = #{location}
    WHERE venue_id = #{venueId}
""")
    int updateVenue(Integer venueId,  String venueName,   String location);

    @ResultMap("venueResultMap")
    @Select("""
    DELETE FROM venues
    WHERE venue_id = #{venueId}
    RETURNING *
""")
    VenueResponse deleteVenue(Integer venueId);


}
