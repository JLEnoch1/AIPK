package defpackage;

import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
final class ko5 extends mo5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f23427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ lu1 f23428b;

    ko5(Intent intent, lu1 lu1Var, int i) {
        this.f23427a = intent;
        this.f23428b = lu1Var;
    }

    @Override // defpackage.mo5
    public final void a() {
        Intent intent = this.f23427a;
        if (intent != null) {
            this.f23428b.startActivityForResult(intent, 2);
        }
    }
}
