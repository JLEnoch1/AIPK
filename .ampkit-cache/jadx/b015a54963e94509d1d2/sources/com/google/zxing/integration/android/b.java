package com.google.zxing.integration.android;

import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f11839c;
    private final Integer d;
    private final String e;
    private final String f;
    private final Intent g;

    b(Intent intent) {
        this(null, null, null, null, null, null, intent);
    }

    public String a() {
        return this.f;
    }

    public String b() {
        return this.f11837a;
    }

    public String toString() {
        byte[] bArr = this.f11839c;
        return "Format: " + this.f11838b + "\nContents: " + this.f11837a + "\nRaw bytes: (" + (bArr == null ? 0 : bArr.length) + " bytes)\nOrientation: " + this.d + "\nEC level: " + this.e + "\nBarcode image: " + this.f + "\nOriginal intent: " + this.g + '\n';
    }

    b(String str, String str2, byte[] bArr, Integer num, String str3, String str4, Intent intent) {
        this.f11837a = str;
        this.f11838b = str2;
        this.f11839c = bArr;
        this.d = num;
        this.e = str3;
        this.f = str4;
        this.g = intent;
    }
}
