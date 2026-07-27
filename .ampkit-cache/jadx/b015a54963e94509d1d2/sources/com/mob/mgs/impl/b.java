package com.mob.mgs.impl;

import com.mob.MobSDK;
import com.mob.commons.CSCenter;
import com.mob.tools.utils.DH;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static void a() {
        if (CSCenter.getInstance().isAppListDataEnable()) {
            new h() { // from class: com.mob.mgs.impl.b.1
                @Override // com.mob.tools.utils.j
                protected void a() throws Throwable {
                    boolean zIsInMainProcess = DH.SyncMtd.isInMainProcess();
                    e.a().a("mgs init, main p: " + zIsInMainProcess);
                    if (zIsInMainProcess && !MobSDK.isForb()) {
                        f.a().b();
                        c.a().b();
                    }
                }
            }.start();
        }
    }

    public static boolean b() {
        Boolean boolC = c();
        if (boolC == null) {
            boolC = Boolean.TRUE;
        }
        return boolC.booleanValue();
    }

    private static Boolean c() {
        Boolean boolA = i.a();
        Boolean boolB = i.b();
        if (boolA != null && (boolB == null || boolA != boolB)) {
            a(boolA.booleanValue(), false);
        }
        return boolA;
    }

    public static void a(final boolean z, final boolean z2) {
        new h() { // from class: com.mob.mgs.impl.b.2
            @Override // com.mob.tools.utils.j
            protected void a() throws Throwable {
                d.a(z, z2);
                i.b(z);
                String strF = f.a().f();
                String strA = com.mob.mcl.b.a.a();
                e.a().a("[setDS] save buff DId: " + strF + ", GId: " + strA);
                i.a(strF);
                i.b(strA);
            }
        }.start();
    }

    public static void a(final boolean z) {
        new h() { // from class: com.mob.mgs.impl.b.3
            @Override // com.mob.tools.utils.j
            protected void a() throws Throwable {
                Boolean boolB = i.b();
                if (boolB == null) {
                    b.a(z, false);
                    return;
                }
                String strF = f.a().f();
                String strC = i.c();
                String strA = com.mob.mcl.b.a.a();
                String strD = i.d();
                e.a().a("[setDS] currDId: " + strF + ", buffDId: " + strC);
                e.a().a("[setDS] currGId: " + strA + ", buffGId: " + strD);
                if (!strC.equals(strF) || !strD.equals(strA)) {
                    b.a(z, true);
                }
                if (z != boolB.booleanValue()) {
                    b.a(z, false);
                }
            }
        }.start();
        i.a(z);
    }
}
