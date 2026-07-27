package com.xiaomi.push.service;

import com.xiaomi.push.ie;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f19809a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static b f1092a;

    public interface a {
        boolean a(ie ieVar);
    }

    public interface b {
    }

    public static void a(b bVar) {
        f1092a = bVar;
    }

    public static boolean a(ie ieVar) {
        String str;
        if (f19809a == null || ieVar == null) {
            str = "rc params is null, not cpra";
        } else {
            if (com.xiaomi.push.l.m675a(com.xiaomi.push.t.m774a())) {
                return f19809a.a(ieVar);
            }
            str = "rc app not permission to cpra";
        }
        com.xiaomi.channel.commonutils.logger.b.m148a(str);
        return false;
    }
}
