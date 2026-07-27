package com.netease.nimflutter.services;

import com.netease.nimflutter.services.FLTTeamService;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.team.model.Team;
import defpackage.g13;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTTeamService f14191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g13 f14192b;

    public /* synthetic */ p(FLTTeamService fLTTeamService, g13 g13Var) {
        this.f14191a = fLTTeamService;
        this.f14192b = g13Var;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTTeamService.C08021.invokeSuspend$lambda$1(this.f14191a, this.f14192b, (Team) obj);
    }
}
