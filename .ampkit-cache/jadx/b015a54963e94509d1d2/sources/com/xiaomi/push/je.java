package com.xiaomi.push;

/* JADX INFO: loaded from: classes5.dex */
public class je {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f19679a = Integer.MAX_VALUE;

    public static void a(jb jbVar, byte b2) {
        a(jbVar, b2, f19679a);
    }

    public static void a(jb jbVar, byte b2, int i) throws iv {
        if (i <= 0) {
            throw new iv("Maximum skip depth exceeded");
        }
        int i2 = 0;
        switch (b2) {
            case 2:
                jbVar.mo668a();
                return;
            case 3:
                jbVar.a();
                return;
            case 4:
                jbVar.mo655a();
                return;
            case 5:
            case 7:
            case 9:
            default:
                return;
            case 6:
                jbVar.mo665a();
                return;
            case 8:
                jbVar.mo656a();
                return;
            case 10:
                jbVar.mo657a();
                return;
            case 11:
                jbVar.mo664a();
                return;
            case 12:
                jbVar.mo662a();
                while (true) {
                    byte b3 = jbVar.mo658a().f19670a;
                    if (b3 == 0) {
                        jbVar.f();
                        return;
                    } else {
                        a(jbVar, b3, i - 1);
                        jbVar.g();
                    }
                }
                break;
            case 13:
                ja jaVarMo660a = jbVar.mo660a();
                while (i2 < jaVarMo660a.f957a) {
                    int i3 = i - 1;
                    a(jbVar, jaVarMo660a.f19675a, i3);
                    a(jbVar, jaVarMo660a.f19676b, i3);
                    i2++;
                }
                jbVar.h();
                return;
            case 14:
                jf jfVarMo661a = jbVar.mo661a();
                while (i2 < jfVarMo661a.f958a) {
                    a(jbVar, jfVarMo661a.f19680a, i - 1);
                    i2++;
                }
                jbVar.j();
                return;
            case 15:
                iz izVarMo659a = jbVar.mo659a();
                while (i2 < izVarMo659a.f954a) {
                    a(jbVar, izVarMo659a.f19671a, i - 1);
                    i2++;
                }
                jbVar.i();
                return;
        }
    }
}
