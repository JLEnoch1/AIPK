package com.netease.nimlib.ipc;

import android.text.TextUtils;
import com.netease.nimlib.m.h;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.netease.nimlib.ipc.cp.b.a {
    private void d() {
        com.netease.nimlib.push.net.lbs.c.a().e();
    }

    @Override // com.netease.nimlib.ipc.cp.b.a, com.netease.nimlib.ipc.cp.b.b
    public String a(String str, String str2) {
        String strA = "KEY_GET_ALL_LINKS".equals(str) ? a() : "KEY_GET_NOS_DL".equals(str) ? b() : "KEY_GET_TURN_ADDRESS".equals(str) ? c() : null;
        com.netease.nimlib.log.b.c("NIMContentProvider onQueryString key=" + str + ", return data=" + strA);
        return strA;
    }

    @Override // com.netease.nimlib.ipc.cp.b.a, com.netease.nimlib.ipc.cp.b.b
    public boolean a(String str) {
        return true;
    }

    @Override // com.netease.nimlib.ipc.cp.b.a, com.netease.nimlib.ipc.cp.b.b
    public boolean a(String str, boolean z) {
        return false;
    }

    @Override // com.netease.nimlib.ipc.cp.b.a, com.netease.nimlib.ipc.cp.b.b
    public void b(String str, String str2) {
        if ("KEY_CHANGE_NOS_DL".equals(str)) {
            d();
        }
        com.netease.nimlib.log.b.c("NIMContentProvider onHandleVoid key=" + str);
    }

    @Override // com.netease.nimlib.ipc.cp.b.a, com.netease.nimlib.ipc.cp.b.b
    public int c(String str, String str2) {
        com.netease.nimlib.log.b.b(String.format("NIMContentProvider onHandleString key %s value %s", str, str2));
        if (!TextUtils.equals("KEY_UPDATE_NTP", str)) {
            return 0;
        }
        h hVarA = h.a(str2);
        com.netease.nimlib.log.c.b.a.d("NIMDataHandler", String.format("KEY_UPDATE_NTP value %s originTimestamp %s", str2, hVarA));
        if (hVarA == null) {
            return -1;
        }
        com.netease.nimlib.m.c.d().a(hVarA);
        return 1;
    }

    private String b() {
        return com.netease.nimlib.push.net.lbs.c.a().b();
    }

    private String c() {
        return com.netease.nimlib.push.net.lbs.c.a().d();
    }

    private String a() {
        String[] strArrI = com.netease.nimlib.push.net.lbs.c.a().i();
        StringBuilder sb = new StringBuilder();
        for (String str : strArrI) {
            sb.append(str);
            sb.append(";");
        }
        return sb.toString();
    }
}
