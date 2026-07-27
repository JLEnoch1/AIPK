package com.mob.mcl.b;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.mob.MobSDK;
import com.mob.apc.b;
import com.mob.commons.ab;
import com.mob.mcl.BusinessMessageListener;
import com.mob.mcl.MobMCL;
import com.mob.mcl.TcpStatus;
import com.mob.mcl.c.h;
import com.mob.mgs.OnIdChangeListener;
import com.mob.tools.MobLog;
import com.mob.tools.network.HttpResponseCallback;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.network.StringPart;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.UIHandler;
import com.mob.tools.utils.e;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExecutorService f13554a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static AtomicBoolean f13555b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static NetworkHelper f13556c = new NetworkHelper();
    private static CopyOnWriteArraySet<String> d = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: com.mob.mcl.b.a$a, reason: collision with other inner class name */
    private static class C0506a implements b.InterfaceC0497b {
        private C0506a() {
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0128 -> B:41:0x0138). Please report as a decompilation issue!!! */
        @Override // com.mob.apc.b.InterfaceC0497b
        public com.mob.apc.a a(String str, com.mob.apc.a aVar, long j) {
            com.mob.apc.a aVarA = com.mob.mcl.a.a.a().a(str, aVar);
            if (aVarA != null) {
                try {
                    Object obj = aVarA.d;
                    if (obj != null && (obj instanceof com.mob.mcl.a.b)) {
                        com.mob.mcl.a.b bVar = (com.mob.mcl.a.b) obj;
                        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                        networkTimeOut.readTimout = bVar.f;
                        networkTimeOut.connectionTimeout = bVar.g;
                        if ("POST".equals(bVar.f13551a)) {
                            aVarA.d = null;
                            a.a(true, bVar.f13552b, com.mob.mcl.a.b.a(bVar.f13553c), new StringPart().append(bVar.d), bVar.e, com.mob.mcl.a.a(bVar.f13552b, aVarA), networkTimeOut);
                        } else if ("GET".equals(bVar.f13551a)) {
                            com.mob.mcl.a.a.a().b(a.a(true, bVar.f13552b, null, com.mob.mcl.a.b.a(bVar.f13553c), networkTimeOut), aVarA);
                        }
                    } else if (aVarA.f13199a == 9004) {
                        String string = aVar.e.getString("data");
                        long j2 = aVar.e.getLong("uniqueId");
                        if (!TextUtils.isEmpty(string)) {
                            try {
                                HashMap mapFromJson = HashonHelper.fromJson(h.b().a(h.b().h(), string));
                                String str2 = (String) mapFromJson.get("workId");
                                int iA = h.a((HashMap<String, Object>) mapFromJson, FileAttachment.KEY_EXPIRE, 0);
                                boolean z = h.a((HashMap<String, Object>) mapFromJson, "needRepeat", 0) == 1;
                                int iA2 = h.a((HashMap<String, Object>) mapFromJson, "type", 0);
                                String str3 = (String) mapFromJson.get("data");
                                if (iA2 == 1 || iA2 == 2) {
                                    Bundle bundle = new Bundle();
                                    bundle.putString("data", str3);
                                    bundle.putString("workId", str2);
                                    bundle.putLong("uniqueId", aVar.e.getLong("uniqueId"));
                                    bundle.putInt(FileAttachment.KEY_EXPIRE, iA);
                                    bundle.putInt("msgType", iA2);
                                    int iA3 = h.b().a(bundle);
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putBoolean("needRepeat", z);
                                    bundle2.putInt("repeat", iA3);
                                    aVarA.e = bundle2;
                                } else {
                                    boolean zA = h.b().a(j2, str2, iA, iA2, str3);
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putBoolean("needRepeat", z);
                                    bundle3.putInt("repeat", zA ? 1 : 0);
                                    aVarA.e = bundle3;
                                }
                            } catch (Throwable th) {
                                com.mob.mcl.d.b.a().a(th);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    com.mob.mcl.d.b.a().a(th2);
                }
            }
            return aVarA;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(final int i) {
        if (i < 6) {
            boolean zIsInMainProcess = DH.SyncMtd.isInMainProcess();
            com.mob.mcl.d.b.a().b("tp rgs, main p: " + zIsInMainProcess);
            final boolean z = !zIsInMainProcess && com.mob.mcl.a.a.a().b();
            a(5000, new e<Boolean>() { // from class: com.mob.mcl.b.a.4
                @Override // com.mob.tools.utils.e
                public void a(Boolean bool) {
                    if (bool.booleanValue()) {
                        h.b().b(TcpStatus.obtain(10));
                        return;
                    }
                    if (z || h.b().a()) {
                        h.b().b(TcpStatus.obtain(22));
                        return;
                    }
                    int i2 = i;
                    if (i2 == 0) {
                        a.b(i2 + 1, 10);
                        return;
                    }
                    if (i2 == 1) {
                        a.b(i2 + 1, 30);
                        return;
                    }
                    if (i2 == 2) {
                        a.b(i2 + 1, 60);
                        return;
                    }
                    if (i2 == 3) {
                        a.b(i2 + 1, 180);
                    } else if (i2 == 4) {
                        a.b(i2 + 1, 300);
                    } else {
                        h.b().b(TcpStatus.obtain(20));
                    }
                }
            });
        }
    }

    public static void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        d.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Runnable c(final int i) {
        return new Runnable() { // from class: com.mob.mcl.b.a.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.d(i);
                } catch (Throwable th) {
                    com.mob.mcl.d.b.a().a(th);
                }
            }
        };
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        d.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final int i, int i2) {
        com.mob.mcl.d.b.a().b("sched: count: " + i + ", delay: " + i2);
        UIHandler.sendEmptyMessageDelayed(0, (long) (i2 * 1000), new Handler.Callback() { // from class: com.mob.mcl.b.a.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    if (h.b().c()) {
                        return false;
                    }
                    a.f13554a.execute(a.c(i));
                    return false;
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                    return false;
                }
            }
        });
    }

    private static void d() {
        try {
        } finally {
            try {
            } finally {
            }
        }
        if (!f13555b.getAndSet(true)) {
            boolean zIsInMainProcess = DH.SyncMtd.isInMainProcess();
            com.mob.mcl.d.b.a().b("rgs tp, main p: " + zIsInMainProcess);
            if (zIsInMainProcess) {
                if (!h.b().g) {
                    f13555b.set(false);
                } else if (h.b().d()) {
                    h.b().a(3000, new e<Boolean>() { // from class: com.mob.mcl.b.a.7
                        @Override // com.mob.tools.utils.e
                        public void a(Boolean bool) {
                            if (!bool.booleanValue()) {
                                com.mob.mcl.d.b.a().a("tp reg failed");
                            } else {
                                com.mob.mcl.c.b.a();
                                a.f13555b.set(false);
                            }
                        }
                    });
                } else {
                    f13554a.execute(new Runnable() { // from class: com.mob.mcl.b.a.8
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (h.b().c()) {
                                    return;
                                }
                                if (!h.b().d()) {
                                    h.b().f();
                                }
                                h.b().a(new e<Boolean>() { // from class: com.mob.mcl.b.a.8.1
                                    @Override // com.mob.tools.utils.e
                                    public void a(Boolean bool) {
                                        if (h.b().i) {
                                            return;
                                        }
                                        a.b(new e<Void>() { // from class: com.mob.mcl.b.a.8.1.1
                                            @Override // com.mob.tools.utils.e
                                            public void a(Void r1) {
                                            }
                                        });
                                    }
                                });
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            }
        }
    }

    public static void a(Context context, String str, String str2) {
        Context applicationContext;
        com.mob.mcl.d.b.a().a("mcl ini");
        if (context == null) {
            applicationContext = MobSDK.getContext();
        } else {
            applicationContext = context.getApplicationContext();
        }
        h.b().a(applicationContext, str, str2);
        com.mob.mcl.a.a.a().a(applicationContext, new C0506a());
        ab.a().a("use_config", false);
        b(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final e<Void> eVar) {
        if (!com.mob.mcl.a.a.a().b()) {
            com.mob.mcl.a.a.a().a(new e<Void>() { // from class: com.mob.mcl.b.a.9
                @Override // com.mob.tools.utils.e
                public void a(Void r2) {
                    e eVar2 = eVar;
                    if (eVar2 != null) {
                        eVar2.a(null);
                    }
                }
            });
        } else if (eVar != null) {
            eVar.a(null);
        }
    }

    public static long b() {
        h.b().g();
        return h.b().l;
    }

    private static void a(int i, final e<Boolean> eVar) {
        if (f13555b.getAndSet(true)) {
            if (eVar != null) {
                eVar.a(Boolean.FALSE);
                return;
            }
            return;
        }
        try {
            boolean zIsInMainProcess = DH.SyncMtd.isInMainProcess();
            com.mob.mcl.d.b.a().b("init tp, main p: " + zIsInMainProcess);
            if (zIsInMainProcess) {
                h.b().f();
                if (!h.b().g) {
                    f13555b.set(false);
                    h.b().a(TcpStatus.obtain(21).setDetailedMsg("global: " + h.b().g));
                    if (eVar != null) {
                        eVar.a(Boolean.FALSE);
                    }
                } else if (h.b().d()) {
                    h.b().a(i, new e<Boolean>() { // from class: com.mob.mcl.b.a.5
                        @Override // com.mob.tools.utils.e
                        public void a(Boolean bool) {
                            if (!bool.booleanValue()) {
                                com.mob.mcl.d.b.a().a("tp reg failed");
                                a.b(new e<Void>() { // from class: com.mob.mcl.b.a.5.2
                                    @Override // com.mob.tools.utils.e
                                    public void a(Void r2) {
                                        a.f13555b.set(false);
                                        e eVar2 = eVar;
                                        if (eVar2 != null) {
                                            eVar2.a(Boolean.FALSE);
                                        }
                                    }
                                });
                                return;
                            }
                            com.mob.mcl.c.b.a();
                            if (!h.b().i) {
                                a.b(new e<Void>() { // from class: com.mob.mcl.b.a.5.1
                                    @Override // com.mob.tools.utils.e
                                    public void a(Void r2) {
                                        a.f13555b.set(false);
                                        e eVar2 = eVar;
                                        if (eVar2 != null) {
                                            eVar2.a(Boolean.TRUE);
                                        }
                                    }
                                });
                                return;
                            }
                            a.f13555b.set(false);
                            e eVar2 = eVar;
                            if (eVar2 != null) {
                                eVar2.a(Boolean.TRUE);
                            }
                        }
                    });
                } else {
                    h.b().a(TcpStatus.obtain(21).setDetailedMsg("unavailable(global: " + h.b().g + ", connect: " + h.b().h + ")"));
                    com.mob.mcl.d.b.a().a("tp reg avail false");
                }
                return;
            }
            h.b().a(TcpStatus.obtain(21).setDetailedMsg("sub process"));
            b(new e<Void>() { // from class: com.mob.mcl.b.a.6
                @Override // com.mob.tools.utils.e
                public void a(Void r2) {
                    a.f13555b.set(false);
                    e eVar2 = eVar;
                    if (eVar2 != null) {
                        eVar2.a(Boolean.FALSE);
                    }
                }
            });
        } finally {
            try {
            } finally {
            }
        }
    }

    public static String a(boolean z, String str, HashMap<String, Object> map, HashMap<String, String> map2, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        CopyOnWriteArraySet<String> copyOnWriteArraySet;
        if (!z && (copyOnWriteArraySet = d) != null) {
            Iterator<String> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next())) {
                    String strHttpGetNew = f13556c.httpGetNew(str, map, map2, networkTimeOut);
                    com.mob.mcl.d.b.a().a("mcl htp");
                    return strHttpGetNew;
                }
            }
        }
        if (map != null) {
            String strA = a(map);
            if (strA.length() > 0) {
                str = str + "?" + strA;
            }
            map = null;
        }
        if (h.b().e()) {
            if (!h.b().c()) {
                d();
            }
            if (h.b().c()) {
                HashMap<String, Object> mapA = h.b().a(1004, networkTimeOut.readTimout, a("GET", str, map2, null));
                if (mapA != null) {
                    com.mob.mcl.d.b.a().a("mcl tp");
                    return HashonHelper.fromHashMap(mapA);
                }
                if (!z) {
                    String strHttpGetNew2 = f13556c.httpGetNew(str, map, map2, networkTimeOut);
                    com.mob.mcl.d.b.a().a("mcl htp");
                    return strHttpGetNew2;
                }
            }
        }
        if (z) {
            return null;
        }
        if (h.b().e()) {
            if (!com.mob.mcl.a.a.a().b()) {
                b(5, 0);
            }
            return a(str, map2, networkTimeOut);
        }
        return f13556c.httpGetNew(str, null, map2, networkTimeOut);
    }

    public static void a(boolean z, String str, HashMap<String, String> map, StringPart stringPart, int i, HttpResponseCallback httpResponseCallback, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        CopyOnWriteArraySet<String> copyOnWriteArraySet;
        if (!z && (copyOnWriteArraySet = d) != null && !copyOnWriteArraySet.isEmpty()) {
            Iterator<String> it = d.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next())) {
                    f13556c.rawPost(str, map, stringPart, i, httpResponseCallback, networkTimeOut);
                    return;
                }
            }
        }
        if (h.b().e()) {
            if (!h.b().c()) {
                d();
            }
            if (h.b().c()) {
                HashMap<String, Object> mapA = h.b().a(1004, networkTimeOut.readTimout, a("POST", str, map, stringPart));
                if (mapA != null) {
                    httpResponseCallback.onResponse(com.mob.mcl.a.a(new b(mapA)));
                    return;
                } else if (!z) {
                    f13556c.rawPost(str, map, stringPart, i, httpResponseCallback, networkTimeOut);
                    return;
                }
            }
        }
        if (z) {
            httpResponseCallback.onResponse(null);
        } else {
            if (h.b().e()) {
                if (!com.mob.mcl.a.a.a().b()) {
                    b(5, 0);
                }
                a(str, map, stringPart, i, httpResponseCallback, networkTimeOut);
                return;
            }
            f13556c.rawPost(str, map, stringPart, i, httpResponseCallback, networkTimeOut);
        }
    }

    public static void a(boolean z, String str, HashMap<String, String> map, byte[] bArr, int i, HttpResponseCallback httpResponseCallback, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        CopyOnWriteArraySet<String> copyOnWriteArraySet;
        if (!z && (copyOnWriteArraySet = d) != null && !copyOnWriteArraySet.isEmpty()) {
            Iterator<String> it = d.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next())) {
                    a(str, map, bArr, i, httpResponseCallback, networkTimeOut);
                    return;
                }
            }
        }
        if (h.b().e()) {
            if (!h.b().c()) {
                d();
            }
            if (h.b().c()) {
                HashMap<String, Object> mapA = h.b().a(1004, networkTimeOut.readTimout, a("POST", str, map, new StringPart().append(Base64.encodeToString(bArr, 2))));
                if (mapA != null) {
                    httpResponseCallback.onResponse(com.mob.mcl.a.a(new b(mapA)));
                    return;
                } else if (!z) {
                    a(str, map, bArr, i, httpResponseCallback, networkTimeOut);
                    return;
                }
            }
        }
        if (z) {
            httpResponseCallback.onResponse(null);
            return;
        }
        if (h.b().e()) {
            if (!com.mob.mcl.a.a.a().b()) {
                b(5, 0);
            }
            String strA = com.mob.mcl.a.a.a().a("POST", str, map, new StringPart().append(Base64.encodeToString(bArr, 2)), i, networkTimeOut);
            if (!TextUtils.isEmpty(strA)) {
                httpResponseCallback.onResponse(com.mob.mcl.a.a(new b(HashonHelper.fromJson(strA), true)));
                return;
            } else {
                a(str, map, bArr, i, httpResponseCallback, networkTimeOut);
                return;
            }
        }
        a(str, map, bArr, i, httpResponseCallback, networkTimeOut);
    }

    private static void a(String str, HashMap<String, String> map, byte[] bArr, int i, HttpResponseCallback httpResponseCallback, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        if (map != null) {
            map.remove("Content-Length");
            map.remove("sign");
        }
        f13556c.httpPostWithBytes(str, bArr, map, i, httpResponseCallback, networkTimeOut);
    }

    private static String a(String str, String str2, HashMap<String, String> map, StringPart stringPart) {
        HashMap map2 = new HashMap();
        map2.put("type", str);
        map2.put("url", str2);
        HashMap map3 = new HashMap();
        if (map != null) {
            map3.putAll(map);
        }
        map2.put("headers", map3);
        if (stringPart != null) {
            map2.put(AgooConstants.MESSAGE_BODY, stringPart.toString());
        }
        return HashonHelper.fromHashMap(map2);
    }

    private static String a(String str, HashMap<String, String> map, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        String strA = com.mob.mcl.a.a.a().a("GET", str, map, null, 0, networkTimeOut);
        if (!TextUtils.isEmpty(strA)) {
            com.mob.mcl.d.b.a().a("mcl apc");
            return strA;
        }
        String strHttpGetNew = f13556c.httpGetNew(str, null, map, networkTimeOut);
        com.mob.mcl.d.b.a().a("mcl htp");
        return strHttpGetNew;
    }

    private static void a(String str, HashMap<String, String> map, StringPart stringPart, int i, HttpResponseCallback httpResponseCallback, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        String strA = com.mob.mcl.a.a.a().a("POST", str, map, stringPart, i, networkTimeOut);
        if (!TextUtils.isEmpty(strA)) {
            httpResponseCallback.onResponse(com.mob.mcl.a.a(new b(HashonHelper.fromJson(strA), true)));
        } else {
            f13556c.rawPost(str, map, stringPart, i, httpResponseCallback, networkTimeOut);
        }
    }

    private static String a(HashMap<String, Object> map) throws Throwable {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String strUrlEncode = Data.urlEncode(entry.getKey(), "utf-8");
            String strUrlEncode2 = entry.getValue() == null ? "" : Data.urlEncode(String.valueOf(entry.getValue()), "utf-8");
            if (sb.length() > 0) {
                sb.append('&');
            }
            sb.append(strUrlEncode);
            sb.append('=');
            sb.append(strUrlEncode2);
        }
        return sb.toString();
    }

    public static String a() {
        h.b().g();
        return h.b().k;
    }

    public static void a(OnIdChangeListener onIdChangeListener) {
        h.b().a(onIdChangeListener);
        h.b().g();
    }

    public static void a(String str, long j, final e<Boolean> eVar) {
        h.b().a(str, j);
        try {
            if (h.b().d()) {
                if (!h.b().c()) {
                    a(3000, new e<Boolean>() { // from class: com.mob.mcl.b.a.10
                        @Override // com.mob.tools.utils.e
                        public void a(Boolean bool) {
                            h.b().b(new e<Boolean>() { // from class: com.mob.mcl.b.a.10.1
                                @Override // com.mob.tools.utils.e
                                public void a(Boolean bool2) {
                                    e eVar2 = eVar;
                                    if (eVar2 != null) {
                                        eVar2.a(bool2);
                                    }
                                }
                            });
                        }
                    });
                } else {
                    h.b().b(new e<Boolean>() { // from class: com.mob.mcl.b.a.2
                        @Override // com.mob.tools.utils.e
                        public void a(Boolean bool) {
                            e eVar2 = eVar;
                            if (eVar2 != null) {
                                eVar2.a(bool);
                            }
                        }
                    });
                }
            } else if (eVar != null) {
                eVar.a(Boolean.FALSE);
            }
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
            if (eVar != null) {
                eVar.a(Boolean.FALSE);
            }
        }
    }

    public static void a(MobMCL.ELPMessageListener eLPMessageListener) {
        h.b().a(eLPMessageListener);
    }

    public static void a(int i, BusinessMessageListener businessMessageListener) {
        h.b().a(i, businessMessageListener);
    }
}
