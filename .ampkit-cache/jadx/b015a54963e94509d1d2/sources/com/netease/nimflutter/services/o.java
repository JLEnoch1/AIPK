package com.netease.nimflutter.services;

import com.netease.nimflutter.services.FLTSuperTeamService;
import com.netease.nimlib.sdk.Observer;
import defpackage.g13;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTSuperTeamService f14189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g13 f14190b;

    public /* synthetic */ o(FLTSuperTeamService fLTSuperTeamService, g13 g13Var) {
        this.f14189a = fLTSuperTeamService;
        this.f14190b = g13Var;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTSuperTeamService.C07991.invokeSuspend$lambda$1(this.f14189a, this.f14190b, (List) obj);
    }
}
