package com.bykv.vk.openvk.component.video.j.cw;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.baidu.mapapi.http.HttpClient;
import com.bykv.vk.openvk.component.video.j.xt.g;
import com.bykv.vk.openvk.component.video.j.xt.up;
import com.bykv.vk.openvk.component.video.j.xt.xt.cw;
import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.utils.vl;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.RandomAccessFile;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes2.dex */
public final class j {
    private static final Handler xt = new Handler(Looper.getMainLooper());
    public static final Charset j = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: com.bykv.vk.openvk.component.video.j.cw.j$1, reason: invalid class name */
    static class AnonymousClass1 implements FilenameFilter {
        private Pattern j = Pattern.compile("^cpu[0-9]+$");

        AnonymousClass1() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return this.j.matcher(str).matches();
        }
    }

    public static boolean cw(String str) {
        if (str != null) {
            return str.startsWith("video/") || "application/octet-stream".equals(str) || "binary/octet-stream".equals(str);
        }
        return false;
    }

    public static void j(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static int xt(String str) {
        return j(str, 0);
    }

    public static void j(ServerSocket serverSocket) {
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static String xt(int i, int i2) {
        if (i >= 0 && i2 > 0) {
            return i + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i2;
        }
        if (i > 0) {
            return i + Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        if (i >= 0 || i2 <= 0) {
            return null;
        }
        return Constants.ACCEPT_TIME_SEPARATOR_SERVER + i2;
    }

    public static void j(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void j(RandomAccessFile randomAccessFile) {
        if (randomAccessFile != null) {
            try {
                randomAccessFile.getFD().sync();
                randomAccessFile.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean xt() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    public static boolean j(String str) {
        if (str != null) {
            return str.startsWith("http://") || str.startsWith("https://");
        }
        return false;
    }

    public static String xt(List<g.xt> list) {
        if (list == null || list.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            g.xt xtVar = list.get(0);
            if (xtVar != null) {
                sb.append(xtVar.j);
                sb.append(": ");
                sb.append(xtVar.xt);
                sb.append(HttpClient.NEWLINE);
            }
        }
        return sb.toString();
    }

    public static int j(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static String j(com.bykv.vk.openvk.component.video.j.xt.up.j jVar, int i) {
        int iJ;
        if (jVar == null || !jVar.xt()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(jVar.up().toUpperCase());
        sb.append(' ');
        sb.append(jVar.j());
        sb.append(' ');
        sb.append(jVar.m());
        sb.append(HttpClient.NEWLINE);
        if (up.cw) {
            vl.j("TAG_PROXY_headers", jVar.up().toUpperCase() + " " + jVar.j() + " " + jVar.m());
        }
        List<g.xt> listJ = j(jVar.cw());
        boolean z = true;
        if (listJ != null) {
            int size = listJ.size();
            for (int i2 = 0; i2 < size; i2++) {
                g.xt xtVar = listJ.get(i2);
                if (xtVar != null) {
                    String str = xtVar.j;
                    String str2 = xtVar.xt;
                    sb.append(str);
                    sb.append(": ");
                    sb.append(str2);
                    sb.append(HttpClient.NEWLINE);
                    if (Headers.KEY_CONTENT_RANGE.equalsIgnoreCase(str) || ("Accept-Ranges".equalsIgnoreCase(str) && "bytes".equalsIgnoreCase(str2))) {
                        z = false;
                    }
                }
            }
        }
        if (z && (iJ = j(jVar)) > 0) {
            sb.append("Content-Range: bytes ");
            sb.append(Math.max(i, 0));
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(iJ - 1);
            sb.append(HXBridgeUtil.SPLIT_MARK);
            sb.append(iJ);
            sb.append(HttpClient.NEWLINE);
        }
        sb.append("Connection: close\r\n");
        sb.append(HttpClient.NEWLINE);
        String string = sb.toString();
        if (up.cw) {
            vl.j("TAG_PROXY_WRITE_TO_MP", string);
        }
        return string;
    }

    public static String xt(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append((Object) entry.getKey());
            sb.append(": ");
            sb.append((Object) entry.getValue());
            sb.append(HttpClient.NEWLINE);
        }
        return sb.toString();
    }

    public static String j(int i, int i2) {
        String strXt = xt(i, i2);
        if (strXt == null) {
            return null;
        }
        return "bytes=" + strXt;
    }

    public static List<String> j(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (j(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static String j(com.bykv.vk.openvk.component.video.j.xt.xt.j jVar, int i) {
        StringBuilder sb = new StringBuilder();
        if (i <= 0) {
            sb.append("HTTP/1.1 200 OK\r\n");
        } else {
            sb.append("HTTP/1.1 206 Partial Content\r\n");
        }
        sb.append("Accept-Ranges: bytes\r\n");
        sb.append("Content-Type: ");
        sb.append(jVar.xt);
        sb.append(HttpClient.NEWLINE);
        if (i <= 0) {
            sb.append("Content-Length: ");
            sb.append(jVar.cw);
            sb.append(HttpClient.NEWLINE);
        } else {
            sb.append("Content-Range: bytes ");
            sb.append(i);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(jVar.cw - 1);
            sb.append(HXBridgeUtil.SPLIT_MARK);
            sb.append(jVar.cw);
            sb.append(HttpClient.NEWLINE);
            sb.append("Content-Length: ");
            sb.append(jVar.cw - i);
            sb.append(HttpClient.NEWLINE);
        }
        sb.append("Connection: close\r\n");
        sb.append(HttpClient.NEWLINE);
        String string = sb.toString();
        if (up.cw) {
            vl.j("TAG_PROXY_WRITE_TO_MP", string);
        }
        return string;
    }

    public static int j() {
        return Math.max(Runtime.getRuntime().availableProcessors(), 1);
    }

    public static int j(com.bykv.vk.openvk.component.video.j.xt.up.j jVar) {
        int iLastIndexOf;
        if (jVar == null) {
            return -1;
        }
        if (jVar.j() == 200) {
            return j(jVar.j("Content-Length", null), -1);
        }
        if (jVar.j() == 206) {
            String strJ = jVar.j(Headers.KEY_CONTENT_RANGE, null);
            if (!TextUtils.isEmpty(strJ) && (iLastIndexOf = strJ.lastIndexOf(HXBridgeUtil.SPLIT_MARK)) >= 0 && iLastIndexOf < strJ.length() - 1) {
                return j(strJ.substring(iLastIndexOf + 1), -1);
            }
        }
        return -1;
    }

    public static String j(com.bykv.vk.openvk.component.video.j.xt.up.j jVar, boolean z, boolean z2) {
        String strJ;
        if (jVar == null) {
            if (up.cw) {
                vl.r("TAG_PROXY_Response", "response null");
            }
            return "response null";
        }
        if (!jVar.xt()) {
            if (up.cw) {
                vl.r("TAG_PROXY_Response", "response code: " + jVar.j());
            }
            return "response code: " + jVar.j();
        }
        String strJ2 = jVar.j("Content-Type", null);
        if (!cw(strJ2)) {
            if (up.cw) {
                vl.r("TAG_PROXY_Response", "Content-Type: " + strJ2);
            }
            return "Content-Type: " + strJ2;
        }
        int iJ = j(jVar);
        if (iJ <= 0) {
            if (up.cw) {
                vl.r("TAG_PROXY_Response", "Content-Length: " + iJ);
            }
            return "Content-Length: " + iJ;
        }
        if (z && ((strJ = jVar.j("Accept-Ranges", null)) == null || !strJ.contains("bytes"))) {
            if (up.cw) {
                vl.r("TAG_PROXY_Response", "Accept-Ranges: " + strJ);
            }
            return "Accept-Ranges: " + strJ;
        }
        if (!z2 || jVar.r() != null) {
            return null;
        }
        if (up.cw) {
            vl.r("TAG_PROXY_Response", "response body null");
        }
        return "response body null";
    }

    public static void j(com.bytedance.sdk.component.oq.g gVar) {
        if (gVar != null) {
            if (xt()) {
                ae.xt(gVar);
                if (up.cw) {
                    vl.r("TAG_PROXY_UTIL", "invoke in pool thread");
                    return;
                }
                return;
            }
            gVar.run();
            if (up.cw) {
                vl.r("TAG_PROXY_UTIL", "invoke calling thread");
            }
        }
    }

    public static void j(Runnable runnable) {
        if (runnable != null) {
            if (xt()) {
                runnable.run();
            } else {
                xt.post(runnable);
            }
        }
    }

    public static List<g.xt> j(List<g.xt> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        if (up.cw) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                g.xt xtVar = list.get(i);
                if (xtVar != null) {
                    vl.j("TAG_PROXY_PRE_FILTER", xtVar.j + ": " + xtVar.j);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (g.xt xtVar2 : list) {
            if ("Host".equals(xtVar2.j) || "Keep-Alive".equals(xtVar2.j) || "Connection".equals(xtVar2.j) || "Proxy-Connection".equals(xtVar2.j)) {
                arrayList.add(xtVar2);
            }
        }
        list.removeAll(arrayList);
        if (up.cw) {
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                g.xt xtVar3 = list.get(i2);
                if (xtVar3 != null) {
                    vl.j("TAG_PROXY_POST_FILTER", xtVar3.j + ": " + xtVar3.xt);
                }
            }
        }
        return list;
    }

    public static List<g.xt> j(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            try {
                Set<Map.Entry<String, String>> setEntrySet = map.entrySet();
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, String> entry : setEntrySet) {
                    arrayList.add(new g.xt(entry.getKey(), entry.getValue()));
                }
                return arrayList;
            } catch (Throwable th) {
                vl.j(th);
            }
        }
        return null;
    }

    public static com.bykv.vk.openvk.component.video.j.xt.xt.j j(com.bykv.vk.openvk.component.video.j.xt.up.j jVar, cw cwVar, String str, int i) {
        String strXt;
        String str2;
        String string;
        com.bykv.vk.openvk.component.video.j.xt.xt.j jVarQuery = cwVar.query(str, i);
        if (jVarQuery != null) {
            return jVarQuery;
        }
        int iJ = j(jVar);
        String strJ = jVar.j("Content-Type", null);
        if (iJ <= 0 || TextUtils.isEmpty(strJ)) {
            return jVarQuery;
        }
        com.bykv.vk.openvk.component.video.j.xt.up.up upVarAe = jVar.ae();
        if (upVarAe != null) {
            str2 = upVarAe.xt;
            strXt = xt(upVarAe.up);
        } else {
            strXt = "";
            str2 = strXt;
        }
        String strXt2 = xt(jVar.cw());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("requestUrl", str2);
            jSONObject.put("requestHeaders", strXt);
            jSONObject.put("responseHeaders", strXt2);
            string = jSONObject.toString();
        } catch (Throwable unused) {
            string = "";
        }
        com.bykv.vk.openvk.component.video.j.xt.xt.j jVar2 = new com.bykv.vk.openvk.component.video.j.xt.xt.j(str, strJ, iJ, i, string);
        cwVar.insert(jVar2);
        return jVar2;
    }
}
