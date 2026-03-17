package com.pipilin;

import com.pipilin.common.utils.RedisUtils;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RedisTest {

    @Autowired
    private RedisUtils redisUtils;

    @Test
    public void testRedis() {
        // 测试String类型
        String key = "test:key";
        String value = "Hello Redis!";
        
        // 测试设置值
        boolean setResult = redisUtils.set(key, value);
        System.out.println("Set result: " + setResult);
        
        // 测试获取值
        Object getResult = redisUtils.get(key);
        System.out.println("Get result: " + getResult);
        
        // 测试设置过期时间
        boolean expireResult = redisUtils.set(key, value, 60);
        System.out.println("Set with expire result: " + expireResult);
        
        // 测试获取过期时间
        long expireTime = redisUtils.getExpire(key);
        System.out.println("Expire time: " + expireTime + " seconds");
        
        // 测试键是否存在
        boolean hasKey = redisUtils.hasKey(key);
        System.out.println("Has key: " + hasKey);
        
        // 测试删除键
        redisUtils.del(key);
        boolean hasKeyAfterDel = redisUtils.hasKey(key);
        System.out.println("Has key after delete: " + hasKeyAfterDel);
        
        System.out.println("Redis test completed!");
    }
}
