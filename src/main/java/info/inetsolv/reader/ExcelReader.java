package info.inetsolv.reader;

import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.web.multipart.MultipartFile;

import info.inetsolv.pojo.Student;

public class ExcelReader {

	public static List<Student> readExcel(MultipartFile file) {

		List<Student> list = new ArrayList<>();

		try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {

			Sheet sheetAt = workbook.getSheetAt(0);
			for (Row row : sheetAt) {
				if (row.getRowNum() == 0)
					continue;
				Student student = new Student();

				student.setId((int) row.getCell(0).getNumericCellValue());
				student.setName(row.getCell(1).getStringCellValue());
				student.setCity(row.getCell(2).getStringCellValue());

				list.add(student);
			}

		} catch (Exception e) {
			throw new RuntimeException("Error reading excel file:", e);
		}
		return list;

	}

}
