package com.huawei.secure.android.common.util;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Character f12738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Character f12739c;
    private int d = 0;
    private int e = 0;

    public a(String str) {
        this.f12737a = str;
    }

    public static boolean c(Character ch) {
        char cCharValue;
        return ch != null && (cCharValue = ch.charValue()) >= '0' && cCharValue <= '7';
    }

    public void a(Character ch) {
        this.f12738b = ch;
    }

    public int b() {
        return this.d;
    }

    public Character d() {
        Character ch = this.f12738b;
        if (ch != null) {
            this.f12738b = null;
            return ch;
        }
        String str = this.f12737a;
        if (str == null || str.length() == 0 || this.d >= this.f12737a.length()) {
            return null;
        }
        String str2 = this.f12737a;
        int i = this.d;
        this.d = i + 1;
        return Character.valueOf(str2.charAt(i));
    }

    public Character e() {
        Character chD = d();
        if (chD != null && b(chD)) {
            return chD;
        }
        return null;
    }

    public Character f() {
        Character chD = d();
        if (chD != null && c(chD)) {
            return chD;
        }
        return null;
    }

    public Character g() {
        Character ch = this.f12738b;
        if (ch != null) {
            return ch;
        }
        String str = this.f12737a;
        if (str == null || str.length() == 0 || this.d >= this.f12737a.length()) {
            return null;
        }
        return Character.valueOf(this.f12737a.charAt(this.d));
    }

    protected String h() {
        String strSubstring = this.f12737a.substring(this.d);
        if (this.f12738b == null) {
            return strSubstring;
        }
        return this.f12738b + strSubstring;
    }

    public void i() {
        this.f12738b = this.f12739c;
        this.d = this.e;
    }

    public static boolean b(Character ch) {
        if (ch == null) {
            return false;
        }
        char cCharValue = ch.charValue();
        return (cCharValue >= '0' && cCharValue <= '9') || (cCharValue >= 'a' && cCharValue <= 'f') || (cCharValue >= 'A' && cCharValue <= 'F');
    }

    public boolean a() {
        if (this.f12738b != null) {
            return true;
        }
        String str = this.f12737a;
        return (str == null || str.length() == 0 || this.d >= this.f12737a.length()) ? false : true;
    }

    public void c() {
        this.f12739c = this.f12738b;
        this.e = this.d;
    }

    public boolean a(char c2) {
        Character ch = this.f12738b;
        if (ch != null && ch.charValue() == c2) {
            return true;
        }
        String str = this.f12737a;
        return str != null && str.length() != 0 && this.d < this.f12737a.length() && this.f12737a.charAt(this.d) == c2;
    }
}
