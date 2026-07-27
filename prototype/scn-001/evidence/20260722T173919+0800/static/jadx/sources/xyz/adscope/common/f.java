package xyz.adscope.common;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import xyz.adscope.common.analyse2.base.model.biz.AnalyseAdCommon;
import xyz.adscope.common.analyse2.base.model.biz.AnalyseAdEventLog;
import xyz.adscope.common.analyse2.base.model.biz.AnalyseSimpleLog;
import xyz.adscope.common.analyse2.base.model.init.AnalyseEventModel;
import xyz.adscope.common.v2.thread.timer.task.ICommonTimeoutTask;
import xyz.adscope.common.v2.tool.roll.RandomProbability;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f27958c;
    private AnalyseEventModel d;
    private f e;
    private b<AnalyseSimpleLog> f;
    private c g;
    private final d<AnalyseSimpleLog> h = new a();

    class a implements d<AnalyseSimpleLog> {
        a() {
        }

        @Override // xyz.adscope.common.f.d
        public void a(List<AnalyseSimpleLog> list) {
            f fVar = f.this;
            fVar.a(list, fVar.d, f.this.f27956a, f.this.f27957b);
        }
    }

    static final class b<E> extends CopyOnWriteArrayList<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f27960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b<E>.a f27961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f27962c;

        private class a extends ICommonTimeoutTask {
            public a(long j) {
                super(j);
            }

            @Override // xyz.adscope.common.v2.thread.timer.task.ICommonTimeoutTask
            protected void onScheduleTimeout() {
                synchronized (b.this) {
                    b.this.b();
                }
            }
        }

        b(int i, long j) {
            this.f27960a = i <= 0 ? 1 : i;
            this.f27961b = new a(j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            this.f27961b.cancelCountDown();
            a(a());
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public boolean add(E e) {
            boolean zAdd;
            synchronized (this) {
                zAdd = super.add(e);
                if (zAdd && size() == 1) {
                    this.f27961b.startCountDown();
                }
                if (zAdd && size() == this.f27960a) {
                    b();
                }
            }
            return zAdd;
        }

        void a(d dVar) {
            this.f27962c = dVar;
        }

        private void a(List<E> list) {
            d dVar = this.f27962c;
            if (dVar != null) {
                dVar.a(list);
            }
        }

        private List<E> a() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this);
                clear();
            }
            return arrayList;
        }
    }

    interface c {
        void a(List<AnalyseSimpleLog> list, AnalyseEventModel analyseEventModel, String str, String str2);
    }

    interface d<E> {
        void a(List<E> list);
    }

    f(String str, String str2, String str3) {
        this.f27956a = str;
        this.f27957b = str2;
        this.f27958c = str3;
    }

    void d(f fVar) {
        this.e = fVar;
    }

    private void b(AnalyseSimpleLog analyseSimpleLog) {
        f fVar = this.e;
        if (fVar != null) {
            fVar.c(analyseSimpleLog);
        }
    }

    void c(AnalyseSimpleLog analyseSimpleLog) {
        this.f.a(this.h);
        if (!a(analyseSimpleLog)) {
            b(analyseSimpleLog);
            return;
        }
        if (analyseSimpleLog != null) {
            analyseSimpleLog.a(this.d.e() + "");
        }
        this.f.add(analyseSimpleLog);
    }

    void a(c cVar) {
        this.g = cVar;
    }

    void a(AnalyseEventModel analyseEventModel) {
        long j;
        this.d = analyseEventModel;
        try {
            j = Long.parseLong(analyseEventModel.f());
        } catch (NumberFormatException unused) {
            j = 0;
        }
        this.f = new b<>(analyseEventModel.b(), j);
    }

    private boolean a(AnalyseSimpleLog analyseSimpleLog) {
        AnalyseAdCommon analyseAdCommonC;
        AnalyseEventModel analyseEventModel = this.d;
        if (analyseEventModel == null || analyseEventModel.d() == null || this.d.d().isEmpty() || !this.d.d().contains(analyseSimpleLog.b())) {
            return false;
        }
        int iE = this.d.e();
        String strB = this.f27958c;
        if ((analyseSimpleLog instanceof AnalyseAdEventLog) && (analyseAdCommonC = ((AnalyseAdEventLog) analyseSimpleLog).c()) != null) {
            strB = analyseAdCommonC.b();
        }
        return RandomProbability.rollByCRCString(iE, strB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<AnalyseSimpleLog> list, AnalyseEventModel analyseEventModel, String str, String str2) {
        c cVar = this.g;
        if (cVar != null) {
            cVar.a(list, analyseEventModel, str, str2);
        }
    }
}
