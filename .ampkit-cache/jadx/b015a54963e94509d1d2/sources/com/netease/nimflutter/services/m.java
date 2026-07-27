package com.netease.nimflutter.services;

import com.netease.nimflutter.services.FLTSuperTeamService;
import com.netease.nimlib.sdk.Observer;
import defpackage.g13;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTSuperTeamService f14185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g13 f14186b;

    public /* synthetic */ m(FLTSuperTeamService fLTSuperTeamService, g13 g13Var) {
        this.f14185a = fLTSuperTeamService;
        this.f14186b = g13Var;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTSuperTeamService.C07951.invokeSuspend$lambda$1(this.f14185a, this.f14186b, (List) obj);
    }
}
