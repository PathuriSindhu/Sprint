package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

public String Toreadexcel(String SheetName,int Index,int IndexoftheColumn) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis= new FileInputStream("./src/test/resources/ConfigurationData/DoctorSpecialisation.xlsx");
		String wb= WorkbookFactory.create(fis).getSheet(SheetName).getRow(Index).getCell(IndexoftheColumn).getStringCellValue();
		return wb;
	}
}
