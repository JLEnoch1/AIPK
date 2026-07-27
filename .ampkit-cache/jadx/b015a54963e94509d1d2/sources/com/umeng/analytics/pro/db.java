package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes5.dex */
public class db extends di {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f18403a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f18404b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f18405c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final int f = 5;
    public static final int g = 6;
    public static final int h = 7;
    private static final eg j = new eg("TApplicationException");
    private static final dw k = new dw("message", (byte) 11, 1);
    private static final dw l = new dw("type", (byte) 8, 2);
    private static final long m = 1;
    protected int i;

    public db() {
        this.i = 0;
    }

    public int a() {
        return this.i;
    }

    public void b(eb ebVar) throws di {
        ebVar.a(j);
        if (getMessage() != null) {
            ebVar.a(k);
            ebVar.a(getMessage());
            ebVar.c();
        }
        ebVar.a(l);
        ebVar.a(this.i);
        ebVar.c();
        ebVar.d();
        ebVar.b();
    }

    public static db a(eb ebVar) throws di {
        ebVar.j();
        String strZ = null;
        int iW = 0;
        while (true) {
            dw dwVarL = ebVar.l();
            byte b2 = dwVarL.f18445b;
            if (b2 == 0) {
                ebVar.k();
                return new db(iW, strZ);
            }
            short s = dwVarL.f18446c;
            if (s != 1) {
                if (s != 2) {
                    ee.a(ebVar, b2);
                } else if (b2 == 8) {
                    iW = ebVar.w();
                } else {
                    ee.a(ebVar, b2);
                }
            } else if (b2 == 11) {
                strZ = ebVar.z();
            } else {
                ee.a(ebVar, b2);
            }
            ebVar.m();
        }
    }

    public db(int i) {
        this.i = i;
    }

    public db(int i, String str) {
        super(str);
        this.i = i;
    }

    public db(String str) {
        super(str);
        this.i = 0;
    }
}
