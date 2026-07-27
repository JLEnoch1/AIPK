package com.secret.prettyhezi.View;

import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
public class k extends t {
    public int Q;
    public int R;

    public k(Yclh4J3zF yclh4J3zF, int i6) {
        super(yclh4J3zF, com.secret.prettyhezi.Server.h.class);
        this.Q = i6;
        this.R = -1;
        this.f8134g = g4.h.r(4.0f);
        this.f8150w = false;
    }

    public void N(long j6, boolean z5) {
        this.f8153z = z5;
        g("box/show/json?id=" + j6 + "&page=999&t=" + this.Q);
    }

    public void O(int i6) {
        if (i6 == 0) {
            P();
        } else {
            Q(i6);
        }
    }

    public void P() {
        g(com.secret.prettyhezi.g.b(this.Q) + "/json?page=999");
    }

    public void Q(int i6) {
        g(com.secret.prettyhezi.g.b(this.Q) + "/top/json?page=999&by=" + i6);
    }

    public void R() {
        this.R = 100;
        g(com.secret.prettyhezi.g.b(this.Q) + "/myunlock/json?page=999");
    }

    public void S(int i6, int i7, long j6) {
        if (i6 == 100) {
            R();
        } else {
            T(i6, i7, j6);
        }
    }

    public void T(int i6, int i7, long j6) {
        this.R = i6;
        String strB = com.secret.prettyhezi.g.b(this.Q);
        if (j6 < 0) {
            j6 = 0;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strB + "/json?page=999&id=" + j6);
        sb.append("&t=");
        sb.append(i6 != 3 ? 2 : 3);
        sb.append("&by=");
        sb.append(i7);
        g(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.secret.prettyhezi.View.t
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public l l(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.Server.h hVar, int i6) {
        return new l(yclh4J3zF, this.Q);
    }

    @Override // com.secret.prettyhezi.View.t
    protected int a() {
        return 1;
    }

    @Override // com.secret.prettyhezi.View.t
    protected void setupItem(com.secret.prettyhezi.Server.n nVar) {
        int i6 = this.Q;
        if (i6 >= 0) {
            ((com.secret.prettyhezi.Server.h) nVar).f7303t = i6;
        }
        int i7 = this.R;
        if (i7 >= 0) {
            ((com.secret.prettyhezi.Server.h) nVar).ut = i7;
        }
    }
}
