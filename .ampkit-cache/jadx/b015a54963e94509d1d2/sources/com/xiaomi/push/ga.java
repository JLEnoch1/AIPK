package com.xiaomi.push;

import android.os.Bundle;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ga extends gc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f19507a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Map<String, String> f566a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f19508a = new a("get");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f19509b = new a("set");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f19510c = new a("result");
        public static final a d = new a("error");
        public static final a e = new a("command");

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f567a;

        private a(String str) {
            this.f567a = str;
        }

        public static a a(String str) {
            if (str == null) {
                return null;
            }
            String lowerCase = str.toLowerCase();
            a aVar = f19508a;
            if (aVar.toString().equals(lowerCase)) {
                return aVar;
            }
            a aVar2 = f19509b;
            if (aVar2.toString().equals(lowerCase)) {
                return aVar2;
            }
            a aVar3 = d;
            if (aVar3.toString().equals(lowerCase)) {
                return aVar3;
            }
            a aVar4 = f19510c;
            if (aVar4.toString().equals(lowerCase)) {
                return aVar4;
            }
            a aVar5 = e;
            if (aVar5.toString().equals(lowerCase)) {
                return aVar5;
            }
            return null;
        }

        public String toString() {
            return this.f567a;
        }
    }

    public ga() {
        this.f19507a = a.f19508a;
        this.f566a = new HashMap();
    }

    public ga(Bundle bundle) {
        super(bundle);
        this.f19507a = a.f19508a;
        this.f566a = new HashMap();
        if (bundle.containsKey("ext_iq_type")) {
            this.f19507a = a.a(bundle.getString("ext_iq_type"));
        }
    }

    @Override // com.xiaomi.push.gc
    public Bundle a() {
        Bundle bundleA = super.a();
        a aVar = this.f19507a;
        if (aVar != null) {
            bundleA.putString("ext_iq_type", aVar.toString());
        }
        return bundleA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public a m480a() {
        return this.f19507a;
    }

    @Override // com.xiaomi.push.gc
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String mo481a() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("<iq ");
        if (j() != null) {
            sb.append("id=\"" + j() + "\" ");
        }
        if (l() != null) {
            sb.append("to=\"");
            sb.append(gn.a(l()));
            sb.append("\" ");
        }
        if (m() != null) {
            sb.append("from=\"");
            sb.append(gn.a(m()));
            sb.append("\" ");
        }
        if (k() != null) {
            sb.append("chid=\"");
            sb.append(gn.a(k()));
            sb.append("\" ");
        }
        for (Map.Entry<String, String> entry : this.f566a.entrySet()) {
            sb.append(gn.a(entry.getKey()));
            sb.append("=\"");
            sb.append(gn.a(entry.getValue()));
            sb.append("\" ");
        }
        if (this.f19507a == null) {
            str = "type=\"get\">";
        } else {
            sb.append("type=\"");
            sb.append(m480a());
            str = "\">";
        }
        sb.append(str);
        String strB = b();
        if (strB != null) {
            sb.append(strB);
        }
        sb.append(o());
        gg ggVarM482a = m482a();
        if (ggVarM482a != null) {
            sb.append(ggVarM482a.m485a());
        }
        sb.append("</iq>");
        return sb.toString();
    }

    public void a(a aVar) {
        if (aVar == null) {
            aVar = a.f19508a;
        }
        this.f19507a = aVar;
    }

    public synchronized void a(Map<String, String> map) {
        this.f566a.putAll(map);
    }

    public String b() {
        return null;
    }
}
