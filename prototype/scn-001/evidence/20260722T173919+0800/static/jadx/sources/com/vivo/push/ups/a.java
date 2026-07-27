package com.vivo.push.ups;

import android.content.Context;
import com.vivo.push.IPushActionListener;
import com.vivo.push.PushClient;

/* JADX INFO: loaded from: classes5.dex */
final class a implements IPushActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ UPSRegisterCallback f19131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Context f19132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ VUpsManager f19133c;

    a(VUpsManager vUpsManager, UPSRegisterCallback uPSRegisterCallback, Context context) {
        this.f19133c = vUpsManager;
        this.f19131a = uPSRegisterCallback;
        this.f19132b = context;
    }

    @Override // com.vivo.push.IPushActionListener
    public final void onStateChanged(int i) {
        this.f19131a.onResult(new TokenResult(i, PushClient.getInstance(this.f19132b).getRegId()));
    }
}
