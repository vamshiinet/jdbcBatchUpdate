package info.inetsolv.repo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import info.inetsolv.pojo.Student;

@Repository
public class StudentRepository {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public void saveAll(List<Student> students) {

		String sql = "insert into student (id,name,city) values(?,?,?)";

		jdbcTemplate.batchUpdate(sql, students, students.size(), (ps, student) -> {
			ps.setInt(1, student.getId());
			ps.setString(2, student.getName());
			ps.setString(3, student.getCity());
		});
	}

}
