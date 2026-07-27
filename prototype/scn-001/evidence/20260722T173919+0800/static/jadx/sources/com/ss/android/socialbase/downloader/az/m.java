package com.ss.android.socialbase.downloader.az;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.core.view.PointerIconCompat;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.litepal_n.crud.LitePalSupport;
import com.ss.android.socialbase.downloader.r.c;
import com.ss.android.socialbase.downloader.r.l;
import com.taobao.accs.data.Message;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.zy4;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.net.ConnectException;
import java.net.HttpRetryException;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import okhttp3.internal.http2.StreamResetException;
import org.json.JSONObject;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes5.dex */
public class m {
    private static ConnectivityManager g = null;
    private static final String j = "m";
    private static Boolean oq;
    private static Boolean qv;
    private static final Pattern xt = Pattern.compile(".*\\d+ *- *(\\d+) */ *\\d+");
    private static String cw = null;
    private static volatile SparseArray<Boolean> r = new SparseArray<>();
    private static volatile SparseArray<List<c>> up = new SparseArray<>();
    private static final char[] m = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static Pattern ae = null;
    private static Pattern tl = null;

    public static String ae(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static String cw(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return String.format("%s.tp", str);
    }

    public static boolean cw(int i) {
        return i == 200 || i == 201 || i == 0;
    }

    private static String g() {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + Process.myPid() + "/cmdline"), "iso-8859-1"));
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            while (true) {
                int i = bufferedReader.read();
                if (i <= 0) {
                    break;
                }
                sb.append((char) i);
            }
            if (com.ss.android.socialbase.downloader.m.j.j()) {
                com.ss.android.socialbase.downloader.m.j.xt("Process", "get processName = " + sb.toString());
            }
            String string = sb.toString();
            j(bufferedReader);
            return string;
        } catch (Throwable unused2) {
            j(bufferedReader);
            return null;
        }
    }

    public static double j(long j2) {
        return j2 / 1048576.0d;
    }

    public static String j(byte[] bArr) {
        if (bArr != null) {
            return j(bArr, 0, bArr.length);
        }
        throw new NullPointerException("bytes is null");
    }

    public static boolean j(int i) {
        return i == 0 || i == 2;
    }

    public static boolean m(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String strR = r(com.ss.android.socialbase.downloader.downloader.cw.nd());
        return strR != null && strR.equals(str);
    }

    private static String oq(String str) {
        Matcher matcher;
        if (str == null) {
            return null;
        }
        try {
            if (ae == null) {
                ae = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"([^\"]*)\"");
            }
            matcher = ae.matcher(str);
        } catch (Exception unused) {
        }
        if (matcher.find()) {
            return matcher.group(1);
        }
        if (tl == null) {
            tl = Pattern.compile("attachment;\\s*filename\\s*=\\s*(.*)");
        }
        Matcher matcher2 = tl.matcher(str);
        if (matcher2.find()) {
            return matcher2.group(1);
        }
        return null;
    }

    private static boolean qv(String str) {
        String str2 = j;
        vl.xt(str2, "deleteDirIfEmpty on thread: " + Thread.currentThread());
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.isDirectory()) {
                if (file.delete()) {
                    return true;
                }
                vl.xt(str2, "deleteDirIfEmpty return false");
                return false;
            }
        }
        return false;
    }

    public static boolean r(int i) {
        return i == 206 || i == 200;
    }

    public static boolean r(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        boolean z = false;
        if (cwVar.im() || !TextUtils.isEmpty(cwVar.zz())) {
            com.ss.android.socialbase.downloader.m.j.xt(j, "dcache::curt=" + System.currentTimeMillis() + " expired=" + cwVar.ff());
            if (System.currentTimeMillis() > cwVar.ff()) {
                z = true;
            }
        } else {
            com.ss.android.socialbase.downloader.m.j.xt(j, "dcache::last modify is emtpy, so just return cache");
        }
        com.ss.android.socialbase.downloader.m.j.xt(j, "cacheExpired::dcache::name=" + cwVar.tl() + " expired=" + z);
        return z;
    }

    public static boolean tl(Throwable th) {
        if (th == null) {
            return false;
        }
        if (th instanceof com.ss.android.socialbase.downloader.up.j) {
            com.ss.android.socialbase.downloader.up.j jVar = (com.ss.android.socialbase.downloader.up.j) th;
            int iJ = jVar.j();
            if (iJ == 1006) {
                return true;
            }
            if (iJ == 1023 || iJ == 1039 || iJ == 1040 || iJ == 1054 || iJ == 1064) {
                String message = jVar.getMessage();
                return !TextUtils.isEmpty(message) && message.contains("ENOSPC");
            }
        } else if (th instanceof IOException) {
            String strOq = oq(th);
            if (!TextUtils.isEmpty(strOq) && strOq.contains("ENOSPC")) {
                return true;
            }
        }
        return false;
    }

    public static String up(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance(LitePalSupport.MD5);
                    messageDigest.update(str.getBytes("UTF-8"));
                    return j(messageDigest.digest());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static long xt(com.ss.android.socialbase.downloader.g.ae aeVar) {
        if (aeVar == null) {
            return -1L;
        }
        String strXt = xt(aeVar, Headers.KEY_CONTENT_RANGE);
        if (TextUtils.isEmpty(strXt)) {
            return -1L;
        }
        try {
            Matcher matcher = Pattern.compile("bytes (\\d+)-(\\d+)/\\d+").matcher(strXt);
            if (matcher.find()) {
                return (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
            }
        } catch (Exception e) {
            com.ss.android.socialbase.downloader.m.j.r(j, "parse content-length from content-range failed " + e);
        }
        return -1L;
    }

    public static boolean xt(long j2) {
        return j2 == -1;
    }

    public static void cw(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        File file = new File(str, str2);
        if (file.exists()) {
            vl.r(j, "deleteFile: " + str + HXBridgeUtil.SPLIT_MARK + str2);
            file.delete();
        }
    }

    public static String j(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            if (i >= 0 && i + i2 <= bArr.length) {
                int i3 = i2 * 2;
                char[] cArr = new char[i3];
                int i4 = 0;
                for (int i5 = 0; i5 < i2; i5++) {
                    int i6 = bArr[i5 + i] & 255;
                    int i7 = i4 + 1;
                    char[] cArr2 = m;
                    cArr[i4] = cArr2[i6 >> 4];
                    i4 = i7 + 1;
                    cArr[i7] = cArr2[i6 & 15];
                }
                return new String(cArr, 0, i3);
            }
            throw new IndexOutOfBoundsException();
        }
        throw new NullPointerException("bytes is null");
    }

    public static boolean m(Throwable th) {
        if (th == null) {
            return false;
        }
        String strOq = oq(th);
        return !TextUtils.isEmpty(strOq) && strOq.contains("Requested Range Not Satisfiable");
    }

    public static long m(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (cwVar == null) {
            return 0L;
        }
        List<com.ss.android.socialbase.downloader.ae.xt> listCw = com.ss.android.socialbase.downloader.downloader.cw.x().cw(cwVar.ae());
        int iKj = cwVar.kj();
        boolean z = iKj > 1;
        if (!cwVar.xj()) {
            return 0L;
        }
        if (z) {
            if (listCw == null || iKj != listCw.size()) {
                return 0L;
            }
            return xt(listCw);
        }
        return cwVar.uq();
    }

    public static long r(String str) throws com.ss.android.socialbase.downloader.up.j {
        try {
            return new StatFs(str).getAvailableBytes();
        } catch (IllegalArgumentException e) {
            throw new com.ss.android.socialbase.downloader.up.j(1050, e);
        } catch (Throwable th) {
            throw new com.ss.android.socialbase.downloader.up.j(1052, th);
        }
    }

    private static String up(Context context) {
        if (context == null) {
            return null;
        }
        try {
            int iMyPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        if (com.ss.android.socialbase.downloader.m.j.j()) {
                            com.ss.android.socialbase.downloader.m.j.xt("Process", "processName = " + runningAppProcessInfo.processName);
                        }
                        return runningAppProcessInfo.processName;
                    }
                }
            }
        } catch (Exception e) {
            vl.j(e);
        }
        return null;
    }

    public static boolean ae(Throwable th) {
        return com.ss.android.socialbase.downloader.downloader.cw.n().j(th);
    }

    private static String qv() {
        String str;
        Throwable th;
        Object objInvoke;
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            objInvoke = declaredMethod.invoke(null, new Object[0]);
        } catch (Throwable th2) {
            str = null;
            th = th2;
        }
        if (!(objInvoke instanceof String)) {
            return null;
        }
        str = (String) objInvoke;
        try {
            if (!TextUtils.isEmpty(str) && com.ss.android.socialbase.downloader.m.j.j()) {
                com.ss.android.socialbase.downloader.m.j.xt("Process", "processName = " + str);
            }
        } catch (Throwable th3) {
            th = th3;
            vl.j(th);
        }
        return str;
        vl.j(th);
        return str;
    }

    public static File ae() {
        String externalStorageState;
        try {
            externalStorageState = Environment.getExternalStorageState();
        } catch (Exception unused) {
            externalStorageState = "";
        }
        if ("mounted".equals(externalStorageState)) {
            return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        }
        return null;
    }

    public static boolean cw(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        return j(cwVar, cwVar.ri(), cwVar.rn());
    }

    public static boolean cw(com.ss.android.socialbase.downloader.g.ae aeVar) {
        if (aeVar == null) {
            return false;
        }
        return j.j(8) ? "chunked".equals(aeVar.j("Transfer-Encoding")) || j(aeVar) == -1 : j(aeVar) == -1;
    }

    public static boolean tl(String str) {
        Context contextNd;
        if (com.ss.android.socialbase.downloader.jy.j.cw().xt("save_path_security") > 0 && (contextNd = com.ss.android.socialbase.downloader.downloader.cw.nd()) != null && !TextUtils.isEmpty(str) && !str.startsWith("/data")) {
            if (!str.contains("Android/data/" + contextNd.getPackageName())) {
                return false;
            }
        }
        return true;
    }

    public static long xt(String str) {
        if (str == null) {
            return -1L;
        }
        String[] strArrSplit = str.split(HXBridgeUtil.SPLIT_MARK);
        if (strArrSplit.length >= 2) {
            try {
                return Long.parseLong(strArrSplit[1]);
            } catch (NumberFormatException unused) {
                com.ss.android.socialbase.downloader.m.j.r(j, "parse instance length failed with " + str);
            }
        }
        return -1L;
    }

    public static boolean g(Throwable th) {
        if (!(th instanceof com.ss.android.socialbase.downloader.up.j)) {
            return false;
        }
        int iJ = ((com.ss.android.socialbase.downloader.up.j) th).j();
        return iJ == 1055 || iJ == 1023 || iJ == 1041 || iJ == 1022 || iJ == 1048 || iJ == 1056 || iJ == 1057 || iJ == 1058 || iJ == 1059 || iJ == 1060 || iJ == 1061 || iJ == 1067 || iJ == 1049 || iJ == 1047 || iJ == 1051 || iJ == 1004 || iJ == 1011 || iJ == 1002 || iJ == 1013;
    }

    public static boolean r(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return new File(str, str2).exists();
    }

    public static String j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            try {
                bArr[i] = (byte) (Integer.parseInt(str.substring(i2, i2 + 2), 16) & 255);
            } catch (Exception e) {
                vl.j(e);
            }
        }
        try {
            return new String(bArr, "utf-8");
        } catch (Exception e2) {
            vl.j(e2);
            return str;
        }
    }

    private static String oq() {
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        try {
            String processName = Application.getProcessName();
            if (!TextUtils.isEmpty(processName) && com.ss.android.socialbase.downloader.m.j.j()) {
                com.ss.android.socialbase.downloader.m.j.xt("Process", "processName = " + processName);
            }
            return processName;
        } catch (Exception e) {
            vl.j(e);
            return null;
        }
    }

    public static boolean cw(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManagerJ = j(context);
            if (connectivityManagerJ == null || (activeNetworkInfo = connectivityManagerJ.getActiveNetworkInfo()) == null) {
                return false;
            }
            return activeNetworkInfo.isConnected();
        } catch (Exception unused) {
            return false;
        }
    }

    public static String m() {
        return j(com.ss.android.socialbase.downloader.downloader.ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).r(), false);
    }

    public static long g(String str) {
        long j2 = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            Matcher matcher = Pattern.compile("max-age=([0-9]+)").matcher(str);
            if (!matcher.find()) {
                return 0L;
            }
            try {
                j2 = Long.parseLong(matcher.group(1));
                return j2;
            } catch (Throwable th) {
                vl.j(th);
                return 0L;
            }
        } catch (Throwable th2) {
            vl.j(th2);
            return j2;
        }
    }

    public static String r(Context context) {
        String str = cw;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String strOq = oq();
        cw = strOq;
        if (!TextUtils.isEmpty(strOq)) {
            return cw;
        }
        String strQv = qv();
        cw = strQv;
        if (!TextUtils.isEmpty(strQv)) {
            return cw;
        }
        String strUp = up(context);
        cw = strUp;
        if (!TextUtils.isEmpty(strUp)) {
            return cw;
        }
        String strG = g();
        cw = strG;
        return strG;
    }

    public static String xt(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return null;
        }
        return !TextUtils.isEmpty(str2) ? str2 : str;
    }

    public static boolean tl() {
        Context contextNd = com.ss.android.socialbase.downloader.downloader.cw.nd();
        return (contextNd == null || xt(contextNd) || !cw(contextNd)) ? false : true;
    }

    public static boolean up(Throwable th) {
        if (th == null) {
            return false;
        }
        String strOq = oq(th);
        return !TextUtils.isEmpty(strOq) && strOq.contains("Precondition Failed");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean cw() {
        /*
            java.lang.Boolean r0 = com.ss.android.socialbase.downloader.az.m.qv
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            android.content.Context r0 = com.ss.android.socialbase.downloader.downloader.cw.nd()
            java.lang.String r0 = r(r0)
            if (r0 == 0) goto L37
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            android.content.Context r2 = com.ss.android.socialbase.downloader.downloader.cw.nd()
            java.lang.String r2 = r2.getPackageName()
            r1.append(r2)
            java.lang.String r2 = ":downloader"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L37
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            com.ss.android.socialbase.downloader.az.m.qv = r0
            goto L3b
        L37:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            com.ss.android.socialbase.downloader.az.m.qv = r0
        L3b:
            java.lang.Boolean r0 = com.ss.android.socialbase.downloader.az.m.qv
            boolean r0 = r0.booleanValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.az.m.cw():boolean");
    }

    public static long xt(List<com.ss.android.socialbase.downloader.ae.xt> list) {
        Iterator<com.ss.android.socialbase.downloader.ae.xt> it = list.iterator();
        long jAz = 0;
        while (it.hasNext()) {
            jAz += it.next().az();
        }
        return jAz;
    }

    public static String oq(Throwable th) {
        if (th == null) {
            return "";
        }
        try {
            return th.toString();
        } catch (Throwable th2) {
            vl.j(th2);
            return "throwable getMsg error";
        }
    }

    public static com.ss.android.socialbase.downloader.xt.tl up(int i) {
        com.ss.android.socialbase.downloader.xt.tl tlVar = com.ss.android.socialbase.downloader.xt.tl.MAIN;
        com.ss.android.socialbase.downloader.xt.tl tlVar2 = com.ss.android.socialbase.downloader.xt.tl.SUB;
        if (i != tlVar2.ordinal()) {
            tlVar2 = com.ss.android.socialbase.downloader.xt.tl.NOTIFICATION;
            if (i != tlVar2.ordinal()) {
                return tlVar;
            }
        }
        return tlVar2;
    }

    public static void xt(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        com.ss.android.socialbase.downloader.jy.j jVarJ;
        JSONObject jSONObjectR;
        if (cwVar == null || (jSONObjectR = (jVarJ = com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae())).r("download_dir")) == null) {
            return;
        }
        String strOptString = jSONObjectR.optString("ins_desc");
        if (!TextUtils.isEmpty(strOptString)) {
            cw(cwVar.qv(), strOptString);
        }
        String strG = cwVar.g();
        if (TextUtils.isEmpty(strG)) {
            strG = cwVar.tl();
        }
        String strJ = j(strG, jVarJ);
        String strQv = cwVar.qv();
        if (TextUtils.isEmpty(strJ) || TextUtils.isEmpty(strQv)) {
            return;
        }
        File file = new File(strJ);
        for (File file2 = new File(strQv); file != null && file2 != null && file2.isDirectory() && TextUtils.equals(file.getName(), file2.getName()); file2 = file2.getParentFile()) {
            qv(file2.getPath());
            file = file.getParentFile();
        }
    }

    public static long j(com.ss.android.socialbase.downloader.g.ae aeVar) {
        if (aeVar == null) {
            return -1L;
        }
        String strXt = xt(aeVar, "Content-Length");
        if (TextUtils.isEmpty(strXt) && j.j(1)) {
            return xt(aeVar);
        }
        try {
            return Long.parseLong(strXt);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static long up(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (cwVar == null) {
            return -1L;
        }
        List<com.ss.android.socialbase.downloader.ae.xt> listCw = com.ss.android.socialbase.downloader.downloader.cw.x().cw(cwVar.ae());
        if (cwVar.kj() == 1) {
            return cwVar.uq();
        }
        if (listCw != null && listCw.size() > 1) {
            long jR = r(listCw);
            if (jR >= 0) {
                return jR;
            }
        }
        return 0L;
    }

    public static boolean cw(Throwable th) {
        if (th == null) {
            return false;
        }
        String strOq = oq(th);
        return !TextUtils.isEmpty(strOq) && strOq.contains("network not available");
    }

    public static String j(com.ss.android.socialbase.downloader.g.ae aeVar, String str) {
        String strOq = oq(aeVar.j(Headers.KEY_CONTENT_DISPOSITION));
        return TextUtils.isEmpty(strOq) ? up(str) : strOq;
    }

    public static boolean cw(com.ss.android.socialbase.downloader.up.j jVar) {
        if (jVar == null) {
            return false;
        }
        if (jVar.j() != 1011) {
            return jVar.getCause() != null && (jVar.getCause() instanceof SSLHandshakeException);
        }
        return true;
    }

    public static String up() {
        return j(com.ss.android.socialbase.downloader.downloader.ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).cw(), true);
    }

    private static void cw(Throwable th, String str) throws com.ss.android.socialbase.downloader.up.tl {
        com.ss.android.socialbase.downloader.up.tl tlVarJ = com.ss.android.socialbase.downloader.downloader.cw.n().j(th, null);
        if (tlVarJ == null) {
            tlVarJ = com.ss.android.socialbase.downloader.downloader.cw.n().j(th.getCause(), null);
        }
        if (tlVarJ == null) {
            return;
        }
        throw new com.ss.android.socialbase.downloader.up.tl(tlVarJ.j(), xt(tlVarJ, str)).cw(tlVarJ.r());
    }

    public static com.ss.android.socialbase.downloader.ae.ae j(com.ss.android.socialbase.downloader.ae.cw cwVar, String str, String str2, int i) throws com.ss.android.socialbase.downloader.up.j {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            File file = new File(str, str2);
            boolean zMkdirs = false;
            if (file.exists() && file.isDirectory()) {
                throw new com.ss.android.socialbase.downloader.up.j(1035, new IOException(String.format("path is :%s, path is directory:%B:", str, Boolean.valueOf(file.isDirectory()))));
            }
            if (!file.exists()) {
                try {
                    File file2 = new File(str);
                    if (!file2.exists() || !file2.isDirectory()) {
                        if (!file2.exists()) {
                            if (!file2.mkdirs() && !file2.exists()) {
                                if (com.ss.android.socialbase.downloader.jy.j.j(cwVar).j("opt_mkdir_failed", 0) != 1) {
                                    throw new com.ss.android.socialbase.downloader.up.j(AVMDLDataLoader.KeyIsPreloadStragetyWhenPlay, "download savePath directory can not created:" + str);
                                }
                                int i2 = 0;
                                while (!zMkdirs) {
                                    int i3 = i2 + 1;
                                    if (i2 >= 3) {
                                        break;
                                    }
                                    try {
                                        Thread.sleep(10L);
                                        zMkdirs = file2.mkdirs();
                                        i2 = i3;
                                    } catch (InterruptedException unused) {
                                    }
                                }
                                if (!zMkdirs) {
                                    if (r(cwVar.qv()) < PlaybackStateCompat.ACTION_PREPARE) {
                                        throw new com.ss.android.socialbase.downloader.up.j(1006, "download savePath directory can not created:" + str);
                                    }
                                    throw new com.ss.android.socialbase.downloader.up.j(AVMDLDataLoader.KeyIsPreloadStragetyWhenPlay, "download savePath directory can not created:" + str);
                                }
                            }
                        } else {
                            file2.delete();
                            if (!file2.mkdirs() && !file2.exists()) {
                                throw new com.ss.android.socialbase.downloader.up.j(1031, "download savePath is not directory:path=" + str);
                            }
                            throw new com.ss.android.socialbase.downloader.up.j(1031, "download savePath is not directory:" + str);
                        }
                    }
                    file.createNewFile();
                } catch (IOException e) {
                    throw new com.ss.android.socialbase.downloader.up.j(1036, e);
                }
            }
            return new com.ss.android.socialbase.downloader.ae.ae(file, i);
        }
        throw new com.ss.android.socialbase.downloader.up.j(PointerIconCompat.TYPE_GRABBING, new IOException("path must be not empty"));
    }

    public static boolean r() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static boolean r(Throwable th) {
        if (th == null) {
            return false;
        }
        String strOq = oq(th);
        return !TextUtils.isEmpty(strOq) && strOq.contains("Exception in connect");
    }

    public static String up(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strUp = up(str2);
        return (TextUtils.isEmpty(strUp) || str.contains(strUp)) ? str : new File(str, strUp).getAbsolutePath();
    }

    private static long r(List<com.ss.android.socialbase.downloader.ae.xt> list) {
        if (list == null || list.isEmpty()) {
            return -1L;
        }
        long jWs = -1;
        for (com.ss.android.socialbase.downloader.ae.xt xtVar : list) {
            if (xtVar != null && (xtVar.ws() <= xtVar.av() || xtVar.av() == 0)) {
                if (jWs == -1 || jWs > xtVar.ws()) {
                    jWs = xtVar.ws();
                }
            }
        }
        return jWs;
    }

    public static long cw(long j2) {
        return System.currentTimeMillis() - j2;
    }

    public static boolean cw(List<com.ss.android.socialbase.downloader.ae.up> list) {
        if (list == null || list.size() == 0) {
            return false;
        }
        for (com.ss.android.socialbase.downloader.ae.up upVar : list) {
            if (upVar != null && !TextUtils.isEmpty(upVar.j()) && !TextUtils.isEmpty(upVar.xt()) && "download-tc21-1-15".equals(upVar.j()) && "download-tc21-1-15".equals(upVar.xt())) {
                return true;
            }
        }
        return false;
    }

    public static boolean xt(String str, String str2, String str3) {
        return j(j(str, str2, str3));
    }

    public static String xt(int i) {
        String str = "ttmd5 check code = " + i + ", ";
        if (i != 99) {
            switch (i) {
                case 0:
                    return str + "md5 match";
                case 1:
                    return str + "md5 not match";
                case 2:
                    return str + "md5 empty";
                case 3:
                    return str + "ttmd5 version not support";
                case 4:
                    return str + "ttmd5 tag parser error";
                case 5:
                    return str + "file not exist";
                case 6:
                    return str + "get file md5 error";
                default:
                    return str;
            }
        }
        return str + "unknown error";
    }

    @TargetApi(19)
    private static void xt(File file, File file2, boolean z) throws IOException {
        if (file2.exists() && file2.isDirectory()) {
            throw new IOException("Destination '" + file2 + "' exists but is a directory");
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileChannel channel = fileInputStream.getChannel();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    FileChannel channel2 = fileOutputStream.getChannel();
                    try {
                        long size = channel.size();
                        long j2 = 0;
                        while (j2 < size) {
                            long j3 = size - j2;
                            long jTransferFrom = channel2.transferFrom(channel, j2, j3 > 31457280 ? 31457280L : j3);
                            if (jTransferFrom == 0) {
                                break;
                            } else {
                                j2 += jTransferFrom;
                            }
                        }
                        if (channel2 != null) {
                            channel2.close();
                        }
                        fileOutputStream.close();
                        channel.close();
                        fileInputStream.close();
                        long length = file.length();
                        long length2 = file2.length();
                        if (length == length2) {
                            if (z) {
                                file2.setLastModified(file.lastModified());
                                return;
                            }
                            return;
                        }
                        throw new IOException("Failed to copy full contents from '" + file + "' to '" + file2 + "' Expected length: " + length + " Actual: " + length2);
                    } finally {
                        try {
                        } finally {
                        }
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public static List<com.ss.android.socialbase.downloader.ae.xt> j(List<com.ss.android.socialbase.downloader.ae.xt> list) {
        SparseArray sparseArray = new SparseArray();
        SparseArray sparseArray2 = new SparseArray();
        for (com.ss.android.socialbase.downloader.ae.xt xtVar : list) {
            if (xtVar != null) {
                if (xtVar.r()) {
                    sparseArray.put(xtVar.mi(), xtVar);
                    List<com.ss.android.socialbase.downloader.ae.xt> list2 = (List) sparseArray2.get(xtVar.mi());
                    if (list2 != null) {
                        Iterator<com.ss.android.socialbase.downloader.ae.xt> it = list2.iterator();
                        while (it.hasNext()) {
                            it.next().j(xtVar);
                        }
                        xtVar.j(list2);
                    }
                } else {
                    com.ss.android.socialbase.downloader.ae.xt xtVar2 = (com.ss.android.socialbase.downloader.ae.xt) sparseArray.get(xtVar.xt());
                    if (xtVar2 != null) {
                        List<com.ss.android.socialbase.downloader.ae.xt> listAe = xtVar2.ae();
                        if (listAe == null) {
                            listAe = new ArrayList<>();
                            xtVar2.j(listAe);
                        }
                        xtVar.j(xtVar2);
                        listAe.add(xtVar);
                    } else {
                        List arrayList = (List) sparseArray2.get(xtVar.xt());
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            sparseArray2.put(xtVar.xt(), arrayList);
                        }
                        arrayList.add(xtVar);
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < sparseArray.size(); i++) {
            arrayList2.add(sparseArray.get(sparseArray.keyAt(i)));
        }
        return arrayList2.isEmpty() ? list : arrayList2;
    }

    public static boolean xt(File file, File file2) throws com.ss.android.socialbase.downloader.up.j {
        String str = j;
        vl.r(str, "moveFile1: src:" + file.getPath() + " dest:" + file2.getPath());
        boolean zRenameTo = file.renameTo(file2);
        if (!zRenameTo) {
            zRenameTo = j(file, file2);
            try {
                vl.r(str, "moveFile2: src:" + file.getPath() + " dest:" + file2.getPath());
                file.delete();
            } catch (Throwable th) {
                vl.j(th);
            }
        }
        return zRenameTo;
    }

    public static boolean xt(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManagerJ = j(context);
            if (connectivityManagerJ != null && (activeNetworkInfo = connectivityManagerJ.getActiveNetworkInfo()) != null && activeNetworkInfo.isAvailable()) {
                if (1 == activeNetworkInfo.getType()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static String j(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return String.format("%s%s%s", str, File.separator, str2);
    }

    public static void j(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        j(cwVar, true);
    }

    public static void j(com.ss.android.socialbase.downloader.ae.cw cwVar, boolean z) {
        if (cwVar == null) {
            return;
        }
        if (z) {
            try {
                cw(cwVar.qv(), cwVar.tl());
            } catch (Throwable th) {
                vl.j(th);
                return;
            }
        }
        cw(cwVar.vl(), cwVar.jy());
        if (cwVar.ag()) {
            xt(cwVar);
        }
        if (z) {
            String strUp = up(cwVar.oq());
            if (TextUtils.isEmpty(strUp) || TextUtils.isEmpty(cwVar.qv()) || !cwVar.qv().contains(strUp)) {
                return;
            }
            qv(cwVar.qv());
        }
    }

    public static boolean xt() {
        return !cw() && com.ss.android.socialbase.downloader.downloader.cw.xt() && com.ss.android.socialbase.downloader.impls.vl.j(true).ae();
    }

    public static boolean xt(Throwable th) {
        if (th == null) {
            return false;
        }
        String strOq = oq(th);
        if (!(th instanceof com.ss.android.socialbase.downloader.up.cw) || (((com.ss.android.socialbase.downloader.up.cw) th).r() != 403 && (TextUtils.isEmpty(strOq) || !strOq.contains("403")))) {
            return !TextUtils.isEmpty(strOq) && strOq.contains("Forbidden");
        }
        return true;
    }

    public static boolean xt(com.ss.android.socialbase.downloader.up.j jVar) {
        if (!(jVar instanceof com.ss.android.socialbase.downloader.up.cw)) {
            return false;
        }
        com.ss.android.socialbase.downloader.up.cw cwVar = (com.ss.android.socialbase.downloader.up.cw) jVar;
        return cwVar.r() == 412 || cwVar.r() == 416;
    }

    public static String xt(Throwable th, String str) {
        if (str == null) {
            return oq(th);
        }
        return str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + oq(th);
    }

    public static boolean j(Context context, String str) {
        return (context == null || TextUtils.isEmpty(str) || context.checkCallingOrSelfPermission(str) != 0) ? false : true;
    }

    public static void xt(List<com.ss.android.socialbase.downloader.ae.up> list, com.ss.android.socialbase.downloader.ae.cw cwVar) {
        long jLv = cwVar.lv();
        if (jLv > 300) {
            list.add(new com.ss.android.socialbase.downloader.ae.up("extra_ttnet_protect_timeout", String.valueOf(jLv)));
        }
    }

    public static boolean j(com.ss.android.socialbase.downloader.ae.cw cwVar, boolean z, String str) {
        if (!z && !TextUtils.isEmpty(cwVar.qv()) && !TextUtils.isEmpty(cwVar.tl())) {
            try {
                if (new File(cwVar.qv(), cwVar.tl()).exists()) {
                    if (xt(cwVar.qv(), cwVar.tl(), str)) {
                        return true;
                    }
                }
            } catch (OutOfMemoryError e) {
                vl.j(e);
            }
        }
        return false;
    }

    public static String xt(com.ss.android.socialbase.downloader.g.ae aeVar, String str) {
        if (aeVar == null || TextUtils.isEmpty(str)) {
            return null;
        }
        String strJ = aeVar.j(str);
        if (!com.ss.android.socialbase.downloader.jy.j.cw().xt("fix_get_http_resp_head_ignore_case", true)) {
            return strJ;
        }
        if (TextUtils.isEmpty(strJ)) {
            strJ = aeVar.j(str.toLowerCase());
        }
        return TextUtils.isEmpty(strJ) ? aeVar.j(str.toUpperCase()) : strJ;
    }

    public static int j(String str, String str2, String str3) {
        return zy4.a(str3, new File(str, str2));
    }

    public static int j(File file, String str) {
        return zy4.a(str, file);
    }

    public static void j(com.ss.android.socialbase.downloader.ae.cw cwVar, l lVar, c cVar) {
        boolean z;
        com.ss.android.socialbase.downloader.up.j jVar;
        boolean z2;
        String str = j;
        com.ss.android.socialbase.downloader.m.j.xt(str, "saveFileAsTargetName targetName is " + cwVar.ws());
        try {
            synchronized (r) {
                Boolean bool = r.get(cwVar.ae());
                Boolean bool2 = Boolean.TRUE;
                if (bool == bool2) {
                    com.ss.android.socialbase.downloader.m.j.xt(str, "has another same task is saving temp file");
                    if (cVar != null) {
                        List<c> arrayList = up.get(cwVar.ae());
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                            up.put(cwVar.ae(), arrayList);
                        }
                        arrayList.add(cVar);
                    }
                    return;
                }
                com.ss.android.socialbase.downloader.m.j.xt(str, "saveTempFileStatusMap put id:" + cwVar.ae());
                r.put(cwVar.ae(), bool2);
                File file = new File(cwVar.vl(), cwVar.jy());
                File file2 = new File(cwVar.qv(), cwVar.tl());
                boolean zTl = tl(cwVar.qv());
                if (file2.exists()) {
                    com.ss.android.socialbase.downloader.m.j.xt(str, "targetFile exist");
                    int iJ = j(file2, cwVar.rn());
                    if (j(iJ)) {
                        com.ss.android.socialbase.downloader.m.j.xt(str, "tempFile not exist , targetFile exists and md5 check valid");
                        cwVar.j(iJ);
                        if (cVar != null) {
                            cVar.j();
                        }
                        j(cwVar.ae(), true, (com.ss.android.socialbase.downloader.up.j) null);
                    } else {
                        if (file.exists()) {
                            z = true;
                        } else {
                            com.ss.android.socialbase.downloader.up.j jVar2 = new com.ss.android.socialbase.downloader.up.j(1005, String.format("Can't save the temp downloaded file(%s/%s) to the target file(%s/%s) because tempFile is not exist and target file is exist but md5 verify invalid :%s", cwVar.vl(), cwVar.jy(), cwVar.qv(), cwVar.tl(), xt(iJ)));
                            if (cVar != null) {
                                cVar.j(jVar2);
                            }
                            j(cwVar.ae(), false, jVar2);
                            z = false;
                        }
                        if (zTl && !file2.delete()) {
                            if (z) {
                                com.ss.android.socialbase.downloader.up.j jVar3 = new com.ss.android.socialbase.downloader.up.j(1037, "delete targetPath file existed with md5 check invalid status:" + xt(iJ));
                                if (cVar != null) {
                                    cVar.j(jVar3);
                                }
                                j(cwVar.ae(), false, jVar3);
                            } else if (lVar != null) {
                                com.ss.android.socialbase.downloader.tl.j.j(lVar, cwVar, new com.ss.android.socialbase.downloader.up.j(1038, "tempFile is not exist and target file is exist but md5 verify invalid, delete target file failed"), cwVar.i());
                            }
                        }
                    }
                    z = false;
                } else if (file.exists()) {
                    z = true;
                } else {
                    com.ss.android.socialbase.downloader.up.j jVar4 = new com.ss.android.socialbase.downloader.up.j(1005, String.format("Can't save the temp downloaded file(%s/%s) to the target file(%s/%s) because tempFile is not exist", cwVar.vl(), cwVar.jy(), cwVar.qv(), cwVar.tl()));
                    if (cVar != null) {
                        cVar.j(jVar4);
                    }
                    j(cwVar.ae(), false, jVar4);
                    z = false;
                }
                if (z) {
                    try {
                        int iJ2 = com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae()).j("download_finish_check_ttmd5", 2);
                        if (iJ2 > 0) {
                            int iJ3 = j(file, cwVar.rn());
                            cwVar.j(iJ3);
                            if (iJ2 >= 2 && !j(iJ3)) {
                                com.ss.android.socialbase.downloader.up.j jVar5 = new com.ss.android.socialbase.downloader.up.j(1034, xt(iJ3));
                                if (cVar != null) {
                                    cVar.j(jVar5);
                                }
                                j(cwVar.ae(), false, jVar5);
                                j(cwVar, zTl);
                                return;
                            }
                        }
                        z2 = !xt(file, file2);
                        jVar = null;
                    } catch (com.ss.android.socialbase.downloader.up.j e) {
                        if (com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae()).j("fix_file_rename_failed")) {
                            jVar = e;
                            z2 = true;
                        } else {
                            jVar = e;
                            z2 = false;
                        }
                    }
                    if (z2) {
                        if (jVar == null) {
                            jVar = new com.ss.android.socialbase.downloader.up.j(1038, String.format("Can't save the temp downloaded file(%s/%s) to the target file(%s/%s)", cwVar.vl(), cwVar.jy(), cwVar.qv(), cwVar.tl()));
                        }
                        if (cVar != null) {
                            cVar.j(jVar);
                        }
                        j(cwVar.ae(), false, jVar);
                        return;
                    }
                    if (cVar != null) {
                        cVar.j();
                    }
                    j(cwVar.ae(), true, (com.ss.android.socialbase.downloader.up.j) null);
                }
            }
        } catch (Throwable th) {
            com.ss.android.socialbase.downloader.m.j.xt(j, "saveFileAsTargetName throwable " + th.getMessage());
            if (cVar != null) {
                cVar.j(new com.ss.android.socialbase.downloader.up.j(1038, xt(th, "saveFileAsTargetName")));
            }
        }
    }

    public static boolean xt(com.ss.android.socialbase.downloader.up.j jVar, com.ss.android.socialbase.downloader.ae.cw cwVar) {
        return cwVar != null && cwVar.x() && cw(com.ss.android.socialbase.downloader.downloader.cw.nd());
    }

    private static void j(int i, boolean z, com.ss.android.socialbase.downloader.up.j jVar) {
        synchronized (r) {
            List<c> list = up.get(i);
            if (list != null) {
                for (c cVar : list) {
                    if (cVar != null) {
                        if (z) {
                            cVar.j();
                        } else {
                            cVar.j(jVar);
                        }
                    }
                }
            }
            com.ss.android.socialbase.downloader.m.j.xt(j, "handleTempSaveCallback id:" + i);
            r.remove(i);
        }
    }

    public static void j(com.ss.android.socialbase.downloader.ae.cw cwVar, String str) throws com.ss.android.socialbase.downloader.up.j {
        if (cwVar == null || TextUtils.isEmpty(str) || str.equals(cwVar.tl())) {
            return;
        }
        File file = new File(cwVar.qv(), str);
        File file2 = new File(cwVar.qv(), cwVar.tl());
        vl.r(j, "copyFileFromExistFileWithSameName: existFile:" + file.getPath() + " targetFile:" + file2.getPath());
        if (file2.exists() && !file2.canWrite()) {
            throw new com.ss.android.socialbase.downloader.up.j(1001, "targetPath file exists but read-only");
        }
        if (!j(file, file2)) {
            throw new com.ss.android.socialbase.downloader.up.j(1001, String.format("Can't copy the exist file(%s/%s) to the target file(%s/%s)", cwVar.qv(), str, cwVar.qv(), cwVar.tl()));
        }
    }

    public static boolean j(File file, File file2) throws com.ss.android.socialbase.downloader.up.j {
        return j(file, file2, true);
    }

    public static boolean j(File file, File file2, boolean z) throws com.ss.android.socialbase.downloader.up.j {
        if (file != null && file2 != null) {
            try {
                if (file.exists() && !file.isDirectory() && !file.getCanonicalPath().equals(file2.getCanonicalPath())) {
                    File parentFile = file2.getParentFile();
                    if (parentFile != null && !parentFile.mkdirs() && !parentFile.isDirectory()) {
                        throw new com.ss.android.socialbase.downloader.up.j(1053, "Destination '" + parentFile + "' directory cannot be created");
                    }
                    vl.r(j, "copyFile: srcFile:" + file.getPath() + " destFile:" + file2.getPath());
                    if (file2.exists() && !file2.canWrite()) {
                        throw new IOException("Destination '" + file2 + "' exists but is read-only");
                    }
                    xt(file, file2, z);
                    return true;
                }
            } catch (com.ss.android.socialbase.downloader.up.j e) {
                throw e;
            } catch (Throwable th) {
                j(th, "CopyFile");
                return false;
            }
        }
        return false;
    }

    public static boolean j(int i, String str) {
        if (j.j(16777216)) {
            return i == 206 || i == 1;
        }
        if (i >= 400) {
            return false;
        }
        return i == 206 || i == 1 || "bytes".equals(str);
    }

    public static List<com.ss.android.socialbase.downloader.ae.up> j(List<com.ss.android.socialbase.downloader.ae.up> list, String str, com.ss.android.socialbase.downloader.ae.xt xtVar) {
        return j(list, str, xtVar.jy(), xtVar.av());
    }

    public static List<com.ss.android.socialbase.downloader.ae.up> j(List<com.ss.android.socialbase.downloader.ae.up> list, String str, long j2, long j3) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (com.ss.android.socialbase.downloader.ae.up upVar : list) {
                if (upVar != null) {
                    arrayList.add(upVar);
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(new com.ss.android.socialbase.downloader.ae.up("If-Match", str));
        }
        arrayList.add(new com.ss.android.socialbase.downloader.ae.up("Accept-Encoding", "identity"));
        String str2 = j3 <= 0 ? String.format("bytes=%s-", String.valueOf(j2)) : String.format("bytes=%s-%s", String.valueOf(j2), String.valueOf(j3));
        arrayList.add(new com.ss.android.socialbase.downloader.ae.up(Headers.KEY_RANGE, str2));
        com.ss.android.socialbase.downloader.m.j.xt(j, " range CurrentOffset:" + j2 + " EndOffset:" + j3 + ", range = " + str2);
        return arrayList;
    }

    public static boolean j(int i, String str, String str2) {
        return i == -3 && !r(str, str2);
    }

    public static ConnectivityManager j(Context context) {
        ConnectivityManager connectivityManager = g;
        if (connectivityManager != null) {
            return connectivityManager;
        }
        ConnectivityManager connectivityManager2 = (ConnectivityManager) context.getSystemService("connectivity");
        g = connectivityManager2;
        return connectivityManager2;
    }

    public static boolean j() {
        Boolean bool = oq;
        if (bool != null) {
            return bool.booleanValue();
        }
        String strR = r(com.ss.android.socialbase.downloader.downloader.cw.nd());
        Boolean boolValueOf = Boolean.valueOf((strR == null || !strR.contains(Constants.COLON_SEPARATOR)) && strR != null && strR.equals(com.ss.android.socialbase.downloader.downloader.cw.nd().getPackageName()));
        oq = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public static boolean j(Throwable th) {
        if (th == null) {
            return false;
        }
        String strOq = oq(th);
        if (th instanceof SocketTimeoutException) {
            return true;
        }
        return !TextUtils.isEmpty(strOq) && (strOq.contains("time out") || strOq.contains("Time-out"));
    }

    public static boolean j(com.ss.android.socialbase.downloader.up.j jVar) {
        return jVar != null && jVar.j() == 1051;
    }

    public static void j(Throwable th, String str) throws com.ss.android.socialbase.downloader.up.j {
        String str2 = !TextUtils.isEmpty(str) ? str : "";
        if (!(th instanceof com.ss.android.socialbase.downloader.up.j)) {
            if (!(th instanceof SSLHandshakeException)) {
                if (!j(th)) {
                    if (!up(th)) {
                        if (!m(th)) {
                            if (!xt(th)) {
                                if (!cw(th)) {
                                    if (!r(th)) {
                                        if (th instanceof IOException) {
                                            cw(th, str);
                                            j((IOException) th, str);
                                            return;
                                        }
                                        throw new com.ss.android.socialbase.downloader.up.j(1000, xt(th, str2));
                                    }
                                    throw new com.ss.android.socialbase.downloader.up.j(1041, xt(th, str2));
                                }
                                throw new com.ss.android.socialbase.downloader.up.j(1049, xt(th, str2));
                            }
                            throw new com.ss.android.socialbase.downloader.up.j(1047, xt(th, str2));
                        }
                        throw new com.ss.android.socialbase.downloader.up.cw(1004, 416, xt(th, str2));
                    }
                    throw new com.ss.android.socialbase.downloader.up.cw(1004, TTAdConstant.IMAGE_URL_CODE, xt(th, str2));
                }
                throw new com.ss.android.socialbase.downloader.up.j(1048, xt(th, str2));
            }
            throw new com.ss.android.socialbase.downloader.up.j(1011, xt(th, str2));
        }
        com.ss.android.socialbase.downloader.up.j jVar = (com.ss.android.socialbase.downloader.up.j) th;
        jVar.j(str2 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + jVar.xt());
        throw jVar;
    }

    public static void j(IOException iOException, String str) throws com.ss.android.socialbase.downloader.up.j {
        if (str == null) {
            str = "";
        }
        String strXt = xt(iOException, str);
        if (!(iOException instanceof ConnectException)) {
            if (!(iOException instanceof UnknownHostException)) {
                if (!(iOException instanceof NoRouteToHostException)) {
                    if (!(iOException instanceof UnknownServiceException)) {
                        if (!(iOException instanceof PortUnreachableException)) {
                            if (!(iOException instanceof SocketTimeoutException)) {
                                if (!(iOException instanceof SocketException)) {
                                    if (!(iOException instanceof HttpRetryException)) {
                                        if (!(iOException instanceof ProtocolException)) {
                                            if (!(iOException instanceof MalformedURLException)) {
                                                if (!(iOException instanceof FileNotFoundException)) {
                                                    if (!(iOException instanceof InterruptedIOException)) {
                                                        if (!(iOException instanceof UnsupportedEncodingException)) {
                                                            if (!(iOException instanceof EOFException)) {
                                                                if (!(iOException instanceof StreamResetException)) {
                                                                    if (!(iOException instanceof SSLException)) {
                                                                        if (tl(iOException)) {
                                                                            throw new com.ss.android.socialbase.downloader.up.j(1006, strXt);
                                                                        }
                                                                        throw new com.ss.android.socialbase.downloader.up.j(Message.EXT_HEADER_VALUE_MAX_LEN, strXt);
                                                                    }
                                                                    throw new com.ss.android.socialbase.downloader.up.j(1011, strXt);
                                                                }
                                                                throw new com.ss.android.socialbase.downloader.up.j(1067, strXt);
                                                            }
                                                            throw new com.ss.android.socialbase.downloader.up.j(1066, strXt);
                                                        }
                                                        throw new com.ss.android.socialbase.downloader.up.j(1065, strXt);
                                                    }
                                                    throw new com.ss.android.socialbase.downloader.up.j(1064, strXt);
                                                }
                                                throw new com.ss.android.socialbase.downloader.up.j(1063, strXt);
                                            }
                                            throw new com.ss.android.socialbase.downloader.up.j(1062, strXt);
                                        }
                                        throw new com.ss.android.socialbase.downloader.up.j(1061, strXt);
                                    }
                                    throw new com.ss.android.socialbase.downloader.up.j(1060, strXt);
                                }
                                throw new com.ss.android.socialbase.downloader.up.j(1059, strXt);
                            }
                            throw new com.ss.android.socialbase.downloader.up.j(1048, strXt);
                        }
                        throw new com.ss.android.socialbase.downloader.up.j(1058, strXt);
                    }
                    throw new com.ss.android.socialbase.downloader.up.j(1057, strXt);
                }
                throw new com.ss.android.socialbase.downloader.up.j(1056, strXt);
            }
            throw new com.ss.android.socialbase.downloader.up.j(1055, strXt);
        }
        throw new com.ss.android.socialbase.downloader.up.j(1041, strXt);
    }

    public static boolean j(com.ss.android.socialbase.downloader.up.j jVar, com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (jVar == null) {
            return false;
        }
        int iJ = jVar.j();
        if (iJ == 1000 || iJ == 1032 || iJ == 1033 || iJ == 1034 || iJ == 1008 || iJ == 1026 || iJ == 1027 || iJ == 1044 || iJ == 1020) {
            return true;
        }
        return (iJ == 1049 || iJ == 1055 || iJ == 1006 || cwVar == null || cwVar.uq() >= 8388608) ? false : true;
    }

    public static <K> HashMap<Integer, K> j(SparseArray<K> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        HashMap<Integer, K> map = new HashMap<>();
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            map.put(Integer.valueOf(iKeyAt), sparseArray.valueAt(i));
        }
        return map;
    }

    public static <K> void j(SparseArray<K> sparseArray, Map<Integer, K> map) {
        if (map == null || sparseArray == null) {
            return;
        }
        for (Integer num : map.keySet()) {
            if (num != null) {
                sparseArray.put(num.intValue(), map.get(num));
            }
        }
    }

    public static boolean j(List<com.ss.android.socialbase.downloader.ae.up> list, List<com.ss.android.socialbase.downloader.ae.up> list2) {
        if (list == list2) {
            return true;
        }
        if (list == null || list2 == null || list.size() != list2.size()) {
            return false;
        }
        return new HashSet(list).equals(new HashSet(list2));
    }

    public static void j(Closeable... closeableArr) {
        if (closeableArr == null) {
            return;
        }
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable th) {
                    vl.j(th);
                }
            }
        }
    }

    public static void j(Cursor... cursorArr) {
        if (cursorArr == null) {
            return;
        }
        for (Cursor cursor : cursorArr) {
            if (cursor != null) {
                try {
                    cursor.close();
                } catch (Throwable th) {
                    vl.j(th);
                }
            }
        }
    }

    public static String j(String str, int i) {
        return i == 0 ? "" : (TextUtils.isEmpty(str) || str.length() <= i) ? str : str.substring(0, i);
    }

    public static String j(String str, com.ss.android.socialbase.downloader.jy.j jVar) {
        JSONObject jSONObjectR;
        String str2;
        if (jVar == null || (jSONObjectR = jVar.r("download_dir")) == null) {
            return "";
        }
        String strOptString = jSONObjectR.optString("dir_name");
        if (!TextUtils.isEmpty(strOptString) && strOptString.startsWith(HXBridgeUtil.SPLIT_MARK)) {
            strOptString = strOptString.substring(1);
        }
        if (TextUtils.isEmpty(strOptString)) {
            return strOptString;
        }
        if (!strOptString.contains("%s")) {
            str2 = strOptString + str;
        } else {
            try {
                str2 = String.format(strOptString, str);
            } catch (Throwable unused) {
            }
        }
        strOptString = str2;
        return strOptString.length() > 255 ? strOptString.substring(strOptString.length() - 255) : strOptString;
    }

    private static String j(File file, boolean z) {
        Context contextNd = com.ss.android.socialbase.downloader.downloader.cw.nd();
        if (j(file)) {
            return file.getAbsolutePath();
        }
        int i = contextNd.getApplicationInfo().targetSdkVersion;
        if (Build.VERSION.SDK_INT >= 29 && ((i == 29 && !Environment.isExternalStorageLegacy()) || i > 29)) {
            if (com.ss.android.socialbase.downloader.jy.j.cw().xt("fix_save_external_dir") <= 0) {
                File fileJ = com.bytedance.sdk.openadsdk.api.plugin.xt.j(contextNd, Environment.DIRECTORY_DOWNLOADS);
                if (j(fileJ)) {
                    return fileJ.getAbsolutePath();
                }
            }
        } else {
            if (z) {
                File fileAe = ae();
                if (j(fileAe)) {
                    return fileAe.getAbsolutePath();
                }
            }
            if (com.ss.android.socialbase.downloader.jy.j.cw().xt("fix_save_external_dir") <= 0) {
                File fileJ2 = com.bytedance.sdk.openadsdk.api.plugin.xt.j(contextNd, Environment.DIRECTORY_DOWNLOADS);
                if (j(fileJ2)) {
                    return fileJ2.getAbsolutePath();
                }
            }
        }
        return com.bytedance.sdk.openadsdk.api.plugin.xt.j(contextNd).getAbsolutePath();
    }

    public static boolean j(File file) {
        if (file == null) {
            return false;
        }
        try {
            if (file.exists() || file.mkdirs()) {
                return file.isDirectory();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void j(List<com.ss.android.socialbase.downloader.ae.up> list, com.ss.android.socialbase.downloader.ae.cw cwVar) {
        long jSh = cwVar.sh();
        if (jSh > 0) {
            list.add(new com.ss.android.socialbase.downloader.ae.up("extra_throttle_net_speed", String.valueOf(jSh)));
        }
    }

    public static int j(Object obj, int i) {
        try {
            return ((Integer) obj).intValue();
        } catch (ClassCastException unused) {
            return i;
        }
    }

    public static String j(Object obj, String str) {
        try {
            return (String) obj;
        } catch (ClassCastException unused) {
            return str;
        }
    }

    public static boolean j(Object obj, boolean z) {
        try {
            return ((Boolean) obj).booleanValue();
        } catch (ClassCastException unused) {
            return z;
        }
    }
}
