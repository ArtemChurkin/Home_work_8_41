import com.codeborne.pdftest.PDF;
import com.codeborne.xlstest.XLS;
import com.opencsv.CSVReader;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class ZipParsingTests {

    private ClassLoader cl = ZipParsingTests.class.getClassLoader();

    @Test
    void zipFileParsingTest() throws Exception {
        try (InputStream is = cl.getResourceAsStream("ZipForTestPdfCsvXlsx.zip");
             ZipInputStream zis = new ZipInputStream(is, Charset.forName("CP866"))) {

            ZipEntry entry;

            boolean csvChecked = false;
            boolean xlsxChecked = false;
            boolean pdfChecked = false;

            while ((entry = zis.getNextEntry()) != null) {
                String entryName = entry.getName();

                System.out.println(entry.getName());
                if (entryName.equals("example_1.5kb.csv")) {
                    checkCsv(zis);
                    csvChecked = true;
                }

                if (entryName.equals("Баг-репорт для школы английского.xlsx")) {
                    checkXlsx(zis);
                    xlsxChecked = true;
                }

                if (entryName.equals("Драфт_резюме.pdf")) {
                    checkPdf(zis);
                    pdfChecked = true;
                }
            }
            Assertions.assertTrue(csvChecked, "CSV-файл не найден в архиве");
            Assertions.assertTrue(xlsxChecked, "XLSX-файл не найден в архиве");
            Assertions.assertTrue(pdfChecked, "PDF-файл не найден в архиве");
        }
    }
    private void checkCsv(InputStream is) throws Exception {

        CSVReader csvReader = new CSVReader(new InputStreamReader(is));

        List<String[]> data = csvReader.readAll();

        Assertions.assertEquals(5, data.size());

        Assertions.assertArrayEquals(
                new String[]{"name", "phoneNumber", "email", "address", "userAgent", "hexcolor"},
                data.get(0)
        );

        Assertions.assertArrayEquals(
                new String[]{
                        "Bradford Monahan",
                        "534.679.9826",
                        "thompson.riley@auer.com",
                        "4947 Jamey Forest\nMoenstad, CT 97137-9755",
                        "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_5_3 rv:5.0) Gecko/20210310 Firefox/36.0",
                        "#40ee11"
                },
                data.get(1)
        );
    }

    private void checkXlsx(InputStream is) throws Exception {
        XLS xls = new XLS(is);

        String cellValue = xls.excel
                .getSheetAt(0)
                .getRow(2)
                .getCell(0)
                .getStringCellValue();

        Assertions.assertTrue(cellValue.contains("Номер бага"));
    }

    private void checkPdf(InputStream is) throws Exception {
        PDF pdf = new PDF(is);

        Assertions.assertEquals(5, pdf.numberOfPages);

        Assertions.assertTrue(pdf.text.contains("Опыт работы"));
    }
}



