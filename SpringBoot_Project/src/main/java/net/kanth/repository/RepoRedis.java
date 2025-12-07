package net.kanth.repository;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.kanth.redisentity.RedisUser;
import tools.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.Objects;
@Slf4j
@AllArgsConstructor
@Repository
public class RepoRedis {
	private RedisTemplate<String, Object> redisTemplate;
	private static final ObjectMapper mapper = new ObjectMapper();
	public static final String HASH_KEY = "Users";

	public void saveUser(RedisUser users) {
		ObjectMapper mapper = new ObjectMapper();
		String json = mapper.writeValueAsString(users);
		log.info(String.format("Json Data to save -> %s", json));
		redisTemplate.opsForHash().put(HASH_KEY, users.getId().toString(), json);
	}

	public List<String> getAllUsersAsJson() {
		return redisTemplate.opsForHash().values(HASH_KEY).stream().map(Object::toString).toList();
	}

	public List<RedisUser> getAllUsers() {
		return redisTemplate.opsForHash().values(HASH_KEY) 
				.stream().map(obj -> {
					String jsonString = (String) obj;
					return mapper.readValue(jsonString, RedisUser.class);
				}).filter(Objects::nonNull).toList();
	}
	
	public long getUserCount() {
        return redisTemplate.opsForHash().size(HASH_KEY);
    }
	
	public RedisUser getUserById(Long id) {
	    Object value = redisTemplate.opsForHash().get(HASH_KEY, id.toString());
	    if (value == null) {
	        log.info("User not found in Redis cache: id = {}", id);
	        return null;
	    }
	    try {
	        String json = (String) value;
	        return mapper.readValue(json, RedisUser.class);
	    } catch (Exception e) {
	        log.error("Failed to parse user JSON for id {}: {}", id, value, e);
	        return null;
	    }
	}
	
	public boolean deleteUserById(Long id) {
	    try {
	        Long deleted = redisTemplate.opsForHash().delete(HASH_KEY, id.toString());
	        if (deleted != null && deleted > 0) {
	            log.info("Deleted user from Redis cache: id = {}", id);
	            return true;
	        } else {
	            log.info("User not found in Redis for deletion: id = {}", id);
	            return false;
	        }
	    } catch (Exception e) {
	        log.error("Error deleting user from Redis: id = {}", id, e);
	        return false;
	    }
	}
	
	public void updateUser(RedisUser user) {
	    saveUser(user);
	    log.info("Updated user in Redis cache: id = {}, name = {}", user.getId(), user.getName());
	}
}

