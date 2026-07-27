package com.netease.nimlib;

import android.content.Context;
import android.text.TextUtils;
import com.netease.nimlib.ipc.NIMContentProvider;
import com.netease.nimlib.ipc.cp.provider.PreferenceContentProvider;
import com.netease.nimlib.o.n;
import com.netease.nimlib.service.NimService;
import com.netease.nimlib.service.ResponseService;

/* JADX INFO: loaded from: classes4.dex */
public class g {
    public static void a(Context context, boolean z) {
        b(context, z);
        com.netease.nimlib.log.c.b.a.N("SDK AndroidManifest.xml mustCheck success !");
    }

    private static void b(Context context, boolean z) {
        com.netease.nimlib.log.c.b.a.N("SDK check PreferenceContentProvider");
        n.a aVarB = n.b(context, PreferenceContentProvider.class);
        if (!aVarB.c()) {
            if (z) {
                throw new IllegalStateException("can't find PreferenceContentProvider in AndroidManifest.xml, please check it !");
            }
            com.netease.nimlib.log.c.b.a.f("SDKManifestCheck", "can't find PreferenceContentProvider in AndroidManifest.xml, please check it !");
            com.netease.nimlib.log.c.b.a.f("SDKManifestCheck", "can't find PreferenceContentProvider in AndroidManifest.xml, please check it !");
            com.netease.nimlib.log.c.b.a.f("SDKManifestCheck", "can't find PreferenceContentProvider in AndroidManifest.xml, please check it !");
        }
        if (!(context.getPackageName() + ".ipc.provider.preference").equals(aVarB.b())) {
            if (z) {
                throw new IllegalStateException("PreferenceContentProvider config of authority in AndroidManifest.xml is invalid, please check it !");
            }
            com.netease.nimlib.log.c.b.a.f("SDKManifestCheck", "PreferenceContentProvider config of authority in AndroidManifest.xml is invalid, please check it !");
            com.netease.nimlib.log.c.b.a.f("SDKManifestCheck", "PreferenceContentProvider config of authority in AndroidManifest.xml is invalid, please check it !");
            com.netease.nimlib.log.c.b.a.f("SDKManifestCheck", "PreferenceContentProvider config of authority in AndroidManifest.xml is invalid, please check it !");
        }
        String strA = aVarB.a();
        if (!TextUtils.isEmpty(strA) && TextUtils.equals(strA, context.getPackageName())) {
            return;
        }
        if (z) {
            throw new IllegalStateException("PreferenceContentProvider config of processName in AndroidManifest.xml should be empty, please check it !");
        }
        com.netease.nimlib.log.c.b.a.f("SDKManifestCheck", "PreferenceContentProvider config of processName in AndroidManifest.xml should be empty, please check it !");
        com.netease.nimlib.log.c.b.a.f("SDKManifestCheck", "PreferenceContentProvider config of processName in AndroidManifest.xml should be empty, please check it !");
        com.netease.nimlib.log.c.b.a.f("SDKManifestCheck", "PreferenceContentProvider config of processName in AndroidManifest.xml should be empty, please check it !");
    }

    private static void c(Context context) {
        if (!n.b(context, ResponseService.class).c()) {
            throw new IllegalStateException("can't find ResponseService in AndroidManifest.xml, please check it !");
        }
    }

    public static void a(Context context) {
        b(context);
        c(context);
        com.netease.nimlib.log.c.b.a.N("SDK AndroidManifest.xml check success !");
    }

    private static void b(Context context) {
        n.a aVarB = n.b(context, NIMContentProvider.class);
        if (aVarB.c()) {
            if ((context.getPackageName() + NIMContentProvider.a()).equals(aVarB.b())) {
                String strA = aVarB.a();
                n.a aVarB2 = n.b(context, NimService.b());
                if (aVarB2.c()) {
                    if (!aVarB2.a().equals(strA)) {
                        throw new IllegalStateException("NIMContentProvider config of processName in AndroidManifest.xml should be the same as NimService, please check it !");
                    }
                    return;
                }
                throw new IllegalStateException("can't find NimService in AndroidManifest.xml, please check it !");
            }
            throw new IllegalStateException("NIMContentProvider config of authority in AndroidManifest.xml is invalid, please check it !");
        }
        throw new IllegalStateException("can't find NIMContentProvider in AndroidManifest.xml, please check it !");
    }
}
