package utils;

public class Constants {

	/*
	 * ===============================================================================================================
	 * 											File Path
	 * ===============================================================================================================
	 */
	public static final String CONFIG_FILE = "testdata/Config.xlsx";
	public static final String TESTDATA_FILE = "testdata/TestData.xlsx";
	public static final String SCROLLER_DATA = "testdata/ScrollerTemplate.xlsx";
	
	public static final String BULK_LEAD_FILE = FileUploadUtils.getResourceFilePath("Bulk_Lead.xlsx");
	public static final String ALERT_MSG_FILE = FileUploadUtils.getResourceFilePath("AlertMsg.xlsx");
	public static final String SCROLLER_MESSAGE_FILE = FileUploadUtils.getResourceFilePath("ScrollerTemplate.xlsx");
	public static final String EMPOWERMENT_MATRIX_MSG_FILE = FileUploadUtils
			.getResourceFilePath("Waiver_Matrix_template.xlsx");
	
	public static final String BULK_ORDER_CREATION_FILE = FileUploadUtils.getResourceFilePath("Bulk_OM_Create_Template.xlsx");

	public static final String CONFIG_TXT_FILE = "src/test/resources/config/config.properties";

	public static String configManager = "config";
	public static final int DEFAULT_TIMEOUT = 15;

	public static final String userNumber = "8447228642";
	//public static final String userNumber = "8411001663";9878529179
	public static final String INVALID_PHONE_NUMBER = "9876543211";
	
	
//	=================================================================================================================
	//										MESSAGE
//  ==================================================================================================================
	public static final String DRAFT_ORD_SUCCESS_MSG = "Draft Order saved successfully.";
	public static final String ORDER_CREATED_MSG = "Order Created";
	public static final String SR_CREATED_MSG = "Enquiry raised";
	public static final String DUPLICATE_MSG = "Duplicate Order";
	
	
	//====================================================================================================
//                   Enum   - special type of class used to define a fixed set of constants                                   
//===========================================================================================================
	

	public enum NavActionType {
	    NAVIGATION,
	    SEARCH,
	    PROFILE
	}
	
	
	/*
	 * ===================================================================================================
	 * 					FORMAT
	 * ===================================================================================================
	 */
	public static final String DISPLAY_DATE_FORMAT = "dd/MM/yyyy";

}
