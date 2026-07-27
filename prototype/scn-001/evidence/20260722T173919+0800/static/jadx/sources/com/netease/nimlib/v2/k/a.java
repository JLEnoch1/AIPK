package com.netease.nimlib.v2.k;

import android.text.TextUtils;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.v2.conversation.V2NIMConversationGroupListener;
import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversationGroup;
import com.netease.nimlib.v2.k.a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<V2NIMConversationGroupListener> f17371a = new CopyOnWriteArraySet();

    public static boolean a(V2NIMConversationGroupListener v2NIMConversationGroupListener) {
        return f17371a.add(v2NIMConversationGroupListener);
    }

    public static boolean b(V2NIMConversationGroupListener v2NIMConversationGroupListener) {
        return f17371a.remove(v2NIMConversationGroupListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(V2NIMConversationGroup v2NIMConversationGroup) {
        Iterator<V2NIMConversationGroupListener> it = f17371a.iterator();
        while (it.hasNext()) {
            it.next().onConversationGroupChanged(v2NIMConversationGroup);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(V2NIMConversationGroup v2NIMConversationGroup) {
        Iterator<V2NIMConversationGroupListener> it = f17371a.iterator();
        while (it.hasNext()) {
            it.next().onConversationGroupCreated(v2NIMConversationGroup);
        }
    }

    public static void a(final V2NIMConversationGroup v2NIMConversationGroup) {
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationGroupNotificationCenter", "onConversationGroupCreated, conversationGroup: " + v2NIMConversationGroup);
        if (v2NIMConversationGroup == null) {
            return;
        }
        com.netease.nimlib.i.b.a(new Runnable() { // from class: dn4
            @Override // java.lang.Runnable
            public final void run() {
                a.d(v2NIMConversationGroup);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(String str) {
        Iterator<V2NIMConversationGroupListener> it = f17371a.iterator();
        while (it.hasNext()) {
            it.next().onConversationGroupDeleted(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(String str, List list) {
        Iterator<V2NIMConversationGroupListener> it = f17371a.iterator();
        while (it.hasNext()) {
            it.next().onConversationsRemovedFromGroup(str, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(String str, List list) {
        Iterator<V2NIMConversationGroupListener> it = f17371a.iterator();
        while (it.hasNext()) {
            it.next().onConversationsAddedToGroup(str, list);
        }
    }

    public static void a(final String str) {
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationGroupNotificationCenter", "onConversationGroupDeleted, groupId: " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.netease.nimlib.i.b.a(new Runnable() { // from class: ql4
            @Override // java.lang.Runnable
            public final void run() {
                a.b(str);
            }
        });
    }

    public static void b(final V2NIMConversationGroup v2NIMConversationGroup) {
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationGroupNotificationCenter", "onConversationGroupChanged, group: " + v2NIMConversationGroup);
        if (v2NIMConversationGroup == null) {
            return;
        }
        com.netease.nimlib.i.b.a(new Runnable() { // from class: nm4
            @Override // java.lang.Runnable
            public final void run() {
                a.c(v2NIMConversationGroup);
            }
        });
    }

    public static void b(final String str, final List<String> list) {
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationGroupNotificationCenter", "onConversationsRemovedFromGroup, groupId: " + str + ", conversationIds: " + list);
        if (TextUtils.isEmpty(str) || f.c((Collection) list)) {
            return;
        }
        com.netease.nimlib.i.b.a(new Runnable() { // from class: zm4
            @Override // java.lang.Runnable
            public final void run() {
                a.c(str, list);
            }
        });
    }

    public static void a(final String str, final List<V2NIMConversation> list) {
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationGroupNotificationCenter", "onConversationsAddedToGroup start");
        StringBuilder sb = new StringBuilder();
        sb.append("onConversationsAddedToGroup, groupId: ");
        sb.append(str);
        sb.append(", conversations.size: ");
        sb.append(list != null ? Integer.valueOf(list.size()) : null);
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationGroupNotificationCenter", sb.toString());
        if (!TextUtils.isEmpty(str) && f.d((Collection) list)) {
            Iterator<V2NIMConversation> it = list.iterator();
            while (it.hasNext()) {
                com.netease.nimlib.log.c.b.a.c("V2NIMConversationGroupNotificationCenter", "onConversationsAddedToGroup, conversation = " + it.next());
            }
            com.netease.nimlib.log.c.b.a.d("V2NIMConversationGroupNotificationCenter", "onConversationsAddedToGroup end");
            com.netease.nimlib.i.b.a(new Runnable() { // from class: um4
                @Override // java.lang.Runnable
                public final void run() {
                    a.d(str, list);
                }
            });
        }
    }
}
