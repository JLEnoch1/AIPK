package com.icinfo.hxcertcore.secureCore;

import android.content.Context;
import android.os.StrictMode;
import android.util.Base64;
import com.bouncycastle.util.a;
import com.cntrust.securecore.bean.Algorithm;
import com.cntrust.securecore.bean.BlockCipherParam;
import com.cntrust.securecore.bean.ContainerType;
import com.cntrust.securecore.bean.ECCCipherBlob;
import com.cntrust.securecore.bean.ECCPublicKeyBlob;
import com.cntrust.securecore.bean.ECCSignatureBlob;
import com.cntrust.securecore.bean.EnvelopedKeyBlob;
import com.cntrust.securecore.bean.PLong;
import com.cntrust.securecore.bean.ResultCode;
import com.cntrust.securecore.bean.ServerInfo;
import com.cntrust.securecore.exception.SecureCoreException;
import com.cntrust.securecore.interfaces.ILocalApplication;
import com.cntrust.securecore.interfaces.ILocalContainer;
import com.cntrust.securecore.interfaces.ILocalDevice;
import com.cntrust.securecore.interfaces.SecureCoreDevice;
import com.cntrust.securecore.utils.HextoString;
import com.icinfo.hxcertcore.utils.LogUtil;
import com.taobao.agoo.a.a.b;
import defpackage.ko4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SecureCoreHelper {
    public static SecureCoreHelper j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ILocalDevice f12955a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ILocalApplication f12956b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ILocalContainer f12957c = null;
    public ECCSignatureBlob d = new ECCSignatureBlob();
    public ECCPublicKeyBlob e;
    public ECCPublicKeyBlob f;
    public String g;
    public String h;
    public static final List<ServerInfo> i = new ArrayList();
    public static String k = "mmxz.1zhaotong.cn";
    public static int l = 8088;

    private SecureCoreHelper() {
        new BlockCipherParam();
        this.f = new ECCPublicKeyBlob();
        new EnvelopedKeyBlob();
        new ECCCipherBlob();
        this.g = "1.2.156.10197.1.102";
        this.h = "1.2.156.10197.1.104";
    }

    public static SecureCoreHelper r() {
        if (j == null) {
            j = new SecureCoreHelper();
        }
        return j;
    }

    public String a(String str) {
        if (this.f12956b != null) {
            g();
        }
        ResultCode resultCodeSKF_DeleteApplication = this.f12955a.SKF_DeleteApplication(str, "EZT8956");
        StringBuilder sbA = ko4.a("DeleteApplicatio: ");
        sbA.append(resultCodeSKF_DeleteApplication.toString());
        sbA.append(" appName: ");
        sbA.append(str);
        LogUtil.a(3, sbA.toString());
        if (ResultCode.SAR_OK == resultCodeSKF_DeleteApplication || "应用名称不合法".equals(resultCodeSKF_DeleteApplication.toString())) {
            return "证书删除成功";
        }
        StringBuilder sbA2 = ko4.a("fail: ");
        sbA2.append(resultCodeSKF_DeleteApplication.toString());
        return sbA2.toString();
    }

    public String b(String str, String str2) {
        if (this.f12957c == null) {
            LogUtil.a(4, "No container openend");
            return null;
        }
        ResultCode resultCodeSKF_ChangePIN = this.f12956b.SKF_ChangePIN(1L, str, str2, new PLong());
        StringBuilder sbA = ko4.a("change local sign key pair pin: ");
        sbA.append(resultCodeSKF_ChangePIN.toString());
        LogUtil.a(4, sbA.toString());
        if (ResultCode.SAR_OK == resultCodeSKF_ChangePIN) {
            l();
            return "{\"success\": success,\"msg\": \"PIN码修改成功\"}";
        }
        StringBuilder sbA2 = ko4.a("fail: ");
        sbA2.append(resultCodeSKF_ChangePIN.toString());
        return sbA2.toString();
    }

    public String c(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        try {
            LogUtil.a(3, "pin=" + str);
            LogUtil.a(3, "sm2PublicKey=" + str2);
            LogUtil.a(3, "cipherText=" + str3);
            LogUtil.a(3, "hash=" + str4);
            LogUtil.a(3, "xCoordinate=" + str5);
            LogUtil.a(3, "yCoordinate=" + str6);
            LogUtil.a(3, "symAlgID=" + str7);
            LogUtil.a(3, "sm2EncryptedPrivateKey=" + str8);
            this.f.readFromByteArray(Base64.decode(str2, 0));
            ECCCipherBlob eCCCipherBlob = new ECCCipherBlob();
            eCCCipherBlob.setCipher(Base64.decode(str3, 0));
            eCCCipherBlob.setHash(Base64.decode(str4, 0));
            eCCCipherBlob.setXCoordinate(HextoString.HexString2Bytes(str5));
            eCCCipherBlob.setYCoordinate(HextoString.HexString2Bytes(str6));
            EnvelopedKeyBlob envelopedKeyBlob = new EnvelopedKeyBlob();
            envelopedKeyBlob.setECCCipherBlob(eCCCipherBlob);
            if (this.g.equals(str7)) {
                envelopedKeyBlob.setSymmAlg(Algorithm.SGD_SM1_ECB);
            } else {
                if (!this.h.equals(str7)) {
                    LogUtil.a(3, "不支持该算法");
                    return "fail: 不支持该算法";
                }
                envelopedKeyBlob.setSymmAlg(Algorithm.SGD_SM4_ECB);
            }
            ECCPublicKeyBlob eCCPublicKeyBlob = new ECCPublicKeyBlob();
            eCCPublicKeyBlob.readFromByteArray(Base64.decode(str2, 0));
            envelopedKeyBlob.setPubKey(eCCPublicKeyBlob);
            envelopedKeyBlob.setEncryptedPriKey(Base64.decode(str8, 0));
            ResultCode resultCodeSKF_ImportECCKeyPair = this.f12957c.SKF_ImportECCKeyPair(str, envelopedKeyBlob);
            if (ResultCode.SAR_OK == resultCodeSKF_ImportECCKeyPair) {
                LogUtil.a(4, "importECCKeyPair 导入密钥: " + resultCodeSKF_ImportECCKeyPair);
                return b.JSON_SUCCESS;
            }
            LogUtil.a(4, "importECCKeyPair:导入密钥 " + resultCodeSKF_ImportECCKeyPair);
            return "fail: " + resultCodeSKF_ImportECCKeyPair;
        } catch (Exception e) {
            LogUtil.a(4, "importECCKeyPair:导入密钥 " + e);
            return "fail: " + e;
        }
    }

    public String d(boolean z) {
        try {
            byte[] bArrSKF_ExportCertificate = this.f12957c.SKF_ExportCertificate(z);
            if (bArrSKF_ExportCertificate != null && bArrSKF_ExportCertificate.length != 0) {
                String strReplaceAll = Base64.encodeToString(bArrSKF_ExportCertificate, 0).replaceAll("\r|\n", "").replaceAll("\\\\", "");
                LogUtil.a(4, "导出的证书信息certInfo:" + strReplaceAll);
                return strReplaceAll;
            }
            return "fail to export sign certificate:证书未能导出，请重试";
        } catch (SecureCoreException e) {
            StringBuilder sbA = ko4.a("fail to export sign certificate:");
            sbA.append(e.toString());
            return sbA.toString();
        }
    }

    public String e(boolean z, byte[] bArr) {
        if (this.f12956b == null) {
            LogUtil.a(4, "No application opended\n");
            return "失败";
        }
        ILocalContainer iLocalContainer = this.f12957c;
        if (iLocalContainer == null) {
            LogUtil.a(4, "No container openend");
            return "失败";
        }
        if (ResultCode.SAR_OK != iLocalContainer.SKF_ImportCertificate(z, bArr)) {
            if (z) {
                LogUtil.a(4, "signFlag 签名证书导入失败");
                return "证书导入失败";
            }
            LogUtil.a(4, "signFlag 加密证书导入失败");
            return "证书导入失败";
        }
        String name = this.f12957c.getName();
        if (z) {
            LogUtil.a(4, "signFlag 签名证书导入成功");
        } else {
            LogUtil.a(4, "signFlag 加密证书导入成功");
        }
        return a.a("证书导入成功 ", name);
    }

    public String f(byte[] bArr, String str) {
        try {
            ResultCode resultCodeSKF_ECCHashAndSignData = this.f12957c.SKF_ECCHashAndSignData(str, bArr, this.d);
            if (ResultCode.SAR_OK != resultCodeSKF_ECCHashAndSignData) {
                LogUtil.a(4, resultCodeSKF_ECCHashAndSignData.toString());
                return "sign fail message: " + resultCodeSKF_ECCHashAndSignData.toString();
            }
            byte[] r = this.d.getR();
            byte[] s = this.d.getS();
            byte[] bArr2 = new byte[r.length + s.length];
            System.arraycopy(r, 0, bArr2, 0, r.length);
            System.arraycopy(s, 0, bArr2, r.length, s.length);
            String strEncodeToString = Base64.encodeToString(bArr2, 2);
            LogUtil.a(4, "signature: " + this.d);
            return strEncodeToString;
        } catch (Exception unused) {
            return "fail 签名失败";
        }
    }

    public boolean g() {
        if (this.f12956b == null) {
            return false;
        }
        ILocalContainer iLocalContainer = this.f12957c;
        if (iLocalContainer != null) {
            iLocalContainer.SKF_CloseContainer();
            this.f12957c = null;
        }
        ResultCode resultCodeSKF_CloseApplication = this.f12956b.SKF_CloseApplication();
        if (resultCodeSKF_CloseApplication == ResultCode.SAR_OK) {
            this.f12956b = null;
            return true;
        }
        StringBuilder sbA = ko4.a("关闭打开的应用: ");
        sbA.append(resultCodeSKF_CloseApplication.toString());
        LogUtil.a(3, sbA.toString());
        return false;
    }

    public boolean h(Context context) {
        ILocalDevice iLocalDevice = this.f12955a;
        if (iLocalDevice != null) {
            iLocalDevice.SKF_DisconnectDev();
        }
        context.getApplicationContext();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());
        ServerInfo serverInfo = new ServerInfo();
        List<ServerInfo> list = i;
        ArrayList arrayList = (ArrayList) list;
        arrayList.clear();
        serverInfo.setPort(l);
        serverInfo.setIP(k);
        arrayList.add(serverInfo);
        if (SecureCoreDeviceV2.i == null) {
            SecureCoreDeviceV2.i = new SecureCoreDevice();
        }
        SecureCoreDevice secureCoreDevice = SecureCoreDeviceV2.i;
        this.f12955a = secureCoreDevice;
        secureCoreDevice.setServerAuthInfo("MaNpjkjPnYcLI8BGE3Fh", "JDmMwzrmpqZLHoYB3mBijA9J9QXvqdwuHD0pSIageyKuKVVmo7J2lNUJshpmHMSZ", list);
        if (this.f12955a.Initialize(context.getApplicationContext()) != ResultCode.SAR_OK) {
            return false;
        }
        this.f12955a.SKF_EnumApplication(new ArrayList());
        return true;
    }

    public String i(String str) {
        LogUtil.a(3, "==========00" + str);
        if (this.f12956b == null) {
            LogUtil.a(4, "No application opended\n");
        }
        StringBuilder sbA = ko4.a("==========01");
        sbA.append(this.f12956b);
        LogUtil.a(3, sbA.toString());
        if (this.f12957c == null) {
            LogUtil.a(4, "No container openend");
        }
        StringBuilder sbA2 = ko4.a("==========02");
        sbA2.append(this.f12957c);
        LogUtil.a(3, sbA2.toString());
        try {
            this.e = new ECCPublicKeyBlob();
            LogUtil.a(3, "==========03");
            ILocalContainer iLocalContainer = this.f12957c;
            Algorithm algorithm = Algorithm.SGD_SM2_1;
            List<ServerInfo> list = i;
            ResultCode resultCodeSKF_GenECCKeyPair = iLocalContainer.SKF_GenECCKeyPair(str, algorithm, "MaNpjkjPnYcLI8BGE3Fh", "JDmMwzrmpqZLHoYB3mBijA9J9QXvqdwuHD0pSIageyKuKVVmo7J2lNUJshpmHMSZ", list, this.e);
            LogUtil.a(3, "==========04" + resultCodeSKF_GenECCKeyPair);
            if (resultCodeSKF_GenECCKeyPair == ResultCode.SAR_OK) {
                LogUtil.a(4, "server Sign key pair generated in container " + this.f12957c.getName());
                LogUtil.a(3, "==========05" + resultCodeSKF_GenECCKeyPair);
                return "成功";
            }
            String ip = "";
            int port = 0;
            if (list != null && ((ArrayList) list).size() > 0) {
                ip = ((ServerInfo) ((ArrayList) list).get(0)).getIP();
                port = ((ServerInfo) ((ArrayList) list).get(0)).getPort();
            }
            return "fail to check sign key pair in ip" + ip + " post:" + port + this.f12957c.getName() + " :" + resultCodeSKF_GenECCKeyPair.toString();
        } catch (Exception e) {
            e.printStackTrace();
            LogUtil.a(3, "==========991" + e.getLocalizedMessage());
            LogUtil.a(3, "==========992" + e.getLocalizedMessage());
            return "fail to check sign key pair in pin: " + str + this.f12957c.getName() + " :" + e.toString();
        }
    }

    public String j(String str, String str2) {
        try {
            this.f12956b = this.f12955a.SKF_CreateApplication(str, str2, "EZT8956");
            LogUtil.a(3, "createApplication: " + this.f12956b.getName());
            return this.f12956b != null ? b.JSON_SUCCESS : "fail";
        } catch (SecureCoreException e) {
            String string = e.toString();
            LogUtil.a(3, "createApplication: " + string);
            return string.contains("167772204") ? string : a.a("fail: ", string);
        }
    }

    public String k(byte[] bArr, String str) {
        if (this.f12957c == null) {
            LogUtil.a(4, "No container opended\n");
        }
        ContainerType containerTypeSKF_GetContainerType = this.f12957c.SKF_GetContainerType();
        if (ContainerType.SM2_COOP != containerTypeSKF_GetContainerType && ContainerType.SM2_LOCAL != containerTypeSKF_GetContainerType) {
            LogUtil.a(4, "No sm2 key pair\n");
        }
        ResultCode resultCodeSKF_ECCSignData = this.f12957c.SKF_ECCSignData(str, bArr, this.d);
        LogUtil.a(4, "rs: " + resultCodeSKF_ECCSignData);
        if (ResultCode.SAR_OK == resultCodeSKF_ECCSignData) {
            String strEncodeToString = Base64.encodeToString(this.d.getSigndata().getValue(), 2);
            StringBuilder sbA = ko4.a("signature: ");
            sbA.append(this.d);
            LogUtil.a(4, sbA.toString());
            return strEncodeToString;
        }
        LogUtil.a(4, resultCodeSKF_ECCSignData.toString());
        return "sign fail message: " + resultCodeSKF_ECCSignData.toString();
    }

    public void l() {
        ILocalContainer iLocalContainer = this.f12957c;
        if (iLocalContainer != null && iLocalContainer.SKF_CloseContainer() == ResultCode.SAR_OK) {
            this.f12957c = null;
        }
    }

    public String m() {
        if (this.f12956b == null) {
            LogUtil.a(4, "No application opended\n");
        }
        if (this.f12957c == null) {
            LogUtil.a(4, "No container openend");
        }
        try {
            byte[] bArrSKF_ExportPublicKey = this.f12957c.SKF_ExportPublicKey(true);
            this.e.readFromByteArray(bArrSKF_ExportPublicKey);
            LogUtil.a(4, "pubkey" + bArrSKF_ExportPublicKey + "\n");
            return Arrays.toString(bArrSKF_ExportPublicKey);
        } catch (SecureCoreException e) {
            StringBuilder sbA = ko4.a("Failed to  export sign public key in container ");
            sbA.append(this.f12957c.getName());
            sbA.append(" : ");
            sbA.append(e.toString());
            LogUtil.a(4, sbA.toString());
            return "fail: " + this.f12957c.getName() + " : " + e.toString();
        }
    }

    public synchronized String n(String str) {
        ILocalDevice iLocalDevice = this.f12955a;
        if (iLocalDevice == null) {
            return "fail: mSecureCoreDevice未初始化";
        }
        try {
            this.f12956b = iLocalDevice.SKF_OpenApplication(str);
            return b.JSON_SUCCESS;
        } catch (SecureCoreException e) {
            String string = e.toString();
            return string.equals("167772206") ? "fail :应用不存在" : a.a("fail: ", string);
        }
    }

    public String o(String str, String str2) {
        PLong pLong = new PLong();
        pLong.setRetryTime(3);
        ResultCode resultCodeSKF_UnblockPIN = this.f12956b.SKF_UnblockPIN("EZT8956", str, pLong);
        StringBuilder sbA = ko4.a("unblockPIN: ");
        sbA.append(resultCodeSKF_UnblockPIN.toString());
        LogUtil.a(3, sbA.toString());
        if (resultCodeSKF_UnblockPIN == ResultCode.SAR_OK) {
            return b.JSON_SUCCESS;
        }
        a(str2);
        return "fail: " + resultCodeSKF_UnblockPIN.toString();
    }

    public String p() {
        if (this.f12956b == null) {
            LogUtil.a(4, "No application opended\n");
        }
        if (this.f12957c == null) {
            LogUtil.a(4, "No container openend");
        }
        try {
            byte[] bArrSKF_ExportPublicKey = this.f12957c.SKF_ExportPublicKey(true);
            LogUtil.a(4, "pubkey" + bArrSKF_ExportPublicKey + "\n");
            this.e.readFromByteArray(bArrSKF_ExportPublicKey);
            byte[] xCoordinate = this.e.getXCoordinate();
            byte[] yCoordinate = this.e.getYCoordinate();
            String str = Base64.encodeToString(xCoordinate, 0).trim() + "#" + Base64.encodeToString(yCoordinate, 0).trim();
            LogUtil.a(4, "mSignPubKeyBlob:" + this.e);
            return str;
        } catch (SecureCoreException e) {
            StringBuilder sbA = ko4.a("Failed to  export sign public key in container ");
            sbA.append(this.f12957c.getName());
            sbA.append(" : ");
            sbA.append(e.toString());
            LogUtil.a(4, sbA.toString());
            return "fail: " + this.f12957c.getName() + " : " + e.toString();
        }
    }

    public String q(String str) {
        if (this.f12957c != null) {
            l();
        }
        try {
            ILocalContainer iLocalContainerSKF_OpenContainer = this.f12956b.SKF_OpenContainer(str);
            this.f12957c = iLocalContainerSKF_OpenContainer;
            if (iLocalContainerSKF_OpenContainer == null) {
                return "fail 失败";
            }
            iLocalContainerSKF_OpenContainer.getName();
            return b.JSON_SUCCESS;
        } catch (SecureCoreException e) {
            return e.toString().equals("容器不存在") ? e.toString() : e.toString();
        }
    }
}
