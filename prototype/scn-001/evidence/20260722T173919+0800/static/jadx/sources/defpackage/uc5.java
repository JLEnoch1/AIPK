package defpackage;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
public class uc5 extends ea5 {
    public uc5(Context context) {
        super(context, null, null);
    }

    @Override // defpackage.ni5
    public Intent xt() {
        Intent intent = new Intent("android.settings.SECURITY_SETTINGS");
        intent.addFlags(268435456);
        intent.addFlags(1073741824);
        intent.addFlags(8388608);
        return intent;
    }
}
