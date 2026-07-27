package com.secret.prettyhezi.Game;

import com.secret.prettyhezi.Game.g;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f6642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static e[] f6643b;

    class a extends j.e {
        a() {
        }

        @Override // com.secret.prettyhezi.j.e
        public void c(String str) {
            c.f6642a = System.currentTimeMillis();
            com.secret.prettyhezi.Server.o oVarC = com.secret.prettyhezi.f.c(str, e.class);
            if (oVarC.code != 200) {
                return;
            }
            c.f6643b = new e[oVarC.data.items.length];
            int i6 = 0;
            while (true) {
                com.secret.prettyhezi.Server.n[] nVarArr = oVarC.data.items;
                if (i6 >= nVarArr.length) {
                    return;
                }
                c.f6643b[i6] = (e) nVarArr[i6];
                i6++;
            }
        }
    }

    public static boolean a() {
        com.secret.prettyhezi.Server.a0 a0VarR = MainApplication.f6868r.r();
        if (a0VarR == null || !a0VarR.isa) {
            return false;
        }
        d();
        e[] eVarArr = f6643b;
        return eVarArr != null && eVarArr.length > 2;
    }

    public static e b() {
        e[] eVarArr = f6643b;
        if (eVarArr == null || eVarArr.length == 0) {
            return null;
        }
        return eVarArr[(int) (Math.random() * ((double) f6643b.length))];
    }

    public static void c() {
        if (j.a() == null) {
            return;
        }
        com.secret.prettyhezi.j.t(j.a() + "api/bonus/wall/json", com.secret.prettyhezi.f.e(new g.b(1)), null, 3, new a());
    }

    public static void d() {
        if (System.currentTimeMillis() > f6642a + 300000) {
            c();
        }
    }
}
