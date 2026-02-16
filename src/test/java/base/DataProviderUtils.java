package base;

import org.testng.annotations.DataProvider;
import testbase.WebTestBase;
import utils.ExcelUtils;

public class DataProviderUtils extends WebTestBase {

@DataProvider(name = "loginData")
    public static Object[][] getData(){
        return ExcelUtils.readExcelData(System.getProperty("user.dir")+"/src/main/resources/testdata/TestData.xlsx","loginData");
    }
}
