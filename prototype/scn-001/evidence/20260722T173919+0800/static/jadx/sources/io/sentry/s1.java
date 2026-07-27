package io.sentry;

import defpackage.fg1;
import defpackage.mf1;
import defpackage.tl2;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: loaded from: classes5.dex */
final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Deque<a> f22780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final mf1 f22781b;

    public s1(mf1 mf1Var, a aVar) {
        LinkedBlockingDeque linkedBlockingDeque = new LinkedBlockingDeque();
        this.f22780a = linkedBlockingDeque;
        this.f22781b = (mf1) tl2.c(mf1Var, "logger is required");
        linkedBlockingDeque.push((a) tl2.c(aVar, "rootStackItem is required"));
    }

    a a() {
        return this.f22780a.peek();
    }

    void b(a aVar) {
        this.f22780a.push(aVar);
    }

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SentryOptions f22782a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile fg1 f22783b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile o f22784c;

        a(SentryOptions sentryOptions, fg1 fg1Var, o oVar) {
            this.f22783b = (fg1) tl2.c(fg1Var, "ISentryClient is required.");
            this.f22784c = (o) tl2.c(oVar, "Scope is required.");
            this.f22782a = (SentryOptions) tl2.c(sentryOptions, "Options is required");
        }

        public fg1 a() {
            return this.f22783b;
        }

        public SentryOptions b() {
            return this.f22782a;
        }

        public o c() {
            return this.f22784c;
        }

        a(a aVar) {
            this.f22782a = aVar.f22782a;
            this.f22783b = aVar.f22783b;
            this.f22784c = aVar.f22784c.m785clone();
        }
    }

    public s1(s1 s1Var) {
        this(s1Var.f22781b, new a(s1Var.f22780a.getLast()));
        Iterator<a> itDescendingIterator = s1Var.f22780a.descendingIterator();
        if (itDescendingIterator.hasNext()) {
            itDescendingIterator.next();
        }
        while (itDescendingIterator.hasNext()) {
            b(new a(itDescendingIterator.next()));
        }
    }
}
