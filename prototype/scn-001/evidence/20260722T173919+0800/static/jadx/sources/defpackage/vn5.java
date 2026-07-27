package defpackage;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
final class vn5 extends mo5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f27167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f27168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f27169c;

    vn5(Intent intent, Activity activity, int i) {
        this.f27167a = intent;
        this.f27168b = activity;
        this.f27169c = i;
    }

    @Override // defpackage.mo5
    public final void a() {
        Intent intent = this.f27167a;
        if (intent != null) {
            this.f27168b.startActivityForResult(intent, this.f27169c);
        }
    }
}
