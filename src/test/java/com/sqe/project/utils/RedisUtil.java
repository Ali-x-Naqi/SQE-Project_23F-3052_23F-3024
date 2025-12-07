/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.utils;

import redis.clients.jedis.Jedis;

public class RedisUtil {
    private static Jedis jedis;

    public static void connect() {
        try {
            // Memurai listens on the default Redis port 6379 on localhost
            jedis = new Jedis("localhost", 6379);
            System.out.println(">> Connected to Memurai (Redis) successfully.");
        } catch (Exception e) {
            System.err.println(">> Failed to connect to Memurai. Authenticating tests without Redis.");
        }
    }

    public static void saveData(String key, String value) {
        try {
            if(jedis == null) connect();
            if(jedis != null) {
                jedis.set(key, value);
                System.out.println(">> Data saved to Memurai: Key=" + key);
            }
        } catch (Exception e) {
            System.err.println(">> Skipped Redis save: Connection failed (Redis not running?)");
        }
    }

    public static String getData(String key) {
        try {
            if(jedis == null) connect();
            return (jedis != null) ? jedis.get(key) : null;
        } catch (Exception e) {
             return null;
        }
    }
    
    public static void close() {
        if(jedis != null) {
            try {
                jedis.close();
            } catch (Exception e) {
                // Ignore
            }
            jedis = null;
        }
    }
}
