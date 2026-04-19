/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.newgen.dlp.integration.cbs;

import com.newgen.dlp.integration.common.APICommonMethods;
import com.newgen.iforms.commons.CommonFunctionality;
import com.newgen.iforms.constants.RLOS_Constants;
import com.newgen.iforms.custom.IFormReference;
import com.newgen.iforms.user.alos.AcceleratorConstants;
import com.newgen.iforms.user.alos.PortalCommonMethods;
import com.newgen.iforms.properties.ConfProperty;
import com.newgen.iforms.properties.Log;
import com.newgen.mvcbeans.model.wfobjects.WDGeneralData;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

/**
 *
 * @author rajaganapathy.t
 */
public class CustomerAccountSummary {

	APICommonMethods cm = new APICommonMethods();
	PortalCommonMethods pcm = new PortalCommonMethods();
	//AcceleratorConstants ac = new AcceleratorConstants();
	AadharVault AadharVault = new AadharVault();
	CommonFunctionality cf = new CommonFunctionality();
	/*public String updateCustomerAccountSummary(IFormReference ifr, HashMap<String, String> map) {

		Log.consoleLog(ifr, "CustomerAccountSummary:updateCustomerAccountSummary->Start");
		String mobileNumer = "";
		String customerId = "";
		String productType = "";

		try {

			String ProcessInstanceId = ifr.getObjGeneralData().getM_strProcessInstanceId();
			Log.consoleLog(ifr, "ProcessInstanceId==>" + ProcessInstanceId);
			mobileNumer = map.get("MobileNumber");
			if (!mobileNumer.isEmpty()) {
				mobileNumer = "91" + mobileNumer;
			}
			if (map.containsKey("CustomerId")) {
				customerId = map.get("CustomerId");
			}
			if (map.containsKey("ProductType")) {
				productType = map.get("ProductType");
			}

			Date currentDate = new Date();
			SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyHHmmssSSS");
			String formattedDate = dateFormat.format(currentDate);

			String Channel = pcm.getConstantValue(ifr, "CBSACCSUM", "CHANNEL");
			String BankCode = pcm.getConstantValue(ifr, "CBDLP", "BANKCODE");
			String UserId = pcm.getConstantValue(ifr, "CBDLP", "CBSUSER");
			String TBranch = pcm.getConstantValue(ifr, "CBDLP", "TBRANCH");

			String Request = "{\n" + "    \"input\": {\n" + "        \"SessionContext\": {\n"
					+ "            \"SupervisorContext\": {\n" + "                \"PrimaryPassword\": \"\",\n"
					+ "                \"UserId\": \"\"\n" + "            },\n" + "            \"BankCode\": \""
					+ BankCode + "\",\n" + "            \"Channel\": \"" + Channel + "\",\n"
					+ "            \"ExternalBatchNumber\": \"\",\n" + "            \"ExternalReferenceNo\": \""
					+ formattedDate + "\",\n" + "            \"ExternalSystemAuditTrailNumber\": \"\",\n"
					+ "            \"LocalDateTimeText\": \"\",\n" + "            \"OriginalReferenceNo\": \"\",\n"
					+ "            \"OverridenWarnings\": \"\",\n" + "            \"PostingDateText\": \"\",\n"
					+ "            \"ServiceCode\": \"\",\n" + "            \"SessionTicket\": \"\",\n"
					+ "            \"TransactionBranch\": \"" + TBranch + "\",\n" + "            \"UserId\": \""
					+ UserId + "\",\n" + "            \"UserReferenceNumber\": \"\",\n"
					+ "            \"ValueDateText\": \"\"\n" + "        },\n" + "        \"ExtUniqueRefId\": \""
					+ formattedDate + "\",\n" + "        \"CustomerId\": \"" + customerId + "\",\n"
					+ "        \"MobileNo\":\"" + mobileNumer + "\",\n" + "        \"AccountNumber\": \"\",\n"
					+ "        \"DebitCard\":\"\",\n" + "        \"PanNo\": \": \"\",\n"
					+ "        \"AadhaarNo\" : \"\",\n" + "        \"PassportNo\": \"\"\n" + "    }\n" + "}";

			Log.consoleLog(ifr, "CustomerAccountSummary:updateCustomerAccountSummary->CARequest: " + Request);
			String strApplicantType = map.get("ApplicantType");
			Log.consoleLog(ifr,
					"CustomerAccountSummary:updateCustomerAccountSummary->Applicant type::" + strApplicantType);
			String josResponse = getCustomerAccountSummary(ifr, map);

			String queryCustExistCheck = "Select count(1) from ALOS_L_BASIC_INFO WHERE CUSTOMERID = '" + customerId
					+ "' ";
			Log.consoleLog(ifr,
					"CustomerAccountSummary:updateCustomerAccountSummary->queryCustExistCheck: " + queryCustExistCheck);
			List<List<String>> listCheck = ifr.getDataFromDB(queryCustExistCheck);
			Log.consoleLog(ifr, "listCheck : " + listCheck);
			if (listCheck.isEmpty()) {
				Log.consoleLog(ifr, "CustomerAccountSummary:updateCustomerAccountSummary->Inside if block");
				updateCustomerDetails(ifr, josResponse, mobileNumer, productType);
			} else {
				String queryDelete = "DELETE FROM ALOS_L_BASIC_INFO WHERE CUSTOMERID = '" + customerId + "'";
				int insertcount = ifr.saveDataInDB(queryDelete);
				Log.consoleLog(ifr,
						"CustomerAccountSummary:updateCustomerAccountSummary->Rrows deleted==>" + insertcount);
				updateCustomerDetails(ifr, josResponse, mobileNumer, productType);
			}
		} catch (Exception e) {
			Log.consoleLog(ifr, "CustomerAccountSummary:updateCustomerAccountSummary->Exception:" + e.getMessage());
		}
		return "";
	}*/

	public String getCustomerKycDetails(IFormReference ifr, HashMap<String, String> map) {

		Log.consoleLog(ifr, "#getCustomerAccountParams_CB");

		JSONObject jsonValues = new JSONObject();

		String apiName = "CustomerAccountSummary";
		String serviceName = "CBS_" + apiName;
		Log.consoleLog(ifr, "apiName==>" + apiName + " || " + "serviceName==>" + serviceName);
		String errorCode = "";
		String errorMessage = "";
		String customerId = "";
		String mobileNo = "";

		try {
			WDGeneralData Data = ifr.getObjGeneralData();
			String ProcessInstanceId = Data.getM_strProcessInstanceId();
			Log.consoleLog(ifr, "ProcessInstanceId==>" + ProcessInstanceId);

			customerId = map.get("CustomerId");
			mobileNo = map.get("MobileNumber");

			if (map.containsKey("MobileNumber")) {
				mobileNo = map.get("MobileNumber");
				if (!mobileNo.equalsIgnoreCase("")) {
					if(mobileNo.length() == 10) {
						mobileNo = "91" + mobileNo;
					}
				}
			}

			Date currentDate = new Date();
			SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyHHmmssSSS");
			String formattedDate = dateFormat.format(currentDate);

//            String BankCode = pcm.getConstantValue(ifr, "CBSACCSUM", "BANKCODE");
			String Channel = pcm.getConstantValue(ifr, "CBSACCSUM", "CHANNEL");
//            String UserId = pcm.getConstantValue(ifr, "CBSACCSUM", "USERID");
//            String tBranch = pcm.getConstantValue(ifr, "CBSAD360V2", "BCODE");
			String checkerId = cm.getConstantValue(ifr, "CBDLP", "SC_USERID");

			// code modified by prakash.k 24-05-2024 for costant value from CBDLP
			String BankCode = pcm.getConstantValue(ifr, "CBDLP", "BANKCODE");
			// String Channel = pcm.getConstantValue(ifr, "CBDLP", "CHANNEL");
			String UserId = pcm.getConstantValue(ifr, "CBDLP", "CBSUSER");
			// String tBranch = pcm.getConstantValue(ifr, "CBDLP", "TBRANCH");
			String tBranch = GetHomeBranchCode(ifr, ProcessInstanceId, "KCC");
			if (tBranch.length() < 5) {
				tBranch = String.format("%05d", Integer.parseInt(tBranch));
			}

			String request = "{\n" + "    \"input\": {\n" + "        \"SessionContext\": {\n"
					+ "            \"SupervisorContext\": {\n" + "                \"PrimaryPassword\": \"\",\n"
					+ "                \"UserId\":  \"" + checkerId + "\",\n" + "            },\n"
					+ "            \"BankCode\": \"" + BankCode + "\",\n" + "            \"Channel\": \"" + Channel
					+ "\",\n" + "            \"ExternalBatchNumber\": \"\",\n"
					+ "            \"ExternalReferenceNo\": \"" + formattedDate + "\",\n"
					+ "            \"ExternalSystemAuditTrailNumber\": \"\",\n"
					+ "            \"LocalDateTimeText\": \"\",\n" + "            \"OriginalReferenceNo\": \"\",\n"
					+ "            \"OverridenWarnings\": \"\",\n" + "            \"PostingDateText\": \"\",\n"
					+ "            \"ServiceCode\": \"\",\n" + "            \"SessionTicket\": \"\",\n"
					+ "            \"TransactionBranch\": \"0100\",\n" + "            \"UserId\": \""
					+ UserId + "\",\n" + "            \"UserReferenceNumber\": \"\",\n"
					+ "            \"ValueDateText\": \"\"\n" + "        },\n" + "        \"ExtUniqueRefId\": \""
					+ formattedDate + "\",\n" + "        \"CustomerId\": \"" + customerId + "\",\n"
					+ "        \"MobileNo\":\"" + mobileNo + "\",\n" + "        \"AccountNumber\": \"\",\n"
					+ "        \"DebitCard\":\"\",\n" + "        \"PanNo\": \"\",\n" + "        \"AadhaarNo\" : \"\",\n"
					+ "        \"PassportNo\": \"\"\n" + "    }\n" + "}";

			Log.consoleLog(ifr, "Request====>" + request);
			String response = cm.getWebServiceResponse(ifr, apiName, request);
			Log.consoleLog(ifr, "Response===>" + response);

//            HashMap<String, String> requestHeader = new HashMap<>();
//            String Response = cf.CallWebService(ifr, "customerAccountSummary", Request, "", requestHeader);
//            Log.consoleLog(ifr, "Response===>" + Response);
			if (!response.equalsIgnoreCase("{}")) {

				JSONParser parser = new JSONParser();
				JSONObject OutputJSON = (JSONObject) parser.parse(response);
				JSONObject resultObj = new JSONObject(OutputJSON);

				String body = resultObj.get("body").toString();
				JSONObject bodyJSON = (JSONObject) parser.parse(body);
				JSONObject bodyObj = new JSONObject(bodyJSON);

				String CheckError = cm.GetAPIErrorResponse(ifr, ProcessInstanceId, bodyObj);

				if (CheckError.equalsIgnoreCase("true")) {
					String CustomerAccountSummaryResponse = bodyObj.get("CustomerAccountSummaryResponse").toString();
					JSONObject CustomerAccountSummaryResponseJSON = (JSONObject) parser
							.parse(CustomerAccountSummaryResponse);
					JSONObject CustomerAccountSummaryResponseJSONObj = new JSONObject(
							CustomerAccountSummaryResponseJSON);
					String CustomerID = CustomerAccountSummaryResponseJSONObj.get("CustomerID").toString();
					String aadharNo = CustomerAccountSummaryResponseJSONObj.get("AadharNo").toString();
					// Added by Subham on 15/07/24 for implementing AADHAR Vault

					String aadharVaultReq = pcm.getConstantValue(ifr, "CBSVAULT", "REQUIRED");

					String customerType = CustomerAccountSummaryResponseJSONObj.get("CustomerCategory").toString();
					String partyType = ifr.getValue("CTRID_PD_PARTYTYPE").toString();
					Log.consoleLog(ifr, "partyType===>" + partyType);
					// if(!customerType.equalsIgnoreCase("SELF HELP GROUP") ||
					// !customerType.equalsIgnoreCase("SHG")) {
					if (partyType.equalsIgnoreCase("M")) {
						Log.consoleLog(ifr, "aadharVaultReq===>" + aadharVaultReq);
						if (aadharVaultReq.equalsIgnoreCase("YES")) {
							String aadharRefNo = aadharNo;
							// AadharVault objAV = new AadharVault();
							aadharNo = getDataByReferenceKey(ifr, aadharRefNo);
							// return aadharNo;
						} else {
							// return aadharNo;
						}

					} else {
						aadharNo = "";
					}

					String panNumber = CustomerAccountSummaryResponseJSONObj.get("PanNumber").toString();
					String NRI = CustomerAccountSummaryResponseJSONObj.get("NRI").toString();
					String Staff = CustomerAccountSummaryResponseJSONObj.get("Staff").toString();
					String DateofBirth = CustomerAccountSummaryResponseJSONObj.get("DateOfBirth").toString();
					String PermZip = CustomerAccountSummaryResponseJSONObj.get("PermZip").toString();
					String PermState = CustomerAccountSummaryResponseJSONObj.get("PermState").toString();

					Log.consoleLog(ifr, "aadharNo====>" + aadharNo);
					Log.consoleLog(ifr, "panNumber===>" + panNumber);
					Log.consoleLog(ifr, "NRI=========>" + NRI);
					Log.consoleLog(ifr, "Staff=======>" + Staff);
					Log.consoleLog(ifr, "DateofBirth=>" + DateofBirth);
					Log.consoleLog(ifr, "PermState===>" + PermState);

//					String CASADetailsDTO = CustomerAccountSummaryResponseJSONObj.get("CASADetailsDTO").toString();
//					Log.consoleLog(ifr, "CASADetailsDTO==>" + CASADetailsDTO);
//
//					JSONArray CASADetailsDTOJSONJSON = (JSONArray) parser.parse(CASADetailsDTO);
//					Log.consoleLog(ifr, "CASADetailsDTOJSONJSON.size()==>" + CASADetailsDTOJSONJSON.size());
//					String productCode = "";
//					for (int i = 0; i < CASADetailsDTOJSONJSON.size(); i++) {
//						if (!productCode.equalsIgnoreCase("")) {
//							productCode = productCode + ",";
//						}
//						Log.consoleLog(ifr, "CASADetailsDTOResponseObj==>" + CASADetailsDTOJSONJSON.get(i));
//						String InputString = CASADetailsDTOJSONJSON.get(i).toString();
//						JSONObject InputStringResponseJSON = (JSONObject) parser.parse(InputString);
//						JSONObject InputStringResponseJSONJSONObj = new JSONObject(InputStringResponseJSON);
//						JSONObject AtrresultObj = new JSONObject(InputStringResponseJSONJSONObj);
//						productCode = productCode + AtrresultObj.get("productCode").toString();
//						Log.consoleLog(ifr, "productCode===>" + productCode);
//					}

					jsonValues.put("AadharNo", aadharNo);
					jsonValues.put("PanNumber", panNumber);
					jsonValues.put("NRI", NRI);
					jsonValues.put("Staff", Staff);
					jsonValues.put("PermZip", PermZip);
					// jsonValues.put("DateofBirth", DOB);
					jsonValues.put("PermState", PermState);

					Log.consoleLog(ifr, "Entered into Return Balue..." + jsonValues.toString());

				} else {

					String[] ErrorData = CheckError.split("#");
					errorCode = ErrorData[0];
					errorMessage = ErrorData[1];
				}

			} else {
				response = "No response from the server.";
				errorMessage = "FAIL";
			}

			String apiStatus = "";
			if (errorMessage.equalsIgnoreCase("")) {
				apiStatus = RLOS_Constants.SUCCESS;
			} else {
				apiStatus = "FAIL";
			}

			// ===================================================================
			Log.consoleLog(ifr, "captureRequestResponse Calling...");
			cm.captureRequestResponse(ifr, ProcessInstanceId, serviceName, request, response, errorCode, errorMessage,
					apiStatus, mobileNo, "");
			Log.consoleLog(ifr, "captureRequestResponse Ended....");
			// ===================================================================

			if (apiStatus.equalsIgnoreCase("FAIL")) {
				return RLOS_Constants.ERROR+"@@"+errorMessage;
			} else {
				return jsonValues.toString();
			}

		} catch (Exception e) {
			Log.consoleLog(ifr, "Exception:" + e);
		}
		return RLOS_Constants.ERROR+"@@"+errorMessage;  //error change
	}

	public String getCustomerAccountSummary(IFormReference ifr, HashMap<String, String> mapCustDetails,AcceleratorConstants acs,String AppType) {

		Log.consoleLog(ifr, "CustomerAccountSummary:getCustomerAccountSummary->Start");
		String strCustomerId = "";
		String strAccountNumber = "";
		String strPANNumber = "";
		String strAadharnNumber = "";
		String strMobileNumber = "";
		String prodName=ifr.getValue("PRO_APP_PL_PRD_CATE").toString();
		String productName="";
		if(prodName.equalsIgnoreCase("001")) {
			productName="KCC";
		}else if(prodName.equalsIgnoreCase("003")) {
			productName="SHG";
		}
		//String AppType = ifr.getValue("CTRID_PD_PARTYTYPE").toString();
		JSONObject jsonValues = new JSONObject();

		String apiName = "CustomerAccountSummary";
		String serviceName = "CBS_" + apiName;
		Log.consoleLog(ifr, "apiName==>" + apiName + " || " + "serviceName==>" + serviceName);
		String errorCode = "";
		String errorMessage = "";
		String request = "";
		String response = "";
		String apiStatus = "";
		String ProcessInstanceId = "";
		String fullName = "";
		try {
			ProcessInstanceId = ifr.getObjGeneralData().getM_strProcessInstanceId();
			Log.consoleLog(ifr, "ProcessInstanceId==>" + ProcessInstanceId);

			String MobNum = "";
			// Modified Rajaganapthy on 03/06/2024 to handel mobile with country code from
			// Backoffice perspective.
			if (mapCustDetails.containsKey("MobileNumber")) {
				MobNum = mapCustDetails.get("MobileNumber");
				if (!MobNum.equalsIgnoreCase("")) {
					if(MobNum.length() == 10) {
						MobNum = "91" + MobNum;
					}
				}
			}
			Log.consoleLog(ifr, "CustomerAccountSummary:getCustomerAccountSummary->MobileNumber:" + MobNum);

			if (mapCustDetails.containsKey("Customer ID")) {
				strCustomerId = mapCustDetails.get("Customer ID");
			} else if (mapCustDetails.containsKey("Account Number") || mapCustDetails.containsKey("AccountNumber")) {
				strAccountNumber = mapCustDetails.get("Account Number");
				//apiName = "CustomerAccountSummaryB";
			} else if (mapCustDetails.containsKey("PAN")) {
				strPANNumber = mapCustDetails.get("PAN");
			} else if (mapCustDetails.containsKey("Aadhaar")) {
				strAadharnNumber = AadharVault.getDataByUid(ifr,mapCustDetails.get("Aadhaar"));
				//Added By Kishore for KCC Phase 2- To Call Aadhar Vault API
				if(strAadharnNumber.equalsIgnoreCase(RLOS_Constants.ERROR)) {
					errorMessage="AadharData Not Available in the Vault";
					return RLOS_Constants.ERROR + "@@" + errorMessage;
				}
			}

			Log.consoleLog(ifr, "Accountnumber=====>" + strAccountNumber);
			Log.consoleLog(ifr, "PANNumber=========>" + strPANNumber);
			Log.consoleLog(ifr, "CustomerId========>" + strCustomerId);
			Log.consoleLog(ifr, "Aadhar============>" + strAadharnNumber);

			if ((strAadharnNumber.equalsIgnoreCase("")) || (strAadharnNumber.equalsIgnoreCase("null"))
					|| (strAadharnNumber == null)) {

				strAadharnNumber = "";

			}
			Date currentDate = new Date();
			SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyHHmmssSSS");
			String formattedDate = dateFormat.format(currentDate);

			Log.consoleLog(ifr, "post date");
			String Channel = pcm.getConstantValue(ifr, "CBSACCSUM", "CHANNEL");
			// code modified by prakash.k 24-05-2024 for costant value from CBDLP
			String BankCode = pcm.getConstantValue(ifr, "CBDLP", "BANKCODE");
			// String Channel = pcm.getConstantValue(ifr, "CBDLP", "CHANNEL");
			String UserId = pcm.getConstantValue(ifr, "CBDLP", "CBSUSER");
			String TBranch = pcm.getConstantValue(ifr, "CBDLP", "TBRANCH");
			String APIStatusSend = "";

			request = "{\n" + "    \"input\": {\n" + "        \"SessionContext\": {\n"
					+ "            \"SupervisorContext\": {\n" + "                \"PrimaryPassword\": \"\",\n"
					+ "                \"UserId\": \"\"\n" + "            },\n" + "            \"BankCode\": \""
					+ BankCode + "\",\n" + "            \"Channel\": \"" + Channel + "\",\n"
					+ "            \"ExternalBatchNumber\": \"\",\n" + "            \"ExternalReferenceNo\": \""
					+ formattedDate + "\",\n" + "            \"ExternalSystemAuditTrailNumber\": \"\",\n"
					+ "            \"LocalDateTimeText\": \"\",\n" + "            \"OriginalReferenceNo\": \"\",\n"
					+ "            \"OverridenWarnings\": \"\",\n" + "            \"PostingDateText\": \"\",\n"
					+ "            \"ServiceCode\": \"\",\n" + "            \"SessionTicket\": \"\",\n"
					+ "            \"TransactionBranch\": \"" + TBranch + "\",\n" + "            \"UserId\": \""
					+ UserId + "\",\n" + "            \"UserReferenceNumber\": \"\",\n"
					+ "            \"ValueDateText\": \"\"\n" + "        },\n" + "        \"ExtUniqueRefId\": \""
					+ formattedDate + "\",\n" + "        \"CustomerId\": \"" + strCustomerId + "\",\n"
					+ "        \"MobileNo\":\"" + MobNum + "\",\n" + "        \"AccountNumber\": \"" + strAccountNumber
					+ "\",\n" + "        \"DebitCard\": \"\",\n" + "        \"PanNo\": \"" + strPANNumber + "\",\n"
					+ "        \"AadhaarNo\": \"" + strAadharnNumber + "\",\n" + "        \"PassportNo\": \"\"\n"
					+ "    }\n" + "}";

			response = cm.getWebServiceResponse(ifr, apiName, request);
			Log.consoleLog(ifr, "Response===>" + response);

			if (!response.equalsIgnoreCase("{}")) {
				String CustomerID = "";
				JSONParser parser = new JSONParser();
				JSONObject OutputJSON = (JSONObject) parser.parse(response);
				JSONObject resultObj = new JSONObject(OutputJSON);

				String body = resultObj.get("body").toString();
				JSONObject bodyJSON = (JSONObject) parser.parse(body);
				JSONObject bodyObj = new JSONObject(bodyJSON);

				String CheckError = cm.GetAPIErrorResponse(ifr, ProcessInstanceId, bodyObj);

				// Added by Prakash on 15/06/2024 to customer not exist case
				if (CheckError.equalsIgnoreCase("No data exists for this customer")) {
					Log.consoleLog(ifr, "Handle==> NTB CASE" + CheckError);
					// modified by subham on 30-07-2024 changed from apiStatus to MobileNumber to
					// avoid null pointer
					jsonValues.put("MobileNumber", "");
					acs.fetchAppMap.put("", "");
					jsonValues.put("CustomerFlag", "N");
//					Log.consoleLog(ifr, "captureRequestResponse Calling...");
//					cm.captureRequestResponse(ifr, ProcessInstanceId, serviceName, request, response, errorCode,
//							errorMessage, "SUCCESS", strMobileNumber, "");
//					Log.consoleLog(ifr, "captureRequestResponse Ended....");
					return RLOS_Constants.ERROR + "@@" + CheckError;
				}

				if (CheckError.equalsIgnoreCase("true")) {
					String responseCAS = bodyObj.get("CustomerAccountSummaryResponse").toString();
					JSONObject ojbJsonCAS = (JSONObject) parser.parse(responseCAS);
					JSONObject objJSONCSR = new JSONObject(ojbJsonCAS);

					CustomerID = String.valueOf(objJSONCSR.get("CustomerID"));
					String accountIdString = String.valueOf(objJSONCSR.get("DefaultAccountNumber"));
					Log.consoleLog(ifr, "accountIdString : " + accountIdString);
					Log.consoleLog(ifr, "CustomerID==>" + CustomerID);
					String currentStatus = "";
					String branchDtls = "";
					String emailID = String.valueOf(objJSONCSR.get("EmailID"));
					String homeBranch = String.valueOf(objJSONCSR.get("HomeBranch"));
					String branchCode = "";
					try {
						if (homeBranch.contains("-")) {
							String[] BRSet = homeBranch.split("-");
							branchCode = BRSet[0];
						}
					} catch (Exception e) {
						Log.consoleLog(ifr, "Exception/Parsing BranchCode==>" + e);
					}
					String permAddress1 = String.valueOf(objJSONCSR.get("PermAddress1"));
					String permAddress2 = String.valueOf(objJSONCSR.get("PermAddress2"));
					String permAddress3 = String.valueOf(objJSONCSR.get("PermAddress3"));
					String dateOfBirth = String.valueOf(objJSONCSR.get("DateOfBirth"));
					String servicingBranch = String.valueOf(objJSONCSR.get("ServicingBranch"));
					String mailCity = String.valueOf(objJSONCSR.get("MailCity"));
					String phoneNumberOffice = String.valueOf(objJSONCSR.get("PhoneNumberOffice"));
					String aadharNo = String.valueOf(objJSONCSR.get("AadharNo"));
					
					Log.consoleLog(ifr, "AadhaarNumber=>" + aadharNo);
					String AadhaarExist="";
					if (!aadharNo.equalsIgnoreCase("")) {
						AadhaarExist = "Yes";
					} else {
						AadhaarExist = "No";
					}
					// Added by Subham on 12-07-2024 for Aadhar Vault

					// Commented by Kishore - For Do not call Aadhar Vault response from This API
					// Start
					/*
					 * String aadharVaultReq = pcm.getConstantValue(ifr, "CBSVAULT", "REQUIRED");
					 * 
					 * Log.consoleLog(ifr, "aadharVaultReq===>" + aadharVaultReq); //String
					 * customerType=CustomerAccountSummaryResponseJSONObj.get("CustomerCategory").
					 * toString(); String partyType=ifr.getValue("CTRID_PD_PARTYTYPE").toString();
					 * Log.consoleLog(ifr, "partyType===>" + partyType); //
					 * if(!customerType.equalsIgnoreCase("SELF HELP GROUP") ||
					 * !customerType.equalsIgnoreCase("SHG")) { if(partyType.equalsIgnoreCase("M"))
					 * { Log.consoleLog(ifr, "aadharVaultReq===>" + aadharVaultReq); if
					 * (aadharVaultReq.equalsIgnoreCase("YES")) { String aadharRefNo = aadharNo; //
					 * AadharVault objAV = new AadharVault(); aadharNo = getDataByReferenceKey(ifr,
					 * aadharRefNo); // return aadharNo; } else { // return aadharNo; }
					 * 
					 * }else { aadharNo=""; }
					 */
					// End
					String CustomerFirstName = String.valueOf(objJSONCSR.get("CustomerFirstName"));
					String customerMiddleName = String.valueOf(objJSONCSR.get("CustomerMiddleName"));
					String customerLastName = String.valueOf(objJSONCSR.get("CustomerLastName"));
					if(CustomerFirstName.contains("'")) {
						Log.consoleLog(ifr,"inside CustomerFirstName");
						CustomerFirstName=CustomerFirstName.replaceAll("'", "''");
					}
					if(customerMiddleName.contains("'")) {
						customerMiddleName=customerMiddleName.replaceAll("'", "''");
					}
					if(customerLastName.contains("'")) {
						customerLastName=customerLastName.replaceAll("'", "''");
					}
					fullName = CustomerFirstName + " " + customerMiddleName + " " + customerLastName;
					Log.consoleLog(ifr,"fullName :: "+fullName);
					String customerSex = String.valueOf(objJSONCSR.get("CustomerSex"));
					String maritalStatus = String.valueOf(objJSONCSR.get("MaritalStatus"));
					if (customerSex.equalsIgnoreCase("MALE")) {
						customerSex = "M";
					} else if (customerSex.equalsIgnoreCase("FEMALE")) {
						customerSex = "F";
					} else {
						customerSex = "T";
					}
					// ac.fetchAppMap.put("GENDER_CODE", customerSex);
					if (maritalStatus.equalsIgnoreCase("Married")) {
						maritalStatus = "M";
					} else if (maritalStatus.equalsIgnoreCase("Single")
							|| maritalStatus.equalsIgnoreCase("Unmarried")) {
						maritalStatus = "S";
					} else {
						maritalStatus = "T";
					}
					String landlineNumber = String.valueOf(objJSONCSR.get("PhoneNumber"));
					String emailAddress = String.valueOf(objJSONCSR.get("EmailID"));
					String permenanetState = String.valueOf(objJSONCSR.get("PermState"));
					String permanentCity = String.valueOf(objJSONCSR.get("PermCity"));
					String permanentCountry = String.valueOf(objJSONCSR.get("PermCountry"));
					String permanentZip = String.valueOf(objJSONCSR.get("PermZip"));
					String NRI = String.valueOf(objJSONCSR.get("NRI"));
					String staff = String.valueOf(objJSONCSR.get("Staff"));
					String defaultAccountNo = String.valueOf(objJSONCSR.get("DefaultAccountNumber"));
					String panNumber = String.valueOf(objJSONCSR.get("PanNumber"));
					String mailState = String.valueOf(objJSONCSR.get("MailState"));
					String mailZip = String.valueOf(objJSONCSR.get("MailZip"));

					String date_of_formation = String.valueOf(objJSONCSR.get("DateofIncorporation"));
					String date_of_formation2 = String.valueOf(objJSONCSR.get("DateofIncorporation"));

					if (date_of_formation == null || date_of_formation.trim().isEmpty()) {
						date_of_formation = "0";
						Log.consoleLog(ifr, "date_of_formation:::" + date_of_formation);
					} else {
						DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

						try {
							Log.consoleLog(ifr, "Inside Try Dateee::::::");
							// Parse the date string to LocalDate
							LocalDate parsedDate = LocalDate.parse(date_of_formation, formatter);
							Log.consoleLog(ifr, "parsedDate:::" + parsedDate);
							// Get today's date
							LocalDate today = LocalDate.now();

							// Calculate the period between the two dates
							Period period = Period.between(parsedDate, today);

							// Calculate total months
							int totalMonths = period.getYears() * 12 + period.getMonths();

							// Print the result
							Log.consoleLog(ifr,
									"The number of months between the given date and today is: " + totalMonths);
							date_of_formation = String.valueOf(totalMonths);
						} catch (DateTimeParseException e) {
							Log.consoleLog(ifr, "Invalid date format: " + e.getMessage());
						}
					}
					Log.consoleLog(ifr, "The number of months between the given date and today is date_of_formation: "
							+ date_of_formation);
					/*
					 * DOOR_FLATNO_BUILDING_SOCEITY =
					 * ac.fetchAppMap.get("DOOR_FLATNO_BUILDING_SOCEITY"); STREET_ROADNAME_BLOCK =
					 * ac.fetchAppMap.get("STREET_ROADNAME_BLOCK"); LOCALITY_VILLAGE_TEHSIL =
					 * ac.fetchAppMap.get("LOCALITY_VILLAGE_TEHSIL"); DISTRICT_CODE =
					 * ac.fetchAppMap.get("DISTRICT_CODE"); SUB_DISTRICT_CODE =
					 * ac.fetchAppMap.get("SUB_DISTRICT_CODE"); VILLAGE_CODE =
					 * ac.fetchAppMap.get("VILLAGE_CODE"); PIN_CODE =
					 * ac.fetchAppMap.get("PIN_CODE"); CITY_CODE = ac.fetchAppMap.get("CITY_CODE");
					 * 
					 * //BasicInfo TITLE_CODE = ac.fetchAppMap.get("TITLE_CODE"); FIRST_NAME =
					 * ac.fetchAppMap.get("FIRST_NAME"); MIDDLE_NAME =
					 * ac.fetchAppMap.get("MIDDLE_NAME"); LAST_NAME =
					 * ac.fetchAppMap.get("LAST_NAME"); //FULL_Name =
					 * ac.fetchAppMap.get("FIRST_NAME") + " " + ac.fetchAppMap.get("MIDDLE_NAME") +
					 * " " + ac.fetchAppMap.get("LAST_NAME"); FATHERS_GUARDIAN_SPOUSE_NAME =
					 * ac.fetchAppMap.get("FATHERS_GUARDIAN_SPOUSE_NAME"); MOTHERS_MAIDEN_NAME =
					 * ac.fetchAppMap.get("MOTHERS_MAIDEN_NAME"); DATE_OF_BIRTH =
					 * ac.fetchAppMap.get("DATE_OF_BIRTH"); GENDER_CODE =
					 * ac.fetchAppMap.get("GENDER_CODE"); NATIONALITY = "IN"; // Static value
					 * RELATIVE_CODE = ac.fetchAppMap.get("RELATIVE_CODE"); RESIDENT_STATUS =
					 * ac.fetchAppMap.get("RESIDENT_STATUS"); MARITAL_STATUS =
					 * ac.fetchAppMap.get("MARITAL_STATUS"); CUSTOMER_TYPE =
					 * ac.fetchAppMap.get("CUSTOMER_TYPE"); INCOME_TAX_PAN =
					 * ac.fetchAppMap.get("INCOME_TAX_PAN"); // AGE = "28"; // Static value
					 * MOBILE_NUMBER = ac.fetchAppMap.get("MOBILE_NUMBER"); OCCUPANCY =
					 * ac.fetchAppMap.get("OCCUPANCY");
					 */

					if ((!landlineNumber.equalsIgnoreCase("")) && (!landlineNumber.equalsIgnoreCase("null"))
							&& (landlineNumber.length() > 10)) {
						landlineNumber = landlineNumber.substring(0, 9);
					}

					String phoneNumber = String.valueOf(objJSONCSR.get("PhoneNumber"));
					String mobileNumber = String.valueOf(objJSONCSR.get("MobileNumber"));
					strMobileNumber = mobileNumber;
					String mailAddress1 = String.valueOf(objJSONCSR.get("MailAddress1"));
					String mailAddress2 = String.valueOf(objJSONCSR.get("MailAddress2"));
					String mailAddress3 = String.valueOf(objJSONCSR.get("MailAddress3"));
					String MailCountry = String.valueOf(objJSONCSR.get("MailCountry"));
					String fatherName = String.valueOf(objJSONCSR.get("FatherName"));
					String productCodeRes = String.valueOf(objJSONCSR.get("productCode"));
					Log.consoleLog(ifr, "productCodeRes from Response==>" + productCodeRes);
					if(fatherName.contains("'")) {
						fatherName=fatherName.replaceAll("'", "''");
					}
					String title = "";
					Log.consoleLog(ifr, "CustomerID bRK1==>" + CustomerID);

					if (customerSex.equalsIgnoreCase("MALE") || customerSex.equalsIgnoreCase("M")) {
						title = "1";

					} else if (customerSex.equalsIgnoreCase("FEMALE") || customerSex.equalsIgnoreCase("F")) {
						title = "2";
					} else {//added by durkesh
						title = "3";
					}
					String AccountId = "";
					// String CASADetailsDTO = String.valueOf(objJSONCSR.get("CASADetailsDTO"));
					// String LoanDetailsDTO = String.valueOf(objJSONCSR.get("LoanDetailsDTO"));
					// Log.consoleLog(ifr, "CASADetailsDTO==>" + CASADetailsDTO);
					// Log.consoleLog(ifr, "CASADetailsDTO==>" + LoanDetailsDTO);
					String productCode = "";
					// Commented By Kishore -For Prod Issue- That Maybe CASADetailsDTO wont Come in
					// the Response
					/*
					 * if (strAccountNumber.equalsIgnoreCase("") ||
					 * strAccountNumber.equalsIgnoreCase(null)) { JSONArray CASADetailsDTOJSONJSON =
					 * (JSONArray) parser.parse(CASADetailsDTO);
					 * 
					 * for (int i = 0; i < CASADetailsDTOJSONJSON.size(); i++) {
					 * 
					 * if (!productCode.equalsIgnoreCase("")) { productCode = productCode + ","; }
					 * 
					 * Log.consoleLog(ifr, "CASADetailsDTOResponseObj==>" +
					 * CASADetailsDTOJSONJSON.get(i)); String InputString =
					 * CASADetailsDTOJSONJSON.get(i).toString(); JSONObject InputStringResponseJSON
					 * = (JSONObject) parser.parse(InputString); JSONObject
					 * InputStringResponseJSONJSONObj = new JSONObject(InputStringResponseJSON);
					 * JSONObject AtrresultObj = new JSONObject(InputStringResponseJSONJSONObj);
					 * productCode = productCode + AtrresultObj.get("productCode").toString();
					 * Log.consoleLog(ifr, "productCode===>" + productCode);
					 * 
					 * if
					 * (AtrresultObj.get("AccountId").toString().equalsIgnoreCase(strAccountNumber))
					 * { Log.consoleLog(ifr, "AccountId===>" + AccountId); AccountId =
					 * AtrresultObj.get("AccountId").toString(); } }
					 * jsonValues.put("CASADetailsDTO", CASADetailsDTOJSONJSON); Log.consoleLog(ifr,
					 * "testing23 UDAY:::"); Log.consoleLog(ifr, "CASADetailsArray==>" +
					 * CASADetailsDTOJSONJSON); Log.consoleLog(ifr, "testing23:::");
					 * System.out.println("Hello Newgen 1"); JSONArray LoanDetailsDTOJSONJSON =
					 * (JSONArray) parser.parse(LoanDetailsDTO); jsonValues.put("LoanDetailsDTO",
					 * LoanDetailsDTOJSONJSON); Log.consoleLog(ifr, "testing11:::");
					 * 
					 * }
					 */
					// End -KP
					int AGEofbro=0;
					try {
						DateFormat originalFormat = new SimpleDateFormat("dd-MM-yyyy");// "19-08-1992",
						DateFormat targetFormat = new SimpleDateFormat("dd/MM/yyyy");
						Date date = originalFormat.parse(dateOfBirth);
						dateOfBirth = targetFormat.format(date);
						Log.consoleLog(ifr, "DOB==>" + dateOfBirth);
						// ifr.setValue("QL_ALDRI_BASIC_INFO_DOB", DOB);
					} catch (Exception e) {
						Log.consoleLog(ifr, "DateParsing==>" + e.getLocalizedMessage());
					}
					try {
						Log.consoleLog(ifr, "DOB==>" + dateOfBirth);// 19/08/2009
						DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
						Log.consoleLog(ifr, "Inside Try Dateee::::::");
						LocalDate parsedDate = LocalDate.parse(dateOfBirth, formatter);
						Log.consoleLog(ifr, "parsedDate:::" + parsedDate);
						LocalDate today = LocalDate.now();

						Period period = Period.between(parsedDate, today);
						// Calculate total months
						int totalMonths = period.getYears() * 12 + period.getMonths();
						// Print the result
						 AGEofbro= period.getYears();
						Log.consoleLog(ifr, "AGEofbro: " + AGEofbro);
								Log.consoleLog(ifr, "The number of months between the given date and today is: " + totalMonths);

						if (totalMonths < 216) {
							Log.consoleLog(ifr, "Minor Account");
							errorMessage = "Minor Account";
							return RLOS_Constants.ERROR + "@@" + errorMessage;
						}
						// ifr.setValue("QL_ALDRI_BASIC_INFO_DOB", DOB);
					} catch (Exception e) {
						Log.consoleLog(ifr, "Month Parsing For Age==>" + e.getLocalizedMessage());
					}
					
					String ProductCode="";
					String ProposalType="";
					String prodTypeQuery = "SELECT PRODUCT_CATEGORY,PROPOSAL_TYPE FROM ALOS_L_PROPOSED_LOAN WHERE WI_NAME='"+ProcessInstanceId+"'";
					Log.consoleLog(ifr, "prodTypeQuery::" + prodTypeQuery);
			        List<List<String>>  prodTypeQueryRes = ifr.getDataFromDB(prodTypeQuery);
					Log.consoleLog(ifr, "prodTypeQueryRes:" + prodTypeQueryRes);
					if(prodTypeQueryRes.size()>0) {
						ProductCode = prodTypeQueryRes.get(0).get(0);
						ProposalType = prodTypeQueryRes.get(0).get(1);
						
					}
					Log.consoleLog(ifr, "ProductCode:" + ProductCode);
					Log.consoleLog(ifr, "ProposalType:" + ProposalType);
					if(ProductCode.equalsIgnoreCase("003")&&(ProposalType.equalsIgnoreCase("Renewal"))) {
						 if(!productCodeRes.equalsIgnoreCase("225")&& !(productCodeRes.equalsIgnoreCase("228"))){
							 return RLOS_Constants.ERROR+"@@"+(productCodeRes + " ProductCode is not allowed"); 
						 }
						
					}
					if(ProductCode.equalsIgnoreCase("001")) {
					JSONObject message = new JSONObject();
                    String namePattern = ConfProperty.getCommonPropertyValue("NamePattern");
                    String add1Pattern = ConfProperty.getCommonPropertyValue("ADD1PATTERN");
                    String add2Pattern = ConfProperty.getCommonPropertyValue("ADD2PATTERN");
                    String add3Pattern = ConfProperty.getCommonPropertyValue("ADD3PATTERN");
                    Log.consoleLog(ifr, "#Result pattern===>" + namePattern);
                    Log.consoleLog(ifr, "#Result add1Pattern===>" + add1Pattern);
                    Log.consoleLog(ifr, "#Result add2Pattern===>" + add2Pattern);
                    Log.consoleLog(ifr, "#Result add3Pattern===>" + add3Pattern);
                    if (CustomerFirstName.length() < 2) {
                        Log.consoleLog(ifr, "#firstName===>lenghth" + CustomerFirstName);
                        //message.put("showMessage", cf.showMessage(ifr, "", "error", (CustomerFirstName + " : Name is less than 1 character. Kindly update the CBS")));
                        return RLOS_Constants.ERROR+"@@"+(CustomerFirstName + " : FirstName is less than 1 character. Kindly update in the CBS");
                    }
                    if (!Pattern.matches(namePattern, CustomerFirstName)) {
                        Log.consoleLog(ifr, "#firstName===>" + CustomerFirstName);
                        //message.put("showMessage", cf.showMessage(ifr, "", "error", (CustomerFirstName + " : Name contains invalid special characters. Kindly update the CBS")));
                        return RLOS_Constants.ERROR+"@@"+(CustomerFirstName + " FirstName contains invalid special characters. Kindly update in the CBS");
                    }
                    if (customerLastName.equalsIgnoreCase("") || customerLastName.equalsIgnoreCase(null)) {
                       Log.consoleLog(ifr, "#customerLastName===>lenghth" + customerLastName);
                       //message.put("showMessage", cf.showMessage(ifr, "", "error", (customerLastName + " : Last Name is Mandatory. Kindly update the CBS")));
                       return RLOS_Constants.ERROR+"@@"+(customerLastName + " : customerLastName is mandatory. Kindly update the CBS");
                    }
                    /*if (fatherName.length() < 2) {
                        Log.consoleLog(ifr, "#fatherName===>lenghth" + fatherName);
                        //message.put("showMessage", cf.showMessage(ifr, "", "error", (fatherName + " : Father Name is less than 1 character. Kindly update the CBS")));
                        return RLOS_Constants.ERROR+"@@"+(fatherName + " Father Name is less than 1 character. Kindly update the CBS");
                    }*/
                    if (dateOfBirth.equalsIgnoreCase("") || dateOfBirth.equalsIgnoreCase(null)) {
                        Log.consoleLog(ifr, "#dateOfBirth===>lenghth" + dateOfBirth);
                        //message.put("showMessage", cf.showMessage(ifr, "", "error", (dateOfBirth + " : DOB is Mandatory. Kindly update the CBS")));
                        return RLOS_Constants.ERROR+"@@"+(dateOfBirth + "  DOB is Mandatory. Kindly update the CBS");
                    }

                    /*if (permAddress1.length() < 4) {
                        Log.consoleLog(ifr, "#permAddress1===>lenghth" + permAddress1);
                        //message.put("showMessage", cf.showMessage(ifr, "", "error", (permAddress1 + " : Permanent address line 1 is less than 3 character. Kindly update the CBS")));
                        return RLOS_Constants.ERROR+"@@"+(permAddress1 + "  Permanent address line 1 is less than 3 character. Kindly update the CBS");
                    }
                    if (permAddress2.length() < 4) {
                        Log.consoleLog(ifr, "#permAddress2===>lenghth" + permAddress2);
                        //message.put("showMessage", cf.showMessage(ifr, "", "error", (permAddress2 + " : Permanent address line 2 is less than 3 character. Kindly update the CBS")));
                        return RLOS_Constants.ERROR+"@@"+(permAddress1 + "  Permanent address line 2 is less than 3 character. Kindly update the CBS");
                    }
                    if (permAddress3.length() < 4) {
                        Log.consoleLog(ifr, "#permAddress3===>lenghth" + permAddress3);
                        //message.put("showMessage", cf.showMessage(ifr, "", "error", (permAddress3 + " : Permanent address line 3 is less than 3 character. Kindly update the CBS")));
                        return RLOS_Constants.ERROR+"@@"+(permAddress1 + "  Permanent address line 3 is less than 3 character. Kindly update the CBS");
                    }

                    if (!Pattern.matches(add1Pattern, permAddress1)) {
                        Log.consoleLog(ifr, "#permAddress1===>" + permAddress1);
                        //message.put("showMessage", cf.showMessage(ifr, "", "error", (permAddress1 + " : Address line 1 contains invalid special characters. Kindly update the CBS")));
                        //return RLOS_Constants.ERROR+"@@"+(permAddress1 + "  Address line 1 contains invalid special characters. Kindly update the CBS");
                    }
                    if (!Pattern.matches(add2Pattern, permAddress2)) {
                        Log.consoleLog(ifr, "#permAddress2===>" + permAddress2);
                        //message.put("showMessage", cf.showMessage(ifr, "", "error", (permAddress2 + " : Address line 2 contains invalid special characters. Kindly update the CBS")));
                        return RLOS_Constants.ERROR+"@@"+(permAddress1 + " : Address line 2 contains invalid special characters. Kindly update the CBS");
                    }
                    if (!Pattern.matches(add3Pattern, permAddress3)) {
                        Log.consoleLog(ifr, "#permAddress3===>" + permAddress3);
                       // message.put("showMessage", cf.showMessage(ifr, "", "error", (permAddress3 + " : Address line 3 contains invalid special characters. Kindly update the CBS")));
                        return RLOS_Constants.ERROR+"@@"+(permAddress1 + "  Address line 3 contains invalid special characters. Kindly update the CBS");
                    }

                    if (!permanentCountry.equalsIgnoreCase("IN")) {
                        Log.consoleLog(ifr, "#permanentCountry===>" + permanentCountry);
                        //message.put("showMessage", cf.showMessage(ifr, "", "error", (permanentCountry + " : Invalid Country name in either present address or permanent address.")));
                        return RLOS_Constants.ERROR+"@@"+(permanentCountry + "  Invalid Country name in either present address or permanent address.");
                    }

                    if (!Pattern.matches(namePattern, permenanetState)) {
                        Log.consoleLog(ifr, "#permenanetState===>" + permenanetState);
                       // message.put("showMessage", cf.showMessage(ifr, "", "error", (permenanetState + ": State contains invalid special characters. Kindly update the CBS")));
                        return RLOS_Constants.ERROR+"@@"+(permenanetState + ": PermenanetState contains invalid special characters. Kindly update the CBS");
                    }*/
					
					}
					Log.consoleLog(ifr, "testing:::");
					jsonValues.put("CustomerFlag", "Y");
					jsonValues.put("PermAddress1", permAddress1);
					jsonValues.put("PermAddress2", permAddress2);
					jsonValues.put("PermAddress3", permAddress3);
					jsonValues.put("DateOfBirth", dateOfBirth);
					jsonValues.put("ServicingBranch", servicingBranch);
					jsonValues.put("MailCity", mailCity);
					jsonValues.put("PhoneNumberOffice", phoneNumberOffice);
					//jsonValues.put("AadharNo", aadharNo); commented for sonar to remove duplicate
					jsonValues.put("CustomerFirstName", CustomerFirstName);
					jsonValues.put("AadhaarExist", AadhaarExist);
					jsonValues.put("CustomerMiddleName", customerMiddleName);
					jsonValues.put("CustomerLastName", customerLastName);
					jsonValues.put("CustomerSex", customerSex);
					jsonValues.put("MaritalStatus", maritalStatus);
					jsonValues.put("LandlineNumber", landlineNumber);
					jsonValues.put("EmailAddress", emailAddress);
					jsonValues.put("PermenanetState", permenanetState);
					jsonValues.put("PermanentCity", permanentCity);
					jsonValues.put("PermanentCountry", permanentCountry);
					jsonValues.put("PermanentZip", permanentZip);
					jsonValues.put("NRI", NRI);
					jsonValues.put("MobileNumber", mobileNumber);
					jsonValues.put("MailAddress1", mailAddress1);
					jsonValues.put("MailAddress2", mailAddress2);
					jsonValues.put("MailAddress3", mailAddress3);
					jsonValues.put("FatherName", fatherName);
					jsonValues.put("HomeBranch", homeBranch);
					jsonValues.put("EmailID", emailID);
					jsonValues.put("CustomerID", CustomerID);
					jsonValues.put("AccountId", AccountId);
					jsonValues.put("PanNumber", panNumber);
					jsonValues.put("AadharNo", aadharNo);
					jsonValues.put("Staff", staff);
					jsonValues.put("ProductCode", productCode);
					jsonValues.put("MailState", mailState);
					jsonValues.put("MailZip", mailZip);

					// Added by Subham on 31-05-2024
					jsonValues.put("DefaultAccountNo", defaultAccountNo);
					jsonValues.put("BranchCode", branchCode);
					jsonValues.put("BranchDtls", branchDtls);
					jsonValues.put("PhoneNumber", phoneNumber);
					jsonValues.put("CurrentStatus", currentStatus);
					Log.consoleLog(ifr, "testing:::");
					acs.fetchAppMap.put("TITLE_CODE", title);
					acs.fetchAppMap.put("FIRST_NAME", CustomerFirstName);
					acs.fetchAppMap.put("AadhaarExist", AadhaarExist);
					acs.fetchAppMap.put("MIDDLE_NAME", customerMiddleName);
					acs.fetchAppMap.put("LAST_NAME", customerLastName);
					acs.fetchAppMap.put("GENDER_CODE", customerSex);
					acs.fetchAppMap.put("MARITAL_STATUS", maritalStatus);
					acs.fetchAppMap.put("MOBILE_NUMBER", mobileNumber);
					acs.fetchAppMap.put("DATE_OF_BIRTH", dateOfBirth);
					acs.fetchAppMap.put("BORROAGE", String.valueOf(AGEofbro));
					acs.fetchAppMap.put("", landlineNumber);
					acs.fetchAppMap.put("EMAIL_ID", emailAddress);
					acs.fetchAppMap.put("", permenanetState);
					// ac.fetchAppMap.put("CITY_CODE", permanentCity);
					acs.fetchAppMap.put("", permanentCountry);
					// ac.fetchAppMap.put("PIN_CODE", permanentZip);
					acs.fetchAppMap.put("INCOME_TAX_PAN", panNumber);
					acs.fetchAppMap.put("date_of_formation", date_of_formation);
					acs.fetchAppMap.put("date_of_formation2", date_of_formation2);

					// Address
					// DOOR_FLATNO_BUILDING_SOCEITY,LOCALITY_VILLAGE_TEHSIL,DISTRICT_CODE,COUNTRY_CODE,STATE_CODE,CITY_CODE,PIN_CODE
					//modified by durkesh for handling state coming without spaces on 23-06-2025
//					String Query3 = "SELECT STATE_CODE_NO FROM LOS_MST_STATE WHERE "
//							+ "UPPER(TRIM(STATE_NAME))=UPPER(TRIM('" + permenanetState + "')) AND ROWNUM=1";
					
					String Query3 = "SELECT STATE_CODE_NO FROM  LOS_MST_STATE WHERE UPPER(STATE_NAME) = UPPER(TRIM('" + permenanetState + "'))"
							+ " OR STATE_CODE_NO = '" + permenanetState + "' AND ROWNUM = 1";
					Log.consoleLog(ifr, "Query3==>" + Query3);
					List<List<String>> Result3 = ifr.getDataFromDB(Query3);
					Log.consoleLog(ifr, "#Result3===>" + Result3.toString());
					if (Result3.size() > 0) {
						permenanetState = Result3.get(0).get(0);
					}else {
						permenanetState="";
					}
					//modified by durkesh for handling state coming without spaces on 23-06-2025
					String Query4 = "SELECT STATE_CODE_NO FROM  LOS_MST_STATE WHERE UPPER(STATE_NAME) = UPPER(TRIM('" + mailState + "'))"
							+ "	OR STATE_CODE_NO = '" + mailState + "' AND ROWNUM = 1";
					Log.consoleLog(ifr, "Query3==>" + Query4);
					List<List<String>> Result4 = ifr.getDataFromDB(Query4);
					Log.consoleLog(ifr, "#Result4===>" + Result4.toString());
					if (Result3.size() > 0) {
						mailState = Result3.get(0).get(0);
					}else {
						mailState="";
					}

					acs.fetchAddMap.put("permAddress1", permAddress1);
					acs.fetchAddMap.put("permAddress2", permAddress2);
					acs.fetchAddMap.put("permAddress3", permAddress3);
					acs.fetchAddMap.put("permanentCountry", permanentCountry);
					acs.fetchAddMap.put("permenanetState", permenanetState);
					acs.fetchAddMap.put("permanentCity", permanentCity);
					acs.fetchAddMap.put("permanentZip", permanentZip);

					// ac.fetchAddMap.put("Resident Type", "Present");
					acs.fetchAddMap.put("mailAddress1", mailAddress1);
					acs.fetchAddMap.put("mailAddress2", mailAddress2);
					acs.fetchAddMap.put("mailAddress3", mailAddress3);
					acs.fetchAddMap.put("MailCountry", MailCountry);
					acs.fetchAddMap.put("mailState", mailState);
					acs.fetchAddMap.put("mailCity", mailCity);
					acs.fetchAddMap.put("mailZip", mailZip);

					// For Phase 2
					acs.fetchAppMap.put("CustomerID", CustomerID);
					
					//changed by saumya on 17/6/25 to remove staff rule 
					/*if (staff.equalsIgnoreCase("N") || staff.equalsIgnoreCase("")) {
						staff = "No";
					} else if (staff.equalsIgnoreCase("Y")) {
						staff = "Yes";
					}*/
					
					staff="No";
					
					
					acs.fetchAppMap.put("STAFF", staff);
					acs.fetchAppMap.put("FATHERS_GUARDIAN_SPOUSE_NAME", fatherName);
					
					acs.fetchAppMap.put("ID_TYPE", "AC");
					acs.fetchAppMap.put("ID_NUMBER", aadharNo);
					acs.fetchAppMap.put("ID_ISSUED_DATE", "");
					acs.fetchAppMap.put("ID_ISSUED_AT", "");
					System.out.println("Hello Newgen 3");
					Log.consoleLog(ifr, "fetchAppMap:::" + acs.fetchAppMap);
					Log.consoleLog(ifr, "fetchAppMap:::" + acs.fetchAppMap);
					Log.consoleLog(ifr, "CustomerAccountSummary:getCustomerAccountSummary->CustomerID: " + CustomerID);
					Log.consoleLog(ifr, "CustomerAccountSummary:getCustomerAccountSummary->AccountId: " + AccountId);
				//	Log.consoleLog(ifr,
				//		"CustomerAccountSummary:getCustomerAccountSummary->jsonValues: " + jsonValues.toString());
					
					acs.customerKYCDetails.put("AadharNo", aadharNo);
					acs.customerKYCDetails.put("PanNumber", panNumber);
					acs.customerKYCDetails.put("NRI", NRI);
					acs.customerKYCDetails.put("Staff", staff);
					acs.customerKYCDetails.put("PermZip", permanentZip);
					// jsonValues.put("DateofBirth", DOB);
					acs.customerKYCDetails.put("PermState", permenanetState);
					
					//acs.custAccSumResponse=responseCAS;
					//Added by Kishore For Insert in the ALOS_TRN_CUSTOMERSUMMARY Table
					//added if by saumya on 2/6/25
					if(AppType.equalsIgnoreCase("B")) {
					cm.saveCustomerDetails(ifr,responseCAS,productName,AppType);
					}
					
				} else {
					String[] ErrorData = CheckError.split("#");
					errorCode = ErrorData[0];
					errorMessage = ErrorData[1];
				}
			} else {
				response = "No response from the server.";
				errorMessage = "FAIL";
			}

			if (errorMessage.equalsIgnoreCase("")) {
				apiStatus = "SUCCESS";
			} else {
				apiStatus = "FAIL";
			}

			// ===================================================================

			// ===================================================================

			if (!(apiStatus.equalsIgnoreCase(RLOS_Constants.SUCCESS))) {
				return RLOS_Constants.ERROR + "@@" + errorMessage;
			} else {
				return jsonValues.toString();
			}

		} catch (Exception e) {
			Log.consoleLog(ifr, "Exception/getCustomerAccountSummary" + e.getLocalizedMessage());
			Log.errorLog(ifr, "Exception/getCustomerAccountSummary" + e);
			StringWriter errors = new StringWriter();
			e.printStackTrace(new PrintWriter(errors));
			Log.consoleLog(ifr, "Exception StackTrace:::" + errors);
		} finally {

			Log.consoleLog(ifr, "captureRequestResponse Calling...");
			cm.captureRequestResponse(ifr, ProcessInstanceId, serviceName, request, response, errorCode, errorMessage,
					apiStatus, strMobileNumber, fullName);
			Log.consoleLog(ifr, "captureRequestResponse Ended....");
		}

		return "";
	}

	public String getCustomerAadharDetails(IFormReference ifr, HashMap<String, String> mapCustDetails) {

		Log.consoleLog(ifr, "getAadharCustomerAccountSummary...");
		WDGeneralData Data = ifr.getObjGeneralData();
		String ProcessInstanceId = Data.getM_strProcessInstanceId();
		Log.consoleLog(ifr, "ProcessInstanceId==>" + ProcessInstanceId);

		String apiName = "CustomerAccountSummary";
		String serviceName = "CBS_" + apiName;
		Log.consoleLog(ifr, "apiName==>" + apiName + " || " + "serviceName==>" + serviceName);
		String errorCode = "";
		String errorMessage = "";

		String mobileNum = "";
		String customerId = "";
		String mobNumber = "";

		Log.consoleLog(ifr, "getAadharCustomerAccountSummary..." + mapCustDetails);
		if (mapCustDetails.containsKey("customerId")) {
			customerId = mapCustDetails.get("customerId");
		}
		if (mapCustDetails.containsKey("MobileNumber")) {
			mobileNum = mapCustDetails.get("MobileNumber");
			if (!mobileNum.equalsIgnoreCase("")) {
				mobileNum = "91" + mobileNum;
			}
		}

		Date currentDate = new Date();
		SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyHHmmssSSS");
		String formattedDate = dateFormat.format(currentDate);

//        String BankCode = pcm.getConstantValue(ifr, "CBSACCSUM", "BANKCODE");
		String Channel = pcm.getConstantValue(ifr, "CBSACCSUM", "CHANNEL");
//        String UserId = pcm.getConstantValue(ifr, "CBSACCSUM", "USERID");
//        String TBranch = pcm.getConstantValue(ifr, "CBSACCSUM", "TBRANCH");

// code modified by prakash.k 24-05-2024  for costant value from CBDLP 
		String BankCode = pcm.getConstantValue(ifr, "CBDLP", "BANKCODE");
		// String Channel = pcm.getConstantValue(ifr, "CBDLP", "CHANNEL");
		String UserId = pcm.getConstantValue(ifr, "CBDLP", "CBSUSER");
		String TBranch = pcm.getConstantValue(ifr, "CBDLP", "TBRANCH");

		// Added by Ahmed on 18-07-2024

		try {

			String Request = "{\n" + "    \"input\": {\n" + "        \"SessionContext\": {\n"
					+ "            \"SupervisorContext\": {\n" + "                \"PrimaryPassword\": \"\",\n"
					+ "                \"UserId\": \"\"\n" + "            },\n" + "            \"BankCode\": \""
					+ BankCode + "\",\n" + "            \"Channel\": \"" + Channel + "\",\n"
					+ "            \"ExternalBatchNumber\": \"\",\n" + "            \"ExternalReferenceNo\": \""
					+ formattedDate + "\",\n" + "            \"ExternalSystemAuditTrailNumber\": \"\",\n"
					+ "            \"LocalDateTimeText\": \"\",\n" + "            \"OriginalReferenceNo\": \"\",\n"
					+ "            \"OverridenWarnings\": \"\",\n" + "            \"PostingDateText\": \"\",\n"
					+ "            \"ServiceCode\": \"\",\n" + "            \"SessionTicket\": \"\",\n"
					+ "            \"TransactionBranch\": \"" + TBranch + "\",\n" + "            \"UserId\": \""
					+ UserId + "\",\n" + "            \"UserReferenceNumber\": \"\",\n"
					+ "            \"ValueDateText\": \"\"\n" + "        },\n" + "        \"ExtUniqueRefId\": \""
					+ formattedDate + "\",\n" + "        \"CustomerId\":\"" + customerId + "\",\n"
					+ "        \"MobileNo\":\"" + mobileNum + "\",\n" + "        \"AccountNumber\": \"\",\n"
					+ "        \"DebitCard\":\"\",\n" + "        \"PanNo\": \"\",\n" + "        \"AadhaarNo\" : \"\",\n"
					+ "        \"PassportNo\": \"\"\n" + "    }\n" + "}";
//            HashMap<String, String> requestHeader = new HashMap<>();
//            String Response = cf.CallWebService(ifr, "customerAccountSummary", Request, "", requestHeader);
//
//            Log.consoleLog(ifr, "Response===>" + Response);

			String Response = cm.getWebServiceResponse(ifr, apiName, Request);
			Log.consoleLog(ifr, "Response===>" + Response);

			JSONParser parser = new JSONParser();
			JSONObject OutputJSON = (JSONObject) parser.parse(Response);
			JSONObject resultObj = new JSONObject(OutputJSON);

			String body = resultObj.get("body").toString();
			JSONObject bodyJSON = (JSONObject) parser.parse(body);
			JSONObject bodyObj = new JSONObject(bodyJSON);

			String ErrorCode = "";
			String ErrorMessage = "";
			String CheckError = cm.GetAPIErrorResponse(ifr, ProcessInstanceId, bodyObj);
			try {
				if (CheckError.equalsIgnoreCase("true")) {
					String CustomerAccountSummaryResponse = bodyObj.get("CustomerAccountSummaryResponse").toString();
					JSONObject CustomerAccountSummaryResponseJSON = (JSONObject) parser
							.parse(CustomerAccountSummaryResponse);
					JSONObject CustomerAccountSummaryResponseJSONObj = new JSONObject(
							CustomerAccountSummaryResponseJSON);

					String aadharNo = CustomerAccountSummaryResponseJSONObj.get("AadharNo").toString();

					// Added by Ahmed on 12-07-2024 for Aadhar Vault
					String aadharVaultReq = pcm.getConstantValue(ifr, "CBSVAULT", "REQUIRED");

					Log.consoleLog(ifr, "getCustomerAadharDetails::aadharVaultReq===>" + aadharVaultReq);
					try {
						if (aadharVaultReq.equalsIgnoreCase("YES")) {
							Log.consoleLog(ifr, "getCustomerAadharDetails:::aadharVaultReq===>" + aadharVaultReq);
							String aadharRefNo = aadharNo;
							Log.consoleLog(ifr, "getCustomerAadharDetails:::aadharVaultReq===>aadharNo" + aadharNo);
							// AadharVault objAV = new AadharVault();
							Log.consoleLog(ifr, "getDataByReferenceKey:::getDataByReferenceKey===>getDataByReferenceKey"
									+ aadharNo);

							aadharNo = getDataByReferenceKey(ifr, aadharRefNo);
							return aadharNo;
						} else {
							return aadharNo;
						}
					} catch (Exception e) {
						Log.consoleLog(ifr, "getCustomerAadharDetails:::aadharVaultReq===>" + e);

					}
					// return aadharNo;
				} else {
					String[] ErrorData = CheckError.split("#");
					ErrorCode = ErrorData[0];
					ErrorMessage = ErrorData[1];
				}
			} catch (Exception e) {
				StringWriter errors = new StringWriter();
				e.printStackTrace(new PrintWriter(errors));
				Log.consoleLog(ifr, "Exception StackTrace:::" + errors);
				Log.consoleLog(ifr, "Exception/CaptureRequestResponse" + e.getMessage());
				// e.printStackTrace();
			}

		} catch (Exception e) {
			StringWriter errors = new StringWriter();
			e.printStackTrace(new PrintWriter(errors));
			Log.consoleLog(ifr, "Exception StackTrace:::" + errors);
			Log.consoleLog(ifr, "Exception:" + e);
		}
		return "";
	}

	public void updateCustomerDetails(IFormReference ifr, String jsonResponse, String mobileNumber,
			String productCode,AcceleratorConstants acs) {
		Log.consoleLog(ifr, "CustomerAccountSummary:updateCustomerDetails->Start");

		try {
			JSONParser objJsonParser = new JSONParser();
			JSONObject objJSON = (JSONObject) objJsonParser.parse(jsonResponse);
			String permAddress1 = objJSON.get("PermAddress1").toString();
			String permAddress2 = objJSON.get("PermAddress2").toString();
			String permAddress3 = objJSON.get("PermAddress3").toString();
			String dateOfBirth = objJSON.get("DateOfBirth").toString();
			try {
				DateFormat originalFormat = new SimpleDateFormat("dd-MM-yyyy");// "19-08-1992",
				DateFormat targetFormat = new SimpleDateFormat("dd/MM/yyyy");
				Date date = originalFormat.parse(dateOfBirth);
				dateOfBirth = targetFormat.format(date);
				Log.consoleLog(ifr, "DOB==>" + dateOfBirth);
				// ifr.setValue("QL_ALDRI_BASIC_INFO_DOB", DOB);
			} catch (Exception e) {
				Log.consoleLog(ifr, "DateParsing==>" + e.getLocalizedMessage());
			}
			String servicingBranch = objJSON.get("ServicingBranch").toString();
			String mailCity = objJSON.get("MailCity").toString();
			String phoneNumberOffice = objJSON.get("PhoneNumberOffice").toString();
			String customerFlag = objJSON.get("CustomerFlag").toString();
			String aadharNo = objJSON.get("AadharNo").toString();
			String CustomerFirstName = objJSON.get("CustomerFirstName").toString();
			String customerMiddleName = objJSON.get("CustomerMiddleName").toString();
			String customerLastName = objJSON.get("CustomerLastName").toString();
			String customerSex = objJSON.get("CustomerSex").toString();
			String maritalStatus = objJSON.get("MaritalStatus").toString();
			String landlineNumber = objJSON.get("LandlineNumber").toString();
			String emailAddress = objJSON.get("EmailAddress").toString();
			String permenanetState = objJSON.get("PermenanetState").toString();
			String permanentCity = objJSON.get("PermanentCity").toString();
			String permanentCountry = objJSON.get("PermanentCountry").toString();
			String permanentZip = objJSON.get("PermanentZip").toString();
			String NRI = objJSON.get("NRI").toString();
			String mobNumber = objJSON.get("MobileNumber").toString();
			String mailAddress1 = objJSON.get("MailAddress1").toString();
			String mailAddress2 = objJSON.get("MailAddress2").toString();
			String mailAddress3 = objJSON.get("MailAddress3").toString();
			String fatherName = objJSON.get("FatherName").toString();
			String homeBranch = objJSON.get("HomeBranch").toString();
			String emailID = objJSON.get("EmailID").toString();
			String CustomerID = objJSON.get("CustomerID").toString();
			String AccountId = objJSON.get("AccountId").toString();
			String panNumber = objJSON.get("PanNumber").toString();
			String staff = objJSON.get("Staff").toString();
			String defaultAccountNo = objJSON.get("DefaultAccountNo").toString();
			String branchCode = objJSON.get("BranchCode").toString();
			String branchDtls = objJSON.get("BranchDtls").toString();
			String phoneNumber = objJSON.get("PhoneNumber").toString();
			String currentStatus = objJSON.get("CurrentStatus").toString();
			String mailState = objJSON.get("MailState").toString();
			String mailZip = objJSON.get("MailZip").toString();

			acs.fetchAppMap.put("ID_TYPE", "AC");
			acs.fetchAppMap.put("ID_NUMBER", aadharNo);
			acs.fetchAppMap.put("ID_ISSUED_DATE", "");
			acs.fetchAppMap.put("ID_ISSUED_AT", "");

			acs.fetchAppMap.put("DOOR_FLATNO_BUILDING_SOCEITY", permAddress1);
			acs.fetchAppMap.put("STREET_ROADNAME_BLOCK", permAddress2);
			acs.fetchAppMap.put("LOCALITY_VILLAGE_TEHSIL", permAddress3);
			acs.fetchAppMap.put("DISTRICT_CODE", "");
			acs.fetchAppMap.put("SUB_DISTRICT_CODE", "");
			acs.fetchAppMap.put("VILLAGE_CODE", "");
			acs.fetchAppMap.put("PIN_CODE", mailZip);
			acs.fetchAppMap.put("CITY_CODE", mailCity);

			String title = "";

			if (customerSex.equalsIgnoreCase("M")) {
				title = "1";
			} else if (customerSex.equalsIgnoreCase("F")) {
				title = "2";
			}

			// Assuming ac.fetchAppMap is a Map<String, String>
			acs.fetchAppMap.put("TITLE_CODE", title);
			acs.fetchAppMap.put("FIRST_NAME", CustomerFirstName);
			acs.fetchAppMap.put("MIDDLE_NAME", customerMiddleName);
			acs.fetchAppMap.put("LAST_NAME", customerLastName);
			acs.fetchAppMap.put("FATHERS_GUARDIAN_SPOUSE_NAME", fatherName);
			acs.fetchAppMap.put("MOTHERS_MAIDEN_NAME", "");
			acs.fetchAppMap.put("DATE_OF_BIRTH", dateOfBirth);
			acs.fetchAppMap.put("GENDER_CODE", customerSex);
			acs.fetchAppMap.put("RELATIVE_CODE", "");
			acs.fetchAppMap.put("RESIDENT_STATUS", "INDIAN");
			acs.fetchAppMap.put("MARITAL_STATUS", maritalStatus);
			acs.fetchAppMap.put("CUSTOMER_TYPE", "");
			acs.fetchAppMap.put("INCOME_TAX_PAN", panNumber);
			acs.fetchAppMap.put("MOBILE_NUMBER", mobNumber);
			acs.fetchAppMap.put("OCCUPANCY", "");
			acs.fetchAppMap.put("BANKING_SINCE_WITH_THE_BANK", ""); // Ensure to use the exact key that matches your SQL
																	// query
			acs.fetchAppMap.put("RELIGION_AND_CATEGORY", "");
			acs.fetchAppMap.put("EDUCATIONAL_QUALIFICATION", "");

//            ifr.setValue("QL_ALDRI_BASIC_INFO_CUSTOMERFLAG", customerFlag);//
//            ifr.setValue("QL_ALDRI_BASIC_INFO_NRI", NRI);
//            ifr.setValue("QL_ALDRI_BASIC_INFO_ACCOUNTID", AccountId);
//            ifr.setValue("QL_ALDRI_BASIC_INFO_CURRENTSTATUS", currentStatus);
//            ifr.setValue("QL_ALDRI_BASIC_INFO_BRANCHDTLS", branchDtls);
//            ifr.setValue("QL_ALDRI_BASIC_INFO_EMAIL", emailID);
//            ifr.setValue("QL_ALDRI_BASIC_INFO_PHONENUMBEROFFICE", phoneNumberOffice);
//            ifr.setValue("QL_ALDRI_BASIC_INFO_CUSTOMERFIRSTNAME", CustomerFirstName);
//            ifr.setValue("QL_ALDRI_BASIC_INFO_CUSTOMERMIDDLENAME", customerMiddleName);
//            ifr.setValue("QL_ALDRI_BASIC_INFO_CUSTOMERLASTNAME", customerLastName);
//            ifr.setValue("QL_ALDRI_BASIC_INFO_GENDER", customerSex);
//            ifr.setValue("QL_ALDRI_BASIC_INFO_FATHERNAME", fatherName);
//            ifr.setValue("QL_ALDRI_BASIC_INFO_PHONENUMBER", landlineNumber);
//            ifr.setValue("QL_ALDRI_BASIC_INFO_AADHARNUMBER", aadharNo);
//            ifr.setValue("QL_ALDRI_BASIC_INFO_MOBILENUMBER", mobNumber);

			if ((customerMiddleName.equalsIgnoreCase("")) || (customerMiddleName.equalsIgnoreCase("null"))
					|| (customerMiddleName == null)) {
				ifr.setValue("QL_ALDRI_BASIC_INFO_CUSTOMERNAME", CustomerFirstName + " " + customerLastName);
			} else {
				ifr.setValue("QL_ALDRI_BASIC_INFO_CUSTOMERNAME",
						CustomerFirstName + " " + customerMiddleName + " " + customerLastName);
			}
			/*
			 * ifr.setValue("QL_ALDRI_BASIC_INFO_ADP_ADDR1", permAddress1);
			 * ifr.setValue("QL_ALDRI_BASIC_INFO_ADP_ADDR2", permAddress2);
			 * ifr.setValue("QL_ALDRI_BASIC_INFO_ADP_ADDR3", permAddress3);
			 * ifr.setValue("QL_ALDRI_BASIC_INFO_ADP_CITY", permanentCity);
			 * ifr.setValue("QL_ALDRI_BASIC_INFO_ADP_STATE", permenanetState);
			 * ifr.setValue("QL_ALDRI_BASIC_INFO_ADP_PINCODE", permanentZip);
			 * ifr.setValue("QL_ALDRI_BASIC_INFO_ADR_ADDR1", mailAddress1);
			 * ifr.setValue("QL_ALDRI_BASIC_INFO_ADR_ADDR2", mailAddress2);
			 * ifr.setValue("QL_ALDRI_BASIC_INFO_ADR_ADDR3", mailAddress3);
			 * ifr.setValue("QL_ALDRI_BASIC_INFO_ADR_CITY", mailCity);
			 * ifr.setValue("QL_ALDRI_BASIC_INFO_ADR_STATE", mailState);
			 * ifr.setValue("QL_ALDRI_BASIC_INFO_ADR_PINCODE", mailZip);
			 * ifr.setValue("QL_ALDRI_BASIC_INFO_PAN", panNumber);
			 * ifr.setValue("QL_ALDRI_BASIC_INFO_HOMEBRANCH", homeBranch);
			 */

			// cs.populateFullAddress(ifr);
			String ADPFullAddress = permAddress1 + ", " + permAddress2 + ", " + permAddress3 + ", " + permanentCity
					+ ", " + permenanetState + " - " + permanentZip;
			Log.consoleLog(ifr, "ALDRICustomActions:populateAddress ADPFullAddress: " + ADPFullAddress);
			if (!mailZip.equalsIgnoreCase(""))
				mailZip = " - " + mailZip;
			String ADRFullAddress = mailAddress1 + ", " + mailAddress2 + ", " + mailAddress3 + ", " + mailCity + ", "
					+ mailState + mailZip;
			Log.consoleLog(ifr, "ALDRICustomActions:populateAddress ADRFullAddress: " + ADRFullAddress);
			ifr.setValue("textbox26816", ADPFullAddress);
			ifr.setValue("textbox26817", ADRFullAddress);

			Log.consoleLog(ifr, "CommonActions:updateCustomerDetails->after udpating customer data");

		} catch (Exception e) {
			StringWriter errors = new StringWriter();
			e.printStackTrace(new PrintWriter(errors));
			Log.consoleLog(ifr, "Exception StackTrace:::" + errors);
			Log.consoleLog(ifr, "CommonActions:updateCustomerDetails->Exception block-Insert: " + e.getMessage());
		} // @Piyush : For Generating Application Reference Number
		Log.consoleLog(ifr, "CommonActions:updateCustomerDetails->end");
	}

	public String getDataByReferenceKey(IFormReference ifr, String refKey) {
		Log.consoleLog(ifr, "Entered into getDataByReferenceKey...");
		// Log.consoleLog(ifr, "Entered into getDataByReferenceKey...");

		String processInstanceId = ifr.getObjGeneralData().getM_strProcessInstanceId();
		String apiName = "getDataByReferenceKey";

		String serviceName = "CBS_" + apiName;
		Log.consoleLog(ifr, "apiName==>" + apiName + " || " + "serviceName==>" + serviceName);
		String apiStatus = "";
		String apiErrorCode = "";
		String apiErrorMessage = "";
		String request = "";
		String response = "";
		String aadharNo = "";
        String respDesc ="";
        try {

			String userName = cm.getConstantValue(ifr, "CBSVAULT", "USERNAME");
			String apiKey = cm.getConstantValue(ifr, "CBSVAULT", "APIKEY");

			request = "{\n" + "    \"USER_NAME\": \"" + userName + "\",\n" + "    \"API_KEY\": \"" + apiKey + "\",\n"
					+ "    \"refKey\": \"" + refKey + "\"\n" + "}";

			Log.consoleLog(ifr, "Request====>" + request);
			response = cm.getWebServiceResponse(ifr, apiName, request);
			Log.consoleLog(ifr, "Response===>" + response);

			if (!response.equalsIgnoreCase("{}")) {

				JSONParser parser = new JSONParser();
				JSONObject resultObj = (JSONObject) parser.parse(response);
				String body = resultObj.get("body").toString();
				Log.consoleLog(ifr, "body==>" + body);

				JSONObject bodyObj = (JSONObject) parser.parse(body);
				String checkError = cm.GetAPIErrorResponse(ifr, processInstanceId, bodyObj);
				Log.consoleLog(ifr, "CheckError===>" + checkError);

				if (checkError.equalsIgnoreCase("true")) {
					String vaultData = bodyObj.get("vaultData").toString();
					Log.consoleLog(ifr,
							"bodyObj.get(\"respDesc\").toString()===>" + bodyObj.get("respDesc").toString());
					respDesc = bodyObj.get("respDesc").toString();
					if (respDesc.equalsIgnoreCase("Vault data not found")) {
						response = "No response from the server.";
						apiErrorMessage = "FAIL";
					}
					JSONObject vaultDataObj = (JSONObject) parser.parse(vaultData);
					aadharNo = vaultDataObj.get("uid").toString();
					Log.consoleLog(ifr, "aadharNo=>" + aadharNo);
				}

			} else {
				response = "No response from the server.";
				apiErrorMessage = "FAIL";
			}

			if (apiErrorMessage.equalsIgnoreCase("")) {
				apiStatus = RLOS_Constants.SUCCESS;
			} else {
				apiStatus = RLOS_Constants.ERROR+"@@"+apiErrorMessage;
			}

//            Log.consoleLog(ifr, "captureRequestResponse Calling...");
//            cm.CaptureRequestResponse(ifr, processInstanceId, serviceName, request, response,
//                    errorCode, errorMessage, apiStatus);
//            Log.consoleLog(ifr, "captureRequestResponse Ended....");

			if (apiStatus.equalsIgnoreCase(RLOS_Constants.SUCCESS)) {
				return aadharNo;
			}

		} catch (Exception e) {
			Log.consoleLog(ifr, "Exception/pushData===>" + e);
			StringWriter errors = new StringWriter();
			e.printStackTrace(new PrintWriter(errors));
			Log.consoleLog(ifr, "Exception StackTrace:::" + errors);
		} finally {

			cm.CaptureRequestResponse(ifr, processInstanceId, serviceName, request, response, apiErrorCode,
					apiErrorMessage, apiStatus, "");
		}
		return RLOS_Constants.ERROR+"@@"+apiErrorMessage;  //error change
	}

	public String GetHomeBranchCode(IFormReference ifr, String ProcessInstanceId, String ProductType) {
		Log.consoleLog(ifr, "GetHomeBranchCode Started...");
		String BRCode = "";
		String Query = "";
		try {

			Query = "select BRANCHCODE from ALOS_TRN_CUSTOMERSUMMARY where " + "WINAME='" + ProcessInstanceId
					+ "' AND ROWNUM=1";

			Log.consoleLog(ifr, "Query BRANCHCODE==>" + Query);
			List Result = ifr.getDataFromDB(Query);
			BRCode = Result.toString().replace("[", "").replace("]", "");
			Log.consoleLog(ifr, "BRCode==>" + BRCode);
			return BRCode;
		} catch (Exception e) {
			StringWriter errors = new StringWriter();
			e.printStackTrace(new PrintWriter(errors));
			Log.consoleLog(ifr, "Exception StackTrace:::" + errors);
			Log.consoleLog(ifr, "Exception/GetHomeBranchCode=>..." + e);
		}
		return BRCode;
	}

}
