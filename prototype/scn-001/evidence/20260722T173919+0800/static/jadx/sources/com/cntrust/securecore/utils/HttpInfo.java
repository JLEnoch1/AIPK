package com.cntrust.securecore.utils;

import com.cntrust.securecore.bean.ResultCode;
import com.cntrust.securecore.bean.returnData;

/* JADX INFO: loaded from: classes3.dex */
public class HttpInfo {
    public static ResultCode parseHttpErrorCode(returnData returndata) {
        ResultCode resultCode = ResultCode.SAR_OK;
        try {
            int i = Integer.parseInt(returndata.getMessage_header().getErrorCode());
            return i == 0 ? resultCode : i < 20000 ? ResultCode.SAR_SERVER_INVALIDPARAMERR : i == 20001 ? ResultCode.SAR_SERVER_NO_RECORD : i == 20002 ? ResultCode.SAR_SERVER_INVALIDPARAMERR : i == 20003 ? ResultCode.SAR_SERVER_ENCRYPT_ERR : i == 20004 ? ResultCode.SAR_SERVER_GEN_RANDOM : i == 20005 ? ResultCode.SAR_SERVER_HASH_ERR : i == 20006 ? ResultCode.SAR_SERVER_BASE64_ERR : i == 20007 ? ResultCode.SAR_SERVER_DECRYPT_ERR : i == 20008 ? ResultCode.SAR_PININCORRECT : i == 20009 ? ResultCode.SAR_PININCORRECT : i == 20010 ? ResultCode.SAR_SERVER_MAX_PINID : i == 20011 ? ResultCode.SAR_SERVER_GENKEY_ERR : i == 20012 ? ResultCode.SAR_SERVER_SIGN_ERR : i == 20014 ? ResultCode.SAR_PINLOCKED : i == 30001 ? ResultCode.SAR_SERVER_PKISERVER_ERR : i == 30002 ? ResultCode.SAR_SERVER_DB_ERR : i == 40000 ? ResultCode.SAR_SERVER_UNKNOWNERR : i == 142001 ? ResultCode.SAR_SERVER_NO_RECORD : i == 1420002 ? ResultCode.SAR_SERVER_INVALIDPARAMERR : i == 142003 ? ResultCode.SAR_SERVER_ENCRYPT_ERR : i == 142004 ? ResultCode.SAR_SERVER_GEN_RANDOM : i == 142005 ? ResultCode.SAR_SERVER_HASH_ERR : i == 142006 ? ResultCode.SAR_SERVER_BASE64_ERR : i == 142007 ? ResultCode.SAR_SERVER_DECRYPT_ERR : i == 142008 ? ResultCode.SAR_SERVER_VERIFY_RR : i == 142009 ? ResultCode.SAR_SERVER_PININCORRECT : i == 142010 ? ResultCode.SAR_SERVER_MAX_PINID : i == 142011 ? ResultCode.SAR_SERVER_GENKEY_ERR : i == 142012 ? ResultCode.SAR_SERVER_SIGN_ERR : i == 142014 ? ResultCode.SAR_PINLOCKED : i == 143001 ? ResultCode.SAR_SERVER_PKISERVER_ERR : i == 143002 ? ResultCode.SAR_SERVER_DB_ERR : i == 144000 ? ResultCode.SAR_SERVER_UNKNOWNERR : ResultCode.SAR_SERVER_UNKNOWNERR;
        } catch (Exception e) {
            e.printStackTrace();
            return ResultCode.SAR_SERVERPARSERESPONSEERR;
        }
    }
}
