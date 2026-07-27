package com.icinfo.hxcertcore.webview;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import anetwork.channel.util.RequestConstant;
import com.bouncycastle.util.a;
import com.bouncycastle.util.encoders.Hex;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.cntrust.securecore.bean.ECCCipherBlob;
import com.cntrust.securecore.exception.SecureCoreException;
import com.icinfo.fastjson.JSON;
import com.icinfo.fastjson.JSONArray;
import com.icinfo.fastjson.JSONObject;
import com.icinfo.hxcertcore.bean.CertDwnResult;
import com.icinfo.hxcertcore.bean.ConfigeInfo;
import com.icinfo.hxcertcore.config.ConstantConfig;
import com.icinfo.hxcertcore.dao.CertInfo;
import com.icinfo.hxcertcore.dao.DaoUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeWebView;
import com.icinfo.hxcertcore.hxJSBridge.HXCallBackFunction;
import com.icinfo.hxcertcore.hxJSBridge.HXDefaultHandler;
import com.icinfo.hxcertcore.optionCertByApi.interfaceimp.HXLPCertificate;
import com.icinfo.hxcertcore.secureCore.SecureCoreHelper;
import com.icinfo.hxcertcore.utils.DeviceUtils;
import com.icinfo.hxcertcore.utils.LogUtil;
import com.icinfo.hxcertcore.utils.StringUtils;
import com.icinfo.hxcertcore.utils.TimeUtils;
import com.icinfo.hxcertcore.utils.certHelper.CertManagerUtil;
import com.icinfo.hxcertcore.utils.certHelper.ParseCertificateUtils;
import com.icinfo.hxcertcore.webview.HXSafeBridge;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.a.a.b;
import defpackage.bk5;
import defpackage.d55;
import defpackage.du4;
import defpackage.h25;
import defpackage.i75;
import defpackage.ju4;
import defpackage.ko4;
import defpackage.l25;
import defpackage.mp4;
import defpackage.px4;
import defpackage.qx4;
import defpackage.re5;
import defpackage.sx4;
import defpackage.uo4;
import defpackage.yc5;
import defpackage.zp4;
import defpackage.zt4;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class HXSafeBridge {
    public static int SERVICEPORT = 8088;
    public static String SERVICEURL = "mmxz.1zhaotong.cn";
    private static SecureCoreHelper secureCoreV2;

    /* JADX INFO: Access modifiers changed from: private */
    public static void callbackInUIThread(final String str, Activity activity, final HXCallBackFunction hXCallBackFunction) {
        activity.runOnUiThread(new Runnable() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.18
            @Override // java.lang.Runnable
            public void run() {
                hXCallBackFunction.onCallBack(str);
            }
        });
    }

    private static void callbackProcessResult(Activity activity, HXBridgeWebView hXBridgeWebView, ConfigeInfo configeInfo, Executor executor) {
        hXBridgeWebView.registerHandler("callbackProcessResult", new HXBridgeHandler() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.11
            @Override // com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler
            public void handler(String str, HXCallBackFunction hXCallBackFunction) {
                try {
                    LogUtil.a(3, "callbackProcessResult:" + str);
                    HXLPCertificate.HXLPCertificateInstance.operateObserve.operateResult(JSON.parseObject(str));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    private static void changePIN(final Activity activity, HXBridgeWebView hXBridgeWebView, ConfigeInfo configeInfo, final Executor executor) {
        hXBridgeWebView.registerHandler("changePIN", new HXBridgeHandler() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.4
            @Override // com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler
            public void handler(final String str, final HXCallBackFunction hXCallBackFunction) {
                executor.execute(new Runnable() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            JSONObject object = JSON.parseObject(str);
                            String strA = StringUtils.a(object.getString("conName"));
                            String strA2 = StringUtils.a(object.getString("oldPIN"));
                            String strA3 = StringUtils.a(object.getString("newPIN"));
                            String strA4 = StringUtils.a(object.getString("certSn"));
                            String strA5 = StringUtils.a(object.getString("verifyDate"));
                            HXSafeBridge.getOpenHelper(strA, hXCallBackFunction, activity);
                            String strB = SecureCoreHelper.r().b(strA2, strA3);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("rslt", (Object) "fail");
                            if (strB != null && strB.contains(b.JSON_SUCCESS) && DaoUtils.updatePinByCertSn(strA3, strA4)) {
                                DaoUtils.updatePinErrorCount(strA4, "0", strA5, "0");
                                jSONObject.put("rslt", (Object) b.JSON_SUCCESS);
                                jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) "证书使用密码修改成功");
                            } else {
                                jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) strB);
                            }
                            HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                        } catch (Exception e) {
                            e.printStackTrace();
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("rslt", (Object) "fail");
                            jSONObject2.put(MediationConstant.KEY_ERROR_MSG, (Object) e.toString());
                            HXSafeBridge.callbackInUIThread(jSONObject2.toJSONString(), activity, hXCallBackFunction);
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void closeSecureCore() {
        secureCoreV2.l();
        secureCoreV2.g();
    }

    private static void deleteCert(final Activity activity, HXBridgeWebView hXBridgeWebView, ConfigeInfo configeInfo, final Executor executor) {
        hXBridgeWebView.registerHandler("deleteCert", new HXBridgeHandler() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.6
            @Override // com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler
            public void handler(final String str, final HXCallBackFunction hXCallBackFunction) {
                executor.execute(new Runnable() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            JSONObject object = JSON.parseObject(str);
                            String strA = StringUtils.a(object.getString("conName"));
                            String strA2 = StringUtils.a(object.getString("certSn"));
                            HXSafeBridge.getOpenHelper(strA, hXCallBackFunction, activity);
                            boolean zDeleteByCertSn = DaoUtils.deleteByCertSn(strA2);
                            String strA3 = ParseCertificateUtils.a(HXSafeBridge.secureCoreV2.d(true)).f12962a.equals(strA2) ? HXSafeBridge.secureCoreV2.a(strA) : "证书删除成功";
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("rslt", (Object) "fail");
                            if (strA3.contains("证书删除成功") && zDeleteByCertSn) {
                                jSONObject.put("rslt", (Object) b.JSON_SUCCESS);
                                jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) "证书删除成功");
                            } else {
                                jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) strA3);
                            }
                            HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                        } catch (Exception e) {
                            e.printStackTrace();
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("rslt", (Object) "fail");
                            jSONObject2.put(MediationConstant.KEY_ERROR_MSG, (Object) e.toString());
                            HXSafeBridge.callbackInUIThread(jSONObject2.toJSONString(), activity, hXCallBackFunction);
                        }
                    }
                });
            }
        });
    }

    private static void digestSign(final Activity activity, HXBridgeWebView hXBridgeWebView, ConfigeInfo configeInfo, final Executor executor) {
        hXBridgeWebView.registerHandler("digestSign", new HXBridgeHandler() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.9
            @Override // com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler
            public void handler(final String str, final HXCallBackFunction hXCallBackFunction) {
                executor.execute(new Runnable() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.9.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String strF;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("rslt", (Object) "fail");
                        try {
                            JSONObject object = JSON.parseObject(str);
                            String string = object.getString("toBeSign");
                            String string2 = object.getString("conName");
                            String string3 = object.getString("pinKey");
                            String string4 = object.getString("isHash");
                            byte[] bArrDecode = Hex.decode(string);
                            HXSafeBridge.getOpenHelper(string2, hXCallBackFunction, activity);
                            strF = string4.equals(RequestConstant.TRUE) ? HXSafeBridge.secureCoreV2.f(bArrDecode, string3) : HXSafeBridge.secureCoreV2.k(bArrDecode, string3);
                        } catch (Exception e) {
                            e.printStackTrace();
                            jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) e.toString());
                        }
                        if (strF.contains("fail")) {
                            jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) strF);
                            HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                            return;
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("signResult", (Object) strF);
                        jSONObject.put("data", (Object) jSONObject2);
                        jSONObject.put("rslt", (Object) b.JSON_SUCCESS);
                        HXSafeBridge.closeSecureCore();
                        HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                    }
                });
            }
        });
    }

    private static void eventCallback(Activity activity, HXBridgeWebView hXBridgeWebView, ConfigeInfo configeInfo, Executor executor) {
        hXBridgeWebView.registerHandler("eventCallback", new HXBridgeHandler() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.10
            @Override // com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler
            public void handler(String str, HXCallBackFunction hXCallBackFunction) {
                try {
                    HXLPCertificate.HXLPCertificateInstance.eventOperateObserve.operateResult(JSON.parseObject(str));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    private static void exit(final Activity activity, HXBridgeWebView hXBridgeWebView, ConfigeInfo configeInfo, final Executor executor) {
        hXBridgeWebView.registerHandler("exit", new HXBridgeHandler() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.13
            @Override // com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler
            public void handler(String str, final HXCallBackFunction hXCallBackFunction) {
                executor.execute(new Runnable() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.13.1
                    @Override // java.lang.Runnable
                    public void run() {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("rslt", (Object) b.JSON_SUCCESS);
                        HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                        activity.finish();
                    }
                });
            }
        });
    }

    public static String formatRecords(String[] strArr, String str) {
        String[] strArrSplit = str.split(";");
        int length = strArr.length;
        String strA = "{";
        for (int i = 0; i < length; i++) {
            if (i > 0) {
                strA = a.a(strA, ", ");
            }
            StringBuilder sbA = uo4.a(strA, "\"");
            sbA.append(strArr[i]);
            sbA.append("\":\"");
            strA = com.icinfo.fastjson.parser.deserializer.a.a(sbA, strArrSplit[i], "\"");
        }
        return a.a(strA, "}");
    }

    private static void getBaseInfo(final Activity activity, HXBridgeWebView hXBridgeWebView, final ConfigeInfo configeInfo, final Executor executor) {
        hXBridgeWebView.registerHandler("getBaseInfo", new HXBridgeHandler() { // from class: fc1
            @Override // com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler
            public final void handler(String str, HXCallBackFunction hXCallBackFunction) {
                HXSafeBridge.lambda$getBaseInfo$1(configeInfo, activity, executor, str, hXCallBackFunction);
            }
        });
    }

    private static void getBusinessInfo(final Activity activity, HXBridgeWebView hXBridgeWebView, final ConfigeInfo configeInfo, final Executor executor) {
        hXBridgeWebView.registerHandler("getBusinessInfo", new HXBridgeHandler() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.16
            @Override // com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler
            public void handler(String str, final HXCallBackFunction hXCallBackFunction) {
                executor.execute(new Runnable() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.16.1
                    @Override // java.lang.Runnable
                    public void run() {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("rslt", (Object) b.JSON_SUCCESS);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("businessType", (Object) configeInfo.getBusinessType());
                        jSONObject2.put("businessData", (Object) configeInfo.getBusinessData());
                        jSONObject.put("data", (Object) jSONObject2);
                        HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                    }
                });
            }
        });
    }

    private static void getBusinessParams(final Activity activity, HXBridgeWebView hXBridgeWebView, final ConfigeInfo configeInfo, final Executor executor) {
        hXBridgeWebView.registerHandler("getBusinessParams", new HXBridgeHandler() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.17
            @Override // com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler
            public void handler(String str, final HXCallBackFunction hXCallBackFunction) {
                executor.execute(new Runnable() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.17.1
                    @Override // java.lang.Runnable
                    public void run() {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("rslt", (Object) b.JSON_SUCCESS);
                        jSONObject.put("data", (Object) configeInfo);
                        HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                    }
                });
            }
        });
    }

    private static void getCSRInfo(final Activity activity, HXBridgeWebView hXBridgeWebView, ConfigeInfo configeInfo, final Executor executor) {
        hXBridgeWebView.registerHandler("getCSRInfo", new HXBridgeHandler() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.14
            @Override // com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler
            public void handler(final String str, final HXCallBackFunction hXCallBackFunction) {
                executor.execute(new Runnable() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.14.1
                    @Override // java.lang.Runnable
                    public void run() {
                        byte[] bytes;
                        JSONObject object = JSON.parseObject(str);
                        String string = object.getString("conName");
                        String string2 = object.getString("pinKey");
                        String string3 = object.getString("ST");
                        String string4 = object.getString("L");
                        String string5 = object.getString("O");
                        HXSafeBridge.getOpenHelper(string, hXCallBackFunction, activity);
                        SecureCoreHelper unused = HXSafeBridge.secureCoreV2 = SecureCoreHelper.r();
                        SecureCoreHelper secureCoreHelper = HXSafeBridge.secureCoreV2;
                        if (secureCoreHelper.f12956b == null) {
                            LogUtil.a(4, "No application opended\n");
                        }
                        if (secureCoreHelper.f12957c == null) {
                            LogUtil.a(4, "No container openend");
                        }
                        try {
                            bytes = secureCoreHelper.f12957c.SKF_ExportPublicKey(true);
                        } catch (SecureCoreException e) {
                            StringBuilder sbA = ko4.a("Failed to  export sign public key in container ");
                            sbA.append(secureCoreHelper.f12957c.getName());
                            sbA.append(" : ");
                            sbA.append(e.toString());
                            LogUtil.a(4, sbA.toString());
                            bytes = ("fail: " + secureCoreHelper.f12957c.getName() + " : " + e.toString()).getBytes();
                        }
                        String strSm2P10 = HXSafeBridge.sm2P10(bytes, string2, string3, string4, string5);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("P10Base64", (Object) strSm2P10);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("rslt", (Object) b.JSON_SUCCESS);
                        jSONObject2.put("data", (Object) jSONObject);
                        HXSafeBridge.callbackInUIThread(jSONObject2.toJSONString(), activity, hXCallBackFunction);
                    }
                });
            }
        });
    }

    private static String getKeyData(String str, String str2, String str3, String str4, String str5) {
        String strTrim;
        SecureCoreHelper secureCoreHelperR = SecureCoreHelper.r();
        secureCoreV2 = secureCoreHelperR;
        secureCoreHelperR.f12957c.setServerAuthInfo("MaNpjkjPnYcLI8BGE3Fh", "JDmMwzrmpqZLHoYB3mBijA9J9QXvqdwuHD0pSIageyKuKVVmo7J2lNUJshpmHMSZ", SecureCoreHelper.i);
        if (secureCoreHelperR.f12956b == null) {
            LogUtil.a(4, "No application opended\n");
        }
        if (secureCoreHelperR.f12957c == null) {
            LogUtil.a(4, "No container openend");
        }
        LogUtil.a(3, "ciphers：" + str + " x " + str2 + " y :" + str3 + " hash  :" + str4);
        ECCCipherBlob eCCCipherBlob = new ECCCipherBlob();
        eCCCipherBlob.setCipher(Base64.decode(str, 0));
        eCCCipherBlob.setXCoordinate(Base64.decode(str2, 0));
        eCCCipherBlob.setYCoordinate(Base64.decode(str3, 0));
        eCCCipherBlob.setHash(Base64.decode(str4, 0));
        try {
            strTrim = Base64.encodeToString(secureCoreHelperR.f12957c.SKF_ECCDecrypt(str5, eCCCipherBlob), 0).trim();
            LogUtil.a(3, "keyData：" + strTrim);
        } catch (Exception e) {
            StringBuilder sbA = ko4.a("Failed to decrypt message: ");
            sbA.append(e.toString());
            LogUtil.a(4, sbA.toString());
            strTrim = "Failed to decrypt message:  " + e.toString();
        }
        LogUtil.a(3, "========普华解密========:" + strTrim);
        secureCoreV2.g();
        return strTrim;
    }

    private static void getLocalCertList(final Activity activity, HXBridgeWebView hXBridgeWebView, ConfigeInfo configeInfo, final Executor executor) {
        hXBridgeWebView.registerHandler("getLocalCertList", new HXBridgeHandler() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.1
            @Override // com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler
            public void handler(final String str, final HXCallBackFunction hXCallBackFunction) {
                executor.execute(new Runnable() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            JSONObject object = JSON.parseObject(str);
                            String strA = StringUtils.a(object.getString("idNum"));
                            String strA2 = StringUtils.a(object.getString("uniscid"));
                            for (CertInfo certInfo : DaoUtils.queryListByIdNumAndUniscid(strA, strA2)) {
                                if (certInfo.getVerifyDate() == null) {
                                    DaoUtils.updatePinErrorCount(certInfo.getSerialNum(), "0", TimeUtils.a(), "0");
                                } else if (!certInfo.getIsLockPIN().equals("1") && !certInfo.getVerifyDate().equals(TimeUtils.a())) {
                                    DaoUtils.updatePinErrorCount(certInfo.getSerialNum(), "0", TimeUtils.a(), "0");
                                }
                            }
                            List<CertInfo> listQueryListByIdNumAndUniscid = DaoUtils.queryListByIdNumAndUniscid(strA, strA2);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("rslt", (Object) b.JSON_SUCCESS);
                            jSONObject.put("data", (Object) listQueryListByIdNumAndUniscid);
                            HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                        } catch (Exception e) {
                            e.printStackTrace();
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("rslt", (Object) "fail");
                            jSONObject2.put(MediationConstant.KEY_ERROR_MSG, (Object) e.toString());
                            HXSafeBridge.callbackInUIThread(jSONObject2.toJSONString(), activity, hXCallBackFunction);
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void getOpenHelper(String str, HXCallBackFunction hXCallBackFunction, Activity activity) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(b.JSON_SUCCESS, (Object) RequestConstant.FALSE);
        SecureCoreHelper secureCoreHelperR = SecureCoreHelper.r();
        secureCoreV2 = secureCoreHelperR;
        String strN = secureCoreHelperR.n(str);
        if (strN.contains("fail")) {
            jSONObject.put("msg", (Object) strN);
            callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
            return;
        }
        String strQ = secureCoreV2.q(str);
        if (strQ.contains("fail")) {
            jSONObject.put("msg", (Object) strQ);
            callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
        }
    }

    private static void getScanResult(final Activity activity, HXBridgeWebView hXBridgeWebView, final ConfigeInfo configeInfo, final Executor executor) {
        hXBridgeWebView.registerHandler("getScanResult", new HXBridgeHandler() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.8
            @Override // com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler
            public void handler(String str, final HXCallBackFunction hXCallBackFunction) {
                executor.execute(new Runnable() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String scanStr = configeInfo.getScanStr();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("rslt", (Object) b.JSON_SUCCESS);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("scanStr", (Object) scanStr);
                        jSONObject.put("data", (Object) jSONObject2);
                        HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                    }
                });
            }
        });
    }

    private static void getSignPublicKey(final Activity activity, HXBridgeWebView hXBridgeWebView, ConfigeInfo configeInfo, final Executor executor) {
        hXBridgeWebView.registerHandler("getSignPublicKey", new HXBridgeHandler() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.2
            @Override // com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler
            public void handler(final String str, final HXCallBackFunction hXCallBackFunction) {
                executor.execute(new Runnable() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            JSONObject object = JSON.parseObject(str);
                            String strA = StringUtils.a(object.getString("conName"));
                            String strA2 = StringUtils.a(object.getString("pinKey"));
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("rslt", (Object) "fail");
                            SecureCoreHelper unused = HXSafeBridge.secureCoreV2 = SecureCoreHelper.r();
                            String strJ = HXSafeBridge.secureCoreV2.j(strA, strA2);
                            if (strJ.contains("fail")) {
                                jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) strJ);
                                HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                                HXSafeBridge.closeSecureCore();
                                return;
                            }
                            String strN = HXSafeBridge.secureCoreV2.n(strA);
                            if (strN.contains("fail")) {
                                jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) strN);
                                HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                                HXSafeBridge.closeSecureCore();
                                return;
                            }
                            if ("167772204".equals(strJ)) {
                                String strO = HXSafeBridge.secureCoreV2.o(strA2, strA);
                                if (strO.contains("fail")) {
                                    jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) strO);
                                    HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                                    HXSafeBridge.closeSecureCore();
                                    return;
                                }
                            }
                            SecureCoreHelper secureCoreHelper = HXSafeBridge.secureCoreV2;
                            String str2 = "";
                            if (secureCoreHelper.f12957c != null) {
                                secureCoreHelper.l();
                            }
                            try {
                                secureCoreHelper.f12957c = secureCoreHelper.f12956b.SKF_CreateContainer(strA);
                            } catch (SecureCoreException e) {
                                str2 = "创建容器出错" + e.toString();
                            }
                            if (str2.contains("fail")) {
                                jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) str2);
                                HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                                HXSafeBridge.closeSecureCore();
                                return;
                            }
                            String strQ = HXSafeBridge.secureCoreV2.q(strA);
                            if (strQ.contains("fail")) {
                                jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) strQ);
                                HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                                HXSafeBridge.closeSecureCore();
                                return;
                            }
                            String strI = HXSafeBridge.secureCoreV2.i(strA2);
                            if (strI.contains("fail")) {
                                jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) strI);
                                HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                                HXSafeBridge.closeSecureCore();
                                return;
                            }
                            String strP = HXSafeBridge.secureCoreV2.p();
                            if (strP.contains("fail")) {
                                jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) strP);
                                HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                                HXSafeBridge.closeSecureCore();
                                return;
                            }
                            String strM = HXSafeBridge.secureCoreV2.m();
                            if (strM.contains("fail")) {
                                jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) strM);
                                HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                                HXSafeBridge.closeSecureCore();
                            } else {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("publicKey", (Object) strP);
                                jSONObject2.put("publicKeyArr", (Object) strM);
                                jSONObject.put("data", (Object) jSONObject2);
                                jSONObject.put("rslt", (Object) b.JSON_SUCCESS);
                                HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            HXSafeBridge.closeSecureCore();
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("rslt", (Object) "fail");
                            jSONObject3.put(MediationConstant.KEY_ERROR_MSG, (Object) e2.toString());
                            HXSafeBridge.callbackInUIThread(jSONObject3.toJSONString(), activity, hXCallBackFunction);
                        }
                    }
                });
            }
        });
    }

    public static void jsInit(Activity activity, HXBridgeWebView hXBridgeWebView, ConfigeInfo configeInfo, Executor executor) {
        hXBridgeWebView.setDefaultHandler(new HXDefaultHandler());
        getBaseInfo(activity, hXBridgeWebView, configeInfo, executor);
        getLocalCertList(activity, hXBridgeWebView, configeInfo, executor);
        getSignPublicKey(activity, hXBridgeWebView, configeInfo, executor);
        storeCert(activity, hXBridgeWebView, configeInfo, executor);
        changePIN(activity, hXBridgeWebView, configeInfo, executor);
        unblockPIN(activity, hXBridgeWebView, configeInfo, executor);
        deleteCert(activity, hXBridgeWebView, configeInfo, executor);
        verifyPIN(activity, hXBridgeWebView, configeInfo, executor);
        getScanResult(activity, hXBridgeWebView, configeInfo, executor);
        digestSign(activity, hXBridgeWebView, configeInfo, executor);
        eventCallback(activity, hXBridgeWebView, configeInfo, executor);
        callbackProcessResult(activity, hXBridgeWebView, configeInfo, executor);
        telePhone(activity, hXBridgeWebView, configeInfo, executor);
        exit(activity, hXBridgeWebView, configeInfo, executor);
        getCSRInfo(activity, hXBridgeWebView, configeInfo, executor);
        mutilSign(activity, hXBridgeWebView, configeInfo, executor);
        getBusinessInfo(activity, hXBridgeWebView, configeInfo, executor);
        getBusinessParams(activity, hXBridgeWebView, configeInfo, executor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$getBaseInfo$0(ConfigeInfo configeInfo, Activity activity, HXCallBackFunction hXCallBackFunction) {
        String str;
        boolean z;
        float f;
        float f2;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("name", (Object) configeInfo.getName());
        jSONObject2.put("idNum", (Object) configeInfo.getIdNum());
        jSONObject2.put(UtilityImpl.NET_TYPE_MOBILE, (Object) configeInfo.getMobile());
        jSONObject2.put("uniscid", (Object) configeInfo.getUniscid());
        jSONObject2.put("corpid", (Object) configeInfo.getCorpid());
        jSONObject2.put("uuid", (Object) configeInfo.getUuid());
        try {
            PackageInfo packageInfo = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0);
            LogUtil.a(3, "自身包名为：" + packageInfo.packageName);
            str = packageInfo.packageName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            str = "cn.gov.zcy.gpcclient";
        }
        jSONObject2.put("bundleId", (Object) str);
        jSONObject2.put("themeInfo", (Object) configeInfo.getThemeInfo());
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        jSONObject2.put("screenWidth", (Object) Integer.valueOf(displayMetrics.widthPixels));
        WindowManager windowManager2 = (WindowManager) activity.getSystemService("window");
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        windowManager2.getDefaultDisplay().getMetrics(displayMetrics2);
        jSONObject2.put("screenHeight", (Object) Integer.valueOf(displayMetrics2.heightPixels));
        if (DeviceUtils.f12958a) {
            z = DeviceUtils.f12959b;
        } else {
            DeviceUtils.f12958a = true;
            DeviceUtils.f12959b = false;
            WindowManager windowManager3 = (WindowManager) activity.getSystemService("window");
            if (windowManager3 != null) {
                Display defaultDisplay = windowManager3.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                int i = point.x;
                int i2 = point.y;
                if (i < i2) {
                    f2 = i;
                    f = i2;
                } else {
                    float f3 = i2;
                    f = i;
                    f2 = f3;
                }
                if (f / f2 >= 1.97f) {
                    DeviceUtils.f12959b = true;
                }
            }
            z = DeviceUtils.f12959b;
        }
        if (z) {
            jSONObject2.put("bottomSafeAreaHeight", (Object) 39);
            jSONObject2.put("statusBarHeight", (Object) 40);
        } else {
            jSONObject2.put("bottomSafeAreaHeight", (Object) 0);
            jSONObject2.put("statusBarHeight", (Object) 24);
        }
        jSONObject2.put("platfrom", (Object) "android");
        jSONObject2.put("systemVersion", (Object) Build.VERSION.RELEASE);
        jSONObject2.put("version", (Object) "1.0.0");
        jSONObject2.put("isNewLive", (Object) "1");
        String str2 = ConstantConfig.f12938a;
        jSONObject2.put("eztAppid", (Object) "ZCY_SDK");
        jSONObject2.put("eztSecret", (Object) "4c56812212f411eeb902aafae488fb51");
        jSONObject2.put("zcyAppid", (Object) "ZCY_SDK");
        jSONObject2.put("zcySecret", (Object) "4c56812212f411eeb902aafae488fb51");
        jSONObject2.put("ctidAppid", (Object) "zcyAppAndroid");
        jSONObject2.put("ctidSecret", (Object) "9664E7AB78389802A18B21C72832E4B4");
        jSONObject.put("data", (Object) jSONObject2);
        jSONObject.put("rslt", (Object) b.JSON_SUCCESS);
        callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getBaseInfo$1(final ConfigeInfo configeInfo, final Activity activity, Executor executor, String str, final HXCallBackFunction hXCallBackFunction) {
        executor.execute(new Runnable() { // from class: ec1
            @Override // java.lang.Runnable
            public final void run() {
                HXSafeBridge.lambda$getBaseInfo$0(configeInfo, activity, hXCallBackFunction);
            }
        });
    }

    private static void mutilSign(final Activity activity, HXBridgeWebView hXBridgeWebView, ConfigeInfo configeInfo, final Executor executor) {
        hXBridgeWebView.registerHandler("mutilSign", new HXBridgeHandler() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.15
            @Override // com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler
            public void handler(final String str, final HXCallBackFunction hXCallBackFunction) {
                executor.execute(new Runnable() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.15.1
                    @Override // java.lang.Runnable
                    public void run() {
                        JSONObject object = JSON.parseObject(str);
                        JSONArray jSONArray = object.getJSONArray("reqData");
                        String string = object.getString("conName");
                        String string2 = object.getString("pinKey");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("rslt", "fail");
                        try {
                            HXSafeBridge.getOpenHelper(string, hXCallBackFunction, activity);
                            SecureCoreHelper unused = HXSafeBridge.secureCoreV2 = SecureCoreHelper.r();
                            JSONArray jSONArray2 = new JSONArray();
                            for (int i = 0; i < jSONArray.size(); i++) {
                                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                                String strK = HXSafeBridge.secureCoreV2.k(Hex.decode(jSONObject2.getString("toBeSign")), string2);
                                if (strK.contains("fail")) {
                                    jSONObject.put(MediationConstant.KEY_ERROR_MSG, "签名失败:" + strK);
                                    HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                                    return;
                                }
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("uniqueId", (Object) jSONObject2.getString("uniqueId"));
                                jSONObject3.put("toBeSigndata", (Object) strK);
                                jSONArray2.add(jSONObject3);
                            }
                            jSONObject.put("rslt", b.JSON_SUCCESS);
                            jSONObject.put("data", (Object) jSONArray2);
                        } catch (Exception e) {
                            StringBuilder sbA = ko4.a("签名失败:");
                            sbA.append(e.toString());
                            jSONObject.put(MediationConstant.KEY_ERROR_MSG, sbA.toString());
                        }
                        HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                    }
                });
            }
        });
    }

    private static String readEncCert() {
        SecureCoreHelper secureCoreHelperR = SecureCoreHelper.r();
        secureCoreV2 = secureCoreHelperR;
        String strD = secureCoreHelperR.d(false);
        LogUtil.a(3, "=========readEncCert" + strD);
        return strD.contains("fail") ? "" : strD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String sm2P10(byte[] bArr, String str, String str2, String str3, String str4) {
        l25 l25Var = new l25(qx4.n);
        l25Var.a(qx4.f, str2);
        l25Var.a(qx4.e, str3);
        l25Var.a(qx4.f25750c, str4);
        l25Var.a(qx4.f25749b, "CN");
        int size = l25Var.f23792b.size();
        du4[] du4VarArr = new du4[size];
        for (int i = 0; i != size; i++) {
            du4VarArr[i] = (du4) l25Var.f23792b.elementAt(i);
        }
        zt4 zt4Var = new zt4(new px4(l25Var.f23791a, du4VarArr), new sx4(new zp4(ju4.g, ju4.f23168a), bArr), new d55(new i75()));
        try {
            byte[] bArrDecode = Base64.decode(supportDoubleSign(zt4Var.e(), str), 2);
            BigInteger bigInteger = new BigInteger(1, Arrays.copyOfRange(bArrDecode, 0, 32));
            BigInteger bigInteger2 = new BigInteger(1, Arrays.copyOfRange(bArrDecode, 32, 64));
            i75 i75Var = new i75();
            i75Var.f22122a.addElement(new yc5(bigInteger));
            i75Var.f22122a.addElement(new yc5(bigInteger2));
            String strReplace = new String(Base64.encode(new mp4(zt4Var, new zp4(ju4.f23169b, bk5.f2171a), new re5(new h25(i75Var))).e(), 0)).replace("\\\\s+", "");
            Log.d("测试csr数据：", strReplace);
            return strReplace;
        } catch (Exception e) {
            e.printStackTrace();
            return e.toString();
        }
    }

    private static void storeCert(final Activity activity, HXBridgeWebView hXBridgeWebView, final ConfigeInfo configeInfo, final Executor executor) {
        hXBridgeWebView.registerHandler("storeCert", new HXBridgeHandler() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.3
            @Override // com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler
            public void handler(final String str, final HXCallBackFunction hXCallBackFunction) {
                executor.execute(new Runnable() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            LogUtil.a(3, "storeCert:" + str);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("rslt", (Object) "fail");
                            CertInfo certInfoA = CertManagerUtil.a((CertDwnResult) JSON.parseObject(str, CertDwnResult.class));
                            certInfoA.setIdNum(configeInfo.getIdNum());
                            certInfoA.setName(configeInfo.getName());
                            certInfoA.setMobile(configeInfo.getMobile());
                            LogUtil.a(3, "本地证书:" + JSON.toJSONString(DaoUtils.queryListByIdNumAndUniscid(configeInfo.getIdNum(), certInfoA.getUniscid())));
                            DaoUtils.deleteByCorpid(certInfoA.getCorpid());
                            if (DaoUtils.insert(certInfoA)) {
                                jSONObject.put("rslt", (Object) b.JSON_SUCCESS);
                            } else {
                                jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) "写入证书失败");
                            }
                            HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                        } catch (Exception e) {
                            e.printStackTrace();
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("rslt", (Object) "fail");
                            jSONObject2.put(MediationConstant.KEY_ERROR_MSG, (Object) e.toString());
                            HXSafeBridge.callbackInUIThread(jSONObject2.toJSONString(), activity, hXCallBackFunction);
                        }
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("rslt", (Object) "fail");
                            CertDwnResult certDwnResult = (CertDwnResult) JSON.parseObject(str, CertDwnResult.class);
                            CertInfo certInfoA2 = CertManagerUtil.a(certDwnResult);
                            certInfoA2.setIdNum(configeInfo.getIdNum());
                            certInfoA2.setName(configeInfo.getName());
                            certInfoA2.setMobile(configeInfo.getMobile());
                            String strE = HXSafeBridge.secureCoreV2.e(true, Base64.decode(certInfoA2.getSignCertContent().replace("\r|\n", ""), 0));
                            String strReplace = certInfoA2.getEncCertContent().replace("\r|\n", "");
                            if (!TextUtils.isEmpty(strReplace)) {
                                String strE2 = HXSafeBridge.secureCoreV2.e(false, Base64.decode(strReplace, 0));
                                if (strE2.contains("fail")) {
                                    jSONObject3.put(MediationConstant.KEY_ERROR_MSG, (Object) strE2);
                                } else if (certDwnResult.getSm2EnvelopedKey() != null) {
                                    String strC = HXSafeBridge.secureCoreV2.c(certDwnResult.getPinKey(), certDwnResult.getSm2EnvelopedKey().getSm2PublicKey(), certDwnResult.getSm2EnvelopedKey().getSymEncryptedKey().getCipherText(), certDwnResult.getSm2EnvelopedKey().getSymEncryptedKey().getHash(), certDwnResult.getXHexadecimal(), certDwnResult.getYHexadecimal(), certDwnResult.getSm2EnvelopedKey().getSymAlgID().getSymAlgID(), certDwnResult.getSm2EnvelopedKey().getSm2EncryptedPrivateKey());
                                    if (strC.contains("fail")) {
                                        jSONObject3.put(MediationConstant.KEY_ERROR_MSG, (Object) strC);
                                    }
                                }
                            }
                            if (strE.contains("fail")) {
                                jSONObject3.put(MediationConstant.KEY_ERROR_MSG, (Object) strE);
                            }
                            LogUtil.a(3, "storeCert结果:" + JSON.toJSONString(jSONObject3));
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            LogUtil.a(3, "storeCert异常结果:" + e2);
                        }
                    }
                });
            }
        });
    }

    private static String supportDoubleSign(byte[] bArr, String str) {
        SecureCoreHelper secureCoreHelperR = SecureCoreHelper.r();
        secureCoreV2 = secureCoreHelperR;
        return secureCoreHelperR.f(bArr, str);
    }

    private static void telePhone(final Activity activity, HXBridgeWebView hXBridgeWebView, ConfigeInfo configeInfo, Executor executor) {
        hXBridgeWebView.registerHandler("telePhone", new HXBridgeHandler() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.12
            @Override // com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler
            public void handler(String str, HXCallBackFunction hXCallBackFunction) {
                JSONObject object = JSON.parseObject(str);
                String string = object.getString("phoneNumber");
                object.getString("code");
                Intent intent = new Intent("android.intent.action.DIAL");
                intent.setData(Uri.parse("tel:" + string));
                activity.startActivity(intent);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("rslt", (Object) b.JSON_SUCCESS);
                HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
            }
        });
    }

    private static void unblockPIN(final Activity activity, HXBridgeWebView hXBridgeWebView, ConfigeInfo configeInfo, final Executor executor) {
        hXBridgeWebView.registerHandler("unblockPIN", new HXBridgeHandler() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.5
            @Override // com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler
            public void handler(final String str, final HXCallBackFunction hXCallBackFunction) {
                executor.execute(new Runnable() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.5.1
                    public static final /* synthetic */ boolean $assertionsDisabled = false;

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            LogUtil.a(3, "unblockPIN:" + str);
                            JSONObject object = JSON.parseObject(str);
                            String strA = StringUtils.a(object.getString("conName"));
                            String strA2 = StringUtils.a(object.getString("newPIN"));
                            String strA3 = StringUtils.a(object.getString("certSn"));
                            String strA4 = StringUtils.a(object.getString("verifyDate"));
                            HXSafeBridge.getOpenHelper(strA, hXCallBackFunction, activity);
                            String strO = SecureCoreHelper.r().o(strA2, strA);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("rslt", (Object) "fail");
                            if (strO.contains(b.JSON_SUCCESS) && DaoUtils.updatePinByCertSn(strA2, strA3)) {
                                DaoUtils.updatePinErrorCount(strA3, "0", strA4, "0");
                                jSONObject.put("rslt", (Object) b.JSON_SUCCESS);
                                jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) "证书使用密码修改成功");
                            } else {
                                jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) strO);
                            }
                            HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                        } catch (Exception e) {
                            e.printStackTrace();
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("rslt", (Object) "fail");
                            jSONObject2.put(MediationConstant.KEY_ERROR_MSG, (Object) e.toString());
                            HXSafeBridge.callbackInUIThread(jSONObject2.toJSONString(), activity, hXCallBackFunction);
                        }
                    }
                });
            }
        });
    }

    private static void verifyPIN(final Activity activity, HXBridgeWebView hXBridgeWebView, ConfigeInfo configeInfo, final Executor executor) {
        hXBridgeWebView.registerHandler("verifyPIN", new HXBridgeHandler() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.7
            @Override // com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler
            public void handler(final String str, final HXCallBackFunction hXCallBackFunction) {
                executor.execute(new Runnable() { // from class: com.icinfo.hxcertcore.webview.HXSafeBridge.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            LogUtil.a(3, "verifyPIN:" + str);
                            JSONObject object = JSON.parseObject(str);
                            String strA = StringUtils.a(object.getString("pinKey"));
                            String strA2 = StringUtils.a(object.getString("certSn"));
                            int intValue = object.getIntValue("errVerifyCount");
                            String strA3 = StringUtils.a(object.getString("verifyDate"));
                            String strA4 = StringUtils.a(object.getString("isLockPIN"));
                            List<CertInfo> listQueryByCertSn = DaoUtils.queryByCertSn(strA2);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("rslt", (Object) "fail");
                            if (listQueryByCertSn.size() <= 0) {
                                jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) ("证书不存在:" + strA2));
                                HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                                return;
                            }
                            if (strA.equals(listQueryByCertSn.get(0).getPinKey())) {
                                jSONObject.put("rslt", (Object) b.JSON_SUCCESS);
                                HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                                return;
                            }
                            if (!listQueryByCertSn.get(0).getIsLockPIN().equals('1') && (intValue = intValue + 1) >= 5) {
                                strA4 = "1";
                            }
                            jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) "证书PIN错误");
                            DaoUtils.updatePinErrorCount(strA2, intValue + "", strA3, strA4);
                            HXSafeBridge.callbackInUIThread(jSONObject.toJSONString(), activity, hXCallBackFunction);
                        } catch (Exception e) {
                            e.printStackTrace();
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("rslt", (Object) "fail");
                            jSONObject2.put(MediationConstant.KEY_ERROR_MSG, (Object) e.toString());
                            HXSafeBridge.callbackInUIThread(jSONObject2.toJSONString(), activity, hXCallBackFunction);
                        }
                    }
                });
            }
        });
    }
}
