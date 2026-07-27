package com.icinfo.hxcertcore.secureCore;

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
import com.cntrust.securecore.interfaces.IHash;
import com.cntrust.securecore.interfaces.ILocalApplication;
import com.cntrust.securecore.interfaces.ILocalDevice;
import com.cntrust.securecore.interfaces.OriginInterfaces.SM2;
import com.cntrust.securecore.interfaces.OriginInterfaces.SM2Utils;
import com.cntrust.securecore.interfaces.OriginInterfaces.SignJni;
import com.cntrust.securecore.interfaces.SecureCoreDevice;
import com.cntrust.securecore.interfaces.interfaceimp.IHashImp;
import com.cntrust.securecore.interfaces.interfaceimp.ILocalApplicationimp;
import com.cntrust.securecore.utils.ApplicationAndContainerUtils;
import com.cntrust.securecore.utils.Cipher;
import com.cntrust.securecore.utils.HextoString;
import com.cntrust.securecore.utils.KeyFormatUtils;
import com.cntrust.securecore.utils.PHlog;
import com.cntrust.securecore.utils.Util;
import com.cntrust.securecore.utils.fileService;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import defpackage.ko4;
import defpackage.sb1;
import defpackage.uo4;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
public class SecureCoreDeviceV2 implements ILocalDevice {
    public static SecureCoreDevice i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12952a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ApplicationAndContainerUtils f12953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12954c;
    public String d;
    public Context e;
    public ServerInfo f;
    public CopyOnWriteArrayList g;
    public ILocalApplication h;

    public SecureCoreDeviceV2() {
        new KeyFormatUtils();
        this.f12953b = new ApplicationAndContainerUtils();
        this.f12954c = "";
        this.d = "";
        this.e = null;
        this.f = null;
        this.g = new CopyOnWriteArrayList();
        this.h = null;
    }

    public static boolean a() {
        if (new File("/system/bin/su").exists() && b("/system/bin/su")) {
            return true;
        }
        return new File("/system/xbin/su").exists() && b("/system/xbin/su");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean b(String str) throws Throwable {
        Throwable th;
        Process processExec;
        IOException e;
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2;
        BufferedReader bufferedReader = null;
        try {
            processExec = Runtime.getRuntime().exec("ls -l " + str);
        } catch (IOException e2) {
            e = e2;
            processExec = null;
        } catch (Throwable th2) {
            th = th2;
            processExec = null;
        }
        try {
            inputStreamReader = new InputStreamReader(processExec.getInputStream());
            try {
                BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                try {
                    String line = bufferedReader2.readLine();
                    if (line != null && line.length() >= 4) {
                        char cCharAt = line.charAt(3);
                        if (cCharAt == 's' || cCharAt == 'x') {
                            try {
                                bufferedReader2.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                            try {
                                inputStreamReader.close();
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                            processExec.destroy();
                            return true;
                        }
                        try {
                            bufferedReader2.close();
                        } catch (Exception e5) {
                            e5.printStackTrace();
                        }
                        try {
                            inputStreamReader.close();
                        } catch (Exception e6) {
                            e6.printStackTrace();
                        }
                        processExec.destroy();
                        return false;
                    }
                    try {
                        bufferedReader2.close();
                    } catch (Exception e7) {
                        e7.printStackTrace();
                    }
                    try {
                        inputStreamReader.close();
                    } catch (Exception e8) {
                        e8.printStackTrace();
                    }
                    processExec.destroy();
                    return false;
                } catch (IOException e9) {
                    e = e9;
                    bufferedReader = bufferedReader2;
                    inputStreamReader2 = inputStreamReader;
                    try {
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Exception e10) {
                                e10.printStackTrace();
                            }
                        }
                        if (inputStreamReader2 != null) {
                            try {
                                inputStreamReader2.close();
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        }
                        if (processExec != null) {
                            processExec.destroy();
                        }
                        return false;
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamReader = inputStreamReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Exception e12) {
                                e12.printStackTrace();
                            }
                        }
                        if (inputStreamReader != null) {
                            try {
                                inputStreamReader.close();
                            } catch (Exception e13) {
                                e13.printStackTrace();
                            }
                        }
                        if (processExec == null) {
                            throw th;
                        }
                        processExec.destroy();
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                    }
                    if (inputStreamReader != null) {
                    }
                    if (processExec == null) {
                    }
                }
            } catch (IOException e14) {
                inputStreamReader2 = inputStreamReader;
                e = e14;
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (IOException e15) {
            e = e15;
            inputStreamReader2 = null;
            e.printStackTrace();
            if (bufferedReader != null) {
            }
            if (inputStreamReader2 != null) {
            }
            if (processExec != null) {
            }
            return false;
        } catch (Throwable th6) {
            th = th6;
            inputStreamReader = null;
            if (bufferedReader != null) {
            }
            if (inputStreamReader != null) {
            }
            if (processExec == null) {
            }
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode Initialize(Context context) {
        if (this.f12952a) {
            return ResultCode.SAR_OK;
        }
        if (context == null) {
            return ResultCode.SAR_OBJERR;
        }
        if (a()) {
            return ResultCode.SAR_ROOT_ERR;
        }
        String path = context.getFilesDir().getPath();
        PHlog.d(Constraints.TAG, a.a("Initialize: var2:", path));
        PHlog.d(Constraints.TAG, a.a("Initialize: var3:", Environment.getExternalStorageDirectory() + HXBridgeUtil.SPLIT_MARK + Environment.DIRECTORY_DOWNLOADS));
        this.d = path;
        Settings.Secure.getString(context.getContentResolver(), "android_id");
        String str = Build.SERIAL;
        String str2 = context.getApplicationInfo().packageName;
        this.f12954c = str2;
        if (str2.length() > 64) {
            String str3 = this.f12954c;
            this.f12954c = str3.substring(str3.length() - 64);
        }
        synchronized (this) {
            this.f12952a = true;
        }
        this.e = context;
        return ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode SKF_ChangeDevAuthKey(byte[] bArr) {
        return null;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ILocalApplication SKF_CreateApplication(String str, String str2, String str3) throws SecureCoreException {
        Boolean boolValueOf = Boolean.valueOf(this.f12953b.parseApplicationName(str));
        if (!this.f12952a) {
            throw new SecureCoreException(ResultCode.SAR_NOTINITIALIZEERR.value());
        }
        if (str == null || !boolValueOf.booleanValue()) {
            throw new SecureCoreException(ResultCode.SAR_INVALIDPARAMERR.value());
        }
        File file = new File(this.d, str);
        StringBuilder sbA = ko4.a("SKF_CreateApplication: filePath：");
        sbA.append(file.getPath());
        sbA.append(file.getName());
        PHlog.d(Constraints.TAG, sbA.toString());
        if (file.exists()) {
            String pin_id = this.f12953b.getPIN_ID(file.getAbsolutePath());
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
        ILocalApplicationimp iLocalApplicationimp = new ILocalApplicationimp(str, this.d, this.e, this.f);
        this.h = iLocalApplicationimp;
        if (this.g.size() > 16) {
            Iterator it = this.g.iterator();
            while (it.hasNext()) {
                if (((ILocalApplicationimp) it.next()).applicationDir == null) {
                    it.remove();
                }
            }
            if (this.g.size() > 16) {
                throw new SecureCoreException(ResultCode.SAR_FILEERR.value());
            }
        }
        this.g.add(iLocalApplicationimp);
        String str4 = (str2 == null || str2.length() == 0) ? "12345678" : str2;
        String str5 = (str3 == null || str3.length() == 0) ? "123456789" : str3;
        String strHashDataWithnotPubKey = this.f12953b.HashDataWithnotPubKey(str4);
        String strSubstring = strHashDataWithnotPubKey.substring(0, strHashDataWithnotPubKey.length() / 2);
        String strSubstring2 = strHashDataWithnotPubKey.substring(strHashDataWithnotPubKey.length() / 2);
        Message message = new Message();
        message.getHeader().setBuss_id(AgooConstants.ACK_PACK_NOBIND);
        message.getHeader().setVersion(HttpCode.getVersion());
        message.getHeader().setAuth_Code(HttpCode.getAuth_Code());
        message.getHeader().setApp_id(HttpCode.getApp_id());
        message.getContent().setAdminPIN(this.f12953b.HashDataWithnotPubKey(str5));
        message.getContent().setUserPIN(strSubstring2);
        String strSendMessageToServerInfo = this.f12953b.sendMessageToServerInfo(this.f, message);
        if (strSendMessageToServerInfo == "" || strSendMessageToServerInfo.equals(null)) {
            PHlog.d(Constraints.TAG, "createDir.delete()333333333");
            file.delete();
            throw new SecureCoreException(ResultCode.SAR_FILEERR.value());
        }
        try {
            returnData returndata = (returnData) new sb1().i(strSendMessageToServerInfo, returnData.class);
            PHlog.d(Constraints.TAG, "SKF_CreateApplication: 服务端返回值：" + strSendMessageToServerInfo);
            if (!returndata.getMessage_header().getErrorCode().equals("0")) {
                PHlog.d(Constraints.TAG, "createDir.delete()");
                file.delete();
                throw new SecureCoreException(ResultCode.SAR_FILEERR.value());
            }
            String pin_id2 = returndata.getMessage_content().getPIN_ID();
            PHlog.d(Constraints.TAG, "SKF_CreateApplication: pinid:" + pin_id2);
            if (this.f12953b.storePIN_ID(pin_id2, file.getAbsolutePath(), strSubstring, 0, ILocalApplicationimp.RetryTime).equals("0")) {
                return this.h;
            }
            file.delete();
            throw new SecureCoreException(ResultCode.SAR_FILEERR.value());
        } catch (Exception unused) {
            PHlog.d(Constraints.TAG, "createDir.delete()222222");
            file.delete();
            throw new SecureCoreException(ResultCode.SAR_SERVERCOMMERR.value());
        }
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode SKF_DeleteApplication(String str, String str2) {
        Boolean boolValueOf = Boolean.valueOf(this.f12953b.parseApplicationName(str));
        if (!this.f12952a) {
            return ResultCode.SAR_NOTINITIALIZEERR;
        }
        if (str == null || !boolValueOf.booleanValue()) {
            return ResultCode.SAR_INVALIDPARAMERR;
        }
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            File file = ((ILocalApplicationimp) it.next()).applicationDir;
            if (file == null) {
                it.remove();
            } else if (file.getName().equals(str)) {
                return ResultCode.SAR_APPLICATIONALREADYOPENED;
            }
        }
        File file2 = new File(this.d, str);
        if (!file2.exists()) {
            return ResultCode.SAR_APPLICATIONNAMEINVALID;
        }
        file2.listFiles();
        Message message = new Message();
        message.getHeader().setBuss_id(AgooConstants.ACK_PACK_ERROR);
        message.getHeader().setVersion(HttpCode.getVersion());
        message.getHeader().setAuth_Code(HttpCode.getAuth_Code());
        message.getHeader().setApp_id(HttpCode.getApp_id());
        message.getContent().setAdminPIN(this.f12953b.HashDataWithnotPubKey(str2));
        message.getContent().setPhoneCode(this.f12953b.getImie(this.e));
        String pin_id = this.f12953b.getPIN_ID(file2.getAbsolutePath());
        if (pin_id != null) {
            message.getContent().setPIN_ID(pin_id);
            String strSendMessageToServerInfo = this.f12953b.sendMessageToServerInfo(this.f, message);
            try {
                returnData returndata = (returnData) new sb1().i(strSendMessageToServerInfo, returnData.class);
                PHlog.d(Constraints.TAG, "SKF_DeleteApplication: 服务端返回值：" + strSendMessageToServerInfo);
                if (!returndata.getMessage_header().getErrorCode().equals("0")) {
                    return ResultCode.SAR_PININCORRECT;
                }
            } catch (Exception unused) {
                return ResultCode.SAR_SERVERCOMMERR;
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
        i = null;
        return ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode SKF_ECCHashAndVerify(ECCPublicKeyBlob eCCPublicKeyBlob, byte[] bArr, ECCSignatureBlob eCCSignatureBlob) {
        CoreLib coreLib = new CoreLib();
        if (!this.f12952a) {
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
        if (!this.f12952a) {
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
        if (!this.f12952a) {
            return ResultCode.SAR_NOTINITIALIZEERR;
        }
        if (list == null) {
            return ResultCode.SAR_OBJERR;
        }
        synchronized (this) {
            PHlog.d(Constraints.TAG, "SKF_EnumApplication: filePath:" + this.d);
            File file = new File(this.d);
            PHlog.d(Constraints.TAG, "SKF_EnumApplication: filePath：" + this.d);
            if (!file.exists()) {
                try {
                    file.mkdir();
                } catch (Throwable th) {
                    th.printStackTrace();
                    return ResultCode.SAR_FILEERR;
                }
            }
            for (File file2 : new File(this.d).listFiles()) {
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
        if (!this.f12952a) {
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
    public byte[] SKF_GenRandom(int i2) {
        String string = "";
        for (int i3 = 0; i3 < 1000; i3++) {
            int iRandom = (int) (Math.random() * 100.0d);
            if (iRandom % 3 == 0) {
                iRandom = 0;
            }
            StringBuilder sbA = ko4.a(string);
            sbA.append(Integer.toHexString(iRandom));
            string = sbA.toString();
        }
        return HextoString.string2bytes(string.substring(0, i2 * 2));
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public DeviceInfo SKF_GetDevInfo() {
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.setDeviceId(new ApplicationAndContainerUtils().getImie(this.e));
        return deviceInfo;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode SKF_LockDev(long j) {
        return null;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ILocalApplication SKF_OpenApplication(String str) throws SecureCoreException {
        File file;
        Boolean boolValueOf = Boolean.valueOf(this.f12953b.parseApplicationName(str));
        if (!this.f12952a) {
            throw new SecureCoreException(ResultCode.SAR_NOTINITIALIZEERR.value());
        }
        if (str == null || !boolValueOf.booleanValue()) {
            throw new SecureCoreException(ResultCode.SAR_INVALIDPARAMERR.value());
        }
        if (!new File(this.d, str).exists()) {
            throw new SecureCoreException(ResultCode.SAR_APPLICATIONNOTEXISTS.value());
        }
        PHlog.d(Constraints.TAG, "SKF_OpenApplication: 文件夹存在");
        ILocalApplicationimp iLocalApplicationimp = new ILocalApplicationimp(str, this.d, this.e, this.f);
        this.h = iLocalApplicationimp;
        if (this.g.size() > 16) {
            Iterator it = this.g.iterator();
            while (it.hasNext()) {
                if (((ILocalApplicationimp) it.next()).applicationDir == null) {
                    it.remove();
                }
            }
            if (this.g.size() > 16) {
                PHlog.d(Constraints.TAG, "SKF_OpenApplication: 打开数量已达到上限");
                throw new SecureCoreException(ResultCode.SAR_FILEERR.value());
            }
        }
        Iterator it2 = this.g.iterator();
        while (it2.hasNext()) {
            ILocalApplicationimp iLocalApplicationimp2 = (ILocalApplicationimp) it2.next();
            if (iLocalApplicationimp2 == null || (file = iLocalApplicationimp2.applicationDir) == null) {
                it2.remove();
            } else if (file.getName().equals(str)) {
                return iLocalApplicationimp2;
            }
        }
        this.g.add(iLocalApplicationimp);
        return this.h;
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
        int i2 = length + 130;
        byte[] bArrHexToByte2 = Util.hexToByte(strByteToHex.substring(130, i2));
        byte[] bArrHexToByte3 = Util.hexToByte(strByteToHex.substring(i2, length + MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY));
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
        int i2 = length / 2;
        byte[] bArr2 = new byte[i2];
        byte[] bArr3 = new byte[i2];
        int i3 = i2 - 1;
        System.arraycopy(bArr, 0, bArr2, 0, i3);
        System.arraycopy(bArr, i2, bArr3, 0, i3);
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
        this.f = list.get(0);
        return ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.ILocalDevice
    public ResultCode Initialize(String str, Context context) {
        if (this.f12952a) {
            return ResultCode.SAR_OK;
        }
        if (context == null) {
            return ResultCode.SAR_OBJERR;
        }
        if (a()) {
            return ResultCode.SAR_ROOT_ERR;
        }
        PHlog.d(Constraints.TAG, a.a("Initialize: var2:", context.getFilesDir().getPath()));
        PHlog.d(Constraints.TAG, a.a("Initialize: var3:", Environment.getExternalStorageDirectory() + HXBridgeUtil.SPLIT_MARK + str));
        this.d = str;
        Settings.Secure.getString(context.getContentResolver(), "android_id");
        String str2 = Build.SERIAL;
        String str3 = context.getApplicationInfo().packageName;
        this.f12954c = str3;
        if (str3.length() > 64) {
            String str4 = this.f12954c;
            this.f12954c = str4.substring(str4.length() - 64);
        }
        synchronized (this) {
            this.f12952a = true;
        }
        this.e = context;
        return ResultCode.SAR_OK;
    }
}
