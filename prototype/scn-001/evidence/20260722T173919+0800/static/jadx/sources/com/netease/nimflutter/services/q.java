package com.netease.nimflutter.services;

import com.netease.nimflutter.services.FLTTeamService;
import com.netease.nimlib.sdk.Observer;
import defpackage.g13;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements Observer, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FLTTeamService f14193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g13 f14194b;

    public /* synthetic */ q(FLTTeamService fLTTeamService, g13 g13Var) {
        this.f14193a = fLTTeamService;
        this.f14194b = g13Var;
    }

    @Override // com.netease.nimlib.sdk.Observer
    public final void onEvent(Object obj) {
        FLTTeamService.C08041.invokeSuspend$lambda$1(this.f14193a, this.f14194b, (List) obj);
    }
}
