package io.sentry;

import androidx.webkit.internal.AssetHelper;
import defpackage.aa4;
import defpackage.pr1;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f22368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final pr1 f22369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22370c;
    private final String d;
    private final String e;
    private final boolean f;
    private String g;

    public a(byte[] bArr, String str, String str2, boolean z) {
        this(bArr, str, str2, "event.attachment", z);
    }

    public static a a(byte[] bArr) {
        return new a(bArr, "screenshot.png", "image/png", false);
    }

    public static a b(byte[] bArr) {
        return new a(bArr, "thread-dump.txt", AssetHelper.DEFAULT_MIME_TYPE, false);
    }

    public static a c(aa4 aa4Var) {
        return new a((pr1) aa4Var, "view-hierarchy.json", "application/json", "event.view_hierarchy", false);
    }

    public String d() {
        return this.g;
    }

    public byte[] e() {
        return this.f22368a;
    }

    public String f() {
        return this.e;
    }

    public String g() {
        return this.d;
    }

    public String h() {
        return this.f22370c;
    }

    public pr1 i() {
        return this.f22369b;
    }

    boolean j() {
        return this.f;
    }

    public a(byte[] bArr, String str, String str2, String str3, boolean z) {
        this.f22368a = bArr;
        this.f22369b = null;
        this.d = str;
        this.e = str2;
        this.g = str3;
        this.f = z;
    }

    public a(pr1 pr1Var, String str, String str2, String str3, boolean z) {
        this.f22368a = null;
        this.f22369b = pr1Var;
        this.d = str;
        this.e = str2;
        this.g = str3;
        this.f = z;
    }
}
