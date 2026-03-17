package com.pipilin.common.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/**
 * Redis工具类
 */
@Component
public class RedisUtils {

    @Autowired
    private RedisTemplate<Object, Object> redisTemplate;

    // ================================ 通用操作 ================================

    /**
     * 指定缓存失效时间
     * @param key 键
     * @param time 时间(秒)
     * @return 操作结果
     */
    public boolean expire(Object key, long time) {
        try {
            if (time > 0) {
                redisTemplate.expire(key, time, TimeUnit.SECONDS);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 获取键的过期时间
     * @param key 键
     * @return 过期时间(秒)，如果不存在则返回-1
     */
    public long getExpire(Object key) {
        return redisTemplate.getExpire(key, TimeUnit.SECONDS);
    }

    /**
     * 判断键是否存在
     * @param key 键
     * @return true 存在 false 不存在
     */
    public boolean hasKey(Object key) {
        try {
            return redisTemplate.hasKey(key);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 删除键
     * @param key 键
     */
    @SuppressWarnings("unchecked")
    public void del(Object... key) {
        if (key != null && key.length > 0) {
            if (key.length == 1) {
                redisTemplate.delete(key[0]);
            } else {
                List<Object> keyList = new ArrayList<Object>();
                for (Object k : key) {
                    keyList.add(k);
                }
                redisTemplate.delete(keyList);
            }
        }
    }

    /**
     * 删除多个键
     * @param keys 键集合
     */
    public void del(Collection<?> keys) {
        if (!CollectionUtils.isEmpty(keys)) {
            redisTemplate.delete(keys);
        }
    }

    // ================================ String ================================

    /**
     * 普通缓存获取
     * @param key 键
     * @return 值
     */
    public Object get(Object key) {
        return key == null ? null : redisTemplate.opsForValue().get(key);
    }

    /**
     * 普通缓存放入
     * @param key 键
     * @param value 值
     * @return 操作结果
     */
    public boolean set(Object key, Object value) {
        try {
            redisTemplate.opsForValue().set(key, value);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 普通缓存放入并设置过期时间
     * @param key 键
     * @param value 值
     * @param time 时间(秒)
     * @return 操作结果
     */
    public boolean set(Object key, Object value, long time) {
        try {
            if (time > 0) {
                redisTemplate.opsForValue().set(key, value, time, TimeUnit.SECONDS);
            } else {
                set(key, value);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 递增
     * @param key 键
     * @param delta 递增因子
     * @return 递增后的值
     */
    public long incr(Object key, long delta) {
        if (delta < 0) {
            throw new RuntimeException("递增因子必须大于0");
        }
        return redisTemplate.opsForValue().increment(key, delta);
    }

    /**
     * 递减
     * @param key 键
     * @param delta 递减因子
     * @return 递减后的值
     */
    public long decr(Object key, long delta) {
        if (delta < 0) {
            throw new RuntimeException("递减因子必须大于0");
        }
        return redisTemplate.opsForValue().decrement(key, delta);
    }

    // ================================ Hash ================================

    /**
     * HashGet
     * @param key 键
     * @param item 项
     * @return 值
     */
    public Object hget(Object key, Object item) {
        return redisTemplate.opsForHash().get(key, item);
    }

    /**
     * 获取HashKey对应的所有键值
     * @param key 键
     * @return 键值对
     */
    public Map<Object, Object> hgetAll(Object key) {
        return redisTemplate.opsForHash().entries(key);
    }

    /**
     * HashSet
     * @param key 键
     * @param map 键值对
     * @return 操作结果
     */
    public boolean hset(Object key, Map<?, ?> map) {
        try {
            redisTemplate.opsForHash().putAll(key, map);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * HashSet 并设置过期时间
     * @param key 键
     * @param map 键值对
     * @param time 时间(秒)
     * @return 操作结果
     */
    public boolean hset(Object key, Map<?, ?> map, long time) {
        try {
            redisTemplate.opsForHash().putAll(key, map);
            if (time > 0) {
                expire(key, time);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 向Hash表中放入数据
     * @param key 键
     * @param item 项
     * @param value 值
     * @return 操作结果
     */
    public boolean hset(Object key, Object item, Object value) {
        try {
            redisTemplate.opsForHash().put(key, item, value);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 向Hash表中放入数据并设置过期时间
     * @param key 键
     * @param item 项
     * @param value 值
     * @param time 时间(秒)
     * @return 操作结果
     */
    public boolean hset(Object key, Object item, Object value, long time) {
        try {
            redisTemplate.opsForHash().put(key, item, value);
            if (time > 0) {
                expire(key, time);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 删除Hash表中的值
     * @param key 键
     * @param items 项
     */
    public void hdel(Object key, Object... items) {
        redisTemplate.opsForHash().delete(key, items);
    }

    /**
     * 判断Hash表中是否存在该项的值
     * @param key 键
     * @param item 项
     * @return true 存在 false 不存在
     */
    public boolean hhasKey(Object key, Object item) {
        return redisTemplate.opsForHash().hasKey(key, item);
    }

    /**
     * Hash递增
     * @param key 键
     * @param item 项
     * @param by 递增因子
     * @return 递增后的值
     */
    public double hincr(Object key, Object item, double by) {
        return redisTemplate.opsForHash().increment(key, item, by);
    }

    /**
     * Hash递减
     * @param key 键
     * @param item 项
     * @param by 递减因子
     * @return 递减后的值
     */
    public double hdecr(Object key, Object item, double by) {
        return redisTemplate.opsForHash().increment(key, item, -by);
    }

    // ================================ List ================================

    /**
     * 获取List缓存的内容
     * @param key 键
     * @param start 开始位置
     * @param end 结束位置（0到-1表示所有）
     * @return 列表
     */
    public List<Object> lget(Object key, long start, long end) {
        try {
            return redisTemplate.opsForList().range(key, start, end);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 获取List缓存的长度
     * @param key 键
     * @return 长度
     */
    public long lsize(Object key) {
        try {
            return redisTemplate.opsForList().size(key);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * 将List放入缓存
     * @param key 键
     * @param value 值
     * @return 操作结果
     */
    public boolean lset(Object key, Object value) {
        try {
            redisTemplate.opsForList().rightPush(key, value);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 将List放入缓存
     * @param key 键
     * @param value 值
     * @param time 时间(秒)
     * @return 操作结果
     */
    public boolean lset(Object key, Object value, long time) {
        try {
            redisTemplate.opsForList().rightPush(key, value);
            if (time > 0) {
                expire(key, time);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 将List放入缓存
     * @param key 键
     * @param valueList 值列表
     * @return 操作结果
     */
    public boolean lset(Object key, List<Object> valueList) {
        try {
            redisTemplate.opsForList().rightPushAll(key, valueList);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 将List放入缓存
     * @param key 键
     * @param valueList 值列表
     * @param time 时间(秒)
     * @return 操作结果
     */
    public boolean lset(Object key, List<Object> valueList, long time) {
        try {
            redisTemplate.opsForList().rightPushAll(key, valueList);
            if (time > 0) {
                expire(key, time);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 根据索引修改List中的某条数据
     * @param key 键
     * @param index 索引
     * @param value 值
     * @return 操作结果
     */
    public boolean lupdate(Object key, long index, Object value) {
        try {
            redisTemplate.opsForList().set(key, index, value);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 移除List中值为value的元素
     * @param key 键
     * @param count 移除数量（count=0移除所有，count>0从头部开始移除，count<0从尾部开始移除）
     * @param value 值
     * @return 移除的元素数量
     */
    public long lremove(Object key, long count, Object value) {
        try {
            return redisTemplate.opsForList().remove(key, count, value);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    // ================================ Set ================================

    /**
     * 根据key获取Set中的所有值
     * @param key 键
     * @return Set集合
     */
    public Set<Object> sget(Object key) {
        try {
            return redisTemplate.opsForSet().members(key);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 将数据放入Set缓存
     * @param key 键
     * @param values 值
     * @return 操作结果
     */
    public long sset(Object key, Object... values) {
        try {
            return redisTemplate.opsForSet().add(key, values);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * 将数据放入Set缓存并设置过期时间
     * @param key 键
     * @param time 时间(秒)
     * @param values 值
     * @return 操作结果
     */
    public long sset(Object key, long time, Object... values) {
        try {
            long count = redisTemplate.opsForSet().add(key, values);
            if (time > 0) {
                expire(key, time);
            }
            return count;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * 获取Set缓存的长度
     * @param key 键
     * @return 长度
     */
    public long ssize(Object key) {
        try {
            return redisTemplate.opsForSet().size(key);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * 判断Set中是否存在该值
     * @param key 键
     * @param value 值
     * @return true 存在 false 不存在
     */
    public boolean sHasKey(Object key, Object value) {
        try {
            return redisTemplate.opsForSet().isMember(key, value);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 移除Set中的某些值
     * @param key 键
     * @param values 值
     * @return 移除的元素数量
     */
    public long sremove(Object key, Object... values) {
        try {
            return redisTemplate.opsForSet().remove(key, values);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    // ================================ ZSet ================================

    /**
     * 根据分数范围获取ZSet中的值
     * @param key 键
     * @param min 最低分数
     * @param max 最高分数
     * @return Set集合
     */
    public Set<Object> zget(Object key, double min, double max) {
        try {
            return redisTemplate.opsForZSet().rangeByScore(key, min, max);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 根据分数范围获取ZSet中的值（带分数）
     * @param key 键
     * @param min 最低分数
     * @param max 最高分数
     * @return 带分数的Set集合
     */
    public Set<org.springframework.data.redis.core.ZSetOperations.TypedTuple<Object>> zgetWithScores(Object key, double min, double max) {
        try {
            return redisTemplate.opsForZSet().rangeByScoreWithScores(key, min, max);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 将数据放入ZSet缓存
     * @param key 键
     * @param value 值
     * @param score 分数
     * @return 操作结果
     */
    public boolean zset(Object key, Object value, double score) {
        try {
            redisTemplate.opsForZSet().add(key, value, score);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 将数据放入ZSet缓存并设置过期时间
     * @param key 键
     * @param value 值
     * @param score 分数
     * @param time 时间(秒)
     * @return 操作结果
     */
    public boolean zset(Object key, Object value, double score, long time) {
        try {
            redisTemplate.opsForZSet().add(key, value, score);
            if (time > 0) {
                expire(key, time);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 移除ZSet中的值
     * @param key 键
     * @param values 值
     * @return 移除的元素数量
     */
    public long zremove(Object key, Object... values) {
        try {
            return redisTemplate.opsForZSet().remove(key, values);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * 根据分数范围移除ZSet中的值
     * @param key 键
     * @param min 最低分数
     * @param max 最高分数
     * @return 移除的元素数量
     */
    public long zremoveByScore(Object key, double min, double max) {
        try {
            return redisTemplate.opsForZSet().removeRangeByScore(key, min, max);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * 获取ZSet中值的分数
     * @param key 键
     * @param value 值
     * @return 分数
     */
    public Double zscore(Object key, Object value) {
        try {
            return redisTemplate.opsForZSet().score(key, value);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 获取ZSet的长度
     * @param key 键
     * @return 长度
     */
    public long zsize(Object key) {
        try {
            return redisTemplate.opsForZSet().size(key);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * 获取ZSet中分数在指定范围内的元素数量
     * @param key 键
     * @param min 最低分数
     * @param max 最高分数
     * @return 元素数量
     */
    public long zcount(Object key, double min, double max) {
        try {
            return redisTemplate.opsForZSet().count(key, min, max);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}
