package io.sentry.android.replay.util;

import android.annotation.TargetApi;
import defpackage.c31;
import defpackage.pn1;
import io.sentry.SentryOptions;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.util.PersistableLinkedList;
import io.sentry.c0;
import io.sentry.rrweb.b;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(26)
public final class PersistableLinkedList extends ConcurrentLinkedDeque<b> {
    private final c31<ReplayCache> cacheProvider;
    private final SentryOptions options;
    private final ScheduledExecutorService persistingExecutor;
    private final String propertyName;

    public PersistableLinkedList(String str, SentryOptions sentryOptions, ScheduledExecutorService scheduledExecutorService, c31<ReplayCache> c31Var) {
        pn1.f(str, "propertyName");
        pn1.f(sentryOptions, "options");
        pn1.f(scheduledExecutorService, "persistingExecutor");
        pn1.f(c31Var, "cacheProvider");
        this.propertyName = str;
        this.options = sentryOptions;
        this.persistingExecutor = scheduledExecutorService;
        this.cacheProvider = c31Var;
    }

    private final void persistRecording() throws IOException {
        final ReplayCache replayCacheInvoke = this.cacheProvider.invoke();
        if (replayCacheInvoke == null) {
            return;
        }
        final c0 c0Var = new c0();
        c0Var.b(new ArrayList(this));
        if (this.options.getMainThreadChecker().a()) {
            this.persistingExecutor.submit(new Runnable() { // from class: qs2
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    PersistableLinkedList.persistRecording$lambda$1(this.f25692a, c0Var, replayCacheInvoke);
                }
            });
            return;
        }
        StringWriter stringWriter = new StringWriter();
        this.options.getSerializer().b(c0Var, new BufferedWriter(stringWriter));
        replayCacheInvoke.I(this.propertyName, stringWriter.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void persistRecording$lambda$1(PersistableLinkedList persistableLinkedList, c0 c0Var, ReplayCache replayCache) throws IOException {
        pn1.f(persistableLinkedList, "this$0");
        pn1.f(c0Var, "$recording");
        pn1.f(replayCache, "$cache");
        StringWriter stringWriter = new StringWriter();
        persistableLinkedList.options.getSerializer().b(c0Var, new BufferedWriter(stringWriter));
        replayCache.I(persistableLinkedList.propertyName, stringWriter.toString());
    }

    @Override // java.util.concurrent.ConcurrentLinkedDeque, java.util.AbstractCollection, java.util.Collection, java.util.Deque
    public boolean addAll(Collection<? extends b> collection) throws IOException {
        pn1.f(collection, "elements");
        boolean zAddAll = super.addAll(collection);
        persistRecording();
        return zAddAll;
    }

    public /* bridge */ boolean contains(b bVar) {
        return super.contains((Object) bVar);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.concurrent.ConcurrentLinkedDeque, java.util.AbstractCollection, java.util.Collection, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.concurrent.ConcurrentLinkedDeque, java.util.AbstractCollection, java.util.Collection, java.util.Deque, java.util.Queue
    public boolean add(b bVar) throws IOException {
        pn1.f(bVar, "element");
        boolean zAdd = super.add(bVar);
        persistRecording();
        return zAdd;
    }

    @Override // java.util.concurrent.ConcurrentLinkedDeque, java.util.AbstractCollection, java.util.Collection, java.util.Deque
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof b) {
            return contains((b) obj);
        }
        return false;
    }

    public /* bridge */ boolean remove(b bVar) {
        return super.remove((Object) bVar);
    }

    @Override // java.util.concurrent.ConcurrentLinkedDeque, java.util.AbstractCollection, java.util.Collection, java.util.Deque
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof b) {
            return remove((b) obj);
        }
        return false;
    }

    @Override // java.util.concurrent.ConcurrentLinkedDeque, java.util.Deque, java.util.Queue
    public b remove() throws IOException {
        b bVar = (b) super.remove();
        persistRecording();
        pn1.e(bVar, "result");
        return bVar;
    }
}
