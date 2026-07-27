package com.cntrust.securecore.interfaces;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Constraints;
import com.bouncycastle.math.ec.ECPoint;
import com.bouncycastle.util.a;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.cntrust.securecore.CoreLib;
import com.cntrust.securecore.bean.Algorithm;
import com.cntrust.securecore.bean.DeviceInfo;
import com.cntrust.securecore.bean.ECCCipherBlob;
import com.cntrust.securecore.bean.ECCKeyPairBlob;
import com.cntrust.securecore.bean.ECCPublicKeyBlob;
import com.cntrust.securecore.bean.ECCSignatureBlob;
import com.cntrust.securecore.bean.HttpCode;
import com.cntrust.securecore.bean.Message;
import com.cntrust.securecore.bean.PKI_DATA;
import com.cntrust.securecore.bean.RSAPublicKeyBlob;
import com.cntrust.securecore.bean.ResultCode;
import com.cntrust.securecore.bean.ServerInfo;
import com.cntrust.securecore.bean.returnData;
import com.cntrust.securecore.exception.SecureCoreException;
import com.cntrust.securecore.interfaces.OriginInterfaces.SM2;
import com.cntrust.securecore.interfaces.OriginInterfaces.SM2Utils;
import com.cntrust.securecore.interfaces.OriginInterfaces.SignJni;
import com.cntrust.securecore.interfaces.interfaceimp.IHashImp;
import com.cntrust.securecore.interfaces.interfaceimp.ILocalApplicationimp;
import com.cntrust.securecore.utils.ApplicationAndContainerUtils;
import com.cntrust.securecore.utils.Cipher;
import com.cntrust.securecore.utils.HextoString;
import com.cntrust.securecore.utils.KeyFormatUtils;
import com.cntrust.securecore.utils.OkHttpUtils;
import com.cntrust.securecore.utils.PHlog;
import com.cntrust.securecore.utils.Util;
import com.cntrust.securecore.utils.fileService;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.ko4;
import defpackage.sb1;
import defpackage.uo4;
import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes3.dex */
public class SecureCoreDevice implements ILocalDevice {
    private static SecureCoreDevice instance;
    private boolean initFlag = false;
    public KeyFormatUtils keyFormatUtils = new KeyFormatUtils();
    public ApplicationAndContainerUtils applicationAndContainerUtils = new ApplicationAndContainerUtils();
    private String i = "";
    private String j = "";
    private String filePath = "";
    private Context context = null;
    private ServerInfo serverInfo = null;
    private List<ILocalApplicationimp> openList = new ArrayList(16);
    public ILocalApplication returndemo = null;

    public static ILocalDevice getInstance() {
        if (instance == null) {
            instance = new SecureCoreDevice();
        }
        return instance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean isCanExecute(java.lang.String r6) throws java.lang.Throwable {
        /*
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L7b java.io.IOException -> L81
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7b java.io.IOException -> L81
            r2.<init>()     // Catch: java.lang.Throwable -> L7b java.io.IOException -> L81
            java.lang.String r3 = "ls -l "
            r2.append(r3)     // Catch: java.lang.Throwable -> L7b java.io.IOException -> L81
            r2.append(r6)     // Catch: java.lang.Throwable -> L7b java.io.IOException -> L81
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Throwable -> L7b java.io.IOException -> L81
            java.lang.Process r6 = r1.exec(r6)     // Catch: java.lang.Throwable -> L7b java.io.IOException -> L81
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L76
            java.io.InputStream r2 = r6.getInputStream()     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L76
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L76
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6c
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6c
            java.lang.String r0 = r2.readLine()     // Catch: java.io.IOException -> L68 java.lang.Throwable -> La4
            if (r0 == 0) goto L57
            int r3 = r0.length()     // Catch: java.io.IOException -> L68 java.lang.Throwable -> La4
            r4 = 4
            if (r3 < r4) goto L57
            r3 = 3
            char r0 = r0.charAt(r3)     // Catch: java.io.IOException -> L68 java.lang.Throwable -> La4
            r3 = 115(0x73, float:1.61E-43)
            if (r0 == r3) goto L42
            r3 = 120(0x78, float:1.68E-43)
            if (r0 != r3) goto L57
        L42:
            r2.close()     // Catch: java.lang.Exception -> L46
            goto L4a
        L46:
            r0 = move-exception
            r0.printStackTrace()
        L4a:
            r1.close()     // Catch: java.lang.Exception -> L4e
            goto L52
        L4e:
            r0 = move-exception
            r0.printStackTrace()
        L52:
            r6.destroy()
            r6 = 1
            return r6
        L57:
            r2.close()     // Catch: java.lang.Exception -> L5b
            goto L5f
        L5b:
            r0 = move-exception
            r0.printStackTrace()
        L5f:
            r1.close()     // Catch: java.lang.Exception -> L63
            goto L9f
        L63:
            r0 = move-exception
            r0.printStackTrace()
            goto L9f
        L68:
            r0 = move-exception
            goto L86
        L6a:
            r2 = move-exception
            goto La8
        L6c:
            r2 = move-exception
            r5 = r2
            r2 = r0
            r0 = r5
            goto L86
        L71:
            r1 = move-exception
            r2 = r0
            r0 = r1
            r1 = r2
            goto La5
        L76:
            r1 = move-exception
            r2 = r0
            r0 = r1
            r1 = r2
            goto L86
        L7b:
            r6 = move-exception
            r1 = r0
            r2 = r1
            r0 = r6
            r6 = r2
            goto La5
        L81:
            r6 = move-exception
            r1 = r0
            r2 = r1
            r0 = r6
            r6 = r2
        L86:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> La4
            if (r2 == 0) goto L93
            r2.close()     // Catch: java.lang.Exception -> L8f
            goto L93
        L8f:
            r0 = move-exception
            r0.printStackTrace()
        L93:
            if (r1 == 0) goto L9d
            r1.close()     // Catch: java.lang.Exception -> L99
            goto L9d
        L99:
            r0 = move-exception
            r0.printStackTrace()
        L9d:
            if (r6 == 0) goto La2
        L9f:
            r6.destroy()
        La2:
            r6 = 0
            return r6
        La4:
            r0 = move-exception
        La5:
            r5 = r2
            r2 = r0
            r0 = r5
        La8:
            if (r0 == 0) goto Lb2
            r0.close()     // Catch: java.lang.Exception -> Lae
            goto Lb2
        Lae:
            r0 = move-exception
            r0.printStackTrace()
        Lb2:
            if (r1 == 0) goto Lbc
            r1.close()     // Catch: java.lang.Exception -> Lb8
            goto Lbc
        Lb8:
            r0 = move-exception
            r0.printStackTrace()
        Lbc:
            if (r6 == 0) goto Lc1
            r6.destroy()
        Lc1:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cntrust.securecore.interfaces.SecureCoreDevice.isCanExecute(java.lang.String):boolean");
    }

    public static boolean isRoot() {
        if (new File("/system/bin/su").exists() && isCanExecute("/system/bin/su")) {
            return true;
        }
        return new File("/system/xbin/su").exists() && isCanExecute("/system/xbin/su");
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode Initialize(Context context) {
        if (this.initFlag) {
            return ResultCode.SAR_OK;
        }
        if (context == null) {
            return ResultCode.SAR_OBJERR;
        }
        if (isRoot()) {
            return ResultCode.SAR_ROOT_ERR;
        }
        String path = context.getFilesDir().getPath();
        PHlog.d(Constraints.TAG, a.a("Initialize: var2:", path));
        PHlog.d(Constraints.TAG, a.a("Initialize: var3:", Environment.getExternalStorageDirectory() + HXBridgeUtil.SPLIT_MARK + Environment.DIRECTORY_DOWNLOADS));
        this.filePath = path;
        this.j = Settings.Secure.getString(context.getContentResolver(), "android_id") + Constants.COLON_SEPARATOR + Build.SERIAL;
        String str = context.getApplicationInfo().packageName;
        this.i = str;
        if (str.length() > 64) {
            String str2 = this.i;
            this.i = str2.substring(str2.length() - 64);
        }
        synchronized (this) {
            this.initFlag = true;
        }
        this.context = context;
        return ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode SKF_ChangeDevAuthKey(byte[] bArr) {
        return null;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ILocalApplication SKF_CreateApplication(String str, String str2, String str3) throws SecureCoreException {
        Boolean boolValueOf = Boolean.valueOf(this.applicationAndContainerUtils.parseApplicationName(str));
        if (!this.initFlag) {
            throw new SecureCoreException(ResultCode.SAR_NOTINITIALIZEERR.value());
        }
        if (str == null || !boolValueOf.booleanValue()) {
            throw new SecureCoreException(ResultCode.SAR_INVALIDPARAMERR.value());
        }
        File file = new File(this.filePath, str);
        StringBuilder sbA = ko4.a("SKF_CreateApplication: filePath：");
        sbA.append(file.getPath());
        sbA.append(file.getName());
        PHlog.d(Constraints.TAG, sbA.toString());
        if (file.exists()) {
            String pin_id = this.applicationAndContainerUtils.getPIN_ID(file.getAbsolutePath());
            PHlog.d(Constraints.TAG, a.a("SKF_CreateApplication: pinid：", pin_id));
            if (pin_id != null) {
                throw new SecureCoreException(ResultCode.SAR_APPLICATIONEXISTS.value());
            }
            for (File file2 : file.listFiles()) {
                StringBuilder sbA2 = ko4.a("SKF_DeleteApplication");
                sbA2.append(file2.getPath());
                PHlog.d(Constraints.TAG, sbA2.toString());
                if (file2.isDirectory()) {
                    PHlog.d(Constraints.TAG, "开始删除目录");
                    if (!fileService.deleteDir(file2.getPath())) {
                        PHlog.d(Constraints.TAG, file2.getPath() + file2.getName() + "删除目录失败 ");
                    }
                } else if (!file2.delete()) {
                    PHlog.d(Constraints.TAG, file2.getPath() + file2.getName() + "删除文件失败 ");
                }
            }
        } else {
            file.mkdir();
        }
        ILocalApplicationimp iLocalApplicationimp = new ILocalApplicationimp(str, this.filePath, this.context, this.serverInfo);
        this.returndemo = iLocalApplicationimp;
        if (this.openList.size() > 16) {
            for (ILocalApplicationimp iLocalApplicationimp2 : this.openList) {
                if (iLocalApplicationimp2.applicationDir == null) {
                    this.openList.remove(iLocalApplicationimp2);
                }
            }
            if (this.openList.size() > 16) {
                throw new SecureCoreException(ResultCode.SAR_FILEERR.value());
            }
        }
        this.openList.add(iLocalApplicationimp);
        String str4 = (str2 == null || str2.length() == 0) ? "12345678" : str2;
        String str5 = (str3 == null || str3.length() == 0) ? "123456789" : str3;
        String strHashDataWithnotPubKey = this.applicationAndContainerUtils.HashDataWithnotPubKey(str4);
        String strSubstring = strHashDataWithnotPubKey.substring(0, strHashDataWithnotPubKey.length() / 2);
        String strSubstring2 = strHashDataWithnotPubKey.substring(strHashDataWithnotPubKey.length() / 2);
        Message message = new Message();
        message.getHeader().setBuss_id(AgooConstants.ACK_PACK_NOBIND);
        message.getHeader().setVersion(HttpCode.getVersion());
        message.getHeader().setAuth_Code(HttpCode.getAuth_Code());
        message.getHeader().setApp_id(HttpCode.getApp_id());
        message.getContent().setAdminPIN(this.applicationAndContainerUtils.HashDataWithnotPubKey(str5));
        message.getContent().setUserPIN(strSubstring2);
        try {
            String strPostJson = OkHttpUtils.getInstance().postJson(this.serverInfo, message);
            if (strPostJson == "" || strPostJson.equals(null)) {
                PHlog.d(Constraints.TAG, "createDir.delete()333333333");
                file.delete();
                throw new SecureCoreException(ResultCode.SAR_SERVERCONNECTERR.value());
            }
            try {
                returnData returndata = (returnData) new sb1().i(strPostJson, returnData.class);
                PHlog.d(Constraints.TAG, "SKF_CreateApplication: 服务端返回值：" + strPostJson);
                if (!returndata.getMessage_header().getErrorCode().equals("0")) {
                    PHlog.d(Constraints.TAG, "createDir.delete()");
                    file.delete();
                    throw new SecureCoreException(ResultCode.SAR_FILEERR.value());
                }
                String pin_id2 = returndata.getMessage_content().getPIN_ID();
                PHlog.d(Constraints.TAG, "SKF_CreateApplication: pinid:" + pin_id2);
                if (this.applicationAndContainerUtils.storePIN_ID(pin_id2, file.getAbsolutePath(), strSubstring, 0, ILocalApplicationimp.RetryTime).equals("0")) {
                    return this.returndemo;
                }
                file.delete();
                throw new SecureCoreException(ResultCode.SAR_FILEERR.value());
            } catch (Exception unused) {
                PHlog.d(Constraints.TAG, "createDir.delete()222222");
                file.delete();
                throw new SecureCoreException(ResultCode.SAR_SERVERCOMMERR.value());
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new SecureCoreException(ResultCode.SAR_SERVERCONNECTERR.value());
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode SKF_DeleteApplication(String str, String str2) {
        Boolean boolValueOf = Boolean.valueOf(this.applicationAndContainerUtils.parseApplicationName(str));
        if (!this.initFlag) {
            return ResultCode.SAR_NOTINITIALIZEERR;
        }
        if (str == null || !boolValueOf.booleanValue()) {
            return ResultCode.SAR_INVALIDPARAMERR;
        }
        for (ILocalApplicationimp iLocalApplicationimp : this.openList) {
            File file = iLocalApplicationimp.applicationDir;
            if (file == null) {
                this.openList.remove(iLocalApplicationimp);
            } else if (file.getName().equals(str)) {
                return ResultCode.SAR_APPLICATIONALREADYOPENED;
            }
        }
        File file2 = new File(this.filePath, str);
        if (!file2.exists()) {
            return ResultCode.SAR_APPLICATIONNAMEINVALID;
        }
        file2.listFiles();
        Message message = new Message();
        message.getHeader().setBuss_id(AgooConstants.ACK_PACK_ERROR);
        message.getHeader().setVersion(HttpCode.getVersion());
        message.getHeader().setAuth_Code(HttpCode.getAuth_Code());
        message.getHeader().setApp_id(HttpCode.getApp_id());
        message.getContent().setAdminPIN(this.applicationAndContainerUtils.HashDataWithnotPubKey(str2));
        message.getContent().setPhoneCode(this.applicationAndContainerUtils.getImie(this.context));
        String pin_id = this.applicationAndContainerUtils.getPIN_ID(file2.getAbsolutePath());
        if (pin_id != null) {
            message.getContent().setPIN_ID(pin_id);
            try {
                String strPostJson = OkHttpUtils.getInstance().postJson(this.serverInfo, message);
                if (strPostJson == "" || strPostJson.equals(null)) {
                    return ResultCode.SAR_SERVERCONNECTERR;
                }
                try {
                    returnData returndata = (returnData) new sb1().i(strPostJson, returnData.class);
                    PHlog.d(Constraints.TAG, "SKF_DeleteApplication: 服务端返回值：" + strPostJson);
                    if (!returndata.getMessage_header().getErrorCode().equals("0")) {
                        return ResultCode.SAR_PININCORRECT;
                    }
                } catch (Exception unused) {
                    return ResultCode.SAR_SERVERCOMMERR;
                }
            } catch (IOException e) {
                e.printStackTrace();
                return ResultCode.SAR_SERVERCONNECTERR;
            }
        }
        for (File file3 : file2.listFiles()) {
            StringBuilder sbA = ko4.a("SKF_DeleteApplication");
            sbA.append(file3.getPath());
            PHlog.d(Constraints.TAG, sbA.toString());
            if (file3.isDirectory()) {
                PHlog.d(Constraints.TAG, "开始删除目录");
                if (!fileService.deleteDir(file3.getPath())) {
                    PHlog.d(Constraints.TAG, file3.getPath() + file3.getName() + "删除目录失败 ");
                    return ResultCode.SAR_FAIL;
                }
            } else if (!file3.delete()) {
                PHlog.d(Constraints.TAG, file3.getPath() + file3.getName() + "删除文件失败 ");
                return ResultCode.SAR_FAIL;
            }
        }
        file2.delete();
        return ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode SKF_DevAuth(String str, String str2) {
        return null;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public IHash SKF_DigestInit(long j, ECCPublicKeyBlob eCCPublicKeyBlob, byte[] bArr) {
        return new IHashImp(eCCPublicKeyBlob, bArr);
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode SKF_DisconnectDev() {
        instance = null;
        return ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode SKF_ECCHashAndVerify(ECCPublicKeyBlob eCCPublicKeyBlob, byte[] bArr, ECCSignatureBlob eCCSignatureBlob) {
        CoreLib coreLib = new CoreLib();
        if (!this.initFlag) {
            return ResultCode.SAR_NOTINITIALIZEERR;
        }
        if (bArr == null || bArr.length == 0) {
            return ResultCode.SAR_OBJERR;
        }
        PKI_DATA pki_data = new PKI_DATA("1234567812345678");
        PKI_DATA pki_data2 = new PKI_DATA(bArr);
        PKI_DATA pki_data3 = new PKI_DATA();
        StringBuilder sbA = uo4.a("00010000", "0000000000000000000000000000000000000000000000000000000000000000");
        sbA.append(HextoString.bytes2string(eCCPublicKeyBlob.getXCoordinate()));
        sbA.append("0000000000000000000000000000000000000000000000000000000000000000");
        sbA.append(HextoString.bytes2string(eCCPublicKeyBlob.getYCoordinate()));
        coreLib.SDF_Hash(0L, Algorithm.SGD_SM3.value(), new PKI_DATA(HextoString.string2bytes(sbA.toString())), pki_data, pki_data2, pki_data3);
        return SKF_ECCVerify(eCCPublicKeyBlob, pki_data3.getValue(), eCCSignatureBlob);
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode SKF_ECCVerify(ECCPublicKeyBlob eCCPublicKeyBlob, byte[] bArr, ECCSignatureBlob eCCSignatureBlob) {
        if (!this.initFlag) {
            return ResultCode.SAR_NOTINITIALIZEERR;
        }
        String string = eCCPublicKeyBlob.toString();
        String strBytes2string = HextoString.bytes2string(eCCSignatureBlob.getSigndata().getValue());
        if (eCCPublicKeyBlob.toString() == null || eCCPublicKeyBlob.toString().length() == 0) {
            return ResultCode.SAR_OBJERR;
        }
        if (bArr == null || bArr.length == 0) {
            return ResultCode.SAR_OBJERR;
        }
        if (eCCSignatureBlob.getSigndata().getSize() == 0) {
            return ResultCode.SAR_OBJERR;
        }
        if (string.length() > 130 || string.length() < 128) {
            return ResultCode.SAR_INVALIDPARAMERR;
        }
        if (bArr.length != 32) {
            return ResultCode.SAR_INVALIDPARAMERR;
        }
        if (strBytes2string.length() != 128) {
            return ResultCode.SAR_INVALIDPARAMERR;
        }
        if (string.length() == 128) {
            string = a.a("04", string);
        }
        try {
            int iVerifySignData = SM2.Instance().sm2Sign.verifySignData(new PKI_DATA(bArr), new PKI_DATA(HextoString.string2bytes(string)), eCCSignatureBlob.getSigndata());
            PHlog.d(Constraints.TAG, "SKF_ECCVerify: 验签结果：" + iVerifySignData);
            return iVerifySignData != 0 ? ResultCode.SAR_FAIL : ResultCode.SAR_OK;
        } catch (IOException e) {
            e.printStackTrace();
            return ResultCode.SAR_FAIL;
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode SKF_EnumApplication(List<String> list) {
        if (!this.initFlag) {
            return ResultCode.SAR_NOTINITIALIZEERR;
        }
        if (list == null) {
            return ResultCode.SAR_OBJERR;
        }
        synchronized (this) {
            PHlog.d(Constraints.TAG, "SKF_EnumApplication: filePath:" + this.filePath);
            File file = new File(this.filePath);
            PHlog.d(Constraints.TAG, "SKF_EnumApplication: filePath：" + this.filePath);
            if (!file.exists()) {
                try {
                    file.mkdir();
                } catch (Throwable th) {
                    th.printStackTrace();
                    return ResultCode.SAR_FILEERR;
                }
            }
            for (File file2 : new File(this.filePath).listFiles()) {
                if (file2.isDirectory()) {
                    list.add(file2.getName());
                }
            }
        }
        return ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode SKF_ExtECCEncrypt(ECCPublicKeyBlob eCCPublicKeyBlob, byte[] bArr, ECCCipherBlob eCCCipherBlob) {
        String string = eCCPublicKeyBlob.toString();
        if (!this.initFlag) {
            return ResultCode.SAR_NOTINITIALIZEERR;
        }
        if (eCCPublicKeyBlob.toString() == null || eCCPublicKeyBlob.toString().length() == 0) {
            return ResultCode.SAR_OBJERR;
        }
        if (bArr == null || bArr.length == 0) {
            return ResultCode.SAR_OBJERR;
        }
        if (eCCCipherBlob == null) {
            return ResultCode.SAR_OBJERR;
        }
        if (string.length() > 130 || string.length() < 128) {
            return ResultCode.SAR_INVALIDPARAMERR;
        }
        if (string.length() == 128) {
            string = a.a("04", string);
        }
        SM2.Instance();
        byte[] bArrString2bytes = HextoString.string2bytes(string);
        try {
            SignJni signJni = new SignJni();
            PKI_DATA pki_data = new PKI_DATA(bArr);
            PKI_DATA pki_data2 = new PKI_DATA();
            signJni.SDF_ExternalEncrypt_ECC(0L, Algorithm.SGD_SM2_ID, new PKI_DATA(bArrString2bytes), pki_data, pki_data2);
            PHlog.d(Constraints.TAG, "SKF_ExtECCEncrypt: 加密密文数据：" + HextoString.bytes2string(pki_data2.getValue()));
            byte[] bArr2 = new byte[32];
            byte[] bArr3 = new byte[32];
            byte[] bArr4 = new byte[32];
            byte[] bArr5 = new byte[pki_data2.getSize() - 97];
            System.arraycopy(pki_data2.getValue(), 1, bArr2, 0, 32);
            System.arraycopy(pki_data2.getValue(), 33, bArr3, 0, 32);
            System.arraycopy(pki_data2.getValue(), 65, bArr5, 0, pki_data2.getSize() - 97);
            System.arraycopy(pki_data2.getValue(), (pki_data2.getSize() - 97) + 65, bArr4, 0, 32);
            PHlog.d(Constraints.TAG, "SKF_ExtECCEncrypt: XBytes：" + HextoString.bytes2string(bArr2));
            PHlog.d(Constraints.TAG, "SKF_ExtECCEncrypt: YBytes：" + HextoString.bytes2string(bArr3));
            PHlog.d(Constraints.TAG, "SKF_ExtECCEncrypt: HashBytes：" + HextoString.bytes2string(bArr4));
            PHlog.d(Constraints.TAG, "SKF_ExtECCEncrypt: CipherBytes：" + HextoString.bytes2string(bArr5));
            eCCCipherBlob.setXCoordinate(bArr2);
            eCCCipherBlob.setYCoordinate(bArr3);
            eCCCipherBlob.setHash(bArr4);
            eCCCipherBlob.setCipher(bArr5);
            return ResultCode.SAR_OK;
        } catch (Throwable th) {
            th.printStackTrace();
            return ResultCode.SAR_ENCRYPTERR;
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public byte[] SKF_GenRandom(int i) {
        String string = "";
        for (int i2 = 0; i2 < 1000; i2++) {
            int iRandom = (int) (Math.random() * 100.0d);
            if (iRandom % 3 == 0) {
                iRandom = 0;
            }
            StringBuilder sbA = ko4.a(string);
            sbA.append(Integer.toHexString(iRandom));
            string = sbA.toString();
        }
        return HextoString.string2bytes(string.substring(0, i * 2));
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public DeviceInfo SKF_GetDevInfo() {
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.setDeviceId(new ApplicationAndContainerUtils().getImie(this.context));
        return deviceInfo;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode SKF_LockDev(long j) {
        return null;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ILocalApplication SKF_OpenApplication(String str) throws SecureCoreException {
        File file;
        Boolean boolValueOf = Boolean.valueOf(this.applicationAndContainerUtils.parseApplicationName(str));
        if (!this.initFlag) {
            throw new SecureCoreException(ResultCode.SAR_NOTINITIALIZEERR.value());
        }
        if (str == null || !boolValueOf.booleanValue()) {
            throw new SecureCoreException(ResultCode.SAR_INVALIDPARAMERR.value());
        }
        if (!new File(this.filePath, str).exists()) {
            throw new SecureCoreException(ResultCode.SAR_APPLICATIONNOTEXISTS.value());
        }
        PHlog.d(Constraints.TAG, "SKF_OpenApplication: 文件夹存在");
        ILocalApplicationimp iLocalApplicationimp = new ILocalApplicationimp(str, this.filePath, this.context, this.serverInfo);
        this.returndemo = iLocalApplicationimp;
        if (this.openList.size() > 16) {
            for (ILocalApplicationimp iLocalApplicationimp2 : this.openList) {
                if (iLocalApplicationimp2.applicationDir == null) {
                    this.openList.remove(iLocalApplicationimp2);
                }
            }
            if (this.openList.size() > 16) {
                PHlog.d(Constraints.TAG, "SKF_OpenApplication: 打开数量已达到上限");
                throw new SecureCoreException(ResultCode.SAR_FILEERR.value());
            }
        }
        for (ILocalApplicationimp iLocalApplicationimp3 : this.openList) {
            if (iLocalApplicationimp3 == null || (file = iLocalApplicationimp3.applicationDir) == null) {
                this.openList.remove(iLocalApplicationimp3);
            } else if (file.getName().equals(str)) {
                return iLocalApplicationimp3;
            }
        }
        this.openList.add(iLocalApplicationimp);
        return this.returndemo;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode SKF_RSAVerify(RSAPublicKeyBlob rSAPublicKeyBlob, byte[] bArr, byte[] bArr2) {
        return null;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode SKF_SetLabel(String str) {
        return null;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public byte[] SKF_Transmit(byte[] bArr) {
        return new byte[0];
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode SKF_UnlockDev() {
        return null;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public byte[] SM2Decrypt(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0) {
            return null;
        }
        String strByteToHex = Util.byteToHex(bArr2);
        byte[] bArrHexToByte = Util.hexToByte(strByteToHex.substring(0, 130));
        int length = (bArr2.length - 97) * 2;
        int i = length + 130;
        byte[] bArrHexToByte2 = Util.hexToByte(strByteToHex.substring(130, i));
        byte[] bArrHexToByte3 = Util.hexToByte(strByteToHex.substring(i, length + MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY));
        SM2 sm2Instance = SM2.Instance();
        BigInteger bigInteger = new BigInteger(1, bArr);
        ECPoint eCPointDecodePoint = sm2Instance.ecc_curve.decodePoint(bArrHexToByte);
        Cipher cipher = new Cipher();
        cipher.Init_dec(bigInteger, eCPointDecodePoint);
        cipher.Decrypt(bArrHexToByte2);
        cipher.Dofinal(bArrHexToByte3);
        return bArrHexToByte2;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ECCKeyPairBlob generateECCKeyPair() {
        new SM2Utils();
        PKI_DATA pki_data = new PKI_DATA();
        PKI_DATA pki_data2 = new PKI_DATA();
        new SM2Utils().generateKeyPair(pki_data, pki_data2, new PKI_DATA());
        ECCKeyPairBlob eCCKeyPairBlob = new ECCKeyPairBlob();
        byte[] value = pki_data.getValue();
        int length = value.length - 1;
        byte[] bArr = new byte[length];
        System.arraycopy(value, 1, bArr, 0, value.length - 1);
        int i = length / 2;
        byte[] bArr2 = new byte[i];
        byte[] bArr3 = new byte[i];
        int i2 = i - 1;
        System.arraycopy(bArr, 0, bArr2, 0, i2);
        System.arraycopy(bArr, i, bArr3, 0, i2);
        eCCKeyPairBlob.getPublicKey().setXCoordinate(bArr2);
        eCCKeyPairBlob.getPublicKey().setYCoordinate(bArr3);
        byte[] value2 = pki_data2.getValue();
        if (pki_data2.getValue().length == 33) {
            System.arraycopy(value2, 1, new byte[value2.length - 1], 0, value2.length - 1);
        }
        eCCKeyPairBlob.setPrivateKey(pki_data2.getValue());
        return eCCKeyPairBlob;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public boolean setAdminPublicKey(@NonNull ECCPublicKeyBlob eCCPublicKeyBlob) {
        return false;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode setServerAuthInfo(String str, String str2, List<ServerInfo> list) {
        if (list.size() != 1) {
            Log.e(Constraints.TAG, "setServerAuthInfo: 目前暂时只支持一个服务器");
            return ResultCode.SAR_INDATALENERR;
        }
        this.serverInfo = list.get(0);
        return ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode Initialize(String str, Context context) {
        if (this.initFlag) {
            return ResultCode.SAR_OK;
        }
        if (context == null) {
            return ResultCode.SAR_OBJERR;
        }
        if (isRoot()) {
            return ResultCode.SAR_ROOT_ERR;
        }
        PHlog.d(Constraints.TAG, a.a("Initialize: var2:", context.getFilesDir().getPath()));
        PHlog.d(Constraints.TAG, a.a("Initialize: var3:", Environment.getExternalStorageDirectory() + HXBridgeUtil.SPLIT_MARK + str));
        this.filePath = str;
        this.j = Settings.Secure.getString(context.getContentResolver(), "android_id") + Constants.COLON_SEPARATOR + Build.SERIAL;
        String str2 = context.getApplicationInfo().packageName;
        this.i = str2;
        if (str2.length() > 64) {
            String str3 = this.i;
            this.i = str3.substring(str3.length() - 64);
        }
        synchronized (this) {
            this.initFlag = true;
        }
        this.context = context;
        return ResultCode.SAR_OK;
    }
}
