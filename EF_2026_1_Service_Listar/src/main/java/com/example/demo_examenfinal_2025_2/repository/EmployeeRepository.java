package com.example.demo_examenfinal_2025_2.repository;


import com.example.demo_examenfinal_2025_2.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * JpaRepository<Entidad, TipoDelId> ya incluye: findAll(), findAll(Sort), findById(), save(), delete()...
 * Por eso NO hay que escribir consultas para las operaciones del examen.
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
