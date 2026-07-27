package com.secret.prettyhezi.View;

import android.widget.LinearLayout;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    class a implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f8087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.x f8088b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.c f8089c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f8090d;

        a(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.controls.x xVar, com.secret.prettyhezi.controls.c cVar, int i6) {
            this.f8087a = yclh4J3zF;
            this.f8088b = xVar;
            this.f8089c = cVar;
            this.f8090d = i6;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            this.f8087a.j(this.f8088b);
            if (this.f8089c.isSelected()) {
                g4.f.a().m("HintDlgHelper" + this.f8090d, true);
            }
        }
    }

    class b implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f8091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.x f8092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.c f8093c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f8094d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ c f8095e;

        b(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.controls.x xVar, com.secret.prettyhezi.controls.c cVar, int i6, c cVar2) {
            this.f8091a = yclh4J3zF;
            this.f8092b = xVar;
            this.f8093c = cVar;
            this.f8094d = i6;
            this.f8095e = cVar2;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            if (this.f8091a.j(this.f8092b) && i6 == 1) {
                if (this.f8093c.isSelected()) {
                    g4.f.a().m("HintDlgHelper" + this.f8094d, true);
                }
                this.f8095e.a();
            }
        }
    }

    public interface c {
        void a();
    }

    public static void a(int i6, c cVar) {
        if (g4.f.a().b("HintDlgHelper" + i6)) {
            cVar.a();
            return;
        }
        Yclh4J3zF yclh4J3zFJ = g4.h.j();
        com.secret.prettyhezi.controls.x xVar = new com.secret.prettyhezi.controls.x(yclh4J3zFJ);
        xVar.f(b(i6));
        com.secret.prettyhezi.controls.c cVar2 = new com.secret.prettyhezi.controls.c(yclh4J3zFJ, yclh4J3zFJ.t0(R.string.NoMorePromptNextTime));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = g4.h.r(12.0f);
        xVar.f8600b.addView(cVar2, layoutParams);
        if (cVar == null) {
            xVar.d(new String[]{yclh4J3zFJ.t0(R.string.ok)}, new a(yclh4J3zFJ, xVar, cVar2, i6));
        } else {
            xVar.d(new String[]{yclh4J3zFJ.t0(R.string.cancel), yclh4J3zFJ.t0(R.string.ok)}, new b(yclh4J3zFJ, xVar, cVar2, i6, cVar));
        }
        yclh4J3zFJ.y(xVar, null, false);
    }

    public static String b(int i6) {
        if (i6 == 2) {
            return g4.h.j().t0(R.string.CollectScoreHint);
        }
        if (i6 == 5) {
            return String.format(g4.h.j().t0(R.string.FollowUserHint), Integer.valueOf(MainApplication.f6868r.j()));
        }
        return "Unknown " + i6;
    }
}
