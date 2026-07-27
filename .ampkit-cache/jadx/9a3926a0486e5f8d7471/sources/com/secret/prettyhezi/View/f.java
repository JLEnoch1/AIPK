package com.secret.prettyhezi.View;

import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
public class f extends t {
    int Q;
    int R;
    public boolean S;

    public f(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, com.secret.prettyhezi.Server.d.class);
        this.S = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.secret.prettyhezi.View.t
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public e l(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.Server.d dVar, int i6) {
        e eVar = new e(yclh4J3zF, i6);
        if (!this.f8153z && this.Q != 103) {
            eVar.s();
        }
        return eVar;
    }

    public f(Yclh4J3zF yclh4J3zF, int i6, int i7) {
        String strF;
        super(yclh4J3zF, com.secret.prettyhezi.Server.d.class);
        this.S = false;
        this.Q = i6;
        this.R = i7;
        if (i6 == 101) {
            g(com.secret.prettyhezi.Server.v.k(MainApplication.f(), 999));
            this.S = true;
            return;
        }
        if (i6 == 100) {
            strF = i7 == 0 ? com.secret.prettyhezi.Server.v.e(999) : com.secret.prettyhezi.Server.v.i(999, i7);
        } else if (i6 != 103) {
            return;
        } else {
            strF = com.secret.prettyhezi.Server.v.f(MainApplication.f(), 999);
        }
        g(strF);
    }
}
