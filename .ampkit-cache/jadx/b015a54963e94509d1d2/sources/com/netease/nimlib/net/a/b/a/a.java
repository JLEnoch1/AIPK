package com.netease.nimlib.net.a.b.a;

import android.text.TextUtils;
import com.netease.nimlib.aop.annotation.CostTime;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f15715a = new a();

    public static a a() {
        return f15715a;
    }

    @CostTime
    public String[] b() {
        String[] strArrSplit = null;
        try {
            String strA = com.netease.nimlib.ipc.cp.a.a.a(com.netease.nimlib.c.b(), "NIM").a("KEY_GET_ALL_LINKS", (String) null);
            if (!TextUtils.isEmpty(strA)) {
                strArrSplit = strA.split(";");
                com.netease.nimlib.log.b.c("IPC-CP getAllLinksFromLBS data=" + strA);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.b.a("getAllNosAccessFromLBS through IPC-CP error", th);
            th.printStackTrace();
        }
        return strArrSplit == null ? com.netease.nimlib.push.net.lbs.c.a().i() : strArrSplit;
    }

    @CostTime
    public void c() {
        try {
            com.netease.nimlib.ipc.cp.a.a.a(com.netease.nimlib.c.b(), "NIM").c("KEY_CHANGE_NOS_DL", null);
            com.netease.nimlib.log.b.c("IPC-CP changeLBSNosAccess done");
        } catch (Throwable th) {
            com.netease.nimlib.log.b.a("invoke changeLBSNosAccess through IPC-CP error", th);
            th.printStackTrace();
        }
    }
}
