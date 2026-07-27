package com.cntrust.securecore.interfaces.interfaceimp;

import android.content.Context;
import android.util.Log;
import com.bouncycastle.util.a;
import com.cntrust.securecore.CoreLib;
import com.cntrust.securecore.bean.Algorithm;
import com.cntrust.securecore.bean.ECCPrivateKeyBlob;
import com.cntrust.securecore.bean.ECCPublicKeyBlob;
import com.cntrust.securecore.bean.HttpCode;
import com.cntrust.securecore.bean.Message;
import com.cntrust.securecore.bean.PINInfo;
import com.cntrust.securecore.bean.PKI_DATA;
import com.cntrust.securecore.bean.PLong;
import com.cntrust.securecore.bean.ResultCode;
import com.cntrust.securecore.bean.ServerInfo;
import com.cntrust.securecore.bean.returnData;
import com.cntrust.securecore.exception.SecureCoreException;
import com.cntrust.securecore.interfaces.ILocalApplication;
import com.cntrust.securecore.interfaces.ILocalContainer;
import com.cntrust.securecore.utils.ApplicationAndContainerUtils;
import com.cntrust.securecore.utils.HextoString;
import com.cntrust.securecore.utils.HttpInfo;
import com.cntrust.securecore.utils.OkHttpUtils;
import com.cntrust.securecore.utils.PHlog;
import defpackage.ko4;
import defpackage.sb1;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes3.dex */
public class ILocalApplicationimp implements ILocalApplication {
    public static int RetryTime = 6;
    public String TAG;
    public ApplicationAndContainerUtils applicationAndContainerUtils;
    public File applicationDir;
    public String applicationName;
    private Context context;
    public List<ILocalContainerimp> openContainerList;
    public ILocalContainer returnObject;
    private ServerInfo serverInfo;

    private ILocalApplicationimp() {
        this.applicationDir = null;
        this.TAG = "ILocalApplicationimp";
        this.applicationName = "";
        this.applicationAndContainerUtils = new ApplicationAndContainerUtils();
        this.openContainerList = new ArrayList(16);
        this.context = null;
        this.serverInfo = null;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalApplication
    public ResultCode SKF_ChangePIN(long j, String str, String str2, PLong pLong) {
        String strHashDataWithnotPubKey;
        int[] iArrRetryCount = this.applicationAndContainerUtils.RetryCount(this.applicationDir.getAbsolutePath());
        Message message = new Message();
        message.getHeader().setBuss_id(AgooConstants.ACK_PACK_NULL);
        message.getHeader().setVersion(HttpCode.getVersion());
        message.getHeader().setAuth_Code(HttpCode.getAuth_Code());
        message.getHeader().setApp_id(HttpCode.getApp_id());
        StringBuilder sbA = ko4.a("SKF_ChangePIN: applicationDir.getAbsolutePath()：");
        sbA.append(this.applicationDir.getAbsolutePath());
        PHlog.d(this.TAG, sbA.toString());
        String pin_id = this.applicationAndContainerUtils.getPIN_ID(this.applicationDir.getAbsolutePath());
        if (pin_id == null) {
            return ResultCode.SAR_READFILEERR;
        }
        message.getContent().setPhoneCode(this.applicationAndContainerUtils.getImie(this.context));
        message.getContent().setPIN_ID(pin_id);
        String strHashDataWithnotPubKey2 = this.applicationAndContainerUtils.HashDataWithnotPubKey(str2);
        if (j == 0) {
            strHashDataWithnotPubKey = this.applicationAndContainerUtils.HashDataWithnotPubKey(str);
            message.getContent().setAdminPIN(strHashDataWithnotPubKey);
            message.getContent().setPinType("ADMIN_TYPE");
            message.getContent().setNewPIN(strHashDataWithnotPubKey2);
        } else {
            int i = iArrRetryCount[1];
            if (i == 0) {
                pLong.setRetryTime(i);
                return ResultCode.SAR_PINLOCKED;
            }
            String localPIN = this.applicationAndContainerUtils.getLocalPIN(this.applicationDir.getAbsolutePath());
            String strHashDataWithnotPubKey3 = this.applicationAndContainerUtils.HashDataWithnotPubKey(str);
            String strSubstring = strHashDataWithnotPubKey3.substring(strHashDataWithnotPubKey3.length() / 2);
            message.getContent().setUserPIN(strSubstring);
            message.getContent().setPinType("USER_TYPE");
            String strSubstring2 = strHashDataWithnotPubKey2.substring(strHashDataWithnotPubKey2.length() / 2);
            String strSubstring3 = strHashDataWithnotPubKey3.substring(0, strHashDataWithnotPubKey3.length() / 2);
            message.getContent().setNewPIN(strSubstring2);
            if (!strSubstring3.equals(localPIN)) {
                pLong.setRetryTime(iArrRetryCount[1] - 1);
                this.applicationAndContainerUtils.storeretryCount(this.applicationDir.getAbsolutePath(), iArrRetryCount[0] + 1, pLong.getRetryTime());
                return ResultCode.SAR_PINERR;
            }
            strHashDataWithnotPubKey = strSubstring;
        }
        message.getContent().setOldPIN(strHashDataWithnotPubKey);
        try {
            String strPostJson = OkHttpUtils.getInstance().postJson(this.serverInfo, message);
            if (strPostJson == "" || strPostJson.equals(null)) {
                return ResultCode.SAR_SERVERCONNECTERR;
            }
            try {
                returnData returndata = (returnData) new sb1().i(strPostJson, returnData.class);
                PHlog.d(this.TAG, "SKF_ChangePIN: 服务端返回值：" + strPostJson);
                Log.d(this.TAG, "SKF_ChangePIN: 服务端返回值：" + strPostJson);
                ResultCode httpErrorCode = HttpInfo.parseHttpErrorCode(returndata);
                if (httpErrorCode.value != 0) {
                    pLong.setRetryTime(iArrRetryCount[1] - 1);
                    this.applicationAndContainerUtils.storeretryCount(this.applicationDir.getAbsolutePath(), iArrRetryCount[0] + 1, pLong.getRetryTime());
                    return httpErrorCode;
                }
                if (returndata.getMessage_header().getErrorCode().equals("0")) {
                    this.applicationAndContainerUtils.storePIN(this.applicationDir.getAbsolutePath(), strHashDataWithnotPubKey2.substring(0, strHashDataWithnotPubKey2.length() / 2), iArrRetryCount[0], iArrRetryCount[1]);
                    pLong.setRetryTime(iArrRetryCount[1]);
                    return ResultCode.SAR_OK;
                }
                pLong.setRetryTime(iArrRetryCount[1] - 1);
                this.applicationAndContainerUtils.storeretryCount(this.applicationDir.getAbsolutePath(), iArrRetryCount[0] + 1, pLong.getRetryTime());
                return ResultCode.SAR_SERVER_PININCORRECT;
            } catch (Exception unused) {
                pLong.setRetryTime(iArrRetryCount[1]);
                return ResultCode.SAR_SERVERCOMMERR;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return ResultCode.SAR_SERVERCONNECTERR;
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalApplication
    public ResultCode SKF_ClearSecureState() {
        return null;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalApplication
    public ResultCode SKF_CloseApplication() {
        this.applicationDir = null;
        return ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalApplication
    public ILocalContainer SKF_CreateContainer(String str) throws SecureCoreException {
        if (this.applicationDir == null) {
            throw new SecureCoreException(ResultCode.SAR_APPLICATIONALREADYOPENED.value());
        }
        boolean containerName = this.applicationAndContainerUtils.parseContainerName(str);
        if (str == null || !containerName) {
            throw new SecureCoreException(ResultCode.SAR_INVALIDPARAMERR.value());
        }
        File file = new File(this.applicationDir, str);
        StringBuilder sbA = ko4.a("SKF_CreateContainer: filePath：");
        sbA.append(file.getPath());
        sbA.append(file.getName());
        PHlog.d(this.TAG, sbA.toString());
        if (file.exists()) {
            throw new SecureCoreException(ResultCode.SAR_CONTAINERALREADYEXIST.value());
        }
        try {
            file.mkdir();
            StringBuilder sbA2 = ko4.a("SKF_CreateContainer: 创建文件的路径为：");
            sbA2.append(file.getAbsolutePath());
            PHlog.d(this.TAG, sbA2.toString());
            ILocalContainerimp iLocalContainerimp = new ILocalContainerimp(str, this.applicationDir.getAbsolutePath(), this.context, this.serverInfo);
            this.returnObject = iLocalContainerimp;
            if (this.openContainerList.size() > 16) {
                for (ILocalContainerimp iLocalContainerimp2 : this.openContainerList) {
                    if (iLocalContainerimp2.containerDir == null) {
                        this.openContainerList.remove(iLocalContainerimp2);
                    }
                }
                if (this.openContainerList.size() > 16) {
                    file.delete();
                    throw new SecureCoreException(ResultCode.SAR_FILEERR.value());
                }
            }
            this.openContainerList.add(iLocalContainerimp);
            return this.returnObject;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new SecureCoreException(ResultCode.SAR_FILEERR.value(), ResultCode.SAR_FILEERR.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007b, code lost:
    
        com.cntrust.securecore.utils.PHlog.d(r7.TAG, "SKF_DeleteContainer: 删除目标：" + r1.getAbsolutePath());
        r8 = r1.listFiles();
        r2 = r8.length;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a1, code lost:
    
        if (r5 >= r2) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a9, code lost:
    
        if (r8[r5].delete() != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ad, code lost:
    
        return com.cntrust.securecore.bean.ResultCode.SAR_FAIL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ae, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b5, code lost:
    
        if (r1.delete() != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b7, code lost:
    
        com.cntrust.securecore.utils.PHlog.d(r7.TAG, "SKF_DeleteContainer: 删除失败");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c6, code lost:
    
        return com.cntrust.securecore.bean.ResultCode.SAR_OK;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c7, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c8, code lost:
    
        r8.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00cd, code lost:
    
        return com.cntrust.securecore.bean.ResultCode.SAR_FAIL;
     */
    @Override // com.cntrust.securecore.interfaces.ILocalApplication
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ResultCode SKF_DeleteContainer(String str) {
        PHlog.d(this.TAG, a.a("SKF_DeleteContainer: 删除容器接口：", str));
        if (this.applicationDir == null) {
            return ResultCode.SAR_ALREADYCLOSED;
        }
        if (str == null) {
            return ResultCode.SAR_INVALIDPARAMERR;
        }
        if (!this.applicationAndContainerUtils.parseContainerName(str)) {
            return ResultCode.SAR_INVALIDPARAMERR;
        }
        File file = new File(this.applicationDir, str);
        if (!file.exists()) {
            return ResultCode.SAR_CONTAINERNOTEXIST;
        }
        Iterator<ILocalContainerimp> it = this.openContainerList.iterator();
        while (true) {
            if (it.hasNext()) {
                ILocalContainerimp next = it.next();
                File file2 = next.containerDir;
                if (file2 == null) {
                    this.openContainerList.remove(next);
                } else if (file2.getName().equals(str)) {
                    next.SKF_CloseContainer();
                    File file3 = next.containerDir;
                    if (file3 == null) {
                        this.openContainerList.remove(next);
                        break;
                    }
                    if (file3.getName().equals(str)) {
                        return ResultCode.SAR_CONTAINERALREADYOPENED;
                    }
                } else {
                    continue;
                }
            }
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalApplication
    public ResultCode SKF_EnumContainer(List<String> list) {
        if (this.applicationDir == null) {
            return ResultCode.SAR_NOTINITIALIZEERR;
        }
        if (list == null) {
            return ResultCode.SAR_INVALIDPARAMERR;
        }
        synchronized (this) {
            for (File file : new File(this.applicationDir.getAbsolutePath()).listFiles()) {
                if (file.isDirectory()) {
                    list.add(file.getName());
                }
            }
        }
        return ResultCode.SAR_OK;
    }

    public ResultCode SKF_GenECCKeyPair(Algorithm algorithm, ECCPrivateKeyBlob eCCPrivateKeyBlob, ECCPublicKeyBlob eCCPublicKeyBlob) {
        if (eCCPrivateKeyBlob == null || eCCPublicKeyBlob == null) {
            return ResultCode.SAR_OBJERR;
        }
        CoreLib coreLib = new CoreLib();
        PKI_DATA pki_data = new PKI_DATA();
        PKI_DATA pki_data2 = new PKI_DATA();
        if (coreLib.SDF_GenerateKeyPair_ECC(0L, algorithm.value(), 256, pki_data, pki_data2) != 0) {
            return ResultCode.SAR_GENRANDERR;
        }
        StringBuilder sbA = ko4.a("SDF_GenerateKeyPair_ECC_PartOne: 公钥原文：");
        sbA.append(pki_data.getSize());
        PHlog.d(this.TAG, sbA.toString());
        StringBuilder sbA2 = ko4.a("SDF_GenerateKeyPair_ECC_PartOne: 私钥原文：");
        sbA2.append(pki_data2.getSize());
        PHlog.d(this.TAG, sbA2.toString());
        StringBuilder sbA3 = ko4.a("SDF_GenerateKeyPair_ECC_PartOne: 公钥原文：");
        sbA3.append(HextoString.Bytes2HexString(pki_data.getValue()));
        PHlog.d(this.TAG, sbA3.toString());
        StringBuilder sbA4 = ko4.a("SDF_GenerateKeyPair_ECC_PartOne: 私钥原文：");
        sbA4.append(HextoString.Bytes2HexString(pki_data2.getValue()));
        PHlog.d(this.TAG, sbA4.toString());
        return ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalApplication
    public ResultCode SKF_GetPINInfo(long j, PINInfo pINInfo) {
        return null;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalApplication
    public ILocalContainer SKF_OpenContainer(String str) throws SecureCoreException {
        if (this.applicationDir == null) {
            throw new SecureCoreException(ResultCode.SAR_NOTINITIALIZEERR.value());
        }
        if (str == null) {
            throw new SecureCoreException(ResultCode.SAR_INVALIDPARAMERR.value());
        }
        if (!this.applicationAndContainerUtils.parseContainerName(str)) {
            throw new SecureCoreException(ResultCode.SAR_INVALIDPARAMERR.value());
        }
        if (!new File(this.applicationDir, str).exists()) {
            throw new SecureCoreException(ResultCode.SAR_CONTAINERNOTEXIST.value());
        }
        ILocalContainerimp iLocalContainerimp = new ILocalContainerimp(str, this.applicationDir.getAbsolutePath(), this.context, this.serverInfo);
        this.returnObject = iLocalContainerimp;
        synchronized (this) {
            if (this.openContainerList.size() > 16) {
                for (ILocalContainerimp iLocalContainerimp2 : this.openContainerList) {
                    if (iLocalContainerimp2.containerDir == null) {
                        this.openContainerList.remove(iLocalContainerimp2);
                    }
                }
                if (this.openContainerList.size() > 16) {
                    throw new SecureCoreException(ResultCode.SAR_REACHMAXCONTAINERCOUNT.value());
                }
            }
            this.openContainerList.add(iLocalContainerimp);
        }
        return this.returnObject;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalApplication
    public ResultCode SKF_UnblockPIN(String str, String str2, PLong pLong) {
        String strHashDataWithnotPubKey = this.applicationAndContainerUtils.HashDataWithnotPubKey(str2);
        String strSubstring = strHashDataWithnotPubKey.substring(0, strHashDataWithnotPubKey.length() / 2);
        String strSubstring2 = strHashDataWithnotPubKey.substring(strHashDataWithnotPubKey.length() / 2);
        int[] iArrRetryCount = this.applicationAndContainerUtils.RetryCount(this.applicationDir.getAbsolutePath());
        Message message = new Message();
        message.getHeader().setBuss_id(AgooConstants.ACK_FLAG_NULL);
        message.getHeader().setVersion(HttpCode.getVersion());
        message.getHeader().setAuth_Code(HttpCode.getAuth_Code());
        message.getHeader().setApp_id(HttpCode.getApp_id());
        message.getContent().setAdminPIN(this.applicationAndContainerUtils.HashDataWithnotPubKey(str));
        message.getContent().setNewPIN(strSubstring2);
        message.getContent().setPhoneCode(this.applicationAndContainerUtils.getImie(this.context));
        message.getContent().setPIN_ID(this.applicationAndContainerUtils.getPIN_ID(this.applicationDir.getAbsolutePath()));
        try {
            String strPostJson = OkHttpUtils.getInstance().postJson(this.serverInfo, message);
            if (strPostJson == "" || strPostJson.equals(null)) {
                pLong.setRetryTime(iArrRetryCount[1]);
                return ResultCode.SAR_SERVERCONNECTERR;
            }
            try {
                returnData returndata = (returnData) new sb1().i(strPostJson, returnData.class);
                PHlog.d(this.TAG, "SKF_UnblockPIN: 服务端返回值：" + strPostJson);
                ResultCode httpErrorCode = HttpInfo.parseHttpErrorCode(returndata);
                if (httpErrorCode.value != 0) {
                    return httpErrorCode;
                }
                if (!returndata.getMessage_header().getErrorCode().equals("0")) {
                    pLong.setRetryTime(iArrRetryCount[1]);
                    return ResultCode.SAR_FAIL;
                }
                PHlog.d(this.TAG, "SKF_UnblockPIN: RetryTime：" + RetryTime);
                pLong.setRetryTime(RetryTime);
                this.applicationAndContainerUtils.storePIN(this.applicationDir.getAbsolutePath(), strSubstring, 0, RetryTime);
                return ResultCode.SAR_OK;
            } catch (Exception unused) {
                pLong.setRetryTime(iArrRetryCount[1]);
                return ResultCode.SAR_SERVERCOMMERR;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return ResultCode.SAR_SERVERCONNECTERR;
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalApplication
    public ResultCode SKF_VerifyPIN(long j, String str, PLong pLong) {
        Message message = new Message();
        StringBuilder sbA = ko4.a("SKF_VerifyPIN: applicationDir.getAbsolutePath()：");
        sbA.append(this.applicationDir.getAbsolutePath());
        PHlog.d(this.TAG, sbA.toString());
        int[] iArrRetryCount = this.applicationAndContainerUtils.RetryCount(this.applicationDir.getAbsolutePath());
        StringBuilder sbA2 = ko4.a("SKF_VerifyPIN: 错误次数：");
        sbA2.append(iArrRetryCount[0]);
        PHlog.d(this.TAG, sbA2.toString());
        StringBuilder sbA3 = ko4.a("SKF_VerifyPIN: 剩余次数：");
        sbA3.append(iArrRetryCount[1]);
        PHlog.d(this.TAG, sbA3.toString());
        if (j == 0) {
            String strHashDataWithnotPubKey = this.applicationAndContainerUtils.HashDataWithnotPubKey(str);
            message.getHeader().setBuss_id("18");
            message.getContent().setAdminPIN(strHashDataWithnotPubKey);
        } else {
            if (iArrRetryCount[1] == 0) {
                return ResultCode.SAR_PINLOCKED;
            }
            message.getHeader().setBuss_id(AgooConstants.ACK_BODY_NULL);
            String localPIN = this.applicationAndContainerUtils.getLocalPIN(this.applicationDir.getAbsolutePath());
            if (localPIN == null || localPIN == "") {
                return ResultCode.SAR_DATAKEYERR;
            }
            String strHashDataWithnotPubKey2 = this.applicationAndContainerUtils.HashDataWithnotPubKey(str);
            String strSubstring = strHashDataWithnotPubKey2.substring(0, strHashDataWithnotPubKey2.length() / 2);
            String strSubstring2 = strHashDataWithnotPubKey2.substring(strHashDataWithnotPubKey2.length() / 2);
            if (!strSubstring.equals(localPIN)) {
                pLong.setRetryTime(iArrRetryCount[1] - 1);
                this.applicationAndContainerUtils.storeretryCount(this.applicationDir.getAbsolutePath(), iArrRetryCount[0] + 1, pLong.getRetryTime());
                return ResultCode.SAR_PINERR;
            }
            message.getContent().setPIN(strSubstring2);
        }
        message.getHeader().setVersion("1");
        message.getHeader().setVersion(HttpCode.getVersion());
        message.getHeader().setAuth_Code(HttpCode.getAuth_Code());
        message.getHeader().setApp_id(HttpCode.getApp_id());
        message.getContent().setPIN_ID(this.applicationAndContainerUtils.getPIN_ID(this.applicationDir.getAbsolutePath()));
        message.getContent().setPhoneCode(this.applicationAndContainerUtils.getImie(this.context));
        try {
            String strPostJson = OkHttpUtils.getInstance().postJson(this.serverInfo, message);
            if (strPostJson == "" || strPostJson.equals(null)) {
                return ResultCode.SAR_SERVERCONNECTERR;
            }
            try {
                returnData returndata = (returnData) new sb1().i(strPostJson, returnData.class);
                PHlog.d(this.TAG, "SKF_VerifyPIN: 服务端返回值：" + strPostJson);
                ResultCode httpErrorCode = HttpInfo.parseHttpErrorCode(returndata);
                if (httpErrorCode.value != 0) {
                    pLong.setRetryTime(iArrRetryCount[1] - 1);
                    this.applicationAndContainerUtils.storeretryCount(this.applicationDir.getAbsolutePath(), iArrRetryCount[0] + 1, pLong.getRetryTime());
                    return httpErrorCode;
                }
                if (returndata.getMessage_header().getErrorCode().equals("0")) {
                    pLong.setRetryTime(RetryTime);
                    this.applicationAndContainerUtils.storeretryCount(this.applicationDir.getAbsolutePath(), 0, RetryTime);
                    return ResultCode.SAR_OK;
                }
                pLong.setRetryTime(iArrRetryCount[1] - 1);
                this.applicationAndContainerUtils.storeretryCount(this.applicationDir.getAbsolutePath(), iArrRetryCount[0] + 1, pLong.getRetryTime());
                return ResultCode.SAR_SERVER_PININCORRECT;
            } catch (Exception unused) {
                return ResultCode.SAR_SERVERCOMMERR;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return ResultCode.SAR_SERVERCONNECTERR;
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalApplication
    public String getName() {
        return this.applicationName;
    }

    public ILocalApplicationimp(String str, String str2, Context context, ServerInfo serverInfo) throws SecureCoreException {
        this.applicationDir = null;
        this.TAG = "ILocalApplicationimp";
        this.applicationName = "";
        this.applicationAndContainerUtils = new ApplicationAndContainerUtils();
        this.openContainerList = new ArrayList(16);
        this.context = null;
        this.serverInfo = null;
        File file = new File(str2, str);
        this.applicationDir = file;
        if (file.isDirectory()) {
            this.applicationName = this.applicationDir.getName();
            this.context = context;
            this.serverInfo = serverInfo;
            return;
        }
        throw new SecureCoreException(ResultCode.SAR_APPLICATIONNAMEINVALID.value());
    }
}
