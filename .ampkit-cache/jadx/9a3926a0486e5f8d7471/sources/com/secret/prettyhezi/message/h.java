package com.secret.prettyhezi.message;

import android.view.View;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.View.t;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
public class h extends t {
    int Q;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f f8756d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f8757e;

        a(f fVar, Yclh4J3zF yclh4J3zF) {
            this.f8756d = fVar;
            this.f8757e = yclh4J3zF;
        }

        @Override // g4.e
        public void a(View view) {
            String str;
            long jF = MainApplication.f();
            e eVar = this.f8756d.f8754r;
            if (jF <= 0) {
                jF = eVar.notify.sender_share.equals(eVar.sender_share) ? eVar.notify.target : eVar.notify.sender;
            }
            e eVar2 = eVar.notify;
            long j6 = eVar2.sender;
            if (jF == j6) {
                j6 = eVar2.target;
                str = eVar2.target_share;
            } else {
                str = eVar2.sender_share;
            }
            LN8s2nY.V0(this.f8757e, eVar.id, j6, str);
        }
    }

    public h(Yclh4J3zF yclh4J3zF, int i6) {
        String str;
        super(yclh4J3zF, e.class);
        this.Q = i6;
        this.E = true;
        this.f8150w = false;
        if (i6 == 3) {
            str = "notify/announce/json?page=999";
        } else if (i6 == 2) {
            str = "notify/remind/json?page=999";
        } else if (i6 != 1) {
            return;
        } else {
            str = "notify/message/json?page=999";
        }
        g(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.secret.prettyhezi.View.t
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public f l(Yclh4J3zF yclh4J3zF, e eVar, int i6) {
        f fVar = new f(yclh4J3zF);
        if (this.Q == 1) {
            fVar.setOnClickListener(new a(fVar, yclh4J3zF));
        }
        return fVar;
    }

    @Override // com.secret.prettyhezi.View.t
    protected int a() {
        return 1;
    }
}
