package com.alibaba.sdk.android.utils;

import android.content.Context;
import android.net.TrafficStats;
import com.baidu.mapapi.http.HttpClient;
import com.umeng.analytics.pro.by;
import com.ut.device.UTDevice;
import com.xiaomi.mipush.sdk.Constants;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AMSDevReporter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f3610a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ExecutorService f126a = Executors.newSingleThreadExecutor(new a());

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ConcurrentHashMap<AMSSdkTypeEnum, AMSReportStatusEnum> f125a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static boolean f127a = false;
    private static String TAG = "AMSDevReporter";

    public enum AMSReportStatusEnum {
        UNREPORTED,
        REPORTED
    }

    public enum AMSSdkExtInfoKeyEnum {
        AMS_EXTINFO_KEY_VERSION("SdkVersion"),
        AMS_EXTINFO_KEY_PACKAGE("PackageName");

        private String description;

        AMSSdkExtInfoKeyEnum(String str) {
            this.description = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.description;
        }
    }

    public enum AMSSdkTypeEnum {
        AMS_MAN("MAN"),
        AMS_HTTPDNS("HTTPDNS"),
        AMS_MPUSH("MPUSH"),
        AMS_MAC("MAC"),
        AMS_API("API"),
        AMS_HOTFIX("HOTFIX"),
        AMS_FEEDBACK("FEEDBACK"),
        AMS_IM("IM");

        private String description;

        AMSSdkTypeEnum(String str) {
            this.description = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.description;
        }
    }

    static {
        for (AMSSdkTypeEnum aMSSdkTypeEnum : AMSSdkTypeEnum.values()) {
            f125a.put(aMSSdkTypeEnum, AMSReportStatusEnum.UNREPORTED);
        }
    }

    public static void asyncReport(Context context, AMSSdkTypeEnum aMSSdkTypeEnum) {
        asyncReport(context, aMSSdkTypeEnum, null);
    }

    public static AMSReportStatusEnum getReportStatus(AMSSdkTypeEnum aMSSdkTypeEnum) {
        return f125a.get(aMSSdkTypeEnum);
    }

    public static void setLogEnabled(boolean z) {
        d.setLogEnabled(z);
    }

    public static void asyncReport(Context context, final AMSSdkTypeEnum aMSSdkTypeEnum, final Map<String, Object> map) {
        if (context == null) {
            d.c(TAG, "Context is null, return.");
            return;
        }
        f3610a = context;
        d.b(TAG, "Add [" + aMSSdkTypeEnum.toString() + "] to report queue.");
        f127a = false;
        f126a.execute(new Runnable() { // from class: com.alibaba.sdk.android.utils.AMSDevReporter.1
            @Override // java.lang.Runnable
            public void run() {
                if (AMSDevReporter.f127a) {
                    d.c(AMSDevReporter.TAG, "Unable to execute remain task in queue, return.");
                    return;
                }
                d.b(AMSDevReporter.TAG, "Get [" + aMSSdkTypeEnum.toString() + "] from report queue.");
                AMSDevReporter.a(aMSSdkTypeEnum, (Map<String, Object>) map);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(AMSSdkTypeEnum aMSSdkTypeEnum, Map<String, Object> map) {
        String string = aMSSdkTypeEnum.toString();
        if (f125a.get(aMSSdkTypeEnum) != AMSReportStatusEnum.UNREPORTED) {
            d.b(TAG, "[" + string + "] already reported, return.");
            return;
        }
        int i = 0;
        int i2 = 5;
        while (true) {
            String str = TAG;
            StringBuilder sb = new StringBuilder();
            sb.append("Report [");
            sb.append(string);
            sb.append("], times: [");
            i++;
            sb.append(i);
            sb.append("].");
            d.b(str, sb.toString());
            if (!m66a(aMSSdkTypeEnum, map)) {
                if (i <= 10) {
                    d.b(TAG, "Report [" + string + "] failed, wait for [" + i2 + "] seconds.");
                    e.a((double) i2);
                    i2 *= 2;
                    if (i2 >= 60) {
                        i2 = 60;
                    }
                } else {
                    d.c(TAG, "Report [" + string + "] stat failed, exceed max retry times, return.");
                    f125a.put(aMSSdkTypeEnum, AMSReportStatusEnum.UNREPORTED);
                    f127a = true;
                    break;
                }
            } else {
                d.b(TAG, "Report [" + string + "] stat success.");
                f125a.put(aMSSdkTypeEnum, AMSReportStatusEnum.REPORTED);
                break;
            }
        }
        if (f127a) {
            d.c(TAG, "Report [" + string + "] failed, clear remain report in queue.");
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:8|(2:86|9)|(3:10|(1:12)(1:88)|60)|13|78|14|(4:16|73|17|21)|24) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0156, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0157, code lost:
    
        com.alibaba.sdk.android.utils.d.a(com.alibaba.sdk.android.utils.AMSDevReporter.TAG, r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c9 A[Catch: IOException -> 0x01c5, TRY_LEAVE, TryCatch #7 {IOException -> 0x01c5, blocks: (B:65:0x01c1, B:69:0x01c9), top: B:76:0x01c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m66a(AMSSdkTypeEnum aMSSdkTypeEnum, Map<String, Object> map) throws Throwable {
        DataInputStream dataInputStream;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        int responseCode;
        StringBuilder sb;
        byte[] bArr;
        HttpURLConnection httpURLConnection2 = null;
        DataInputStream dataInputStream2 = null;
        httpURLConnection2 = null;
        try {
            try {
                TrafficStats.setThreadStatsTag(40965);
                String utdid = UTDevice.getUtdid(f3610a);
                d.b(TAG, "stat: " + utdid);
                String strA = a(aMSSdkTypeEnum, utdid, map);
                String strB = e.b("16594f72217bece5a457b4803a48f2da" + e.a("23356390Raw" + e.a(strA)) + "16594f72217bece5a457b4803a48f2da");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("https://adash.man.aliyuncs.com/man/api?ak=23356390&s=");
                sb2.append(strB);
                httpURLConnection = (HttpURLConnection) new URL(sb2.toString()).openConnection();
                try {
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setConnectTimeout(by.f18323b);
                    String str = "===" + System.currentTimeMillis() + "===";
                    httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + str);
                    String str2 = HttpClient.ENDFLAG + str + "\r\nContent-Disposition: form-data; name=\"Raw\"\r\nContent-Type: text/plain; charset=UTF-8\r\n\r\n" + strA + "\r\n--" + str + "--\r\n";
                    outputStream = httpURLConnection.getOutputStream();
                    try {
                        outputStream.write(str2.getBytes());
                        responseCode = httpURLConnection.getResponseCode();
                    } catch (Exception e) {
                        e = e;
                        dataInputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        dataInputStream = null;
                    }
                } catch (Exception e2) {
                    e = e2;
                    dataInputStream = null;
                    outputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    dataInputStream = null;
                    outputStream = null;
                }
            } catch (IOException e3) {
                d.a(TAG, e3);
            }
        } catch (Exception e4) {
            e = e4;
            dataInputStream = null;
            outputStream = null;
        } catch (Throwable th3) {
            th = th3;
            dataInputStream = null;
            outputStream = null;
        }
        if (responseCode == 200) {
            dataInputStream = new DataInputStream(httpURLConnection.getInputStream());
            try {
                sb = new StringBuilder();
                bArr = new byte[1024];
            } catch (Exception e5) {
                e = e5;
                httpURLConnection2 = httpURLConnection;
                try {
                    d.a(TAG, e);
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (dataInputStream != null) {
                        dataInputStream.close();
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException e6) {
                            d.a(TAG, e6);
                            throw th;
                        }
                    }
                    if (dataInputStream != null) {
                        dataInputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                httpURLConnection2 = httpURLConnection;
                if (httpURLConnection2 != null) {
                }
                if (outputStream != null) {
                }
                if (dataInputStream != null) {
                }
                throw th;
            }
            while (true) {
                int i = dataInputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                sb.append(new String(bArr, 0, i));
                return false;
            }
            d.a(TAG, "Get MAN response: " + sb.toString());
            if (((String) new JSONObject(sb.toString()).get(com.taobao.agoo.a.a.b.JSON_SUCCESS)).equals(com.taobao.agoo.a.a.b.JSON_SUCCESS)) {
                httpURLConnection.disconnect();
                try {
                    outputStream.close();
                    dataInputStream.close();
                } catch (IOException e7) {
                    d.a(TAG, e7);
                }
                return true;
            }
            dataInputStream2 = dataInputStream;
        } else {
            d.c(TAG, "MAN API error, response code: " + responseCode);
        }
        httpURLConnection.disconnect();
        outputStream.close();
        if (dataInputStream2 != null) {
            dataInputStream2.close();
        }
        return false;
    }

    private static String a(AMSSdkTypeEnum aMSSdkTypeEnum, String str, Map<String, Object> map) {
        StringBuilder sb = new StringBuilder();
        sb.append(aMSSdkTypeEnum);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(str);
        if (map != null) {
            String str2 = (String) map.get(AMSSdkExtInfoKeyEnum.AMS_EXTINFO_KEY_VERSION.toString());
            if (!e.m73a(str2)) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb.append(str2);
            }
            String str3 = (String) map.get(AMSSdkExtInfoKeyEnum.AMS_EXTINFO_KEY_PACKAGE.toString());
            if (!e.m73a(str3)) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb.append(str3);
            }
        }
        return sb.toString();
    }
}
