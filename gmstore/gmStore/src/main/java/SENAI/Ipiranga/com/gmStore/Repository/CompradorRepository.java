package SENAI.Ipiranga.com.gmStore.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SENAI.Ipiranga.com.gmStore.Model.Comprador;


@Repository
public interface CompradorRepository extends JpaRepository<Comprador, Long> {
	

	
	public List<Comprador> findByNomeContainingIgnoreCase(String nome);
	public Optional<Comprador> findByAndCpfEmailAndSenha(long cpf, String email, String senha);
	public Optional<Comprador> findByCpfAndEmail(long cpf, String email); 
	public Optional<Comprador> findByEmail(String email);
	public Optional<Comprador> findByCpf(long cpf);
	
	
	
	

}


