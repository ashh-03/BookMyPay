package org.bookmypay.movieservice.util;

import java.util.List;

public class LockKeyUtil {

    public static String movieSeatLock(
            Long movieId,
            List<String> seats
    ) {
        return "movie:"
                + movieId
                + ":"
                + String.join(",", seats);
    }
}