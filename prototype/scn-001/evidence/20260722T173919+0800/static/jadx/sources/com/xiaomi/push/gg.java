package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class gg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19526a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f578a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<fz> f579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f19528c;
    private String d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f19529a = new a("internal-server-error");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f19530b = new a("forbidden");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f19531c = new a("bad-request");
        public static final a d = new a("conflict");
        public static final a e = new a("feature-not-implemented");
        public static final a f = new a("gone");
        public static final a g = new a("item-not-found");
        public static final a h = new a("jid-malformed");
        public static final a i = new a("not-acceptable");
        public static final a j = new a("not-allowed");
        public static final a k = new a("not-authorized");
        public static final a l = new a("payment-required");
        public static final a m = new a("recipient-unavailable");
        public static final a n = new a("redirect");
        public static final a o = new a("registration-required");
        public static final a p = new a("remote-server-error");
        public static final a q = new a("remote-server-not-found");
        public static final a r = new a("remote-server-timeout");
        public static final a s = new a("resource-constraint");
        public static final a t = new a("service-unavailable");
        public static final a u = new a("subscription-required");
        public static final a v = new a("undefined-condition");
        public static final a w = new a("unexpected-request");
        public static final a x = new a("request-timeout");

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f580a;

        public a(String str) {
            this.f580a = str;
        }

        public String toString() {
            return this.f580a;
        }
    }

    public gg(int i, String str, String str2, String str3, String str4, List<fz> list) {
        this.f19526a = i;
        this.f578a = str;
        this.f19528c = str2;
        this.f19527b = str3;
        this.d = str4;
        this.f579a = list;
    }

    public gg(Bundle bundle) {
        this.f579a = null;
        this.f19526a = bundle.getInt("ext_err_code");
        if (bundle.containsKey("ext_err_type")) {
            this.f578a = bundle.getString("ext_err_type");
        }
        this.f19527b = bundle.getString("ext_err_cond");
        this.f19528c = bundle.getString("ext_err_reason");
        this.d = bundle.getString("ext_err_msg");
        Parcelable[] parcelableArray = bundle.getParcelableArray("ext_exts");
        if (parcelableArray != null) {
            this.f579a = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                fz fzVarA = fz.a((Bundle) parcelable);
                if (fzVarA != null) {
                    this.f579a.add(fzVarA);
                }
            }
        }
    }

    public gg(a aVar) {
        this.f579a = null;
        a(aVar);
        this.d = null;
    }

    private void a(a aVar) {
        this.f19527b = aVar.f580a;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        String str = this.f578a;
        if (str != null) {
            bundle.putString("ext_err_type", str);
        }
        bundle.putInt("ext_err_code", this.f19526a);
        String str2 = this.f19528c;
        if (str2 != null) {
            bundle.putString("ext_err_reason", str2);
        }
        String str3 = this.f19527b;
        if (str3 != null) {
            bundle.putString("ext_err_cond", str3);
        }
        String str4 = this.d;
        if (str4 != null) {
            bundle.putString("ext_err_msg", str4);
        }
        List<fz> list = this.f579a;
        if (list != null) {
            Bundle[] bundleArr = new Bundle[list.size()];
            Iterator<fz> it = this.f579a.iterator();
            int i = 0;
            while (it.hasNext()) {
                Bundle bundleA = it.next().a();
                if (bundleA != null) {
                    bundleArr[i] = bundleA;
                    i++;
                }
            }
            bundle.putParcelableArray("ext_exts", bundleArr);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m485a() {
        StringBuilder sb = new StringBuilder();
        sb.append("<error code=\"");
        sb.append(this.f19526a);
        sb.append("\"");
        if (this.f578a != null) {
            sb.append(" type=\"");
            sb.append(this.f578a);
            sb.append("\"");
        }
        if (this.f19528c != null) {
            sb.append(" reason=\"");
            sb.append(this.f19528c);
            sb.append("\"");
        }
        sb.append(">");
        if (this.f19527b != null) {
            sb.append("<");
            sb.append(this.f19527b);
            sb.append(" xmlns=\"urn:ietf:params:xml:ns:xmpp-stanzas\"/>");
        }
        if (this.d != null) {
            sb.append("<text xml:lang=\"en\" xmlns=\"urn:ietf:params:xml:ns:xmpp-stanzas\">");
            sb.append(this.d);
            sb.append("</text>");
        }
        Iterator<fz> it = m486a().iterator();
        while (it.hasNext()) {
            sb.append(it.next().d());
        }
        sb.append("</error>");
        return sb.toString();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized List<fz> m486a() {
        List<fz> list = this.f579a;
        if (list == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(list);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.f19527b;
        if (str != null) {
            sb.append(str);
        }
        sb.append("(");
        sb.append(this.f19526a);
        sb.append(")");
        if (this.d != null) {
            sb.append(" ");
            sb.append(this.d);
        }
        return sb.toString();
    }
}
