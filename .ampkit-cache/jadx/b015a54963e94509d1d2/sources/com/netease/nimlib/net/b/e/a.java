package com.netease.nimlib.net.b.e;

import com.netease.nimlib.net.b.c.f;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.NotYetConnectedException;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ClosedChannelException f15813a = new ClosedChannelException();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final NotYetConnectedException f15814b = new NotYetConnectedException();

    public static void a(f fVar, Runnable runnable) {
        try {
            fVar.execute(runnable);
        } catch (RejectedExecutionException unused) {
            com.netease.nimlib.log.c.b.a.f("socket", "execute task in terminated event loog");
        }
    }

    public static Exception a(com.netease.nimlib.net.b.a.a aVar) {
        if (aVar.b().b()) {
            return null;
        }
        if (aVar.d()) {
            return f15814b;
        }
        return f15813a;
    }
}
