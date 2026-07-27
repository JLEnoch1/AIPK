package com.netease.nimlib.ipc.cp.c;

import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import android.util.SparseArray;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.ipc.NIMContentProvider;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f15241a = {"value"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static UriMatcher f15242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SparseArray<String> f15243c;

    /* JADX INFO: renamed from: com.netease.nimlib.ipc.cp.c.a$a, reason: collision with other inner class name */
    public static class C0549a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f15244a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f15245b;

        public C0549a(String str, String str2) {
            this.f15244a = str;
            this.f15245b = str2;
        }

        public String a() {
            return this.f15244a;
        }

        public String b() {
            return this.f15245b;
        }

        public String toString() {
            return "KeyInfo{name='" + this.f15244a + "', key='" + this.f15245b + "'}";
        }
    }

    private static void a(Context context) {
        f15242b = new UriMatcher(-1);
        f15243c = new SparseArray<>();
        a(context.getPackageName() + ".ipc.provider.preference");
        String str = context.getPackageName() + NIMContentProvider.a();
        a(str);
        b(str);
    }

    private static void b(String str) {
        f15243c.put(1, "content://" + str + "/string/");
        f15243c.put(2, "content://" + str + "/boolean/");
        f15243c.put(3, "content://" + str + "/integer/");
        f15243c.put(4, "content://" + str + "/long/");
        f15243c.put(5, "content://" + str + "/float/");
        f15243c.put(6, "content://" + str + "/void/");
    }

    private static void a(String str) {
        f15242b.addURI(str, "string/*/*", 1);
        f15242b.addURI(str, "boolean/*/*", 2);
        f15242b.addURI(str, "integer/*/*", 3);
        f15242b.addURI(str, "long/*/*", 4);
        f15242b.addURI(str, "float/*/*", 5);
        f15242b.addURI(str, "void/*/*", 6);
    }

    public static Uri a(Context context, String str, String str2, int i) {
        if (f15242b == null || f15243c == null) {
            if (context == null) {
                return null;
            }
            a(context);
        }
        return Uri.parse(f15243c.get(i) + str + HXBridgeUtil.SPLIT_MARK + str2);
    }

    public static int a(Context context, Uri uri) {
        if (f15242b == null || f15243c == null) {
            if (context == null) {
                return 0;
            }
            a(context);
        }
        return f15242b.match(uri);
    }
}
