package net.kanth.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import lombok.AllArgsConstructor;
import tools.jackson.databind.ObjectMapper;
import net.kanth.dto.PayloadUser;
import net.kanth.entity.EntityDemoUser;
import net.kanth.redisentity.RedisUser;
import net.kanth.repository.RepoEntityUser;
import net.kanth.repository.RepoRedis;
import net.kanth.service.ServiceEntityDemoUser;

@AllArgsConstructor
@Service
public class ServiceEntityDemoUserImpl implements ServiceEntityDemoUser{

	private RepoEntityUser repoEntityUser;
	private ModelMapper mapper;
	private RepoRedis repoRedis;  
	
	@Override
	public PayloadUser saveUser(PayloadUser payload) {
	    EntityDemoUser objUser = mapper.map(payload, EntityDemoUser.class);
	    EntityDemoUser savedUser = repoEntityUser.save(objUser);
	    
	    try {
	    	RedisUser redisUser = mapper.map(savedUser, RedisUser.class);
	    	repoRedis.saveUser(redisUser);
	    }catch(Exception ex) { ex.printStackTrace(); }
	    
		return mapper.map(savedUser, PayloadUser.class);
	}

	@Override
	public List<PayloadUser> getAllUsers() {
		 List<RedisUser> lstObjRedis =  repoRedis.getAllUsers();
		if(lstObjRedis!=null && lstObjRedis.size()>0) {
			List<PayloadUser> lstPayLoad = lstObjRedis
					.stream()
					.map(x -> mapper.map(x, PayloadUser.class))
					.collect(Collectors.toList());
				return lstPayLoad;
		}else {
			List<EntityDemoUser> lstObj = repoEntityUser.findAll();
			 
			List<PayloadUser> lstPayLoad = lstObj
				.stream()
				.map(x -> mapper.map(x, PayloadUser.class))
				.collect(Collectors.toList());
			return lstPayLoad;
			
		}
	}

	@Override
	public String deleteById(Long id) {
		repoEntityUser.deleteById(id);
		
		repoRedis.deleteUserById(id);
		
		return "User Deleted Successfully";
	}

	@Override
	public PayloadUser findById(Long id) {
		if(repoRedis.getUserById(id)!=null) {
			return mapper.map(repoRedis.getUserById(id),PayloadUser.class);
		}
		return null;
	}

	@Override
	public PayloadUser updateUserById(Long id,PayloadUser payload) {
		Optional<EntityDemoUser> optionalUser =  repoEntityUser.findById(id);
		if(optionalUser.isPresent()) {
			
			EntityDemoUser entity = optionalUser.get();
			if (payload.getName() != null && !payload.getName().trim().isEmpty()) {
		        entity.setName(payload.getName());
		    }
		    if (payload.getAddress() != null && !payload.getAddress().trim().isEmpty()) {
		        entity.setAddress(payload.getAddress());
		    }
		    
		    EntityDemoUser updated = repoEntityUser.save(entity);
		    PayloadUser result = mapper.map(updated, PayloadUser.class);
		    repoRedis.saveUser(mapper.map(result, RedisUser.class));
		    return result;
		}
		return null;
	}

	

}
