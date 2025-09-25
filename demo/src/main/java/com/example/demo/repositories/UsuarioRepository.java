package com.example.demo.repositories;

import com.example.demo.entidades.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository()
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // metodo Preestablecidos
    List<Usuario> findByNombre(String name);
    List<Usuario> findByEdad(Integer edad);
    List<Usuario> findByApellidos(String apellidos);
    List<Usuario> findByApellidosAndNombre(String apellidos, String nombre);

    // Aquí se usan los nombres que hemos puesto como entidades
    @Query("SELECT u FROM Usuario u WHERE u.edad = :edad")
    List<Usuario> buscarPorEdadExacta(Integer edad);

    // 3️⃣ Query con @Query (SQL nativo)
    @Query(value = "SELECT * FROM USUARIO u WHERE u.apellidos = :apellido", nativeQuery = true)
    List<Usuario> buscarPorApellido(String apellido);

}
