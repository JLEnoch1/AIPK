package com.netease.nimlib.v2.conversation.cache;

import android.content.ContentValues;
import android.text.TextUtils;
import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import com.netease.nimlib.v2.conversation.b.c;
import com.netease.nimlib.v2.l.a.x;
import com.netease.nimlib.v2.l.c.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, V2NIMConversation> f17115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<y> f17116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f17117c;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f17118a = new b();
    }

    public static b a() {
        return a.f17118a;
    }

    public boolean b() {
        return this.f17117c;
    }

    public synchronized void c() {
        if (this.f17116b.isEmpty()) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2SyncingConversationCacheHelper", "processSyncConversationNotify, size = " + this.f17116b.size());
        x xVar = new x();
        Iterator<y> it = this.f17116b.iterator();
        while (it.hasNext()) {
            xVar.a((com.netease.nimlib.biz.e.a) it.next());
        }
        this.f17116b.clear();
    }

    public synchronized void d() {
        com.netease.nimlib.log.c.b.a.d("V2SyncingConversationCacheHelper", "clearCache");
        this.f17115a.clear();
    }

    private b() {
        this.f17117c = false;
        this.f17115a = new HashMap();
        this.f17116b = new ArrayList();
    }

    private void b(Collection<V2NIMConversation> collection) {
        if (collection == null || collection.isEmpty()) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2SyncingConversationCacheHelper", "fullSync: conversationList size = " + collection.size());
        for (V2NIMConversation v2NIMConversation : collection) {
            c cVar = (c) a(v2NIMConversation.getConversationId());
            V2NIMConversation v2NIMConversationA = com.netease.nimlib.v2.conversation.cache.a.a().a(v2NIMConversation.getConversationId());
            if (v2NIMConversationA != null) {
                ((c) v2NIMConversation).d(v2NIMConversationA.getLocalExtension());
            }
            if (cVar == null) {
                this.f17115a.put(v2NIMConversation.getConversationId(), v2NIMConversation);
            } else {
                c cVarA = cVar.a((c) v2NIMConversation, (ContentValues) null);
                cVarA.d(v2NIMConversation.getLocalExtension());
                this.f17115a.put(v2NIMConversation.getConversationId(), cVarA);
            }
        }
    }

    public void a(boolean z) {
        this.f17117c = z;
    }

    public synchronized V2NIMConversation a(String str) {
        if (this.f17115a.size() != 0 && !TextUtils.isEmpty(str)) {
            return this.f17115a.get(str);
        }
        return null;
    }

    public synchronized boolean a(List<V2NIMConversation> list, boolean z) {
        if (list != null) {
            if (!list.isEmpty()) {
                com.netease.nimlib.log.c.b.a.d("V2SyncingConversationCacheHelper", "syncConversations: conversationList size = " + list.size() + ", isFullSync = " + z);
                if (z) {
                    b(list);
                } else {
                    a(list);
                }
                return true;
            }
        }
        return false;
    }

    private void a(Collection<V2NIMConversation> collection) {
        if (collection == null || collection.isEmpty()) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2SyncingConversationCacheHelper", "incrementalSync: conversationList size = " + collection.size());
        com.netease.nimlib.v2.conversation.cache.a.a().f(collection);
    }

    public synchronized void a(y yVar) {
        if (yVar == null) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2SyncingConversationCacheHelper", "addSyncConversationNotify notify = " + yVar.b());
        this.f17116b.add(yVar);
    }

    public synchronized void a(boolean z, long j) {
        com.netease.nimlib.log.c.b.a.d("V2SyncingConversationCacheHelper", "updateCache isFullSync = " + z + " syncCursor = " + j);
        com.netease.nimlib.v2.conversation.cache.a.a().a(this.f17115a, z, j);
        this.f17115a.clear();
    }
}
