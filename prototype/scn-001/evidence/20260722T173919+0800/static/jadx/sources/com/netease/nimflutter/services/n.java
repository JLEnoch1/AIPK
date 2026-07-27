package com.netease.nimflutter.services;

import com.netease.nimflutter.services.FLTSuperTeamService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.superteam.SuperTeam;
import defpackage.g13;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTSuperTeamService f14187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g13 f14188b;

    public /* synthetic */ n(FLTSuperTeamService fLTSuperTeamService, g13 g13Var) {
        this.f14187a = fLTSuperTeamService;
        this.f14188b = g13Var;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTSuperTeamService.C07971.invokeSuspend$lambda$1(this.f14187a, this.f14188b, (SuperTeam) obj);
    }
}
