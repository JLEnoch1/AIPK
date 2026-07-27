package com.netease.nimlib.superteam.c;

import com.netease.nimlib.sdk.superteam.SuperTeamServiceObserver;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f16772a = SuperTeamServiceObserver.class.getSimpleName();

    public static void a(com.netease.nimlib.superteam.b bVar) {
        if (bVar == null) {
            return;
        }
        com.netease.nimlib.i.b.a(f16772a + "/observeTeamRemove", bVar);
    }
}
