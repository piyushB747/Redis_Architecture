package net.kanth.control;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.AllArgsConstructor;
import net.kanth.dto.PayloadUser;
import net.kanth.service.ServiceEntityDemoUser;

@AllArgsConstructor
@RestController
@RequestMapping("/apiv1demouser")
public class ControlDemoUser {

	private ServiceEntityDemoUser seDemoUser;
	
	@PostMapping
	public ResponseEntity<?> saveUser(@RequestBody PayloadUser payload){
		return ResponseEntity.ok(seDemoUser.saveUser(payload));
	}
	
	@GetMapping
	public ResponseEntity<?> getAllUser(){
		return ResponseEntity.ok(seDemoUser.getAllUsers());
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteById(@PathVariable Long id){
		return ResponseEntity.ok(seDemoUser.deleteById(id));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> updateUserById(@PathVariable Long id,@RequestBody PayloadUser user){
		return ResponseEntity.ok(seDemoUser.updateUserById(id,user));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getUserById(@PathVariable("id") Long id){
		return ResponseEntity.ok(seDemoUser.findById(id));
	}

	
}
