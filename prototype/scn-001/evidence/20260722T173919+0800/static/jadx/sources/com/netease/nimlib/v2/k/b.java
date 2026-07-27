package com.netease.nimlib.v2.k;

import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.v2.V2NIMError;
import com.netease.nimlib.sdk.v2.conversation.V2NIMConversationListener;
import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import com.netease.nimlib.sdk.v2.conversation.params.V2NIMConversationFilter;
import com.netease.nimlib.v2.k.b;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final CopyOnWriteArraySet<V2NIMConversationListener> f17372a = new CopyOnWriteArraySet<>();

    public static boolean a(V2NIMConversationListener v2NIMConversationListener) {
        return f17372a.add(v2NIMConversationListener);
    }

    public static boolean b(V2NIMConversationListener v2NIMConversationListener) {
        return f17372a.remove(v2NIMConversationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c() {
        Iterator<V2NIMConversationListener> it = f17372a.iterator();
        while (it.hasNext()) {
            it.next().onSyncFinished();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d() {
        Iterator<V2NIMConversationListener> it = f17372a.iterator();
        while (it.hasNext()) {
            it.next().onSyncStarted();
        }
    }

    public static void a() {
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationNotificationCenter", "onSyncStarted");
        com.netease.nimlib.i.b.a(new Runnable() { // from class: bt4
            @Override // java.lang.Runnable
            public final void run() {
                b.d();
            }
        });
    }

    public static void b() {
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationNotificationCenter", "onSyncFinished");
        com.netease.nimlib.i.b.a(new Runnable() { // from class: vs4
            @Override // java.lang.Runnable
            public final void run() {
                b.c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(List list) {
        Iterator<V2NIMConversationListener> it = f17372a.iterator();
        while (it.hasNext()) {
            it.next().onConversationChanged(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(List list) {
        Iterator<V2NIMConversationListener> it = f17372a.iterator();
        while (it.hasNext()) {
            it.next().onConversationDeleted(list);
        }
    }

    public static void a(final V2NIMError v2NIMError) {
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationNotificationCenter", "onSyncFailed, error: " + v2NIMError);
        com.netease.nimlib.i.b.a(new Runnable() { // from class: cs4
            @Override // java.lang.Runnable
            public final void run() {
                b.b(v2NIMError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(V2NIMError v2NIMError) {
        Iterator<V2NIMConversationListener> it = f17372a.iterator();
        while (it.hasNext()) {
            it.next().onSyncFailed(v2NIMError);
        }
    }

    public static void a(final V2NIMConversation v2NIMConversation) {
        if (v2NIMConversation == null) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationNotificationCenter", "onConversationCreated, conversation is null");
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationNotificationCenter", "onConversationCreated, conversation: " + v2NIMConversation);
        com.netease.nimlib.i.b.a(new Runnable() { // from class: zs4
            @Override // java.lang.Runnable
            public final void run() {
                b.b(v2NIMConversation);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(V2NIMConversation v2NIMConversation) {
        Iterator<V2NIMConversationListener> it = f17372a.iterator();
        while (it.hasNext()) {
            it.next().onConversationCreated(v2NIMConversation);
        }
    }

    public static void b(final List<V2NIMConversation> list) {
        if (f.c((Collection) list)) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationNotificationCenter", "onConversationChanged start");
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationNotificationCenter", "onConversationChanged, conversationList.size: " + list.size());
        Iterator<V2NIMConversation> it = list.iterator();
        while (it.hasNext()) {
            com.netease.nimlib.log.c.b.a.c("V2NIMConversationNotificationCenter", "onConversationChanged, conversation = " + it.next());
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationNotificationCenter", "onConversationChanged end");
        com.netease.nimlib.i.b.a(new Runnable() { // from class: ct4
            @Override // java.lang.Runnable
            public final void run() {
                b.c(list);
            }
        });
    }

    public static void a(final List<String> list) {
        if (f.c((Collection) list)) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationNotificationCenter", "onConversationDeleted, conversationIds: " + list);
        com.netease.nimlib.i.b.a(new Runnable() { // from class: ss4
            @Override // java.lang.Runnable
            public final void run() {
                b.d(list);
            }
        });
    }

    public static void a(final int i) {
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationNotificationCenter", "onTotalUnreadCountChanged, unreadCount: " + i);
        com.netease.nimlib.i.b.a(new Runnable() { // from class: xs4
            @Override // java.lang.Runnable
            public final void run() {
                b.b(i);
            }
        });
    }

    public static void a(final V2NIMConversationFilter v2NIMConversationFilter, final int i) {
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationNotificationCenter", "onUnreadCountChangedByFilter, filter: " + v2NIMConversationFilter + ", unreadCount: " + i);
        com.netease.nimlib.i.b.a(new Runnable() { // from class: at4
            @Override // java.lang.Runnable
            public final void run() {
                b.b(v2NIMConversationFilter, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(int i) {
        Iterator<V2NIMConversationListener> it = f17372a.iterator();
        while (it.hasNext()) {
            it.next().onTotalUnreadCountChanged(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(V2NIMConversationFilter v2NIMConversationFilter, int i) {
        Iterator<V2NIMConversationListener> it = f17372a.iterator();
        while (it.hasNext()) {
            it.next().onUnreadCountChangedByFilter(v2NIMConversationFilter, i);
        }
    }
}
