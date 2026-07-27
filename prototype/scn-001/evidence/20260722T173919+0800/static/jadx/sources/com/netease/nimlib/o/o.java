package com.netease.nimlib.o;

import android.os.AsyncTask;
import android.text.TextUtils;
import anetwork.channel.util.RequestConstant;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.sdk.ServerAddresses;
import com.taobao.accs.utl.BaseMonitor;
import com.umeng.analytics.pro.by;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AtomicBoolean f15885a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f15886b = null;

    private o() {
    }

    public static void c() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("network info: ");
            sb.append("net_type=" + h() + ", net_available=" + p.b(com.netease.nimlib.c.b()) + ", net_connected=" + p.c(com.netease.nimlib.c.b()));
            com.netease.nimlib.log.c.b.a.d("NetPing", sb.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<String> g() {
        ArrayList arrayList = new ArrayList();
        for (String str : com.netease.nimlib.net.a.b.a.a.a().b()) {
            String strC = c(str);
            if (!arrayList.contains(strC)) {
                arrayList.add(strC);
            }
        }
        ServerAddresses serverAddressesI = com.netease.nimlib.c.i();
        if (serverAddressesI == null) {
            arrayList.add(c(com.netease.nimlib.d.g.j()));
            arrayList.add(c(com.netease.nimlib.d.g.l()));
            arrayList.add(c("www.163.com"));
        } else {
            if (!TextUtils.isEmpty(serverAddressesI.nosUpload)) {
                arrayList.add(c(serverAddressesI.nosUpload));
            }
            if (!TextUtils.isEmpty(serverAddressesI.nosDownload)) {
                arrayList.add(c(serverAddressesI.nosDownload));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String h() {
        int iJ = p.j(com.netease.nimlib.c.b());
        return iJ == 1 ? NetworkUtil.NETWORK_CLASS_2G : iJ == 2 ? NetworkUtil.NETWORK_CLASS_3G : iJ == 3 ? NetworkUtil.NETWORK_CLASS_4G : iJ == 10 ? "wifi" : "unknown";
    }

    public static o a() {
        return new o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            Process processStart = new ProcessBuilder("/system/bin/ping", "-c", "3", "-w", AgooConstants.ACK_PACK_ERROR, str).start();
            if (processStart.waitFor() == 0) {
                sb.append("ping " + str + " success\n");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream()));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line + "\n");
                }
            } else {
                com.netease.nimlib.log.c.b.a.d("NetPing", "unable to ping host, try socket connect...");
                boolean zA = a(str, 0);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("connect ");
                sb2.append(zA ? com.taobao.agoo.a.a.b.JSON_SUCCESS : "failed");
                sb2.append("\n");
                sb.append(sb2.toString());
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("NetPing", "ping host error", th);
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject e(String str) {
        int iIndexOf;
        int iIndexOf2;
        JSONObject jSONObject = new JSONObject();
        try {
            if (str.contains("0% packet loss")) {
                int iIndexOf3 = str.indexOf("/mdev = ");
                if (iIndexOf3 == -1 || (iIndexOf2 = str.indexOf(" ms\n", iIndexOf3)) == -1) {
                    return null;
                }
                String[] strArrSplit = str.substring(iIndexOf3 + 8, iIndexOf2).split(HXBridgeUtil.SPLIT_MARK);
                if (strArrSplit.length != 4) {
                    return null;
                }
                jSONObject.put("min", Double.valueOf(strArrSplit[0]));
                jSONObject.put("avg", Double.valueOf(strArrSplit[1]));
                jSONObject.put("max", Double.valueOf(strArrSplit[2]));
                jSONObject.put("mdev", Double.valueOf(strArrSplit[3]));
                jSONObject.put("loss", 0);
            } else if (str.contains("100% packet loss")) {
                jSONObject.put("loss", 100);
            } else {
                if (str.contains("% packet loss")) {
                    int iIndexOf4 = str.indexOf("/mdev = ");
                    if (iIndexOf4 == -1 || (iIndexOf = str.indexOf(" ms\n", iIndexOf4)) == -1) {
                        return null;
                    }
                    String strSubstring = str.substring(iIndexOf4 + 8, iIndexOf);
                    String[] strArrSplit2 = strSubstring.split(HXBridgeUtil.SPLIT_MARK);
                    if (strArrSplit2.length != 4) {
                        return null;
                    }
                    int iIndexOf5 = strSubstring.indexOf("% packet loss");
                    int iIndexOf6 = strSubstring.indexOf("received");
                    if (iIndexOf5 != -1 && iIndexOf6 != -1) {
                        String strTrim = strSubstring.substring(iIndexOf6 + 10, iIndexOf5).trim();
                        jSONObject.put("min", Double.valueOf(strArrSplit2[0]));
                        jSONObject.put("avg", Double.valueOf(strArrSplit2[1]));
                        jSONObject.put("max", Double.valueOf(strArrSplit2[2]));
                        jSONObject.put("mdev", Double.valueOf(strArrSplit2[3]));
                        jSONObject.put("loss", Integer.valueOf(strTrim));
                    }
                    return null;
                }
                if (str.contains(BaseMonitor.ALARM_POINT_CONNECT) && str.contains(com.taobao.agoo.a.a.b.JSON_SUCCESS)) {
                    jSONObject.put("result", "connect success");
                } else if (str.contains("failed")) {
                    jSONObject.put("result", "failed");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            com.netease.nimlib.log.c.b.a.d("NetPing", "getPingStatus error", e);
        }
        return jSONObject;
    }

    public void b() {
        if (!p.b(com.netease.nimlib.c.b())) {
            com.netease.nimlib.log.c.b.a.d("NetPing", "unable to start ping, as network is unavailable");
            return;
        }
        if (f15885a.get()) {
            com.netease.nimlib.log.c.b.a.d("NetPing", "cancel start ping, as net ping is running...");
        } else {
            if (this.f15886b != null) {
                return;
            }
            a aVar = new a();
            this.f15886b = aVar;
            aVar.execute(new Void[0]);
            f15885a.set(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.StringBuilder] */
    private static boolean a(String str, int i) {
        boolean zIsConnected;
        if (i == 0) {
            i = 80;
        }
        ?? socket = new Socket();
        try {
            try {
                socket.connect(new InetSocketAddress(str, i), by.f18323b);
                zIsConnected = socket.isConnected();
            } finally {
                try {
                    socket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            try {
                socket.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            zIsConnected = false;
        }
        socket = new StringBuilder();
        socket.append("socket connect ");
        socket.append(str);
        socket.append(zIsConnected ? " success" : " failed!!!");
        com.netease.nimlib.log.c.b.a.d("NetPing", socket.toString());
        return zIsConnected;
    }

    private static String c(String str) {
        int iLastIndexOf = str.lastIndexOf(58);
        return iLastIndexOf > 0 ? str.substring(0, iLastIndexOf) : str;
    }

    private static class a extends AsyncTask<Void, Void, Void> {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            List<String> listG = o.g();
            if (listG != null && listG.size() != 0) {
                com.netease.nimlib.log.c.b.a.d("NetPing", "***** Net ping start, host list size=" + listG.size() + " *****");
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                for (String str : listG) {
                    com.netease.nimlib.log.c.b.a.d("NetPing", "ping host " + str);
                    JSONObject jSONObjectE = o.e(o.d(str));
                    if (jSONObjectE != null) {
                        try {
                            jSONObjectE.put("ip", str);
                            jSONArray.put(jSONObjectE);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    com.netease.nimlib.log.c.b.a.d("NetPing", "ping host result=" + jSONObjectE);
                }
                try {
                    jSONObject.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, o.h());
                    boolean zB = p.b(com.netease.nimlib.c.b());
                    Object obj = RequestConstant.TRUE;
                    jSONObject.put("net_available", zB ? RequestConstant.TRUE : RequestConstant.FALSE);
                    if (!p.c(com.netease.nimlib.c.b())) {
                        obj = RequestConstant.FALSE;
                    }
                    jSONObject.put("net_connected", obj);
                    jSONObject.put("result", jSONArray);
                    com.netease.nimlib.log.c.b.a.d("NetPing", "***** Net ping end, total result=" + jSONObject.toString() + " ***** ");
                } catch (Exception e2) {
                    e2.printStackTrace();
                    com.netease.nimlib.log.c.b.a.d("NetPing", "NetPing get network status error", e2);
                }
                o.f15885a.set(false);
            }
            return null;
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r1) {
            super.onPostExecute(r1);
        }
    }
}
