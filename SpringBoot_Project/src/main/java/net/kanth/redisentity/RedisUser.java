package net.kanth.redisentity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.index.Indexed;
import java.io.Serializable;
@Data
@NoArgsConstructor
@AllArgsConstructor
@RedisHash(value = "users", timeToLive = 86400) // 24 hours TTL (optional)
public class RedisUser implements Serializable {
	private static final long serialVersionUID = 1L;
	@Id
	private Long id;
	private String name;
	@Indexed // optional: enables findByAddress queries
	private String address;
}
