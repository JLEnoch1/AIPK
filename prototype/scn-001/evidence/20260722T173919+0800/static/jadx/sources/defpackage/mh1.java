package defpackage;

import android.database.ContentObserver;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class mh1 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private lh1 f24241c;

    mh1(lh1 lh1Var, int i, String str) {
        super(null);
        this.f24241c = lh1Var;
        this.f24240b = i;
        this.f24239a = str;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        lh1 lh1Var = this.f24241c;
        if (lh1Var != null) {
            lh1Var.l(this.f24240b, this.f24239a);
        } else {
            Log.e("VMS_SDK_Observer", "mIdentifierIdClient is null");
        }
    }
}
