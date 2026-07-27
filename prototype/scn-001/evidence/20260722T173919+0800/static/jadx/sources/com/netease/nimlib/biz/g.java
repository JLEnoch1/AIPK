package com.netease.nimlib.biz;

import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.biz.e.a;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<String, a> f14834a = new ConcurrentHashMap<>();

    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f14835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f14836b;

        a(long j, long j2) {
            this.f14835a = j;
            this.f14836b = j2;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f14838a = new g();
    }

    public interface c {
        void a(a.C0543a c0543a);
    }

    private String a(com.netease.nimlib.push.packet.a aVar, String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append((int) aVar.j());
        sb.append(HXBridgeUtil.UNDERLINE_STR);
        sb.append((int) aVar.k());
        if (TextUtils.isEmpty(str)) {
            str2 = "";
        } else {
            str2 = HXBridgeUtil.UNDERLINE_STR + str;
        }
        sb.append(str2);
        return sb.toString();
    }

    private String b(byte b2, byte b3, String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append((int) b2);
        sb.append(HXBridgeUtil.UNDERLINE_STR);
        sb.append((int) b3);
        if (TextUtils.isEmpty(str)) {
            str2 = "";
        } else {
            str2 = HXBridgeUtil.UNDERLINE_STR + str;
        }
        sb.append(str2);
        return sb.toString();
    }

    private String a(com.netease.nimlib.biz.d.a aVar, String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append((int) aVar.b());
        sb.append(HXBridgeUtil.UNDERLINE_STR);
        sb.append((int) aVar.c());
        if (TextUtils.isEmpty(str)) {
            str2 = "";
        } else {
            str2 = HXBridgeUtil.UNDERLINE_STR + str;
        }
        sb.append(str2);
        return sb.toString();
    }

    public static g b() {
        return b.f14838a;
    }

    public void a(a.C0543a c0543a, String str) {
        if (c0543a.f14604a.m() != 416 || c0543a.f14605b == null) {
            return;
        }
        String strA = a(c0543a.f14604a, str);
        long jH = c0543a.f14605b.h() * 1000;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f14834a.put(strA, new a(jH, jCurrentTimeMillis));
        com.netease.nimlib.log.c.b.a.d("PFC", "add protocol frequency control, key=" + strA + ", limit time=" + jH + ", startTime=" + jCurrentTimeMillis);
    }

    public void a(a.C0543a c0543a) {
        a(c0543a, (String) null);
    }

    public void a(byte b2, byte b3, String str) {
        a(b2, b3, 300L, str);
    }

    public void a(byte b2, byte b3, long j, String str) {
        if (b2 > 0 && b3 > 0 && j > 0) {
            String strB = b(b2, b3, str);
            if (this.f14834a.containsKey(strB)) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f14834a.put(strB, new a(j, jCurrentTimeMillis));
            com.netease.nimlib.log.c.b.a.d("PFC", "set frequency control, key=" + strB + ", limit time=" + j + ", startTime=" + jCurrentTimeMillis);
        }
    }

    public boolean a(com.netease.nimlib.biz.d.a aVar, String str, c cVar) {
        String strA = a(aVar, str);
        boolean z = true;
        if (this.f14834a.containsKey(strA)) {
            a aVar2 = this.f14834a.get(strA);
            long jCurrentTimeMillis = aVar2.f14835a - (System.currentTimeMillis() - aVar2.f14836b);
            if (jCurrentTimeMillis < 0) {
                this.f14834a.remove(strA);
                com.netease.nimlib.log.c.b.a.d("PFC", "remove protocol frequency control, key=" + strA);
                return true;
            }
            a.C0543a c0543aA = a.C0543a.a(aVar.i(), 416);
            z = false;
            if (cVar != null) {
                cVar.a(c0543aA);
            } else {
                i.a().a(c0543aA, false);
            }
            com.netease.nimlib.log.c.b.a.d("PFC", "do protocol frequency control, key=" + strA + ", remain limit time=" + jCurrentTimeMillis);
        }
        return z;
    }

    public boolean a(com.netease.nimlib.biz.d.a aVar) {
        return a(aVar, (String) null, (c) null);
    }

    public void a() {
        this.f14834a.clear();
    }
}
