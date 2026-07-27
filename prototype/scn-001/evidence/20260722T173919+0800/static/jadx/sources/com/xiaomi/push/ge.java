package com.xiaomi.push;

import android.os.Bundle;

/* JADX INFO: loaded from: classes5.dex */
public class ge extends gc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19517a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f574a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private b f575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19518b;

    public enum a {
        chat,
        available,
        away,
        xa,
        dnd
    }

    public enum b {
        available,
        unavailable,
        subscribe,
        subscribed,
        unsubscribe,
        unsubscribed,
        error,
        probe
    }

    public ge(Bundle bundle) {
        super(bundle);
        this.f575a = b.available;
        this.f19518b = null;
        this.f19517a = Integer.MIN_VALUE;
        this.f574a = null;
        if (bundle.containsKey("ext_pres_type")) {
            this.f575a = b.valueOf(bundle.getString("ext_pres_type"));
        }
        if (bundle.containsKey("ext_pres_status")) {
            this.f19518b = bundle.getString("ext_pres_status");
        }
        if (bundle.containsKey("ext_pres_prio")) {
            this.f19517a = bundle.getInt("ext_pres_prio");
        }
        if (bundle.containsKey("ext_pres_mode")) {
            this.f574a = a.valueOf(bundle.getString("ext_pres_mode"));
        }
    }

    public ge(b bVar) {
        this.f575a = b.available;
        this.f19518b = null;
        this.f19517a = Integer.MIN_VALUE;
        this.f574a = null;
        a(bVar);
    }

    @Override // com.xiaomi.push.gc
    public Bundle a() {
        Bundle bundleA = super.a();
        b bVar = this.f575a;
        if (bVar != null) {
            bundleA.putString("ext_pres_type", bVar.toString());
        }
        String str = this.f19518b;
        if (str != null) {
            bundleA.putString("ext_pres_status", str);
        }
        int i = this.f19517a;
        if (i != Integer.MIN_VALUE) {
            bundleA.putInt("ext_pres_prio", i);
        }
        a aVar = this.f574a;
        if (aVar != null && aVar != a.available) {
            bundleA.putString("ext_pres_mode", aVar.toString());
        }
        return bundleA;
    }

    @Override // com.xiaomi.push.gc
    /* JADX INFO: renamed from: a */
    public String mo481a() {
        StringBuilder sb = new StringBuilder();
        sb.append("<presence");
        if (p() != null) {
            sb.append(" xmlns=\"");
            sb.append(p());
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
        if (this.f575a != null) {
            sb.append(" type=\"");
            sb.append(this.f575a);
            sb.append("\"");
        }
        sb.append(">");
        if (this.f19518b != null) {
            sb.append("<status>");
            sb.append(gn.a(this.f19518b));
            sb.append("</status>");
        }
        if (this.f19517a != Integer.MIN_VALUE) {
            sb.append("<priority>");
            sb.append(this.f19517a);
            sb.append("</priority>");
        }
        a aVar = this.f574a;
        if (aVar != null && aVar != a.available) {
            sb.append("<show>");
            sb.append(this.f574a);
            sb.append("</show>");
        }
        sb.append(o());
        gg ggVarM482a = m482a();
        if (ggVarM482a != null) {
            sb.append(ggVarM482a.m485a());
        }
        sb.append("</presence>");
        return sb.toString();
    }

    public void a(int i) {
        if (i >= -128 && i <= 128) {
            this.f19517a = i;
            return;
        }
        throw new IllegalArgumentException("Priority value " + i + " is not valid. Valid range is -128 through 128.");
    }

    public void a(a aVar) {
        this.f574a = aVar;
    }

    public void a(b bVar) {
        if (bVar == null) {
            throw new NullPointerException("Type cannot be null");
        }
        this.f575a = bVar;
    }

    public void a(String str) {
        this.f19518b = str;
    }
}
