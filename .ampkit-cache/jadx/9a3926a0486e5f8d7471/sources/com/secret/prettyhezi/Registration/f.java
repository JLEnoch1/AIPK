package com.secret.prettyhezi.Registration;

import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.w;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.message.LN8s2nY;
import com.secret.prettyhezi.t;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    class a extends t.g {

        /* JADX INFO: renamed from: com.secret.prettyhezi.Registration.f$a$a, reason: collision with other inner class name */
        class C0100a extends Yclh4J3zF.s {
            C0100a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                Yclh4J3zF yclh4J3zFJ = g4.h.j();
                if ((yclh4J3zFJ instanceof LN8s2nY) || (yclh4J3zFJ instanceof XLP4p1wpM)) {
                    yclh4J3zFJ.finish();
                }
            }
        }

        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            b bVar = (b) com.secret.prettyhezi.f.d(str, b.class);
            if (bVar.code != 200) {
                d(bVar.err);
                return;
            }
            int i6 = bVar.data.grade;
            if (i6 <= 0 || MainApplication.f6868r.r().grade != 0) {
                return;
            }
            MainApplication.f6868r.r().grade = i6;
            MainApplication.f6868r.x();
            ZIgnJ.N.f8280r.n();
            com.secret.prettyhezi.i.f8614j.r(2, 1);
            g4.h.j().E("注册码购买成功，你已成为正式会员", new C0100a(), false);
        }
    }

    public static class b extends w {
        public a data;

        public static class a implements Serializable {
            public int grade;
        }
    }

    public static void a() {
        if (MainApplication.f6868r.r().grade > 0) {
            return;
        }
        com.secret.prettyhezi.j.o(v.f7323a + "user/grade/info/json", true, new a(g4.h.j()));
    }
}
