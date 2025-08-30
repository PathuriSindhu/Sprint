package genericUtility;

import java.util.Date;

public class JavaUtility {

		public String getSystemDateAndTimeForSS() {
			Date date=new Date();
			String systemDate =date.toString().replace(":", "_").replace(" ", "_");
			return systemDate;
		}
}
