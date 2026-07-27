package com.cntrust.securecore.interfaces.interfaceimp;

import android.content.Context;
import android.util.Log;
import com.bouncycastle.util.a;
import com.cntrust.securecore.CoreLib;
import com.cntrust.securecore.bean.Algorithm;
import com.cntrust.securecore.bean.ContainerType;
import com.cntrust.securecore.bean.ECCCipherBlob;
import com.cntrust.securecore.bean.ECCPublicKeyBlob;
import com.cntrust.securecore.bean.ECCSignatureBlob;
import com.cntrust.securecore.bean.EnvelopedKeyBlob;
import com.cntrust.securecore.bean.FileAttribute;
import com.cntrust.securecore.bean.HttpCode;
import com.cntrust.securecore.bean.Message;
import com.cntrust.securecore.bean.PKI_DATA;
import com.cntrust.securecore.bean.RSAPublicKeyBlob;
import com.cntrust.securecore.bean.ResultCode;
import com.cntrust.securecore.bean.ServerInfo;
import com.cntrust.securecore.bean.returnData;
import com.cntrust.securecore.exception.SecureCoreException;
import com.cntrust.securecore.interfaces.ILocalAgreement;
import com.cntrust.securecore.interfaces.ILocalContainer;
import com.cntrust.securecore.interfaces.ISessionKey;
import com.cntrust.securecore.interfaces.OriginInterfaces.SM2;
import com.cntrust.securecore.interfaces.OriginInterfaces.SignJni;
import com.cntrust.securecore.utils.ApplicationAndContainerUtils;
import com.cntrust.securecore.utils.HextoString;
import com.cntrust.securecore.utils.HttpInfo;
import com.cntrust.securecore.utils.KeyFormatUtils;
import com.cntrust.securecore.utils.OkHttpUtils;
import com.cntrust.securecore.utils.PHlog;
import com.netease.nimlib.sdk.robot.model.RobotMsgType;
import defpackage.ko4;
import defpackage.ro4;
import defpackage.sb1;
import defpackage.uo4;
import defpackage.xo4;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ILocalContainerimp implements ILocalContainer {
    public static int RetryTime = 6;
    public String TAG;
    public ApplicationAndContainerUtils applicationAndContainerUtils;
    public File containerDir;
    public String containerName;
    private Context context;
    public KeyFormatUtils formatUtils;
    private String ip;
    private String port;
    private ServerInfo serverInfo;

    private ILocalContainerimp() {
        this.containerDir = null;
        this.TAG = "ILocalContainerimp";
        this.applicationAndContainerUtils = new ApplicationAndContainerUtils();
        this.formatUtils = new KeyFormatUtils();
        this.context = null;
        this.serverInfo = null;
        this.ip = "";
        this.port = "";
        this.containerName = "";
    }

    private ResultCode SKF_GenECCKeyPair(String str, Algorithm algorithm, ECCPublicKeyBlob eCCPublicKeyBlob) {
        if (this.containerDir == null) {
            return ResultCode.SAR_ALREADYCLOSED;
        }
        if (str == null || str.length() == 0 || eCCPublicKeyBlob == null || algorithm == null) {
            return ResultCode.SAR_OBJERR;
        }
        if (!this.applicationAndContainerUtils.parsePINFarmat(str)) {
            return ResultCode.SAR_PININVALID;
        }
        new File(this.containerDir, "LocalPrivateKey");
        new File(this.containerDir, "LocalPubKey");
        CoreLib coreLib = new CoreLib();
        PKI_DATA pki_data = new PKI_DATA();
        PKI_DATA pki_data2 = new PKI_DATA();
        if (coreLib.SDF_GenerateKeyPair_ECC_PartOne(0L, algorithm.value(), 256, pki_data, pki_data2) != 0) {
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
        byte[] bArr = new byte[32];
        byte[] bArr2 = new byte[32];
        System.arraycopy(pki_data.getValue(), 36, bArr, 0, 32);
        System.arraycopy(pki_data.getValue(), 100, bArr2, 0, 32);
        byte[] bArr3 = new byte[32];
        System.arraycopy(pki_data2.getValue(), 36, bArr3, 0, 32);
        eCCPublicKeyBlob.setXCoordinate(bArr);
        eCCPublicKeyBlob.setYCoordinate(bArr2);
        StringBuilder sbA5 = ko4.a("04");
        sbA5.append(eCCPublicKeyBlob.toString());
        PKI_DATA pki_data3 = new PKI_DATA(HextoString.string2bytes(sbA5.toString()));
        StringBuilder sbA6 = ko4.a("SKF_GenECCKeyPair: 公钥原文：");
        sbA6.append(HextoString.Bytes2HexString(pki_data3.getValue()));
        PHlog.d(this.TAG, sbA6.toString());
        StringBuilder sbA7 = ko4.a("SKF_GenECCKeyPair: 公钥原文长度：");
        sbA7.append(HextoString.Bytes2HexString(pki_data3.getValue()).length());
        PHlog.d(this.TAG, sbA7.toString());
        BigInteger bigInteger = new BigInteger(bArr3);
        StringBuilder sbA8 = ko4.a("SKF_GenECCKeyPair: 最终私钥：");
        sbA8.append(HextoString.bytes2string(bArr3));
        PHlog.d(this.TAG, sbA8.toString());
        SKF_CreateFile("LocalPrivateKey", bigInteger.toByteArray().length);
        SKF_CreateFile("LocalPubKey", pki_data3.getSize());
        SKF_WriteFile("12345678", "LocalPrivateKey", 0, bigInteger.toByteArray(), bigInteger.toByteArray().length);
        SKF_WriteFile("12345678", "LocalPubKey", 0, pki_data3.getValue(), pki_data3.getSize());
        return ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode SKF_CheckKeyPairExistence(boolean z) {
        return this.containerDir == null ? ResultCode.SAR_ALREADYCLOSED : z ? !new File(this.containerDir, "LocalPubKey").exists() ? ResultCode.SAR_KEYNOTFOUNDERR : !new File(this.containerDir, "ServerPubkey").exists() ? ResultCode.SAR_KEYNOTFOUNDERR : ResultCode.SAR_OK : !new File(this.containerDir, "EncPubKey").exists() ? ResultCode.SAR_KEYNOTFOUNDERR : !new File(this.containerDir, "EncPrivKey1").exists() ? ResultCode.SAR_KEYNOTFOUNDERR : ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode SKF_CloseContainer() {
        StringBuilder sbA = ko4.a("SKF_CloseContainer: ........");
        sbA.append(Thread.currentThread().getName());
        PHlog.d(this.TAG, sbA.toString());
        this.containerDir = null;
        return ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode SKF_CreateFile(String str, int i) {
        if (this.containerDir == null) {
            return ResultCode.SAR_ALREADYCLOSED;
        }
        File file = new File(this.containerDir.getAbsolutePath(), str);
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.setLength(i);
            randomAccessFile.close();
            return ResultCode.SAR_OK;
        } catch (IOException e) {
            e.printStackTrace();
            return ResultCode.SAR_FILEERR;
        }
    }

    public ResultCode SKF_CreateLOGFile(String str, int i) {
        if (this.containerDir == null) {
            return ResultCode.SAR_ALREADYCLOSED;
        }
        File file = new File(this.containerDir.getParentFile().getParentFile().getAbsolutePath(), str);
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.setLength(i);
            randomAccessFile.close();
            return ResultCode.SAR_OK;
        } catch (IOException e) {
            e.printStackTrace();
            return ResultCode.SAR_FILEERR;
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode SKF_DeleteFile(String str) {
        if (this.containerDir == null) {
            return ResultCode.SAR_ALREADYCLOSED;
        }
        File file = new File(this.containerDir.getAbsolutePath(), str);
        if (!file.exists()) {
            return ResultCode.SAR_FILENOTEXISTS;
        }
        try {
            return file.delete() ? ResultCode.SAR_OK : ResultCode.SAR_FILEERR;
        } catch (Throwable th) {
            th.printStackTrace();
            return ResultCode.SAR_FILEERR;
        }
    }

    public ResultCode SKF_DeleteLOGFile(String str) {
        if (this.containerDir == null) {
            return ResultCode.SAR_ALREADYCLOSED;
        }
        File file = new File(this.containerDir.getParentFile().getParentFile().getAbsolutePath(), str);
        if (!file.exists()) {
            return ResultCode.SAR_FILENOTEXISTS;
        }
        try {
            return file.delete() ? ResultCode.SAR_OK : ResultCode.SAR_FILEERR;
        } catch (Throwable th) {
            th.printStackTrace();
            return ResultCode.SAR_FILEERR;
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public byte[] SKF_ECCDecrypt(String str, ECCCipherBlob eCCCipherBlob) throws SecureCoreException {
        byte[] bArrSKF_ECCDecrypt1 = null;
        int i = 0;
        while (true) {
            try {
                bArrSKF_ECCDecrypt1 = SKF_ECCDecrypt1(str, eCCCipherBlob);
            } catch (SecureCoreException e) {
                i++;
                StringBuilder sbA = ko4.a("SKF_ECCDecrypt: e1.getError()：");
                sbA.append(e.getError());
                PHlog.d(this.TAG, sbA.toString());
                if (e.getError() == ResultCode.SAR_PINLOCKED.value() || e.getError() == ResultCode.SAR_SERVER_PININCORRECT.value() || e.getError() == ResultCode.SAR_FILENOTEXISTS.value()) {
                    return bArrSKF_ECCDecrypt1;
                }
                if (i == 3) {
                    ResultCode resultCode = ResultCode.SAR_MAX_TIME;
                    throw new SecureCoreException(resultCode.value(), resultCode.toString());
                }
            } catch (Exception unused) {
                i++;
                if (i == 3) {
                    ResultCode resultCode2 = ResultCode.SAR_MAX_TIME;
                    throw new SecureCoreException(resultCode2.value(), resultCode2.toString());
                }
            }
            if (bArrSKF_ECCDecrypt1 != null) {
                PHlog.d(this.TAG, "SKF_ECCDecrypt: pucData!=null");
                break;
            }
            PHlog.d(this.TAG, "SKF_ECCDecrypt: pucData==null");
        }
    }

    public byte[] SKF_ECCDecrypt1(String str, ECCCipherBlob eCCCipherBlob) throws SecureCoreException {
        int[] iArrRetryCount = this.applicationAndContainerUtils.RetryCount(this.containerDir.getParent());
        PKI_DATA pki_data = new PKI_DATA();
        if (iArrRetryCount[1] == 0) {
            ResultCode resultCode = ResultCode.SAR_PINLOCKED;
            throw new SecureCoreException(resultCode.value(), resultCode.toString());
        }
        ApplicationAndContainerUtils applicationAndContainerUtils = this.applicationAndContainerUtils;
        if (!applicationAndContainerUtils.AuthPIN(this.serverInfo, applicationAndContainerUtils.getPIN_ID(this.containerDir.getParentFile().getAbsolutePath()), str, this.containerDir.getParentFile().getAbsolutePath())) {
            this.applicationAndContainerUtils.storeretryCount(this.containerDir.getParent(), iArrRetryCount[0] + 1, iArrRetryCount[1] - 1);
            ResultCode resultCode2 = ResultCode.SAR_PINERR;
            throw new SecureCoreException(resultCode2.value(), resultCode2.toString());
        }
        this.applicationAndContainerUtils.storeretryCount(this.containerDir.getParent(), 0, RetryTime);
        byte[] bArrSKF_ReadFile = SKF_ReadFile(str, "EncPubKeyID", 0, 32);
        byte[] bArrSKF_ReadFile2 = SKF_ReadFile(str, "EncPubKey", 0, 65);
        byte[] bArrSKF_ReadFile3 = SKF_ReadFile(str, "EncPrivKey1", 0, 32);
        byte[] byteArray = eCCCipherBlob.toByteArray();
        StringBuilder sbA = ko4.a("SKF_ECCDecrypt: 加密密文数据：");
        sbA.append(HextoString.bytes2string(byteArray));
        PHlog.d(this.TAG, sbA.toString());
        String strBytes2string = HextoString.bytes2string(bArrSKF_ReadFile2);
        if (!strBytes2string.startsWith("04") && strBytes2string.endsWith(RobotMsgType.WELCOME)) {
            bArrSKF_ReadFile2 = SKF_ReadFile(str, "EncPubKey", 0, 64);
        }
        String strBytes2string2 = HextoString.bytes2string(bArrSKF_ReadFile2);
        PHlog.d(this.TAG, a.a("SKF_ECCDecrypt: 解密使用的公钥：", strBytes2string2));
        String strBytes2string3 = HextoString.bytes2string(bArrSKF_ReadFile);
        if (HextoString.bytes2string(bArrSKF_ReadFile3).startsWith(RobotMsgType.WELCOME)) {
            bArrSKF_ReadFile3 = SKF_ReadFile(str, "EncPrivKey1", 0, 33);
        }
        String strBytes2string4 = HextoString.bytes2string(bArrSKF_ReadFile3);
        PHlog.d(this.TAG, a.a("SKF_ECCDecrypt: 解密使用的私钥：", strBytes2string4));
        SignJni signJni = new SignJni();
        PKI_DATA pki_data2 = new PKI_DATA(byteArray);
        Message message = new Message();
        message.getContent().setID(strBytes2string3);
        message.getContent().setIndataData(HextoString.bytes2string(pki_data2.getValue()));
        message.getContent().setPIN_ID(this.applicationAndContainerUtils.getPIN_ID(this.containerDir.getParentFile().getAbsolutePath()));
        message.getContent().setPhoneCode(this.applicationAndContainerUtils.getImie(this.context));
        message.getHeader().setBuss_id("8");
        message.getHeader().setVersion(HttpCode.getVersion());
        message.getHeader().setAuth_Code(HttpCode.getAuth_Code());
        message.getHeader().setApp_id(HttpCode.getApp_id());
        try {
            String strPostJson = OkHttpUtils.getInstance().postJson(this.serverInfo, message);
            if (strPostJson == "" || strPostJson.equals(null)) {
                throw new SecureCoreException(ResultCode.SAR_SERVERCONNECTERR.value);
            }
            try {
                returnData returndata = (returnData) new sb1().i(strPostJson, returnData.class);
                PHlog.d(this.TAG, "返回值: 错误码：" + strPostJson);
                ResultCode httpErrorCode = HttpInfo.parseHttpErrorCode(returndata);
                if (httpErrorCode.value != 0) {
                    throw new SecureCoreException(httpErrorCode.value);
                }
                if (!returndata.getMessage_header().getErrorCode().equals("0")) {
                    PHlog.d(this.TAG, "SKF_ECCDecrypt: 错误码1111：" + returndata.getMessage_header().getErrorCode());
                    ResultCode resultCode3 = ResultCode.SAR_SERVERCOMMERR;
                    throw new SecureCoreException(resultCode3.value(), resultCode3.toString());
                }
                String r = returndata.getMessage_content().getR();
                PHlog.d(this.TAG, "pucDataB_1Str：" + r);
                PKI_DATA pki_data3 = new PKI_DATA(HextoString.string2bytes(r));
                PKI_DATA pki_data4 = new PKI_DATA(bArrSKF_ReadFile3);
                PHlog.d(this.TAG, a.a("SKF_ECCDecrypt: 读取本地私钥：", strBytes2string4));
                PHlog.d(this.TAG, a.a("SKF_ECCDecrypt: 读取公钥:", strBytes2string2));
                try {
                    int iSDF_ExternalDecrypt_ECC_ph_byKMC_PartOne = signJni.SDF_ExternalDecrypt_ECC_ph_byKMC_PartOne(0L, Algorithm.SGD_SM2_ID, pki_data4, pki_data2, pki_data3, pki_data);
                    if (iSDF_ExternalDecrypt_ECC_ph_byKMC_PartOne != 0) {
                        PHlog.d(this.TAG, xo4.a("SKF_ECCDecrypt: 解密失败", iSDF_ExternalDecrypt_ECC_ph_byKMC_PartOne));
                    }
                    StringBuilder sbA2 = ko4.a("SKF_ECCDecrypt: pucData_1:");
                    sbA2.append(HextoString.bytes2string(pki_data3.getValue()));
                    PHlog.d(this.TAG, sbA2.toString());
                    StringBuilder sbA3 = ko4.a("SKF_ECCDecrypt: 解密结果：");
                    sbA3.append(HextoString.bytes2string(pki_data.getValue()));
                    PHlog.d(this.TAG, sbA3.toString());
                    return pki_data.getValue();
                } catch (Exception e) {
                    e.printStackTrace();
                    throw new SecureCoreException(ResultCode.SAR_CLIENT_ERR.value(), ResultCode.SAR_CLIENT_ERR.toString());
                }
            } catch (Exception unused) {
                throw new SecureCoreException(ResultCode.SAR_SERVERCOMMERR.value);
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            throw new SecureCoreException(ResultCode.SAR_SERVERCONNECTERR.value);
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public byte[] SKF_ECCDecrypt_Sign(String str, ECCCipherBlob eCCCipherBlob) throws SecureCoreException {
        int[] iArrRetryCount = this.applicationAndContainerUtils.RetryCount(this.containerDir.getParent());
        if (iArrRetryCount[1] == 0) {
            ResultCode resultCode = ResultCode.SAR_PINLOCKED;
            throw new SecureCoreException(resultCode.value(), resultCode.toString());
        }
        ApplicationAndContainerUtils applicationAndContainerUtils = this.applicationAndContainerUtils;
        if (!applicationAndContainerUtils.AuthPIN(this.serverInfo, applicationAndContainerUtils.getPIN_ID(this.containerDir.getParentFile().getAbsolutePath()), str, this.containerDir.getParentFile().getAbsolutePath())) {
            this.applicationAndContainerUtils.storeretryCount(this.containerDir.getParent(), iArrRetryCount[0] + 1, iArrRetryCount[1] - 1);
            ResultCode resultCode2 = ResultCode.SAR_PINERR;
            throw new SecureCoreException(resultCode2.value(), resultCode2.toString());
        }
        this.applicationAndContainerUtils.storeretryCount(this.containerDir.getParent(), 0, RetryTime);
        SignJni signJni = new SignJni();
        try {
            byte[] bArrSKF_ReadFile = SKF_ReadFile(str, "LocalPrivateKey", 0, 32);
            if (HextoString.bytes2string(bArrSKF_ReadFile).startsWith(RobotMsgType.WELCOME)) {
                bArrSKF_ReadFile = SKF_ReadFile(str, "LocalPrivateKey", 0, 33);
            }
            PKI_DATA pki_data = new PKI_DATA(bArrSKF_ReadFile);
            new PKI_DATA();
            try {
                String strBytes2string = HextoString.bytes2string(SKF_ReadFile(str, "ServerPubkeyID", 0, 32));
                sb1 sb1Var = new sb1();
                Message message = new Message();
                message.getHeader().setBuss_id("17");
                message.getHeader().setVersion(HttpCode.getVersion());
                message.getHeader().setAuth_Code(HttpCode.getAuth_Code());
                message.getHeader().setApp_id(HttpCode.getApp_id());
                message.getContent().setID(strBytes2string);
                message.getContent().setPhoneCode(this.applicationAndContainerUtils.getImie(this.context));
                message.getContent().setPIN_ID(this.applicationAndContainerUtils.getPIN_ID(this.containerDir.getParentFile().getAbsolutePath()));
                message.getContent().setIndataData(HextoString.bytes2string(eCCCipherBlob.toByteArray()));
                StringBuilder sbA = ko4.a("extoString.bytes2string(cipherData.toByteArray：");
                sbA.append(HextoString.bytes2string(eCCCipherBlob.toByteArray()));
                PHlog.d(this.TAG, sbA.toString());
                try {
                    String strPostJson = OkHttpUtils.getInstance().postJson(this.serverInfo, message);
                    if (strPostJson == "" || strPostJson.equals(null)) {
                        throw new SecureCoreException(ResultCode.SAR_SERVERCONNECTERR.value);
                    }
                    returnData returndata = (returnData) sb1Var.i(strPostJson, returnData.class);
                    PHlog.d(this.TAG, a.a("SKF_ECCDecrypt_Sign:::::::: 返回：", strPostJson));
                    ResultCode httpErrorCode = HttpInfo.parseHttpErrorCode(returndata);
                    if (httpErrorCode.value != 0) {
                        throw new SecureCoreException(httpErrorCode.value);
                    }
                    if (!returndata.getMessage_header().getErrorCode().equals("0")) {
                        throw new SecureCoreException(ResultCode.SAR_SERVERFAILEDSPECIFIED.value);
                    }
                    String r = returndata.getMessage_content().getR();
                    PKI_DATA pki_data2 = new PKI_DATA();
                    if (signJni.SDF_ExternalDecrypt_ECC_PartTwo(0L, Algorithm.SGD_SM2_ID, pki_data, new PKI_DATA(HextoString.string2bytes(r)), pki_data2) != 0) {
                        Log.e(this.TAG, "SKF_ECCDecrypt_Sign: 解密出错");
                        throw new SecureCoreException(ResultCode.SAR_DECRYPTERR.value);
                    }
                    PKI_DATA pki_data3 = new PKI_DATA(eCCCipherBlob.toByteArray());
                    PKI_DATA pki_data4 = new PKI_DATA();
                    if (signJni.SDF_ExternalDecrypt_ECC_PartOne_2(0L, Algorithm.SGD_SM2_ID, pki_data2, pki_data3, pki_data4) != 0) {
                        Log.e(this.TAG, "SKF_ECCDecrypt_Sign: 解密出错");
                        throw new SecureCoreException(ResultCode.SAR_DECRYPTERR.value);
                    }
                    StringBuilder sbA2 = ko4.a("SKF_ECCDecrypt: t1:");
                    sbA2.append(HextoString.bytes2string(pki_data3.getValue()));
                    PHlog.d(this.TAG, sbA2.toString());
                    StringBuilder sbA3 = ko4.a("SKF_ECCDecrypt: 解密结果：");
                    sbA3.append(HextoString.bytes2string(pki_data4.getValue()));
                    PHlog.d(this.TAG, sbA3.toString());
                    return pki_data4.getValue();
                } catch (IOException e) {
                    e.printStackTrace();
                    throw new SecureCoreException(ResultCode.SAR_SERVERCONNECTERR.value);
                }
            } catch (SecureCoreException e2) {
                e2.printStackTrace();
                throw new SecureCoreException(ResultCode.SAR_FILENOTEXISTS.value);
            }
        } catch (SecureCoreException e3) {
            e3.printStackTrace();
            throw new SecureCoreException(ResultCode.SAR_FILENOTEXISTS.value);
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ISessionKey SKF_ECCExportSessionKey(Algorithm algorithm, ECCPublicKeyBlob eCCPublicKeyBlob, ECCCipherBlob eCCCipherBlob) throws SecureCoreException {
        SignJni signJni = new SignJni();
        StringBuilder sbA = ko4.a("SKF_ECCExportSessionKey: 算法类型：");
        sbA.append(algorithm.name());
        PHlog.d(this.TAG, sbA.toString());
        ISessionKeyimp iSessionKeyimp = new ISessionKeyimp(algorithm.name());
        String key = iSessionKeyimp.getKey();
        String strA = a.a("04", eCCPublicKeyBlob.toString());
        if (strA.length() < 128) {
            throw new SecureCoreException(ResultCode.SAR_INVALIDPARAMERR.value());
        }
        PKI_DATA pki_data = new PKI_DATA(HextoString.string2bytes(strA));
        PKI_DATA pki_data2 = new PKI_DATA(HextoString.string2bytes(key));
        PKI_DATA pki_data3 = new PKI_DATA();
        if (signJni.SDF_ExternalEncrypt_ECC(0L, Algorithm.SGD_SM2_ID, pki_data, pki_data2, pki_data3) != 0) {
            throw new SecureCoreException(ResultCode.SAR_ENCRYPTERR.value());
        }
        StringBuilder sbA2 = ko4.a("SKF_ECCExportSessionKey111111: pucEncData.getValue()：");
        sbA2.append(HextoString.bytes2string(pki_data3.getValue()));
        PHlog.d(this.TAG, sbA2.toString());
        byte[] bArr = new byte[32];
        byte[] bArr2 = new byte[32];
        byte[] bArr3 = new byte[32];
        byte[] bArr4 = new byte[pki_data3.getSize() - 97];
        System.arraycopy(pki_data3.getValue(), 1, bArr, 0, 32);
        System.arraycopy(pki_data3.getValue(), 33, bArr2, 0, 32);
        System.arraycopy(pki_data3.getValue(), 65, bArr4, 0, pki_data3.getSize() - 97);
        System.arraycopy(pki_data3.getValue(), (pki_data3.getSize() - 97) + 65, bArr3, 0, 32);
        StringBuilder sbA3 = ko4.a("SKF_ECCExportSessionKey: XBytes：");
        sbA3.append(HextoString.bytes2string(bArr));
        PHlog.d(this.TAG, sbA3.toString());
        StringBuilder sbA4 = ko4.a("SKF_ECCExportSessionKey: YBytes：");
        sbA4.append(HextoString.bytes2string(bArr2));
        PHlog.d(this.TAG, sbA4.toString());
        StringBuilder sbA5 = ko4.a("SKF_ECCExportSessionKey: HashBytes：");
        sbA5.append(HextoString.bytes2string(bArr3));
        PHlog.d(this.TAG, sbA5.toString());
        StringBuilder sbA6 = ko4.a("SKF_ECCExportSessionKey: CipherBytes：");
        sbA6.append(HextoString.bytes2string(bArr4));
        PHlog.d(this.TAG, sbA6.toString());
        eCCCipherBlob.setXCoordinate(bArr);
        eCCCipherBlob.setYCoordinate(bArr2);
        eCCCipherBlob.setHash(bArr3);
        eCCCipherBlob.setCipher(bArr4);
        return iSessionKeyimp;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode SKF_ECCHashAndSignData(String str, byte[] bArr, ECCSignatureBlob eCCSignatureBlob) {
        String str2;
        String str3;
        String str4;
        String str5;
        int i;
        String str6;
        String str7;
        ResultCode resultCode;
        ResultCode resultCode2;
        String strBytes2string;
        ResultCode resultCodeSKF_ECCSignData1;
        String strBytes2string2;
        new CoreLib();
        int[] iArrRetryCount = this.applicationAndContainerUtils.RetryCount(this.containerDir.getParent());
        if (iArrRetryCount[1] == 0) {
            return ResultCode.SAR_PINLOCKED;
        }
        String localPIN = this.applicationAndContainerUtils.getLocalPIN(this.containerDir.getParent());
        if (localPIN != null) {
            String str8 = "";
            if (localPIN != "") {
                String strHashDataWithnotPubKey = this.applicationAndContainerUtils.HashDataWithnotPubKey(str);
                String strSubstring = strHashDataWithnotPubKey.substring(0, strHashDataWithnotPubKey.length() / 2);
                PHlog.d(this.TAG, a.a(" SKF_ECCSignData  localPIN=====", localPIN));
                PHlog.d(this.TAG, a.a(" SKF_ECCSignData  localcheckLocalPIN=====", strSubstring));
                if (!strSubstring.equals(localPIN)) {
                    this.applicationAndContainerUtils.storeretryCount(this.containerDir.getParent(), iArrRetryCount[0] + 1, iArrRetryCount[1] - 1);
                    return ResultCode.SAR_PINERR;
                }
                this.applicationAndContainerUtils.storeretryCount(this.containerDir.getParent(), 0, RetryTime);
                if (this.containerDir == null) {
                    return ResultCode.SAR_ALREADYCLOSED;
                }
                byte[] bArrSKF_ReadFile = new byte[65];
                try {
                    bArrSKF_ReadFile = SKF_ReadFile(str, "ServerPubkey", 0, 65);
                    PHlog.d(this.TAG, "SKF_ECCHashAndSignData: 服务端公钥：" + HextoString.bytes2string(bArrSKF_ReadFile));
                } catch (SecureCoreException e) {
                    e.printStackTrace();
                }
                String strSubstring2 = HextoString.bytes2string(bArrSKF_ReadFile).substring(2);
                byte[] bArrString2bytes = HextoString.string2bytes(strSubstring2.substring(0, strSubstring2.length() / 2));
                StringBuilder sbA = ko4.a("SKF_ECCHashAndSignData: X的值为：");
                sbA.append(HextoString.bytes2string(bArrString2bytes));
                PHlog.d(this.TAG, sbA.toString());
                byte[] bArrString2bytes2 = HextoString.string2bytes(strSubstring2.substring(strSubstring2.length() / 2));
                StringBuilder sbA2 = ko4.a("SKF_ECCHashAndSignData: Y的值为：");
                sbA2.append(HextoString.bytes2string(bArrString2bytes2));
                PHlog.d(this.TAG, sbA2.toString());
                ECCPublicKeyBlob eCCPublicKeyBlob = new ECCPublicKeyBlob();
                eCCPublicKeyBlob.setXCoordinate(bArrString2bytes);
                eCCPublicKeyBlob.setYCoordinate(bArrString2bytes2);
                PKI_DATA pki_data = new PKI_DATA("1234567812345678");
                PKI_DATA pki_data2 = new PKI_DATA(bArr);
                PKI_DATA pki_data3 = new PKI_DATA();
                StringBuilder sbA3 = uo4.a("00010000", "0000000000000000000000000000000000000000000000000000000000000000");
                sbA3.append(HextoString.bytes2string(bArrString2bytes));
                sbA3.append("0000000000000000000000000000000000000000000000000000000000000000");
                sbA3.append(HextoString.bytes2string(bArrString2bytes2));
                PKI_DATA pki_data4 = new PKI_DATA(HextoString.string2bytes(sbA3.toString()));
                StringBuilder sbA4 = ko4.a("SKF_ECCHashAndSignData: pucPublicKey：");
                sbA4.append(HextoString.bytes2string(pki_data4.getValue()));
                PHlog.d(this.TAG, sbA4.toString());
                SM2 sm2Instance = SM2.Instance();
                PKI_DATA pki_data5 = new PKI_DATA(bArrSKF_ReadFile);
                sm2Instance.sm3Digest.SM32hash(pki_data2, pki_data5, pki_data, pki_data3);
                PHlog.d(this.TAG, "SDF_Hash：-1");
                StringBuilder sbA5 = ko4.a("SKF_ECCHashAndSignData: pucHash：");
                sbA5.append(HextoString.bytes2string(pki_data3.getValue()));
                PHlog.d(this.TAG, sbA5.toString());
                byte[] value = pki_data3.getValue();
                StringBuilder sbA6 = ko4.a("SKF_ECCHashAndSignData: hashData：");
                sbA6.append(HextoString.bytes2string(value));
                PHlog.d(this.TAG, sbA6.toString());
                ResultCode resultCodeSKF_ECCVerify = ResultCode.SAR_FAIL;
                ResultCode resultCode3 = resultCodeSKF_ECCVerify;
                int i2 = 0;
                while (true) {
                    str2 = "SKF_ECCSignData: 从本地读取的私钥：";
                    str3 = "Imei===";
                    str4 = str8;
                    ResultCode resultCode4 = resultCode3;
                    str5 = "signature===";
                    ResultCode resultCode5 = resultCodeSKF_ECCVerify;
                    i = 3;
                    if (i2 >= 3) {
                        str6 = "pri1Str===";
                        str7 = "rCodeSign===";
                        resultCode = resultCode4;
                        resultCode2 = resultCode5;
                        break;
                    }
                    resultCodeSKF_ECCSignData1 = SKF_ECCSignData1(str, value, eCCSignatureBlob);
                    StringBuilder sbA7 = ko4.a("SKF_ECCHashAndSignData:  rCode.value：");
                    sbA7.append(resultCodeSKF_ECCSignData1.value);
                    PHlog.d(this.TAG, sbA7.toString());
                    int i3 = resultCodeSKF_ECCSignData1.value;
                    if (i3 == ResultCode.SAR_FILENOTEXISTS.value || i3 == ResultCode.SAR_SERVER_PININCORRECT.value || i3 == ResultCode.SAR_PINLOCKED.value || i3 == ResultCode.SAR_PININVALID.value || (i3 >= ResultCode.SAR_SERVER_INVALIDPARAMERR.value && i3 <= ResultCode.SAR_SERVER_VERIFY_RR.value)) {
                        break;
                    }
                    if (i3 != 0) {
                        resultCodeSKF_ECCVerify = resultCodeSKF_ECCSignData1;
                    } else {
                        try {
                            resultCodeSKF_ECCVerify = this.formatUtils.SKF_ECCVerify(eCCPublicKeyBlob, value, eCCSignatureBlob);
                            if (resultCodeSKF_ECCVerify.value == 0) {
                                resultCode2 = resultCodeSKF_ECCVerify;
                                resultCode = resultCodeSKF_ECCSignData1;
                                str7 = "rCodeSign===";
                                str6 = "pri1Str===";
                                str2 = "SKF_ECCSignData: 从本地读取的私钥：";
                                str3 = "Imei===";
                                break;
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            PHlog.setException("签名报错", e2);
                            StringBuilder sbA8 = uo4.a("pucPublicKey===" + HextoString.bytes2string(pki_data5.getValue()) + "||", "hashData===");
                            sbA8.append(HextoString.bytes2string(value));
                            sbA8.append("||");
                            String string = sbA8.toString();
                            try {
                                strBytes2string2 = HextoString.bytes2string(SKF_ReadFile(str, "ServerPubkeyID", 0, 32));
                            } catch (SecureCoreException e3) {
                                e3.printStackTrace();
                                strBytes2string2 = str4;
                            }
                            String str9 = string + "id===" + strBytes2string2 + "||";
                            String imie = this.applicationAndContainerUtils.getImie(this.context);
                            if (imie == null) {
                                return ResultCode.SAR_HARDWAREERR;
                            }
                            String str10 = str9 + "Imei===" + imie + "||";
                            String signPriKey = this.formatUtils.getSignPriKey(this);
                            PHlog.d(this.TAG, a.a("SKF_ECCSignData: 从本地读取的私钥：", signPriKey));
                            StringBuilder sbA9 = uo4.a(str10 + "pri1Str===" + signPriKey + "||", "rCodeSign===");
                            sbA9.append(resultCodeSKF_ECCSignData1.value);
                            sbA9.append("||");
                            String string2 = sbA9.toString();
                            if (eCCSignatureBlob.getR() != null) {
                                StringBuilder sbA10 = uo4.a(string2, str5);
                                sbA10.append(HextoString.bytes2string(eCCSignatureBlob.getSigndata().getValue()));
                                sbA10.append("||");
                                string2 = ro4.a(e2, sbA10);
                            }
                            SKF_DeleteLOGFile("errorlog");
                            SKF_WritelogFile("errorlog", string2);
                            return ResultCode.SAR_VERIFY_SIGN;
                        }
                    }
                    i2++;
                    resultCode3 = resultCodeSKF_ECCSignData1;
                    str8 = str4;
                }
                resultCode2 = resultCodeSKF_ECCSignData1;
                str7 = "rCodeSign===";
                str6 = "pri1Str===";
                str2 = "SKF_ECCSignData: 从本地读取的私钥：";
                str3 = "Imei===";
                str5 = str5;
                resultCode = resultCode2;
                i = 3;
                if (i2 != i) {
                    return resultCode2;
                }
                StringBuilder sbA11 = ko4.a("pucPublicKey===");
                sbA11.append(HextoString.bytes2string(pki_data5.getValue()));
                sbA11.append("||");
                StringBuilder sbA12 = uo4.a(sbA11.toString(), "hashData===");
                sbA12.append(HextoString.bytes2string(value));
                sbA12.append("||");
                String string3 = sbA12.toString();
                try {
                    strBytes2string = HextoString.bytes2string(SKF_ReadFile(str, "ServerPubkeyID", 0, 32));
                } catch (SecureCoreException e4) {
                    e4.printStackTrace();
                    strBytes2string = str4;
                }
                String str11 = string3 + "id===" + strBytes2string + "||";
                String imie2 = this.applicationAndContainerUtils.getImie(this.context);
                if (imie2 == null) {
                    return ResultCode.SAR_HARDWAREERR;
                }
                String str12 = str11 + str3 + imie2 + "||";
                String signPriKey2 = this.formatUtils.getSignPriKey(this);
                PHlog.d(this.TAG, a.a(str2, signPriKey2));
                StringBuilder sbA13 = uo4.a(str12 + str6 + signPriKey2 + "||", str7);
                sbA13.append(resultCode.value);
                sbA13.append("||");
                String string4 = sbA13.toString();
                if (eCCSignatureBlob.getR() != null) {
                    StringBuilder sbA14 = uo4.a(string4, str5);
                    sbA14.append(HextoString.bytes2string(eCCSignatureBlob.getSigndata().getValue()));
                    sbA14.append("||");
                    string4 = sbA14.toString();
                }
                Log.i(this.TAG, "SKF_ECCHashAndSignData: templog：" + string4);
                SKF_DeleteLOGFile("errorlog");
                SKF_WritelogFile("errorlog", string4);
                try {
                    byte[] bArrSKF_ReadLOGFile = SKF_ReadLOGFile("errorlog", 0, 10000);
                    Log.i(this.TAG, "SKF_ECCHashAndSignData: templogByte：" + new String(bArrSKF_ReadLOGFile));
                } catch (SecureCoreException e5) {
                    e5.printStackTrace();
                }
                return ResultCode.SAR_MAX_TIME;
            }
        }
        return ResultCode.SAR_DATAKEYERR;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode SKF_ECCSignData(String str, byte[] bArr, ECCSignatureBlob eCCSignatureBlob) {
        new PKI_DATA();
        new PKI_DATA();
        ResultCode resultCodeSKF_ECCSignData1 = ResultCode.SAR_FAIL;
        new CoreLib();
        int[] iArrRetryCount = this.applicationAndContainerUtils.RetryCount(this.containerDir.getParent());
        if (iArrRetryCount[1] == 0) {
            return ResultCode.SAR_PINLOCKED;
        }
        String localPIN = this.applicationAndContainerUtils.getLocalPIN(this.containerDir.getParent());
        if (localPIN == null || localPIN == "") {
            return ResultCode.SAR_DATAKEYERR;
        }
        String strHashDataWithnotPubKey = this.applicationAndContainerUtils.HashDataWithnotPubKey(str);
        String strSubstring = strHashDataWithnotPubKey.substring(0, strHashDataWithnotPubKey.length() / 2);
        PHlog.d(this.TAG, a.a(" SKF_ECCSignData  localPIN=====", localPIN));
        PHlog.d(this.TAG, a.a(" SKF_ECCSignData  localcheckLocalPIN=====", strSubstring));
        if (!strSubstring.equals(localPIN)) {
            this.applicationAndContainerUtils.storeretryCount(this.containerDir.getParent(), iArrRetryCount[0] + 1, iArrRetryCount[1] - 1);
            return ResultCode.SAR_PINERR;
        }
        this.applicationAndContainerUtils.storeretryCount(this.containerDir.getParent(), 0, RetryTime);
        if (this.containerDir == null) {
            return ResultCode.SAR_ALREADYCLOSED;
        }
        byte[] bArrSKF_ReadFile = new byte[65];
        try {
            bArrSKF_ReadFile = SKF_ReadFile(str, "ServerPubkey", 0, 65);
            PHlog.d(this.TAG, "SKF_ECCHashAndSignData: 服务端公钥：" + HextoString.bytes2string(bArrSKF_ReadFile));
        } catch (SecureCoreException e) {
            e.printStackTrace();
        }
        String strSubstring2 = HextoString.bytes2string(bArrSKF_ReadFile).substring(2);
        byte[] bArrString2bytes = HextoString.string2bytes(strSubstring2.substring(0, strSubstring2.length() / 2));
        StringBuilder sbA = ko4.a("SKF_ECCHashAndSignData: X的值为：");
        sbA.append(HextoString.bytes2string(bArrString2bytes));
        PHlog.d(this.TAG, sbA.toString());
        byte[] bArrString2bytes2 = HextoString.string2bytes(strSubstring2.substring(strSubstring2.length() / 2));
        StringBuilder sbA2 = ko4.a("SKF_ECCHashAndSignData: Y的值为：");
        sbA2.append(HextoString.bytes2string(bArrString2bytes2));
        PHlog.d(this.TAG, sbA2.toString());
        ECCPublicKeyBlob eCCPublicKeyBlob = new ECCPublicKeyBlob();
        eCCPublicKeyBlob.setXCoordinate(bArrString2bytes);
        eCCPublicKeyBlob.setYCoordinate(bArrString2bytes2);
        int i = 0;
        while (i < 3) {
            resultCodeSKF_ECCSignData1 = SKF_ECCSignData1(str, bArr, eCCSignatureBlob);
            StringBuilder sbA3 = ko4.a("SKF_ECCHashAndSignData:  rCode.value：");
            sbA3.append(resultCodeSKF_ECCSignData1.value);
            PHlog.d(this.TAG, sbA3.toString());
            int i2 = resultCodeSKF_ECCSignData1.value;
            if (i2 == ResultCode.SAR_SERVER_PININCORRECT.value || i2 == ResultCode.SAR_PININCORRECT.value || i2 == ResultCode.SAR_PINLOCKED.value || i2 == ResultCode.SAR_PININVALID.value) {
                break;
            }
            if (i2 == 0) {
                try {
                    resultCodeSKF_ECCSignData1 = this.formatUtils.SKF_ECCVerify(eCCPublicKeyBlob, bArr, eCCSignatureBlob);
                    if (resultCodeSKF_ECCSignData1.value == 0) {
                        break;
                    }
                    try {
                        Thread.sleep(1000L);
                    } catch (Exception unused) {
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    PHlog.setException("签名报错", e2);
                }
            }
            i++;
        }
        return i == 3 ? ResultCode.SAR_MAX_TIME : resultCodeSKF_ECCSignData1;
    }

    public ResultCode SKF_ECCSignData1(String str, byte[] bArr, ECCSignatureBlob eCCSignatureBlob) {
        String strBytes2string;
        int i;
        PKI_DATA pki_data = new PKI_DATA();
        PKI_DATA pki_data2 = new PKI_DATA();
        CoreLib coreLib = new CoreLib();
        if (this.containerDir == null) {
            return ResultCode.SAR_ALREADYCLOSED;
        }
        long jSDF_ExternalSign_ECC_PartOne_1 = coreLib.SDF_ExternalSign_ECC_PartOne_1(0L, Algorithm.SGD_SM2_1.value(), pki_data, pki_data2);
        StringBuilder sbA = ko4.a("SDF_ExternalSign_ECC_PartOne_1: Q1:");
        sbA.append(HextoString.bytes2string(pki_data.getValue()));
        PHlog.d(this.TAG, sbA.toString());
        StringBuilder sbA2 = ko4.a("SDF_ExternalSign_ECC_PartOne_1: K1:");
        sbA2.append(HextoString.bytes2string(pki_data2.getValue()));
        PHlog.d(this.TAG, sbA2.toString());
        if (jSDF_ExternalSign_ECC_PartOne_1 != 0) {
            return ResultCode.ErrorCode(jSDF_ExternalSign_ECC_PartOne_1);
        }
        try {
            strBytes2string = HextoString.bytes2string(SKF_ReadFile(str, "ServerPubkeyID", 0, 32));
        } catch (SecureCoreException e) {
            e.printStackTrace();
            strBytes2string = "";
        }
        byte[] bArr2 = new byte[32];
        byte[] bArr3 = new byte[32];
        System.arraycopy(pki_data.getValue(), 36, bArr2, 0, 32);
        System.arraycopy(pki_data.getValue(), 100, bArr3, 0, 32);
        String str2 = HextoString.bytes2string(bArr2) + HextoString.bytes2string(bArr3);
        Message message = new Message();
        message.getHeader().setBuss_id("2");
        message.getHeader().setVersion(HttpCode.getVersion());
        message.getHeader().setAuth_Code(HttpCode.getAuth_Code());
        message.getHeader().setApp_id(HttpCode.getApp_id());
        message.getContent().setPIN(this.applicationAndContainerUtils.getServerPIN(str));
        message.getContent().setAsyAlgo("sm2");
        message.getContent().setQ1(str2);
        message.getContent().setID(strBytes2string);
        message.getContent().setIndataData(HextoString.bytes2string(bArr));
        String imie = this.applicationAndContainerUtils.getImie(this.context);
        if (imie == null) {
            return ResultCode.SAR_HARDWAREERR;
        }
        message.getContent().setPhoneCode(imie);
        message.getContent().setPIN_ID(this.applicationAndContainerUtils.getPIN_ID(this.containerDir.getParentFile().getAbsolutePath()));
        try {
            String strPostJson = OkHttpUtils.getInstance().postJson(this.serverInfo, message);
            if (strPostJson == "" || strPostJson.equals(null)) {
                return ResultCode.SAR_SERVERCONNECTERR;
            }
            try {
                returnData returndata = (returnData) new sb1().i(strPostJson, returnData.class);
                ResultCode httpErrorCode = HttpInfo.parseHttpErrorCode(returndata);
                if (httpErrorCode.value != 0) {
                    return httpErrorCode;
                }
                if (!returndata.getMessage_header().getErrorCode().equals("0")) {
                    return ResultCode.SAR_OBJERR;
                }
                String r = returndata.getMessage_content().getR();
                String s2 = returndata.getMessage_content().getS2();
                String s3 = returndata.getMessage_content().getS3();
                PKI_DATA pki_data3 = new PKI_DATA(HextoString.string2bytes("000100000000000000000000000000000000000000000000000000000000000000000000" + r));
                PKI_DATA pki_data4 = new PKI_DATA(HextoString.string2bytes("000100000000000000000000000000000000000000000000000000000000000000000000" + s2));
                PKI_DATA pki_data5 = new PKI_DATA(HextoString.string2bytes("000100000000000000000000000000000000000000000000000000000000000000000000" + s3));
                new PKI_DATA();
                String signPriKey = this.formatUtils.getSignPriKey(this);
                PHlog.d(this.TAG, "SKF_ECCSignData: 从本地读取的私钥：" + signPriKey);
                PKI_DATA pki_data6 = new PKI_DATA(HextoString.string2bytes("000100000000000000000000000000000000000000000000000000000000000000000000" + signPriKey));
                new PKI_DATA();
                PKI_DATA pki_data7 = new PKI_DATA();
                long jSDF_ExternalSign_ECC_PartOne_2 = coreLib.SDF_ExternalSign_ECC_PartOne_2(0L, Algorithm.SGD_SM2_1.value(), pki_data6, pki_data2, pki_data3, pki_data4, pki_data5, pki_data7);
                PHlog.d(this.TAG, "SKF_ECCSignData1: SDF_ExternalSign_ECC_PartOne_2：" + jSDF_ExternalSign_ECC_PartOne_2);
                if (jSDF_ExternalSign_ECC_PartOne_2 != 0) {
                    return ResultCode.ErrorCode(jSDF_ExternalSign_ECC_PartOne_2);
                }
                byte[] bArr4 = new byte[64];
                System.arraycopy(pki_data7.getValue(), 32, bArr4, 0, 32);
                System.arraycopy(pki_data7.getValue(), 96, bArr4, 32, 32);
                PKI_DATA pki_data8 = new PKI_DATA(bArr4);
                PHlog.d(this.TAG, "SKF_ECCSignData1: outSignData：" + HextoString.Bytes2HexString(pki_data8.getValue()));
                PHlog.d(this.TAG, "SKF_ECCSignData1: 从本地读取的私钥：" + signPriKey);
                byte[] value = pki_data8.getValue();
                byte[] bArr5 = new byte[32];
                byte[] bArr6 = new byte[32];
                if (value[0] == 0) {
                    System.arraycopy(value, 1, bArr5, 0, 32);
                    i = 33;
                } else {
                    System.arraycopy(value, 0, bArr5, 0, 32);
                    i = 32;
                }
                if (value[i] == 0) {
                    System.arraycopy(value, i + 1, bArr6, 0, 32);
                } else {
                    System.arraycopy(value, i, bArr6, 0, 32);
                }
                eCCSignatureBlob.setS(bArr6);
                eCCSignatureBlob.setR(bArr5);
                PHlog.d(this.TAG, "SKF_ECCSignData: 最终签名值：" + HextoString.bytes2string(pki_data8.getValue()));
                return ResultCode.SAR_OK;
            } catch (Exception unused) {
                return ResultCode.SAR_SERVERCOMMERR;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            return ResultCode.SAR_SERVERCONNECTERR;
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode SKF_EnumFiles(List<String> list) {
        File file = this.containerDir;
        if (file == null) {
            return ResultCode.SAR_ALREADYCLOSED;
        }
        if (list == null) {
            return ResultCode.SAR_OBJERR;
        }
        for (File file2 : file.listFiles()) {
            if (file2.isFile()) {
                list.add(file2.getName());
            }
        }
        return ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public byte[] SKF_ExportCertificate(boolean z) throws SecureCoreException {
        if (this.containerDir == null) {
            throw new SecureCoreException(ResultCode.SAR_ALREADYCLOSED.value());
        }
        if (!z) {
            File file = new File(this.containerDir, "encryptCert");
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[Long.valueOf(file.length()).intValue()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                return bArr;
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                throw new SecureCoreException(ResultCode.SAR_CERTNOTFOUNDERR.value());
            } catch (IOException e2) {
                e2.printStackTrace();
                throw new SecureCoreException(ResultCode.SAR_READFILEERR.value());
            }
        }
        File file2 = new File(this.containerDir, "signCert");
        byte[] bArr2 = new byte[Long.valueOf(file2.length()).intValue()];
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file2);
            fileInputStream2.read(bArr2);
            fileInputStream2.close();
            return bArr2;
        } catch (FileNotFoundException e3) {
            e3.printStackTrace();
            throw new SecureCoreException(ResultCode.SAR_CERTNOTFOUNDERR.value());
        } catch (IOException e4) {
            e4.printStackTrace();
            throw new SecureCoreException(ResultCode.SAR_READFILEERR.value());
        } catch (Exception e5) {
            e5.printStackTrace();
            throw new SecureCoreException(ResultCode.SAR_READFILEERR.value(), e5.getMessage());
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public byte[] SKF_ExportPublicKey(boolean z) throws SecureCoreException {
        if (z) {
            try {
                return HextoString.string2bytes(this.formatUtils.getSignPubKey(this));
            } catch (SecureCoreException e) {
                throw e;
            }
        }
        try {
            byte[] bArrSKF_ReadFile = SKF_ReadFile("12345678", "EncPubKey", 0, 65);
            if (bArrSKF_ReadFile == null) {
                throw new SecureCoreException(ResultCode.SAR_DATAKEYERR.value(), ResultCode.SAR_ALREADYCLOSED.toString());
            }
            if (!HextoString.bytes2string(bArrSKF_ReadFile).substring(2).contains(RobotMsgType.WELCOME)) {
                return bArrSKF_ReadFile;
            }
            byte[] bArrSKF_ReadFile2 = SKF_ReadFile("12345678", "EncPubKey", 0, 66);
            if (bArrSKF_ReadFile2 == null) {
                throw new SecureCoreException(ResultCode.SAR_DATAKEYERR.value(), ResultCode.SAR_ALREADYCLOSED.toString());
            }
            String strSubstring = HextoString.bytes2string(bArrSKF_ReadFile2).substring(2);
            if (strSubstring.startsWith(RobotMsgType.WELCOME)) {
                strSubstring = strSubstring.substring(2);
            }
            if (!strSubstring.contains(RobotMsgType.WELCOME)) {
                return bArrSKF_ReadFile2;
            }
            byte[] bArrSKF_ReadFile3 = SKF_ReadFile("12345678", "EncPubKey", 0, 67);
            if (bArrSKF_ReadFile3 != null) {
                return bArrSKF_ReadFile3;
            }
            throw new SecureCoreException(ResultCode.SAR_DATAKEYERR.value(), ResultCode.SAR_ALREADYCLOSED.toString());
        } catch (Exception unused) {
            throw new SecureCoreException(ResultCode.SAR_DATAKEYERR.value(), ResultCode.SAR_ALREADYCLOSED.toString());
        }
    }

    public ResultCode SKF_GenECCKeyPair1(String str, Algorithm algorithm, String str2, String str3, List<ServerInfo> list, ECCPublicKeyBlob eCCPublicKeyBlob) {
        if (this.containerDir == null) {
            return ResultCode.SAR_ALREADYCLOSED;
        }
        if (str == null || algorithm == null || str2 == null || str3 == null || list == null || eCCPublicKeyBlob == null) {
            return ResultCode.SAR_OBJERR;
        }
        ResultCode resultCodeSKF_GenECCKeyPair = SKF_GenECCKeyPair(str, algorithm, eCCPublicKeyBlob);
        StringBuilder sbA = ko4.a("onCreate: 导出的签名公钥  X：");
        sbA.append(HextoString.bytes2string(eCCPublicKeyBlob.getXCoordinate()));
        PHlog.d(this.TAG, sbA.toString());
        StringBuilder sbA2 = ko4.a("onCreate: 导出的签名公钥  Y：");
        sbA2.append(HextoString.bytes2string(eCCPublicKeyBlob.getYCoordinate()));
        PHlog.d(this.TAG, sbA2.toString());
        if (resultCodeSKF_GenECCKeyPair != ResultCode.SAR_OK) {
            return resultCodeSKF_GenECCKeyPair;
        }
        this.ip = this.serverInfo.getIP();
        this.port = String.valueOf(this.serverInfo.getPort());
        ECCPublicKeyBlob eCCPublicKeyBlob2 = new ECCPublicKeyBlob();
        try {
            eCCPublicKeyBlob2 = this.formatUtils.setXandY(HextoString.bytes2string(SKF_ReadFile("12345678", "LocalPubKey", 0, 65)));
        } catch (SecureCoreException e) {
            e.printStackTrace();
        }
        String string = eCCPublicKeyBlob2.toString();
        PHlog.d(this.TAG, a.a("SKF_GenECCKeyPair  pubKey：", string));
        Message message = new Message();
        message.getHeader().setBuss_id("1");
        message.getHeader().setAuth_Code(HttpCode.getAuth_Code());
        message.getHeader().setApp_id(HttpCode.getApp_id());
        message.getHeader().setVersion(HttpCode.getVersion());
        message.getContent().setPIN(this.applicationAndContainerUtils.getServerPIN(str));
        message.getContent().setAsyAlgo("sm2");
        message.getContent().setP1(string);
        String imie = this.applicationAndContainerUtils.getImie(this.context);
        if (imie == null) {
            return ResultCode.SAR_HARDWAREERR;
        }
        message.getContent().setPhoneCode(imie);
        String pin_id = this.applicationAndContainerUtils.getPIN_ID(this.containerDir.getParentFile().getAbsolutePath());
        if (pin_id == null) {
            return ResultCode.SAR_APPLICATIONNOTEXISTS;
        }
        message.getContent().setPIN_ID(pin_id);
        try {
            String strPostJson = OkHttpUtils.getInstance().postJson(this.serverInfo, message);
            PHlog.d(this.TAG, a.a("SKF_GenECCKeyPair1: 服务端返回值：", strPostJson));
            if (strPostJson == "" || strPostJson.equals(null)) {
                return ResultCode.SAR_SERVERCONNECTERR;
            }
            try {
                returnData returndata = (returnData) new sb1().i(strPostJson, returnData.class);
                PHlog.d(this.TAG, "SKF_GenECCKeyPair1: 服务端返回值：" + strPostJson);
                ResultCode httpErrorCode = HttpInfo.parseHttpErrorCode(returndata);
                if (httpErrorCode.value != 0) {
                    return httpErrorCode;
                }
                if (!returndata.getMessage_header().getErrorCode().equals("0")) {
                    PHlog.d(this.TAG, "SKF_GenECCKeyPair: 错误码：" + returndata.getMessage_header().getErrorCode());
                    return ResultCode.SAR_OBJERR;
                }
                String pubKey = returndata.getMessage_content().getPubKey();
                byte[] bArrString2bytes = HextoString.string2bytes(returndata.getMessage_content().getID());
                byte[] bArrString2bytes2 = HextoString.string2bytes(pubKey);
                SKF_CreateFile("ServerPubkey", 1000);
                SKF_WriteFile(str, "ServerPubkey", 0, bArrString2bytes2, bArrString2bytes2.length);
                SKF_CreateFile("ServerPubkeyID", 1000);
                SKF_WriteFile(str, "ServerPubkeyID", 0, bArrString2bytes, bArrString2bytes.length);
                byte[] bArrSKF_ReadFile = new byte[65];
                try {
                    bArrSKF_ReadFile = SKF_ReadFile(str, "ServerPubkey", 0, 65);
                    PHlog.d(this.TAG, "SKF_GenECCKeyPair: 服务端公钥：" + HextoString.bytes2string(bArrSKF_ReadFile));
                } catch (SecureCoreException e2) {
                    e2.printStackTrace();
                }
                byte[] bArrString2bytes3 = HextoString.string2bytes("3132333435363738393031323334353637383930313233343536373839303132");
                ECCSignatureBlob eCCSignatureBlob = new ECCSignatureBlob();
                new ECCPublicKeyBlob();
                byte[] bArr = new byte[32];
                byte[] bArr2 = new byte[32];
                System.arraycopy(bArrSKF_ReadFile, 1, bArr, 0, 32);
                System.arraycopy(bArrSKF_ReadFile, 33, bArr2, 0, 32);
                eCCPublicKeyBlob.setXCoordinate(bArr);
                eCCPublicKeyBlob.setYCoordinate(bArr2);
                PHlog.d(this.TAG, "SKF_GenECCKeyPair: 开始测试 签名  。。。。。。。。。。。");
                for (int i = 0; i < 3; i++) {
                    ResultCode resultCodeSKF_ECCSignData = SKF_ECCSignData(str, bArrString2bytes3, eCCSignatureBlob);
                    ResultCode resultCode = ResultCode.SAR_OK;
                    if (resultCodeSKF_ECCSignData == resultCode) {
                        StringBuilder sbA3 = ko4.a("SKF_GenECCKeyPair: signatureBlob：");
                        sbA3.append(eCCSignatureBlob.toString());
                        PHlog.d(this.TAG, sbA3.toString());
                        try {
                            ResultCode resultCodeSKF_ECCVerify = this.formatUtils.SKF_ECCVerify(eCCPublicKeyBlob, bArrString2bytes3, eCCSignatureBlob);
                            StringBuilder sbA4 = ko4.a("SKF_GenECCKeyPair1: 生成密钥验签结果：");
                            sbA4.append(resultCodeSKF_ECCVerify.value);
                            PHlog.d(this.TAG, sbA4.toString());
                            if (resultCodeSKF_ECCVerify == resultCode) {
                                this.applicationAndContainerUtils.storeretryCount(this.containerDir.getParent(), 0, RetryTime);
                                return resultCode;
                            }
                        } catch (Exception unused) {
                            continue;
                        }
                    }
                }
                return ResultCode.SAR_GENKEYERR;
            } catch (Exception unused2) {
                return ResultCode.SAR_SERVERCOMMERR;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            return ResultCode.SAR_SERVERCONNECTERR;
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode SKF_GenEncECCKeyPair(String str) {
        ApplicationAndContainerUtils applicationAndContainerUtils = this.applicationAndContainerUtils;
        if (!applicationAndContainerUtils.AuthPIN(this.serverInfo, applicationAndContainerUtils.getPIN_ID(this.containerDir.getParentFile().getAbsolutePath()), str, this.containerDir.getParentFile().getAbsolutePath())) {
            return ResultCode.SAR_PINERR;
        }
        new SignJni();
        try {
            String strBytes2string = HextoString.bytes2string(SKF_ReadFile(str, "ServerPubkeyID", 0, 32));
            try {
                sb1 sb1Var = new sb1();
                Message message = new Message();
                message.getHeader().setBuss_id("19");
                message.getHeader().setVersion(HttpCode.getVersion());
                message.getHeader().setAuth_Code(HttpCode.getAuth_Code());
                message.getHeader().setApp_id(HttpCode.getApp_id());
                message.getContent().setID(strBytes2string);
                message.getContent().setPhoneCode(this.applicationAndContainerUtils.getImie(this.context));
                message.getContent().setPIN_ID(this.applicationAndContainerUtils.getPIN_ID(this.containerDir.getParentFile().getAbsolutePath()));
                message.getContent().setPIN(this.applicationAndContainerUtils.getServerPIN(str));
                try {
                    String strPostJson = OkHttpUtils.getInstance().postJson(this.serverInfo, message);
                    if (strPostJson != "" && !strPostJson.equals(null)) {
                        returnData returndata = (returnData) sb1Var.i(strPostJson, returnData.class);
                        PHlog.d(this.TAG, "SKF_GenEncECCKeyPair: 返回：" + strPostJson);
                        ResultCode httpErrorCode = HttpInfo.parseHttpErrorCode(returndata);
                        if (httpErrorCode.value != 0) {
                            return httpErrorCode;
                        }
                        if (!returndata.getMessage_header().getErrorCode().equals("0")) {
                            return ResultCode.SAR_SERVERFAILEDSPECIFIED;
                        }
                        String r = returndata.getMessage_content().getR();
                        String id = returndata.getMessage_content().getID();
                        String pubKey = returndata.getMessage_content().getPubKey();
                        PHlog.d(this.TAG, "SKF_GenEncECCKeyPair: pubKeyStr：" + pubKey);
                        if (r.indexOf(RobotMsgType.WELCOME) == 0) {
                            r = r.substring(r.indexOf(RobotMsgType.WELCOME) + 2);
                        }
                        PHlog.d(this.TAG, "SKF_GenEncECCKeyPair: pubKeyStr：" + pubKey);
                        PKI_DATA pki_data = new PKI_DATA(HextoString.string2bytes(pubKey));
                        PHlog.d(this.TAG, "SKF_GenEncECCKeyPair: priKey1Str：" + r);
                        PHlog.d(this.TAG, "SKF_GenEncECCKeyPair: priKey1Str.indexOf(\"00\")：" + r.indexOf(RobotMsgType.WELCOME));
                        if (r.indexOf(RobotMsgType.WELCOME) == 0) {
                            r = r.substring(r.indexOf(RobotMsgType.WELCOME) + 2);
                        }
                        PKI_DATA pki_data2 = new PKI_DATA(HextoString.string2bytes(r));
                        PHlog.d(this.TAG, "SKF_GenEncECCKeyPair: priKey1Str：" + r);
                        PHlog.d(this.TAG, "SKF_GenEncECCKeyPair: ID:" + id);
                        ResultCode resultCodeSKF_CreateFile = SKF_CreateFile("EncPubKeyID", id.length());
                        PHlog.d(this.TAG, "SKF_GenEncECCKeyPair: SKF_CreateFile EncPubKeyID：" + resultCodeSKF_CreateFile.value + resultCodeSKF_CreateFile.toString());
                        ResultCode resultCodeSKF_CreateFile2 = SKF_CreateFile("EncPubKey", pubKey.length());
                        PHlog.d(this.TAG, "SKF_GenEncECCKeyPair: SKF_CreateFile EncPubKey：" + resultCodeSKF_CreateFile2.value + resultCodeSKF_CreateFile2.toString());
                        ResultCode resultCodeSKF_CreateFile3 = SKF_CreateFile("EncPrivKey1", r.length());
                        PHlog.d(this.TAG, "SKF_GenEncECCKeyPair: SKF_CreateFile EncPrivKey1：" + resultCodeSKF_CreateFile3.value + resultCodeSKF_CreateFile3.toString());
                        ResultCode resultCodeSKF_WriteFile = SKF_WriteFile(str, "EncPubKeyID", 0, HextoString.string2bytes(id), id.length() / 2);
                        PHlog.d(this.TAG, "SKF_GenEncECCKeyPair: SKF_WriteFile EncPubKeyID：" + resultCodeSKF_WriteFile.value + resultCodeSKF_WriteFile.toString());
                        SKF_WriteFile(str, "EncPubKey", 0, pki_data.getValue(), pki_data.getSize());
                        SKF_WriteFile(str, "EncPrivKey1", 0, pki_data2.getValue(), pki_data2.getSize());
                        PHlog.d(this.TAG, "SKF_GenEncECCKeyPair: 写入的本地加密私钥：" + HextoString.bytes2string(pki_data2.getValue()));
                        PHlog.d(this.TAG, "SKF_GenEncECCKeyPair: 写入的公钥Id：" + id);
                        PHlog.d(this.TAG, "SKF_GenEncECCKeyPair: 写入的公钥：" + HextoString.bytes2string(pki_data.getValue()));
                        PHlog.d(this.TAG, "SKF_GenEncECCKeyPair: EncPubKey 写入的本地加密私钥：" + HextoString.bytes2string(pki_data.getValue()));
                        PHlog.d(this.TAG, "SKF_GenEncECCKeyPair: 写入的本地加密私钥：" + HextoString.bytes2string(pki_data2.getValue()));
                        return ResultCode.SAR_OK;
                    }
                    return ResultCode.SAR_SERVERCONNECTERR;
                } catch (IOException e) {
                    e.printStackTrace();
                    return ResultCode.SAR_SERVERCONNECTERR;
                }
            } catch (Exception unused) {
                return ResultCode.SAR_SERVERCOMMERR;
            }
        } catch (SecureCoreException e2) {
            e2.printStackTrace();
            return ResultCode.SAR_FILENOTEXISTS;
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode SKF_GenRSAKeyPair(long j, RSAPublicKeyBlob rSAPublicKeyBlob) {
        return null;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ISessionKey SKF_GenerateAgreementDataAndKeyWithECC(String str, Algorithm algorithm, ECCPublicKeyBlob eCCPublicKeyBlob, ECCPublicKeyBlob eCCPublicKeyBlob2, ECCPublicKeyBlob eCCPublicKeyBlob3, byte[] bArr, byte[] bArr2) {
        return null;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ILocalAgreement SKF_GenerateAgreementDataWithECC(Algorithm algorithm, ECCPublicKeyBlob eCCPublicKeyBlob, byte[] bArr) {
        return null;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ContainerType SKF_GetContainerType() {
        return ContainerType.SM2_COOP;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode SKF_GetFileInfo(String str, FileAttribute fileAttribute) {
        if (this.containerDir == null) {
            return ResultCode.SAR_ALREADYCLOSED;
        }
        File file = new File(this.containerDir.getAbsolutePath(), str);
        if (!file.exists()) {
            return ResultCode.SAR_FILENOTEXISTS;
        }
        try {
            fileAttribute.setFileName(file.getName());
            fileAttribute.setFileSize((int) file.length());
            fileAttribute.setReadRights(!file.canRead() ? 1 : 0);
            fileAttribute.setWriteRights(!file.canWrite() ? 1 : 0);
            return ResultCode.SAR_OK;
        } catch (Throwable th) {
            th.printStackTrace();
            return ResultCode.SAR_READFILEERR;
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode SKF_ImportCertificate(boolean z, byte[] bArr) {
        if (this.containerDir == null) {
            return ResultCode.SAR_ALREADYCLOSED;
        }
        if (bArr == null || bArr.length == 0) {
            return ResultCode.SAR_INVALIDPARAMERR;
        }
        if (z) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(this.containerDir, "signCert"));
                fileOutputStream.write(bArr);
                fileOutputStream.flush();
                fileOutputStream.close();
                return ResultCode.SAR_OK;
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                return ResultCode.SAR_FILENOTEXISTS;
            } catch (IOException e2) {
                e2.printStackTrace();
                return ResultCode.SAR_WRITEFILEERR;
            }
        }
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(new File(this.containerDir, "encryptCert"));
            fileOutputStream2.write(bArr);
            fileOutputStream2.flush();
            fileOutputStream2.close();
            return ResultCode.SAR_OK;
        } catch (FileNotFoundException e3) {
            e3.printStackTrace();
            return ResultCode.SAR_FILENOTEXISTS;
        } catch (IOException e4) {
            e4.printStackTrace();
            return ResultCode.SAR_WRITEFILEERR;
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode SKF_ImportECCKeyPair(String str, EnvelopedKeyBlob envelopedKeyBlob) {
        int i;
        ResultCode resultCodeSKF_ImportECCKeyPair1 = ResultCode.SAR_FAIL;
        if (this.containerDir == null) {
            return ResultCode.SAR_ALREADYCLOSED;
        }
        if (str == null || envelopedKeyBlob == null) {
            return ResultCode.SAR_OBJERR;
        }
        if (this.applicationAndContainerUtils.getImie(this.context) == null) {
            return ResultCode.SAR_HARDWAREERR;
        }
        int[] iArrRetryCount = this.applicationAndContainerUtils.RetryCount(this.containerDir.getParent());
        if (iArrRetryCount[1] == 0) {
            return ResultCode.SAR_PINLOCKED;
        }
        String localPIN = this.applicationAndContainerUtils.getLocalPIN(this.containerDir.getParent());
        if (localPIN == null || localPIN == "") {
            return ResultCode.SAR_DATAKEYERR;
        }
        String strHashDataWithnotPubKey = this.applicationAndContainerUtils.HashDataWithnotPubKey(str);
        if (!strHashDataWithnotPubKey.substring(0, strHashDataWithnotPubKey.length() / 2).equals(localPIN)) {
            this.applicationAndContainerUtils.storeretryCount(this.containerDir.getParent(), iArrRetryCount[0] + 1, iArrRetryCount[1] - 1);
            return ResultCode.SAR_PINERR;
        }
        int i2 = 0;
        while (i2 < 3 && (i = (resultCodeSKF_ImportECCKeyPair1 = SKF_ImportECCKeyPair1(str, envelopedKeyBlob)).value) != 0 && i != ResultCode.SAR_SERVER_PININCORRECT.value && i != ResultCode.SAR_PININCORRECT.value && i != ResultCode.SAR_PINLOCKED.value && i != ResultCode.SAR_PININVALID.value) {
            StringBuilder sbA = ko4.a("rs.value：");
            sbA.append(resultCodeSKF_ImportECCKeyPair1.value);
            PHlog.d(this.TAG, sbA.toString());
            i2++;
        }
        return i2 == 3 ? ResultCode.SAR_MAX_TIME : resultCodeSKF_ImportECCKeyPair1;
    }

    public ResultCode SKF_ImportECCKeyPair1(String str, EnvelopedKeyBlob envelopedKeyBlob) {
        byte[] bArrSKF_ReadFile;
        String string = envelopedKeyBlob.getPubKey().toString();
        byte[] encryptedPrikey = envelopedKeyBlob.getEncryptedPrikey();
        ECCCipherBlob eCCCipherBlob = envelopedKeyBlob.getECCCipherBlob();
        envelopedKeyBlob.getSymmAlg();
        byte[] bArrString2bytes = HextoString.string2bytes(string);
        byte[] byteArray = eCCCipherBlob.toByteArray();
        StringBuilder sbA = ko4.a("SKF_ImportECCKeyPair: 加密密文数据：");
        sbA.append(HextoString.bytes2string(byteArray));
        PHlog.d(this.TAG, sbA.toString());
        int symmAlg = envelopedKeyBlob.getSymmAlg();
        String strBytes2string = HextoString.bytes2string(encryptedPrikey);
        ApplicationAndContainerUtils applicationAndContainerUtils = this.applicationAndContainerUtils;
        if (!applicationAndContainerUtils.AuthPIN(this.serverInfo, applicationAndContainerUtils.getPIN_ID(this.containerDir.getParentFile().getAbsolutePath()), str, this.containerDir.getParentFile().getAbsolutePath())) {
            return ResultCode.SAR_PINERR;
        }
        PKI_DATA pki_data = new PKI_DATA(byteArray);
        SignJni signJni = new SignJni();
        try {
            byte[] bArrSKF_ReadFile2 = SKF_ReadFile(str, "LocalPrivateKey", 0, 32);
            if (HextoString.bytes2string(bArrSKF_ReadFile2).startsWith(RobotMsgType.WELCOME)) {
                bArrSKF_ReadFile2 = SKF_ReadFile(str, "LocalPrivateKey", 0, 33);
            }
            PKI_DATA pki_data2 = new PKI_DATA(bArrSKF_ReadFile2);
            new PKI_DATA();
            try {
                String strBytes2string2 = HextoString.bytes2string(SKF_ReadFile(str, "ServerPubkeyID", 0, 32));
                try {
                    sb1 sb1Var = new sb1();
                    Message message = new Message();
                    message.getHeader().setBuss_id("17");
                    message.getHeader().setVersion(HttpCode.getVersion());
                    message.getHeader().setAuth_Code(HttpCode.getAuth_Code());
                    message.getHeader().setApp_id(HttpCode.getApp_id());
                    message.getContent().setID(strBytes2string2);
                    message.getContent().setPhoneCode(this.applicationAndContainerUtils.getImie(this.context));
                    message.getContent().setPIN_ID(this.applicationAndContainerUtils.getPIN_ID(this.containerDir.getParentFile().getAbsolutePath()));
                    message.getContent().setIndataData(HextoString.bytes2string(pki_data.getValue()));
                    try {
                        String strPostJson = OkHttpUtils.getInstance().postJson(this.serverInfo, message);
                        if (strPostJson != "" && !strPostJson.equals(null)) {
                            returnData returndata = (returnData) sb1Var.i(strPostJson, returnData.class);
                            PHlog.d(this.TAG, "SKF_ImportECCKeyPair: 返回：" + strPostJson);
                            ResultCode httpErrorCode = HttpInfo.parseHttpErrorCode(returndata);
                            if (httpErrorCode.value != 0) {
                                return httpErrorCode;
                            }
                            if (!returndata.getMessage_header().getErrorCode().equals("0")) {
                                return ResultCode.SAR_SERVERFAILEDSPECIFIED;
                            }
                            String r = returndata.getMessage_content().getR();
                            PKI_DATA pki_data3 = new PKI_DATA();
                            if (signJni.SDF_ExternalDecrypt_ECC_PartTwo(0L, Algorithm.SGD_SM2_ID, pki_data2, new PKI_DATA(HextoString.string2bytes(r)), pki_data3) != 0) {
                                Log.e(this.TAG, "SKF_ImportECCKeyPair: 解密出错");
                                return ResultCode.SAR_DECRYPTERR;
                            }
                            String strBytes2string3 = HextoString.bytes2string(pki_data3.getValue());
                            message.getHeader().setBuss_id("16");
                            message.getHeader().setVersion(HttpCode.getVersion());
                            message.getHeader().setAuth_Code(HttpCode.getAuth_Code());
                            message.getHeader().setApp_id(HttpCode.getApp_id());
                            message.getContent().setID(strBytes2string3);
                            message.getContent().setIndataData(HextoString.bytes2string(pki_data.getValue()));
                            message.getContent().setP1(strBytes2string);
                            message.getContent().setQ1(string);
                            PHlog.d(this.TAG, "SKF_ImportECCKeyPair2 : alg：" + symmAlg);
                            if (symmAlg == Algorithm.SGD_SM4_ECB.value()) {
                                message.getContent().setAsyAlgo("104");
                            } else {
                                message.getContent().setAsyAlgo("101");
                            }
                            PHlog.d(this.TAG, "SKF_ImportECCKeyPair2 : message：" + message);
                            try {
                                String strPostJson2 = OkHttpUtils.getInstance().postJson(this.serverInfo, message);
                                if (strPostJson2 != "" && !strPostJson2.equals(null)) {
                                    PHlog.d(this.TAG, "SKF_ImportECCKeyPair2 : 返回：" + strPostJson2);
                                    if (!returndata.getMessage_header().getErrorCode().equals("0")) {
                                        return ResultCode.SAR_SERVERFAILEDSPECIFIED;
                                    }
                                    returnData returndata2 = (returnData) sb1Var.i(strPostJson2, returnData.class);
                                    ResultCode httpErrorCode2 = HttpInfo.parseHttpErrorCode(returndata2);
                                    if (httpErrorCode2.value != 0) {
                                        return httpErrorCode2;
                                    }
                                    String r2 = returndata2.getMessage_content().getR();
                                    String id = returndata2.getMessage_content().getID();
                                    if (r2.indexOf(RobotMsgType.WELCOME) == 0) {
                                        r2 = r2.substring(r2.indexOf(RobotMsgType.WELCOME) + 2);
                                    }
                                    String str2 = r2;
                                    String str3 = "04" + string;
                                    PKI_DATA pki_data4 = new PKI_DATA(HextoString.string2bytes(str3));
                                    PKI_DATA pki_data5 = new PKI_DATA(HextoString.string2bytes(str2));
                                    PHlog.d(this.TAG, "SKF_ImportECCKeyPair: ID:" + id);
                                    ResultCode resultCodeSKF_CreateFile = SKF_CreateFile("EncPubKeyID", id.length());
                                    PHlog.d(this.TAG, "SKF_ImportECCKeyPair: SKF_CreateFile EncPubKeyID：" + resultCodeSKF_CreateFile.value + resultCodeSKF_CreateFile.toString());
                                    ResultCode resultCodeSKF_CreateFile2 = SKF_CreateFile("EncPubKey", str3.length());
                                    PHlog.d(this.TAG, "SKF_ImportECCKeyPair: SKF_CreateFile EncPubKey：" + resultCodeSKF_CreateFile2.value + resultCodeSKF_CreateFile2.toString());
                                    ResultCode resultCodeSKF_CreateFile3 = SKF_CreateFile("EncPrivKey1", str2.length());
                                    PHlog.d(this.TAG, "SKF_ImportECCKeyPair: SKF_CreateFile EncPrivKey1：" + resultCodeSKF_CreateFile3.value + resultCodeSKF_CreateFile3.toString());
                                    ResultCode resultCodeSKF_WriteFile = SKF_WriteFile(str, "EncPubKeyID", 0, HextoString.string2bytes(id), id.length() / 2);
                                    PHlog.d(this.TAG, "SKF_ImportECCKeyPair: SKF_WriteFile EncPubKeyID：" + resultCodeSKF_WriteFile.value + resultCodeSKF_WriteFile.toString());
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("SKF_ImportECCKeyPair: 写入的公钥Id：");
                                    sb.append(id);
                                    PHlog.d(this.TAG, sb.toString());
                                    PHlog.d(this.TAG, "SKF_ImportECCKeyPair: 写入的公钥：" + HextoString.bytes2string(pki_data4.getValue()));
                                    SKF_WriteFile(str, "EncPubKey", 0, pki_data4.getValue(), pki_data4.getSize());
                                    SKF_WriteFile(str, "EncPrivKey1", 0, pki_data5.getValue(), pki_data5.getSize());
                                    PHlog.d(this.TAG, "SKF_ImportECCKeyPair: EncPubKey 写入的本地加密私钥：" + HextoString.bytes2string(pki_data4.getValue()));
                                    PHlog.d(this.TAG, "SKF_ImportECCKeyPair: 写入的本地加密私钥：" + HextoString.bytes2string(pki_data5.getValue()));
                                    try {
                                        bArrSKF_ReadFile = SKF_ReadFile(str, "EncPubKey", 0, 65);
                                        try {
                                            PHlog.d(this.TAG, "SKF_GenECCKeyPair: 服务端公钥：" + HextoString.bytes2string(bArrSKF_ReadFile));
                                        } catch (SecureCoreException e) {
                                            e = e;
                                            e.printStackTrace();
                                        }
                                    } catch (SecureCoreException e2) {
                                        e = e2;
                                        bArrSKF_ReadFile = bArrString2bytes;
                                    }
                                    ECCPublicKeyBlob eCCPublicKeyBlob = new ECCPublicKeyBlob();
                                    byte[] bArr = new byte[32];
                                    byte[] bArr2 = new byte[32];
                                    if (bArrSKF_ReadFile.length == 64) {
                                        System.arraycopy(bArrSKF_ReadFile, 0, bArr, 0, 32);
                                        System.arraycopy(bArrSKF_ReadFile, 32, bArr2, 0, 32);
                                    } else {
                                        System.arraycopy(bArrSKF_ReadFile, 1, bArr, 0, 32);
                                        System.arraycopy(bArrSKF_ReadFile, 33, bArr2, 0, 32);
                                    }
                                    eCCPublicKeyBlob.setXCoordinate(bArr);
                                    eCCPublicKeyBlob.setYCoordinate(bArr2);
                                    ECCCipherBlob eCCCipherBlob2 = new ECCCipherBlob();
                                    byte[] bArrString2bytes2 = HextoString.string2bytes("04F6E0C3345AE42B51E06BF50B988349");
                                    int i = 0;
                                    while (i < 3) {
                                        ResultCode resultCodeSKF_ExtECCEncrypt = this.formatUtils.SKF_ExtECCEncrypt(eCCPublicKeyBlob, bArrString2bytes2, eCCCipherBlob2);
                                        if (resultCodeSKF_ExtECCEncrypt == ResultCode.SAR_OK) {
                                            try {
                                                byte[] bArrSKF_ECCDecrypt1 = SKF_ECCDecrypt1(str, eCCCipherBlob2);
                                                PHlog.d(this.TAG, "SKF_ImportECCKeyPair2   加密" + resultCodeSKF_ExtECCEncrypt.value);
                                                if (Arrays.equals(bArrString2bytes2, bArrSKF_ECCDecrypt1)) {
                                                    break;
                                                }
                                                PHlog.d(this.TAG, "SKF_ImportECCKeyPair2   解密失败。。。。。。。。。。。。");
                                            } catch (Exception unused) {
                                                PHlog.d(this.TAG, "SKF_ImportECCKeyPair2 ?????????????  priKey1Str" + str2);
                                            }
                                        }
                                        i++;
                                    }
                                    return i == 3 ? ResultCode.SAR_IMPORTKEY_ERR : ResultCode.SAR_OK;
                                }
                                return ResultCode.SAR_SERVERCONNECTERR;
                            } catch (IOException e3) {
                                e3.printStackTrace();
                                return ResultCode.SAR_SERVERCONNECTERR;
                            }
                        }
                        return ResultCode.SAR_SERVERCONNECTERR;
                    } catch (IOException e4) {
                        e4.printStackTrace();
                        return ResultCode.SAR_SERVERCONNECTERR;
                    }
                } catch (Exception e5) {
                    e5.printStackTrace();
                    return ResultCode.SAR_SERVERCOMMERR;
                }
            } catch (SecureCoreException e6) {
                e6.printStackTrace();
                return ResultCode.SAR_FILENOTEXISTS;
            }
        } catch (SecureCoreException e7) {
            e7.printStackTrace();
            return ResultCode.SAR_FILENOTEXISTS;
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode SKF_ImportRSAKeyPair(Algorithm algorithm, byte[] bArr, byte[] bArr2) {
        return null;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ISessionKey SKF_ImportSessionKey(String str, Algorithm algorithm, ECCCipherBlob eCCCipherBlob) throws SecureCoreException {
        try {
            if (SKF_CheckKeyPairExistence(false).value == 0) {
                byte[] bArrSKF_ECCDecrypt = SKF_ECCDecrypt(str, eCCCipherBlob);
                ISessionKeyimp iSessionKeyimp = new ISessionKeyimp(algorithm.name());
                iSessionKeyimp.setSymmeKey(HextoString.bytes2string(bArrSKF_ECCDecrypt));
                return iSessionKeyimp;
            }
            byte[] bArrSKF_ECCDecrypt_Sign = SKF_ECCDecrypt_Sign(str, eCCCipherBlob);
            ISessionKeyimp iSessionKeyimp2 = new ISessionKeyimp(algorithm.name());
            iSessionKeyimp2.setSymmeKey(HextoString.bytes2string(bArrSKF_ECCDecrypt_Sign));
            return iSessionKeyimp2;
        } catch (Exception unused) {
            ResultCode resultCode = ResultCode.SAR_DECRYPTERR;
            throw new SecureCoreException(resultCode.value(), resultCode.toString());
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ISessionKey SKF_RSAExportSessionKey(Algorithm algorithm, RSAPublicKeyBlob rSAPublicKeyBlob, byte[] bArr) {
        return null;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public byte[] SKF_RSASignData(byte[] bArr) {
        return new byte[0];
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public byte[] SKF_ReadFile(String str, String str2, int i, int i2) {
        byte[] bArr = new byte[i2];
        if (this.containerDir == null) {
            ResultCode resultCode = ResultCode.SAR_ALREADYCLOSED;
            throw new SecureCoreException(resultCode.value(), resultCode.toString());
        }
        File file = new File(this.containerDir.getAbsolutePath(), str2);
        StringBuilder sbA = ko4.a("SKF_ReadFile: 读取文件路径：");
        sbA.append(file.getAbsolutePath());
        PHlog.d(this.TAG, sbA.toString());
        if (!file.exists()) {
            ResultCode resultCode2 = ResultCode.SAR_FILENOTEXISTS;
            throw new SecureCoreException(resultCode2.value(), resultCode2.toString());
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            randomAccessFile.seek(i);
            if (randomAccessFile.read(bArr) != -1) {
                randomAccessFile.close();
                return bArr;
            }
            ResultCode resultCode3 = ResultCode.SAR_INVALIDPARAMERR;
            throw new SecureCoreException(resultCode3.value(), resultCode3.toString());
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            ResultCode resultCode4 = ResultCode.SAR_READFILEERR;
            throw new SecureCoreException(resultCode4.value(), resultCode4.toString());
        } catch (IOException e2) {
            e2.printStackTrace();
            ResultCode resultCode5 = ResultCode.SAR_INVALIDPARAMERR;
            throw new SecureCoreException(resultCode5.value(), resultCode5.toString());
        }
    }

    public byte[] SKF_ReadLOGFile(String str, int i, int i2) throws SecureCoreException {
        byte[] bArr = new byte[i2];
        if (this.containerDir == null) {
            ResultCode resultCode = ResultCode.SAR_ALREADYCLOSED;
            throw new SecureCoreException(resultCode.value(), resultCode.toString());
        }
        File file = new File(this.containerDir.getParentFile().getParentFile().getAbsolutePath(), str);
        StringBuilder sbA = ko4.a("SKF_ReadFile: 读取文件路径：");
        sbA.append(file.getAbsolutePath());
        PHlog.d(this.TAG, sbA.toString());
        if (!file.exists()) {
            ResultCode resultCode2 = ResultCode.SAR_FILENOTEXISTS;
            throw new SecureCoreException(resultCode2.value(), resultCode2.toString());
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            randomAccessFile.seek(i);
            if (randomAccessFile.read(bArr) != -1) {
                randomAccessFile.close();
                return bArr;
            }
            ResultCode resultCode3 = ResultCode.SAR_INVALIDPARAMERR;
            throw new SecureCoreException(resultCode3.value(), resultCode3.toString());
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            ResultCode resultCode4 = ResultCode.SAR_READFILEERR;
            throw new SecureCoreException(resultCode4.value(), resultCode4.toString());
        } catch (IOException e2) {
            e2.printStackTrace();
            ResultCode resultCode5 = ResultCode.SAR_INVALIDPARAMERR;
            throw new SecureCoreException(resultCode5.value(), resultCode5.toString());
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode SKF_WriteFile(String str, String str2, int i, byte[] bArr, int i2) {
        if (this.containerDir == null) {
            return ResultCode.SAR_ALREADYCLOSED;
        }
        File file = new File(this.containerDir.getAbsolutePath(), str2);
        if (!file.exists()) {
            return ResultCode.SAR_FILENOTEXISTS;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.write(bArr, i, i2);
            randomAccessFile.close();
            return ResultCode.SAR_OK;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return ResultCode.SAR_READFILEERR;
        } catch (IOException e2) {
            e2.printStackTrace();
            return ResultCode.SAR_WRITEFILEERR;
        }
    }

    public ResultCode SKF_WritelogFile(String str, String str2) {
        if (this.containerDir == null) {
            return ResultCode.SAR_ALREADYCLOSED;
        }
        String str3 = this.TAG;
        StringBuilder sbA = ko4.a("containerDir.getAbsolutePath()：");
        sbA.append(this.containerDir.getParentFile().getParentFile().getAbsolutePath());
        Log.i(str3, sbA.toString());
        File file = new File(this.containerDir.getParentFile().getParentFile().getAbsolutePath(), str);
        if (!file.exists()) {
            SKF_CreateLOGFile(str, 10000);
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.write(str2.getBytes(), 0, str2.length());
            randomAccessFile.close();
            return ResultCode.SAR_OK;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return ResultCode.SAR_READFILEERR;
        } catch (IOException e2) {
            e2.printStackTrace();
            return ResultCode.SAR_WRITEFILEERR;
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public byte[] backupSignKey() throws SecureCoreException {
        String signKeyID = getSignKeyID();
        byte[] bArrSKF_ExportPublicKey = SKF_ExportPublicKey(true);
        byte[] bArr = new byte[bArrSKF_ExportPublicKey.length + 32];
        byte[] bArrString2bytes = HextoString.string2bytes(signKeyID);
        System.arraycopy(bArrString2bytes, 0, bArr, 0, bArrString2bytes.length);
        System.arraycopy(bArrSKF_ExportPublicKey, 0, bArr, bArrString2bytes.length, bArrSKF_ExportPublicKey.length);
        return bArr;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode changeSignKeyPIN(String str, String str2) {
        return null;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public byte[] decryptBySignKey(String str, ECCCipherBlob eCCCipherBlob) {
        return new byte[0];
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public String getName() {
        return this.containerName;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public String getSignKeyID() {
        try {
            return HextoString.bytes2string(SKF_ReadFile("", "ServerPubkeyID", 0, 32));
        } catch (SecureCoreException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public byte[] getSignKeyPINInfoCipher() {
        return new byte[0];
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode resetSignKeyPIN(byte[] bArr, String str) {
        return null;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode restoreSignKey(String str, String str2) {
        return null;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode restoreSignKey(String str, byte[] bArr) {
        ApplicationAndContainerUtils applicationAndContainerUtils = this.applicationAndContainerUtils;
        if (!applicationAndContainerUtils.AuthPIN(this.serverInfo, applicationAndContainerUtils.getPIN_ID(this.containerDir.getParentFile().getAbsolutePath()), str, this.containerDir.getParentFile().getAbsolutePath())) {
            return ResultCode.SAR_PINERR;
        }
        byte[] bArr2 = new byte[32];
        int length = bArr.length - 32;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, 32);
        System.arraycopy(bArr, 32, bArr3, 0, bArr.length - 32);
        SKF_CreateFile("ServerPubkey", 1000);
        SKF_WriteFile(str, "ServerPubkey", 0, bArr3, length);
        SKF_CreateFile("ServerPubkeyID", 1000);
        SKF_WriteFile(str, "ServerPubkeyID", 0, bArr2, 32);
        return ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode setServerAuthInfo(String str, String str2, List<ServerInfo> list) {
        if (list.size() != 1) {
            Log.e(this.TAG, "setServerAuthInfo: 目前暂时只支持一个服务器");
            return ResultCode.SAR_INDATALENERR;
        }
        ServerInfo serverInfo = list.get(0);
        this.ip = serverInfo.getIP();
        this.port = String.valueOf(serverInfo.getPort());
        return ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ISessionKey SKF_ImportSessionKey(String str, Algorithm algorithm, byte[] bArr) throws SecureCoreException {
        try {
            if (SKF_CheckKeyPairExistence(false).value == 0) {
                ECCCipherBlob eCCCipherBlob = new ECCCipherBlob();
                eCCCipherBlob.setByteArray(bArr);
                byte[] bArrSKF_ECCDecrypt = SKF_ECCDecrypt(str, eCCCipherBlob);
                ISessionKeyimp iSessionKeyimp = new ISessionKeyimp(algorithm.name());
                iSessionKeyimp.setSymmeKey(HextoString.bytes2string(bArrSKF_ECCDecrypt));
                return iSessionKeyimp;
            }
            ECCCipherBlob eCCCipherBlob2 = new ECCCipherBlob();
            eCCCipherBlob2.setByteArray(bArr);
            byte[] bArrSKF_ECCDecrypt_Sign = SKF_ECCDecrypt_Sign(str, eCCCipherBlob2);
            ISessionKeyimp iSessionKeyimp2 = new ISessionKeyimp(algorithm.name());
            iSessionKeyimp2.setSymmeKey(HextoString.bytes2string(bArrSKF_ECCDecrypt_Sign));
            return iSessionKeyimp2;
        } catch (Exception e) {
            e.printStackTrace();
            ResultCode resultCode = ResultCode.SAR_DECRYPTERR;
            throw new SecureCoreException(resultCode.value(), resultCode.toString());
        }
    }

    public ILocalContainerimp(String str, String str2, Context context, ServerInfo serverInfo) throws SecureCoreException {
        this.containerDir = null;
        this.TAG = "ILocalContainerimp";
        this.applicationAndContainerUtils = new ApplicationAndContainerUtils();
        this.formatUtils = new KeyFormatUtils();
        this.context = null;
        this.serverInfo = null;
        this.ip = "";
        this.port = "";
        this.containerName = "";
        this.containerDir = new File(str2, str);
        StringBuilder sbA = ko4.a("ILocalContainerimp: 文件路径：");
        sbA.append(this.containerDir.getAbsolutePath());
        PHlog.d(this.TAG, sbA.toString());
        if (this.containerDir.exists()) {
            PHlog.d(this.TAG, a.a("ILocalContainerimp: 文件名：", str));
        }
        if (this.containerDir.isDirectory()) {
            this.containerName = this.containerDir.getName();
            this.context = context;
            this.serverInfo = serverInfo;
            return;
        }
        throw new SecureCoreException(ResultCode.SAR_CONTAINERNOTEXIST.value());
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode SKF_DeleteFile(String str, String str2) {
        File file = this.containerDir;
        if (file == null) {
            return ResultCode.SAR_ALREADYCLOSED;
        }
        String localPIN = this.applicationAndContainerUtils.getLocalPIN(file.getParent());
        if (localPIN != null && localPIN != "") {
            String strHashDataWithnotPubKey = this.applicationAndContainerUtils.HashDataWithnotPubKey(str);
            String strSubstring = strHashDataWithnotPubKey.substring(0, strHashDataWithnotPubKey.length() / 2);
            int[] iArrRetryCount = this.applicationAndContainerUtils.RetryCount(this.containerDir.getParent());
            if (iArrRetryCount[1] == 0) {
                return ResultCode.SAR_PINLOCKED;
            }
            if (!strSubstring.equals(localPIN)) {
                this.applicationAndContainerUtils.storeretryCount(this.containerDir.getParent(), iArrRetryCount[0] + 1, iArrRetryCount[1] - 1);
                return ResultCode.SAR_PINERR;
            }
            File file2 = new File(this.containerDir.getAbsolutePath(), str2);
            if (!file2.exists()) {
                return ResultCode.SAR_FILENOTEXISTS;
            }
            try {
                if (file2.delete()) {
                    return ResultCode.SAR_OK;
                }
                return ResultCode.SAR_FILEERR;
            } catch (Throwable th) {
                th.printStackTrace();
                return ResultCode.SAR_FILEERR;
            }
        }
        return ResultCode.SAR_DATAKEYERR;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode SKF_GenECCKeyPair(String str, Algorithm algorithm, String str2, String str3, List<ServerInfo> list, ECCPublicKeyBlob eCCPublicKeyBlob) {
        if (this.containerDir == null) {
            return ResultCode.SAR_ALREADYCLOSED;
        }
        if (str != null && algorithm != null && str2 != null && str3 != null && list != null && eCCPublicKeyBlob != null) {
            if (this.applicationAndContainerUtils.getImie(this.context) == null) {
                return ResultCode.SAR_HARDWAREERR;
            }
            int[] iArrRetryCount = this.applicationAndContainerUtils.RetryCount(this.containerDir.getParent());
            if (iArrRetryCount[1] == 0) {
                return ResultCode.SAR_PINLOCKED;
            }
            String localPIN = this.applicationAndContainerUtils.getLocalPIN(this.containerDir.getParent());
            if (localPIN != null && localPIN != "") {
                String strHashDataWithnotPubKey = this.applicationAndContainerUtils.HashDataWithnotPubKey(str);
                if (!strHashDataWithnotPubKey.substring(0, strHashDataWithnotPubKey.length() / 2).equals(localPIN)) {
                    this.applicationAndContainerUtils.storeretryCount(this.containerDir.getParent(), iArrRetryCount[0] + 1, iArrRetryCount[1] - 1);
                    return ResultCode.SAR_PINERR;
                }
                ResultCode resultCodeSKF_GenECCKeyPair1 = null;
                int i = 0;
                while (i < 3) {
                    resultCodeSKF_GenECCKeyPair1 = SKF_GenECCKeyPair1(str, algorithm, str2, str3, list, eCCPublicKeyBlob);
                    StringBuilder sbA = ko4.a("SKF_GenECCKeyPair1  ret：");
                    sbA.append(resultCodeSKF_GenECCKeyPair1.value);
                    PHlog.d(this.TAG, sbA.toString());
                    int i2 = resultCodeSKF_GenECCKeyPair1.value;
                    if (i2 == 0 || i2 == ResultCode.SAR_SERVER_PININCORRECT.value || i2 == ResultCode.SAR_PININCORRECT.value || i2 == ResultCode.SAR_PINLOCKED.value || i2 == ResultCode.SAR_PININVALID.value) {
                        return resultCodeSKF_GenECCKeyPair1;
                    }
                    i++;
                }
                return i == 3 ? ResultCode.SAR_MAX_TIME : resultCodeSKF_GenECCKeyPair1;
            }
            return ResultCode.SAR_DATAKEYERR;
        }
        return ResultCode.SAR_OBJERR;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalContainer
    public ResultCode SKF_ECCHashAndSignData(String str, String str2, String str3, ECCSignatureBlob eCCSignatureBlob) {
        String strSubstring = str3.substring(2);
        byte[] bArrString2bytes = HextoString.string2bytes(strSubstring.substring(0, strSubstring.length() / 2));
        byte[] bArrString2bytes2 = HextoString.string2bytes(strSubstring.substring(strSubstring.length() / 2));
        ECCPublicKeyBlob eCCPublicKeyBlob = new ECCPublicKeyBlob();
        eCCPublicKeyBlob.setXCoordinate(bArrString2bytes);
        eCCPublicKeyBlob.setYCoordinate(bArrString2bytes2);
        try {
            byte[] bArrSKF_Digest = new IHashImp(eCCPublicKeyBlob, null).SKF_Digest(HextoString.string2bytes(str2));
            ResultCode resultCodeSKF_ECCVerify = ResultCode.SAR_FAIL;
            for (int i = 0; i < 6; i++) {
                SKF_ECCSignData(str, bArrSKF_Digest, eCCSignatureBlob);
                resultCodeSKF_ECCVerify = this.formatUtils.SKF_ECCVerify(eCCPublicKeyBlob, bArrSKF_Digest, eCCSignatureBlob);
                int i2 = resultCodeSKF_ECCVerify.value;
                if (i2 == 0 || i2 == ResultCode.SAR_SERVER_PININCORRECT.value || i2 == ResultCode.SAR_PININCORRECT.value || i2 == ResultCode.SAR_PINLOCKED.value || i2 == ResultCode.SAR_PININVALID.value) {
                    break;
                }
                try {
                    Thread.sleep(1000L);
                } catch (Exception unused) {
                }
            }
            return resultCodeSKF_ECCVerify;
        } catch (SecureCoreException e) {
            e.printStackTrace();
            return ResultCode.SAR_FAIL;
        }
    }
}
