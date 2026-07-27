package com.baidu.platform.comapi.util;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f6015a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, CopyOnWriteArraySet<b>> f6016b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, Object> f6017c = new HashMap();

    /* JADX INFO: renamed from: com.baidu.platform.comapi.util.a$a, reason: collision with other inner class name */
    class RunnableC0120a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f6018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f6019b;

        RunnableC0120a(b bVar, Object obj) {
            this.f6018a = bVar;
            this.f6019b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.a(this.f6018a, this.f6019b);
        }
    }

    private class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f6021a;

        @Override // com.baidu.platform.comapi.util.a.c
        public void a(Object obj) {
            this.f6021a.a(obj);
        }

        public boolean equals(Object obj) {
            return this.f6021a.equals(obj);
        }
    }

    public interface c {
        void a(Object obj);
    }

    private a() {
    }

    public static a a() {
        return f6015a;
    }

    public void a(Object obj) {
        CopyOnWriteArraySet<b> copyOnWriteArraySet;
        if (this.f6016b.containsKey(obj.getClass())) {
            synchronized (this) {
                copyOnWriteArraySet = this.f6016b.get(obj.getClass());
            }
            Iterator<b> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                MapTaskManager.postToMainThread(new RunnableC0120a(it.next(), obj), 0L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(c cVar, Object obj) {
        cVar.a(obj);
    }
}
