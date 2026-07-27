package xyz.adscope.amps.adapter.gdt.util;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.idl.face.platform.common.ConstantHelper;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.bd;
import com.umeng.analytics.pro.bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.amps.adapter.gdt.GDTAdManagerHolder;
import xyz.adscope.amps.adapter.gdt.GDTInitMediation;
import xyz.adscope.amps.adapter.gdt.inner.BiddingRequestCallback;
import xyz.adscope.amps.adapter.gdt.model.BidModel;
import xyz.adscope.amps.adapter.gdt.model.BidResponseModel;
import xyz.adscope.amps.adapter.gdt.model.SeatBidModel;
import xyz.adscope.amps.config.AMPSPrivacyConfig;
import xyz.adscope.amps.report.AMPSReportConstants;
import xyz.adscope.amps.tool.util.AMPSScreenUtil;
import xyz.adscope.amps.tool.util.AMPSStringUtil;
import xyz.adscope.common.info.DeviceInfo;
import xyz.adscope.common.json.JSONParse;
import xyz.adscope.common.network.Headers;
import xyz.adscope.common.tool.security.MD5Util;
import xyz.adscope.common.v2.dev.info.PackageUtil;

/* JADX INFO: loaded from: classes6.dex */
public class GDTBiddingRequestUtil {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x017d A[Catch: JSONException -> 0x01d9, TryCatch #0 {JSONException -> 0x01d9, blocks: (B:3:0x0007, B:5:0x0077, B:7:0x0081, B:8:0x0086, B:10:0x0090, B:11:0x009e, B:13:0x00a8, B:14:0x00ad, B:16:0x00c5, B:17:0x00d1, B:50:0x0128, B:53:0x0173, B:54:0x0177, B:56:0x017d, B:57:0x0186, B:19:0x00d5, B:22:0x00df, B:25:0x00e9, B:28:0x00f3, B:31:0x00fd, B:34:0x0107, B:58:0x018f), top: B:63:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String buildPostData(Context context, String str, String str2, int i, String str3, String str4) {
        byte b2;
        String oaid;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", AMPSStringUtil.createRequestId());
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", AMPSStringUtil.createRequestId());
            jSONObject2.put("bidfloorcur", AMPSReportConstants.CURRENCY);
            jSONObject2.put("tagid", str2);
            jSONObject2.put("ad_count", 1);
            jSONArray.put(jSONObject2);
            jSONObject.put(bd.f18272c, jSONArray);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("id", str);
            jSONObject3.put("bundle", context.getPackageName());
            jSONObject.put("app", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(bd.d, GDTInitMediation.getInstance().getUserAgent(context));
            JSONObject jSONObject5 = new JSONObject();
            AMPSPrivacyConfig ampsPrivacyConfig = GDTInitMediation.getInstance().getAmpsPrivacyConfig();
            if (ampsPrivacyConfig != null) {
                String ip = ampsPrivacyConfig.getIP();
                if (!TextUtils.isEmpty(ip)) {
                    jSONObject4.put("ip", ip);
                }
                String devImei = ampsPrivacyConfig.getDevImei();
                if (!TextUtils.isEmpty(devImei)) {
                    jSONObject4.put("ifa", devImei);
                    jSONObject4.put("didmd5", MD5Util.md5(devImei));
                }
                String androidId = ampsPrivacyConfig.getAndroidId();
                if (!TextUtils.isEmpty(androidId)) {
                    jSONObject5.put("android_id", androidId);
                }
            }
            jSONObject4.put("h", AMPSScreenUtil.getScreenHeight(context));
            jSONObject4.put("w", AMPSScreenUtil.getScreenWidth(context));
            DeviceInfo deviceInfo = DeviceInfo.getInstance(context);
            if (deviceInfo != null) {
                String connectType = deviceInfo.getConnectType();
                int i2 = 5;
                switch (connectType.hashCode()) {
                    case 48:
                        b2 = !connectType.equals("0") ? (byte) -1 : (byte) 0;
                        break;
                    case 49:
                        if (connectType.equals("1")) {
                            b2 = 1;
                            break;
                        }
                        break;
                    case 50:
                        if (connectType.equals("2")) {
                            b2 = 2;
                            break;
                        }
                        break;
                    case 51:
                        if (connectType.equals("3")) {
                            b2 = 3;
                            break;
                        }
                        break;
                    case 52:
                        if (connectType.equals("4")) {
                            b2 = 4;
                            break;
                        }
                        break;
                    case 53:
                        if (connectType.equals("5")) {
                            b2 = 5;
                            break;
                        }
                        break;
                    default:
                        break;
                }
                if (b2 == 0) {
                    jSONObject4.put("connectiontype", i2);
                    jSONObject4.put("make", deviceInfo.getManufacturer());
                    jSONObject4.put(Constants.KEY_MODEL, deviceInfo.getModel());
                    jSONObject4.put("os", AnalyticsConstants.SDK_TYPE);
                    jSONObject4.put("osv", deviceInfo.getOsVersion());
                    jSONObject4.put("devicetype", 1);
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put(bt.O, deviceInfo.getCountry_CN());
                    jSONObject4.put(MapBundleKey.MapObjKey.OBJ_GEO, jSONObject6);
                    oaid = deviceInfo.getOaid();
                    if (TextUtils.isEmpty(oaid) && ampsPrivacyConfig != null) {
                        oaid = ampsPrivacyConfig.getDevOaid();
                    }
                    if (!TextUtils.isEmpty(oaid)) {
                        jSONObject5.put("oaid", deviceInfo.getOaid());
                    }
                    jSONObject5.put("time_zone", deviceInfo.getTimeZone());
                } else {
                    if (b2 == 1) {
                        i2 = 2;
                    } else if (b2 == 2) {
                        i2 = 4;
                    } else if (b2 != 3) {
                        i2 = b2 != 4 ? b2 != 5 ? 3 : 7 : 6;
                    }
                    jSONObject4.put("connectiontype", i2);
                    jSONObject4.put("make", deviceInfo.getManufacturer());
                    jSONObject4.put(Constants.KEY_MODEL, deviceInfo.getModel());
                    jSONObject4.put("os", AnalyticsConstants.SDK_TYPE);
                    jSONObject4.put("osv", deviceInfo.getOsVersion());
                    jSONObject4.put("devicetype", 1);
                    JSONObject jSONObject62 = new JSONObject();
                    jSONObject62.put(bt.O, deviceInfo.getCountry_CN());
                    jSONObject4.put(MapBundleKey.MapObjKey.OBJ_GEO, jSONObject62);
                    oaid = deviceInfo.getOaid();
                    if (TextUtils.isEmpty(oaid)) {
                        oaid = ampsPrivacyConfig.getDevOaid();
                    }
                    if (!TextUtils.isEmpty(oaid)) {
                    }
                    jSONObject5.put("time_zone", deviceInfo.getTimeZone());
                }
            }
            jSONObject4.put("language", "zh-cn");
            jSONObject4.put("ext", jSONObject5);
            jSONObject.put(ConstantHelper.LOG_DE, jSONObject4);
            ArrayList arrayList = new ArrayList();
            arrayList.add(AMPSReportConstants.CURRENCY);
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(arrayList);
            jSONObject.put("cur", jSONArray2);
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("buyer_id", str3);
            jSONObject7.put("wx_installed", PackageUtil.isInstall(context, "com.tencent.mm"));
            jSONObject7.put("sdk_info", str4);
            jSONObject.put("ext", jSONObject7);
            return jSONObject.toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void callBackBiddingFail(final BiddingRequestCallback biddingRequestCallback, final int i, final String str) {
        ThreadUtils.runOnUIThread(new Runnable() { // from class: xyz.adscope.amps.adapter.gdt.util.GDTBiddingRequestUtil.2
            @Override // java.lang.Runnable
            public void run() {
                BiddingRequestCallback biddingRequestCallback2 = biddingRequestCallback;
                if (biddingRequestCallback2 != null) {
                    biddingRequestCallback2.fail(i, str);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HttpURLConnection createConnection(String str, String str2) throws ProtocolException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept", "application/json");
        httpURLConnection.setRequestProperty(Headers.KEY_ACCEPT_LANGUAGE, "zh-cn");
        httpURLConnection.setRequestProperty("X-OpenRTB-Version", "2.5");
        httpURLConnection.setConnectTimeout(5000);
        httpURLConnection.setReadTimeout(5000);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestMethod(str2);
        return httpURLConnection;
    }

    public static void getBidResponse(final Context context, final String str, final String str2, final String str3, final int i, final BiddingRequestCallback biddingRequestCallback) {
        if (TextUtils.isEmpty(str)) {
            if (biddingRequestCallback != null) {
                biddingRequestCallback.fail(1001, "serverUrl  is null");
                return;
            }
            return;
        }
        final String bidToken = GDTAdManagerHolder.getBidToken();
        final String bidSdkInfo = GDTAdManagerHolder.getBidSdkInfo(str3);
        if (!TextUtils.isEmpty(bidToken) && !TextUtils.isEmpty(bidSdkInfo)) {
            ThreadUtils.runOnThreadPool(new Runnable() { // from class: xyz.adscope.amps.adapter.gdt.util.GDTBiddingRequestUtil.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        HttpURLConnection httpURLConnectionCreateConnection = GDTBiddingRequestUtil.createConnection(str, "POST");
                        httpURLConnectionCreateConnection.setRequestProperty("User-Agent", GDTInitMediation.getInstance().getUserAgent(context));
                        String strBuildPostData = GDTBiddingRequestUtil.buildPostData(context, str2, str3, i, bidToken, bidSdkInfo);
                        if (!TextUtils.isEmpty(strBuildPostData)) {
                            OutputStream outputStream = httpURLConnectionCreateConnection.getOutputStream();
                            outputStream.write(strBuildPostData.getBytes());
                            outputStream.flush();
                        }
                        int responseCode = httpURLConnectionCreateConnection.getResponseCode();
                        if (responseCode != 200) {
                            GDTBiddingRequestUtil.callBackBiddingFail(biddingRequestCallback, responseCode, "");
                            return;
                        }
                        String stringContent = GDTBiddingRequestUtil.getStringContent(httpURLConnectionCreateConnection);
                        if (TextUtils.isEmpty(stringContent)) {
                            GDTBiddingRequestUtil.callBackBiddingFail(biddingRequestCallback, 1003, "bid response is null");
                            return;
                        }
                        final BidResponseModel bidResponseModel = (BidResponseModel) new JSONParse().fromJson(stringContent, BidResponseModel.class);
                        if (bidResponseModel == null) {
                            GDTBiddingRequestUtil.callBackBiddingFail(biddingRequestCallback, 1004, "bid response is null");
                            return;
                        }
                        int nbr = bidResponseModel.getNbr();
                        if (TextUtils.isEmpty(bidResponseModel.getToken())) {
                            GDTBiddingRequestUtil.callBackBiddingFail(biddingRequestCallback, nbr, "bid response token is null");
                            return;
                        }
                        if (bidResponseModel.getSeatbid() != null && !bidResponseModel.getSeatbid().isEmpty()) {
                            final String token = bidResponseModel.getToken();
                            SeatBidModel seatBidModel = bidResponseModel.getSeatbid().get(0);
                            if (seatBidModel == null) {
                                GDTBiddingRequestUtil.callBackBiddingFail(biddingRequestCallback, nbr, "bid response seatbid is null");
                                return;
                            }
                            List<BidModel> bid = seatBidModel.getBid();
                            if (bid != null && !bid.isEmpty()) {
                                BidModel bidModel = bid.get(0);
                                if (bidModel == null) {
                                    GDTBiddingRequestUtil.callBackBiddingFail(biddingRequestCallback, nbr, "bid response bid is null");
                                    return;
                                } else {
                                    final int price = (int) bidModel.getPrice();
                                    ThreadUtils.runOnUIThread(new Runnable() { // from class: xyz.adscope.amps.adapter.gdt.util.GDTBiddingRequestUtil.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            BiddingRequestCallback biddingRequestCallback2 = biddingRequestCallback;
                                            if (biddingRequestCallback2 != null) {
                                                biddingRequestCallback2.success(token, price, bidResponseModel);
                                            }
                                        }
                                    });
                                    return;
                                }
                            }
                            GDTBiddingRequestUtil.callBackBiddingFail(biddingRequestCallback, nbr, "bid response bid is null");
                            return;
                        }
                        GDTBiddingRequestUtil.callBackBiddingFail(biddingRequestCallback, nbr, "bid response seatbid is null");
                    } catch (Exception e) {
                        GDTBiddingRequestUtil.callBackBiddingFail(biddingRequestCallback, 1005, "bid exception is " + e.getMessage());
                    }
                }
            });
        } else if (biddingRequestCallback != null) {
            biddingRequestCallback.fail(1002, "bid token is null");
        }
    }

    private static byte[] getBytesContent(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i > 0) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    try {
                        break;
                    } catch (IOException unused) {
                    }
                }
            }
            inputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    private static Map<String, String> getRequestProperty(Context context) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("User-Agent", GDTInitMediation.getInstance().getUserAgent(context));
        map.put("Accept", "application/json");
        map.put(Headers.KEY_ACCEPT_LANGUAGE, "zh-cn");
        map.put("X-OpenRTB-Version", "2.5");
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getStringContent(HttpURLConnection httpURLConnection) throws IOException {
        byte[] bytesContent = getBytesContent(httpURLConnection);
        String contentEncoding = null;
        if (bytesContent == null) {
            return null;
        }
        if (bytesContent.length == 0) {
            return "";
        }
        try {
            contentEncoding = httpURLConnection.getContentEncoding();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (contentEncoding == null) {
            contentEncoding = "UTF-8";
        }
        return new String(bytesContent, contentEncoding);
    }

    public static void sendLossNotice(BidResponseModel bidResponseModel, int i, int i2, String str) {
        SeatBidModel seatBidModel;
        List<BidModel> bid;
        BidModel bidModel;
        String str2;
        String str3;
        if (bidResponseModel == null) {
            return;
        }
        try {
            List<SeatBidModel> seatbid = bidResponseModel.getSeatbid();
            if (seatbid == null || seatbid.isEmpty() || (seatBidModel = seatbid.get(0)) == null || (bid = seatBidModel.getBid()) == null || bid.isEmpty() || (bidModel = bid.get(0)) == null) {
                return;
            }
            String lurl = bidModel.getLurl();
            if (TextUtils.isEmpty(lurl)) {
                return;
            }
            String strEncrypt = RSAEncryptUtil.encrypt(String.valueOf(i), str);
            if (i2 == 1) {
                str2 = "1";
            } else {
                if (i2 != 2) {
                    str3 = "10001";
                    final String strReplace = lurl.replace("${AUCTION_PRICE}", strEncrypt).replace("${AUCTION_SEAT_ID}", "2").replace("${AUCTION_LOSS}", str3);
                    ThreadUtils.runOnThreadPool(new Runnable() { // from class: xyz.adscope.amps.adapter.gdt.util.GDTBiddingRequestUtil.4
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                GDTBiddingRequestUtil.createConnection(strReplace, "GET").getResponseCode();
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    });
                }
                str2 = "101";
            }
            str3 = str2;
            final String strReplace2 = lurl.replace("${AUCTION_PRICE}", strEncrypt).replace("${AUCTION_SEAT_ID}", "2").replace("${AUCTION_LOSS}", str3);
            ThreadUtils.runOnThreadPool(new Runnable() { // from class: xyz.adscope.amps.adapter.gdt.util.GDTBiddingRequestUtil.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        GDTBiddingRequestUtil.createConnection(strReplace2, "GET").getResponseCode();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void sendWinNotice(BidResponseModel bidResponseModel, String str) {
        SeatBidModel seatBidModel;
        List<BidModel> bid;
        BidModel bidModel;
        if (bidResponseModel == null) {
            return;
        }
        try {
            List<SeatBidModel> seatbid = bidResponseModel.getSeatbid();
            if (seatbid == null || seatbid.isEmpty() || (seatBidModel = seatbid.get(0)) == null || (bid = seatBidModel.getBid()) == null || bid.isEmpty() || (bidModel = bid.get(0)) == null) {
                return;
            }
            String nurl = bidModel.getNurl();
            if (TextUtils.isEmpty(nurl)) {
                return;
            }
            int price = (int) bidModel.getPrice();
            final String strReplace = nurl.replace("${AUCTION_PRICE}", RSAEncryptUtil.encrypt(String.valueOf(price), str)).replace("${HIGHEST_LOSS_PRICE}", String.valueOf(price - 1));
            ThreadUtils.runOnThreadPool(new Runnable() { // from class: xyz.adscope.amps.adapter.gdt.util.GDTBiddingRequestUtil.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        GDTBiddingRequestUtil.createConnection(strReplace, "GET").getResponseCode();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
