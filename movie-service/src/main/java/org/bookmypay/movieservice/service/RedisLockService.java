package org.bookmypay.movieservice.service;



import lombok.RequiredArgsConstructor;

import org.springframework.data.redis.core.StringRedisTemplate;

import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class RedisLockService {


    private final StringRedisTemplate redisTemplate;

//    private final RedissonClient redissonClient;


    private static final String RELEASE_SCRIPT = """
            
            
            if redis.call('get', KEYS[1]) == ARGV[1]
            then
                return redis.call('del', KEYS[1])
            else
                return 0
            end
            
            """;
//-------KEYS[1] is not the first key in Redis.
//-------It's the first key that you passed to this particular Lua script execution.
    //---its the postion not in redis...inside lua script...

    public String acquireLock(

            String key,
            Duration expiry

    ) {

        String token =
                UUID.randomUUID()
                        .toString();


        Boolean success =

                redisTemplate
                        .opsForValue()
//           SET key value NX(if not exist) EX (expire)== setIfAbsent
                        .setIfAbsent(

                                key,

                                token,

                                expiry

                        );


        if (Boolean.TRUE.equals(success)) {

            return token;

        }

        return null;

    }


    public void releaseLock(
            String key,
            String token
    ) {

        redisTemplate.execute(

                new DefaultRedisScript<>(
                        RELEASE_SCRIPT,
                        Long.class
                ),

                //---this is key
                List.of(key),
                //---this is value
                token

        );

    }


    //------------------same acquiring lock and releasing with redission method....

    //------acquiring lock.......
//    public RLock acquireLock(
//
//            String key,
//            Duration expiry
//
//    ){
//
//        RLock lock =
//                redissonClient.getLock(key);
//
//        boolean acquired =
//                lock.tryLock(
//                        0,
//                        expiry.toSeconds(),
//                        TimeUnit.SECONDS
//                );
//
//        if(acquired){
//
//            return lock;
//
//        }
//
//        return null;
//
//    }

    //------releasing lock.......
//  public void releaseLock(RLock lock){
//
//        if(lock != null &&
//                lock.isHeldByCurrentThread()){
//
//            lock.unlock();
//        }
//    }
//
//}

}