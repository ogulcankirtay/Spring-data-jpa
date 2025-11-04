package com.oglcnkrty.repository;

import com.oglcnkrty.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    //Hql  : sınıfın ismi ve değişken isimleri kullanarak sorgu yazılır
    //Sql: sınıf ismi tablo icerisindeki kolon isimleri kullanılarak yazılır

    @Query(value = "from Student ", nativeQuery = false)
    List<Student> findAllStudents();

    @Query(value = "from Student  s Where s.id=  :StudentId")
    Optional<Student> findStudentById(@Param("StudentId") Integer id);
}
