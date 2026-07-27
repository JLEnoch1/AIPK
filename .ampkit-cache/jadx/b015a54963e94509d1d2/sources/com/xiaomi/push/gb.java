package com.xiaomi.push;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public class gb extends gc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f19511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19512b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private boolean f568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f19513c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;

    public gb() {
        this.f19512b = null;
        this.f19513c = null;
        this.f19511a = false;
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.f568b = false;
    }

    public gb(Bundle bundle) {
        super(bundle);
        this.f19512b = null;
        this.f19513c = null;
        this.f19511a = false;
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.f568b = false;
        this.f19512b = bundle.getString("ext_msg_type");
        this.d = bundle.getString("ext_msg_lang");
        this.f19513c = bundle.getString("ext_msg_thread");
        this.e = bundle.getString("ext_msg_sub");
        this.f = bundle.getString("ext_msg_body");
        this.g = bundle.getString("ext_body_encode");
        this.h = bundle.getString("ext_msg_appid");
        this.f19511a = bundle.getBoolean("ext_msg_trans", false);
        this.f568b = bundle.getBoolean("ext_msg_encrypt", false);
        this.i = bundle.getString("ext_msg_seq");
        this.j = bundle.getString("ext_msg_mseq");
        this.k = bundle.getString("ext_msg_fseq");
        this.l = bundle.getString("ext_msg_status");
    }

    @Override // com.xiaomi.push.gc
    public Bundle a() {
        Bundle bundleA = super.a();
        if (!TextUtils.isEmpty(this.f19512b)) {
            bundleA.putString("ext_msg_type", this.f19512b);
        }
        String str = this.d;
        if (str != null) {
            bundleA.putString("ext_msg_lang", str);
        }
        String str2 = this.e;
        if (str2 != null) {
            bundleA.putString("ext_msg_sub", str2);
        }
        String str3 = this.f;
        if (str3 != null) {
            bundleA.putString("ext_msg_body", str3);
        }
        if (!TextUtils.isEmpty(this.g)) {
            bundleA.putString("ext_body_encode", this.g);
        }
        String str4 = this.f19513c;
        if (str4 != null) {
            bundleA.putString("ext_msg_thread", str4);
        }
        String str5 = this.h;
        if (str5 != null) {
            bundleA.putString("ext_msg_appid", str5);
        }
        if (this.f19511a) {
            bundleA.putBoolean("ext_msg_trans", true);
        }
        if (!TextUtils.isEmpty(this.i)) {
            bundleA.putString("ext_msg_seq", this.i);
        }
        if (!TextUtils.isEmpty(this.j)) {
            bundleA.putString("ext_msg_mseq", this.j);
        }
        if (!TextUtils.isEmpty(this.k)) {
            bundleA.putString("ext_msg_fseq", this.k);
        }
        if (this.f568b) {
            bundleA.putBoolean("ext_msg_encrypt", true);
        }
        if (!TextUtils.isEmpty(this.l)) {
            bundleA.putString("ext_msg_status", this.l);
        }
        return bundleA;
    }

    @Override // com.xiaomi.push.gc
    /* JADX INFO: renamed from: a */
    public String mo481a() {
        gg ggVarM482a;
        StringBuilder sb = new StringBuilder();
        sb.append("<message");
        if (p() != null) {
            sb.append(" xmlns=\"");
            sb.append(p());
            sb.append("\"");
        }
        if (this.d != null) {
            sb.append(" xml:lang=\"");
            sb.append(h());
            sb.append("\"");
        }
        if (j() != null) {
            sb.append(" id=\"");
            sb.append(j());
            sb.append("\"");
        }
        if (l() != null) {
            sb.append(" to=\"");
            sb.append(gn.a(l()));
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(d())) {
            sb.append(" seq=\"");
            sb.append(d());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(e())) {
            sb.append(" mseq=\"");
            sb.append(e());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(f())) {
            sb.append(" fseq=\"");
            sb.append(f());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(g())) {
            sb.append(" status=\"");
            sb.append(g());
            sb.append("\"");
        }
        if (m() != null) {
            sb.append(" from=\"");
            sb.append(gn.a(m()));
            sb.append("\"");
        }
        if (k() != null) {
            sb.append(" chid=\"");
            sb.append(gn.a(k()));
            sb.append("\"");
        }
        if (this.f19511a) {
            sb.append(" transient=\"true\"");
        }
        if (!TextUtils.isEmpty(this.h)) {
            sb.append(" appid=\"");
            sb.append(c());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(this.f19512b)) {
            sb.append(" type=\"");
            sb.append(this.f19512b);
            sb.append("\"");
        }
        if (this.f568b) {
            sb.append(" s=\"1\"");
        }
        sb.append(">");
        if (this.e != null) {
            sb.append("<subject>");
            sb.append(gn.a(this.e));
            sb.append("</subject>");
        }
        if (this.f != null) {
            sb.append("<body");
            if (!TextUtils.isEmpty(this.g)) {
                sb.append(" encode=\"");
                sb.append(this.g);
                sb.append("\"");
            }
            sb.append(">");
            sb.append(gn.a(this.f));
            sb.append("</body>");
        }
        if (this.f19513c != null) {
            sb.append("<thread>");
            sb.append(this.f19513c);
            sb.append("</thread>");
        }
        if ("error".equalsIgnoreCase(this.f19512b) && (ggVarM482a = m482a()) != null) {
            sb.append(ggVarM482a.m485a());
        }
        sb.append(o());
        sb.append("</message>");
        return sb.toString();
    }

    public void a(String str) {
        this.h = str;
    }

    public void a(String str, String str2) {
        this.f = str;
        this.g = str2;
    }

    public void a(boolean z) {
        this.f19511a = z;
    }

    public String b() {
        return this.f19512b;
    }

    public void b(String str) {
        this.i = str;
    }

    public void b(boolean z) {
        this.f568b = z;
    }

    public String c() {
        return this.h;
    }

    public void c(String str) {
        this.j = str;
    }

    public String d() {
        return this.i;
    }

    public void d(String str) {
        this.k = str;
    }

    public String e() {
        return this.j;
    }

    public void e(String str) {
        this.l = str;
    }

    @Override // com.xiaomi.push.gc
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        gb gbVar = (gb) obj;
        if (!super.equals(gbVar)) {
            return false;
        }
        String str = this.f;
        if (str == null ? gbVar.f != null : !str.equals(gbVar.f)) {
            return false;
        }
        String str2 = this.d;
        if (str2 == null ? gbVar.d != null : !str2.equals(gbVar.d)) {
            return false;
        }
        String str3 = this.e;
        if (str3 == null ? gbVar.e != null : !str3.equals(gbVar.e)) {
            return false;
        }
        String str4 = this.f19513c;
        if (str4 == null ? gbVar.f19513c == null : str4.equals(gbVar.f19513c)) {
            return this.f19512b == gbVar.f19512b;
        }
        return false;
    }

    public String f() {
        return this.k;
    }

    public void f(String str) {
        this.f19512b = str;
    }

    public String g() {
        return this.l;
    }

    public void g(String str) {
        this.e = str;
    }

    public String h() {
        return this.d;
    }

    public void h(String str) {
        this.f = str;
    }

    @Override // com.xiaomi.push.gc
    public int hashCode() {
        String str = this.f19512b;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f19513c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public void i(String str) {
        this.f19513c = str;
    }

    public void j(String str) {
        this.d = str;
    }
}
