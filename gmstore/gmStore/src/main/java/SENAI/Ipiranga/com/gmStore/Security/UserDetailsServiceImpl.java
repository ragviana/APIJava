package SENAI.Ipiranga.com.gmStore.Security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import SENAI.Ipiranga.com.gmStore.Model.Comprador;
import SENAI.Ipiranga.com.gmStore.Repository.CompradorRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

	private CompradorRepository userRepository;
	
	public UserDetailsServiceImpl(CompradorRepository userRepository) {
		this.userRepository=userRepository;
	}
	
	@Override
	public UserDetails loadUserByUsername(String username) 
			throws UsernameNotFoundException {
		Comprador comprador = userRepository.findByEmail(username)
		        .orElseThrow(() -> new UsernameNotFoundException("Usuario não encontrado."));

		return new UserDetailsImpl(comprador);
	}
	
	

}