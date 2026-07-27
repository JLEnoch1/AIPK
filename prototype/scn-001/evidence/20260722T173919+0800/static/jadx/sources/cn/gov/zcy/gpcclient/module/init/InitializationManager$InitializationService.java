package cn.gov.zcy.gpcclient.module.init;

import android.app.IntentService;
import android.content.Intent;
import androidx.annotation.Nullable;
import defpackage.d40;
import defpackage.lg;
import defpackage.r23;

/* JADX INFO: loaded from: classes.dex */
public class InitializationManager$InitializationService extends IntentService {
    public InitializationManager$InitializationService() {
        this("InitializationService");
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(@Nullable Intent intent) {
        r23 r23Var = new r23();
        d40 d40Var = d40.f20014a;
        r23Var.a(d40Var.getContext());
        new lg().b(d40Var.getContext());
    }

    public InitializationManager$InitializationService(String str) {
        super(str);
    }
}
