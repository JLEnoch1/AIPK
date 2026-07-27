package freemarker.core;

import defpackage.bj4;
import defpackage.bu3;
import defpackage.dj4;
import defpackage.du3;
import defpackage.ej4;
import defpackage.eu3;
import defpackage.fj4;
import defpackage.iq3;
import defpackage.jt3;
import defpackage.kt3;
import defpackage.lu3;
import defpackage.nu3;
import defpackage.ou3;
import defpackage.pt3;
import defpackage.ut3;
import defpackage.zi4;
import freemarker.core.v5;
import freemarker.template.SimpleNumber;
import freemarker.template.SimpleScalar;
import freemarker.template.SimpleSequence;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.Constants;
import java.io.Serializable;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes5.dex */
class BuiltInsForSequences {

    private static abstract class b extends v5 {
        private b() {
        }

        protected final boolean B0(freemarker.template.l lVar, v5.a aVar, Environment environment) throws TemplateException {
            freemarker.template.l lVarA = aVar.a(lVar, environment);
            if (lVarA instanceof freemarker.template.j) {
                return ((freemarker.template.j) lVarA).getAsBoolean();
            }
            if (lVarA == null) {
                throw new _TemplateModelException(z0(), environment, "The filter expression has returned no value (has returned null), rather than a boolean.");
            }
            throw new _TemplateModelException(z0(), environment, "The filter expression had to return a boolean value, but it returned ", new zi4(new bj4(lVarA)), " instead.");
        }
    }

    private static abstract class c extends freemarker.core.o {
        private final int l;

        protected c(int i) {
            this.l = i;
        }

        private freemarker.template.l p0(jt3 jt3Var, Environment environment) throws TemplateException {
            du3 it = jt3Var.iterator();
            freemarker.template.l lVar = null;
            while (it.hasNext()) {
                freemarker.template.l next = it.next();
                if (next != null && (lVar == null || d5.j(next, null, this.l, null, lVar, null, this, true, false, false, false, environment))) {
                    lVar = next;
                }
            }
            return lVar;
        }

        private freemarker.template.l q0(ou3 ou3Var, Environment environment) throws TemplateException {
            freemarker.template.l lVar = null;
            for (int i = 0; i < ou3Var.size(); i++) {
                freemarker.template.l lVar2 = ou3Var.get(i);
                if (lVar2 != null && (lVar == null || d5.j(lVar2, null, this.l, null, lVar, null, this, true, false, false, false, environment))) {
                    lVar = lVar2;
                }
            }
            return lVar;
        }

        @Override // freemarker.core.f5
        freemarker.template.l F(Environment environment) throws TemplateException {
            freemarker.template.l lVarK = this.g.K(environment);
            if (lVarK instanceof jt3) {
                BuiltInsForSequences.d(lVarK);
                return p0((jt3) lVarK, environment);
            }
            if (lVarK instanceof ou3) {
                return q0((ou3) lVarK, environment);
            }
            throw new NonSequenceOrCollectionException(this.g, lVarK, environment);
        }

        @Override // freemarker.core.o
        protected void o0(f5 f5Var) {
            super.o0(f5Var);
            f5Var.J();
        }
    }

    static class d extends y {

        private class a implements bu3 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ou3 f20915a;

            @Override // defpackage.bu3, defpackage.au3
            public Object exec(List list) throws TemplateModelException {
                d.this.g0(list, 1, 2);
                int iIntValue = d.this.h0(list, 0).intValue();
                if (iIntValue < 1) {
                    throw new _TemplateModelException("The 1st argument to ?", d.this.h, " (...) must be at least 1.");
                }
                return new b(this.f20915a, iIntValue, list.size() > 1 ? (freemarker.template.l) list.get(1) : null);
            }

            private a(ou3 ou3Var) {
                this.f20915a = ou3Var;
            }
        }

        private static class b implements ou3 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ou3 f20917a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f20918b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final freemarker.template.l f20919c;
            private final int d;

            class a implements ou3 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final int f20920a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ int f20921b;

                a(int i) {
                    this.f20921b = i;
                    this.f20920a = i * b.this.f20918b;
                }

                @Override // defpackage.ou3
                public freemarker.template.l get(int i) throws TemplateModelException {
                    int i2 = this.f20920a + i;
                    if (i2 < b.this.f20917a.size()) {
                        return b.this.f20917a.get(i2);
                    }
                    if (i2 < b.this.d * b.this.f20918b) {
                        return b.this.f20919c;
                    }
                    return null;
                }

                @Override // defpackage.ou3
                public int size() throws TemplateModelException {
                    return (b.this.f20919c != null || this.f20921b + 1 < b.this.d) ? b.this.f20918b : b.this.f20917a.size() - this.f20920a;
                }
            }

            @Override // defpackage.ou3
            public freemarker.template.l get(int i) throws TemplateModelException {
                if (i >= this.d) {
                    return null;
                }
                return new a(i);
            }

            @Override // defpackage.ou3
            public int size() throws TemplateModelException {
                return this.d;
            }

            private b(ou3 ou3Var, int i, freemarker.template.l lVar) throws TemplateModelException {
                this.f20917a = ou3Var;
                this.f20918b = i;
                this.f20919c = lVar;
                this.d = ((ou3Var.size() + i) - 1) / i;
            }
        }

        d() {
        }

        @Override // freemarker.core.y
        freemarker.template.l p0(ou3 ou3Var) throws TemplateModelException {
            return new a(ou3Var);
        }
    }

    static class e extends b {

        class a implements du3 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            boolean f20923a = true;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            boolean f20924b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            freemarker.template.l f20925c;
            boolean d;
            final /* synthetic */ du3 e;
            final /* synthetic */ v5.a f;
            final /* synthetic */ Environment g;

            a(du3 du3Var, v5.a aVar, Environment environment) {
                this.e = du3Var;
                this.f = aVar;
                this.g = environment;
            }

            /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
            
                r7.f20925c = r0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
            
                r0 = true;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            private void a() throws freemarker.template.TemplateModelException {
                /*
                    r7 = this;
                    boolean r0 = r7.f20924b
                    if (r0 == 0) goto L5
                    return
                L5:
                    boolean r0 = r7.f20923a
                    r1 = 0
                    r2 = 1
                    if (r0 == 0) goto L3f
                Lb:
                    du3 r0 = r7.e
                    boolean r0 = r0.hasNext()
                    r3 = 0
                    if (r0 == 0) goto L35
                    du3 r0 = r7.e
                    freemarker.template.l r0 = r0.next()
                    freemarker.core.BuiltInsForSequences$e r4 = freemarker.core.BuiltInsForSequences.e.this     // Catch: freemarker.template.TemplateException -> L2a
                    freemarker.core.v5$a r5 = r7.f     // Catch: freemarker.template.TemplateException -> L2a
                    freemarker.core.Environment r6 = r7.g     // Catch: freemarker.template.TemplateException -> L2a
                    boolean r4 = r4.B0(r0, r5, r6)     // Catch: freemarker.template.TemplateException -> L2a
                    if (r4 != 0) goto Lb
                    r7.f20925c = r0     // Catch: freemarker.template.TemplateException -> L2a
                    r0 = 1
                    goto L36
                L2a:
                    r0 = move-exception
                    freemarker.core._TemplateModelException r1 = new freemarker.core._TemplateModelException
                    freemarker.core.Environment r2 = r7.g
                    java.lang.String r3 = "Failed to transform element"
                    r1.<init>(r0, r2, r3)
                    throw r1
                L35:
                    r0 = 0
                L36:
                    r7.f20923a = r3
                    if (r0 != 0) goto L54
                    r7.d = r2
                    r7.f20925c = r1
                    goto L54
                L3f:
                    du3 r0 = r7.e
                    boolean r0 = r0.hasNext()
                    if (r0 == 0) goto L50
                    du3 r0 = r7.e
                    freemarker.template.l r0 = r0.next()
                    r7.f20925c = r0
                    goto L54
                L50:
                    r7.d = r2
                    r7.f20925c = r1
                L54:
                    r7.f20924b = r2
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: freemarker.core.BuiltInsForSequences.e.a.a():void");
            }

            @Override // defpackage.du3
            public boolean hasNext() throws TemplateModelException {
                a();
                return !this.d;
            }

            @Override // defpackage.du3
            public freemarker.template.l next() throws TemplateModelException {
                a();
                if (this.d) {
                    throw new IllegalStateException("next() was called when hasNext() is false");
                }
                this.f20924b = false;
                return this.f20925c;
            }
        }

        e() {
            super();
        }

        @Override // freemarker.core.v5
        protected freemarker.template.l x0(du3 du3Var, freemarker.template.l lVar, boolean z, v5.a aVar, Environment environment) throws TemplateException {
            if (A0()) {
                return new j6(new a(du3Var, aVar, environment), z);
            }
            if (!z) {
                throw k8.q(this);
            }
            ArrayList arrayList = new ArrayList();
            while (true) {
                if (!du3Var.hasNext()) {
                    break;
                }
                freemarker.template.l next = du3Var.next();
                if (!B0(next, aVar, environment)) {
                    arrayList.add(next);
                    while (du3Var.hasNext()) {
                        arrayList.add(du3Var.next());
                    }
                }
            }
            return new eu3(arrayList);
        }
    }

    static class f extends b {

        class a implements du3 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            boolean f20926a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            freemarker.template.l f20927b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            boolean f20928c;
            final /* synthetic */ du3 d;
            final /* synthetic */ v5.a e;
            final /* synthetic */ Environment f;

            a(du3 du3Var, v5.a aVar, Environment environment) {
                this.d = du3Var;
                this.e = aVar;
                this.f = environment;
            }

            private void a() throws TemplateModelException {
                if (this.f20926a) {
                    return;
                }
                boolean z = false;
                do {
                    if (this.d.hasNext()) {
                        freemarker.template.l next = this.d.next();
                        try {
                            if (f.this.B0(next, this.e, this.f)) {
                                this.f20927b = next;
                            }
                        } catch (TemplateException e) {
                            throw new _TemplateModelException(e, this.f, "Failed to transform element");
                        }
                    } else {
                        this.f20928c = true;
                        this.f20927b = null;
                    }
                    z = true;
                } while (!z);
                this.f20926a = true;
            }

            @Override // defpackage.du3
            public boolean hasNext() throws TemplateModelException {
                a();
                return !this.f20928c;
            }

            @Override // defpackage.du3
            public freemarker.template.l next() throws TemplateModelException {
                a();
                if (this.f20928c) {
                    throw new IllegalStateException("next() was called when hasNext() is false");
                }
                this.f20926a = false;
                return this.f20927b;
            }
        }

        f() {
            super();
        }

        @Override // freemarker.core.v5
        protected freemarker.template.l x0(du3 du3Var, freemarker.template.l lVar, boolean z, v5.a aVar, Environment environment) throws TemplateException {
            if (A0()) {
                return new j6(new a(du3Var, aVar, environment), z);
            }
            if (!z) {
                throw k8.q(this);
            }
            ArrayList arrayList = new ArrayList();
            while (du3Var.hasNext()) {
                freemarker.template.l next = du3Var.next();
                if (B0(next, aVar, environment)) {
                    arrayList.add(next);
                }
            }
            return new eu3(arrayList);
        }
    }

    static class g extends freemarker.core.o {
        g() {
        }

        private freemarker.template.l p0(jt3 jt3Var) throws TemplateModelException {
            du3 it = jt3Var.iterator();
            if (it.hasNext()) {
                return it.next();
            }
            return null;
        }

        private freemarker.template.l q0(ou3 ou3Var) throws TemplateModelException {
            if (ou3Var.size() == 0) {
                return null;
            }
            return ou3Var.get(0);
        }

        @Override // freemarker.core.f5
        freemarker.template.l F(Environment environment) throws TemplateException {
            freemarker.template.l lVarK = this.g.K(environment);
            if ((lVarK instanceof ou3) && !BuiltInsForSequences.e(lVarK)) {
                return q0((ou3) lVarK);
            }
            if (lVarK instanceof jt3) {
                return p0((jt3) lVarK);
            }
            throw new NonSequenceOrCollectionException(this.g, lVarK, environment);
        }

        @Override // freemarker.core.o
        protected void o0(f5 f5Var) {
            super.o0(f5Var);
            f5Var.J();
        }
    }

    static class h extends a0 {

        private class a implements bu3 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Environment f20929a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final jt3 f20930b;

            @Override // defpackage.bu3, defpackage.au3
            public Object exec(List list) throws TemplateModelException {
                h.this.g0(list, 1, 3);
                String strK0 = h.this.k0(list, 0);
                String strJ0 = h.this.j0(list, 1);
                String strJ02 = h.this.j0(list, 2);
                StringBuilder sb = new StringBuilder();
                du3 it = this.f20930b.iterator();
                boolean z = false;
                int i = 0;
                while (it.hasNext()) {
                    freemarker.template.l next = it.next();
                    if (next != null) {
                        if (z) {
                            sb.append(strK0);
                        } else {
                            z = true;
                        }
                        try {
                            sb.append(d5.g(next, null, null, this.f20929a));
                        } catch (TemplateException e) {
                            throw new _TemplateModelException(e, "\"?", h.this.h, "\" failed at index ", Integer.valueOf(i), " with this error:\n\n", "---begin-message---\n", new ej4(e), "\n---end-message---");
                        }
                    }
                    i++;
                }
                if (z) {
                    if (strJ02 != null) {
                        sb.append(strJ02);
                    }
                } else if (strJ0 != null) {
                    sb.append(strJ0);
                }
                return new SimpleScalar(sb.toString());
            }

            private a(Environment environment, jt3 jt3Var) {
                this.f20929a = environment;
                this.f20930b = jt3Var;
            }
        }

        h() {
        }

        @Override // freemarker.core.f5
        freemarker.template.l F(Environment environment) throws TemplateException {
            freemarker.template.l lVarK = this.g.K(environment);
            if (lVarK instanceof jt3) {
                BuiltInsForSequences.d(lVarK);
                return new a(environment, (jt3) lVarK);
            }
            if (lVarK instanceof ou3) {
                return new a(environment, new CollectionAndSequence((ou3) lVarK));
            }
            throw new NonSequenceOrCollectionException(this.g, lVarK, environment);
        }

        @Override // freemarker.core.a0
        protected void p0() {
            this.g.J();
        }
    }

    static class i extends y {
        i() {
        }

        @Override // freemarker.core.y
        freemarker.template.l p0(ou3 ou3Var) throws TemplateModelException {
            int size = ou3Var.size();
            if (size == 0) {
                return null;
            }
            return ou3Var.get(size - 1);
        }
    }

    static class j extends v5 {

        class a implements du3 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ du3 f20932a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ v5.a f20933b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Environment f20934c;

            a(du3 du3Var, v5.a aVar, Environment environment) {
                this.f20932a = du3Var;
                this.f20933b = aVar;
                this.f20934c = environment;
            }

            @Override // defpackage.du3
            public boolean hasNext() throws TemplateModelException {
                return this.f20932a.hasNext();
            }

            @Override // defpackage.du3
            public freemarker.template.l next() throws TemplateModelException {
                try {
                    return j.this.C0(this.f20932a, this.f20933b, this.f20934c);
                } catch (TemplateException e) {
                    throw new _TemplateModelException(e, this.f20934c, "Failed to transform element");
                }
            }
        }

        j() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public freemarker.template.l C0(du3 du3Var, v5.a aVar, Environment environment) throws TemplateException {
            freemarker.template.l lVarA = aVar.a(du3Var.next(), environment);
            if (lVarA != null) {
                return lVarA;
            }
            throw new _TemplateModelException(z0(), environment, "The element mapper function has returned no return value (has returned null).");
        }

        @Override // freemarker.core.v5
        protected freemarker.template.l x0(du3 du3Var, freemarker.template.l lVar, boolean z, v5.a aVar, Environment environment) throws TemplateException {
            if (A0()) {
                a aVar2 = new a(du3Var, aVar, environment);
                return lVar instanceof kt3 ? new h6(aVar2, (kt3) lVar, z) : lVar instanceof ou3 ? new i6(aVar2, (ou3) lVar) : new j6(aVar2, z);
            }
            if (!z) {
                throw k8.q(this);
            }
            ArrayList arrayList = new ArrayList();
            while (du3Var.hasNext()) {
                arrayList.add(C0(du3Var, aVar, environment));
            }
            return new eu3(arrayList);
        }
    }

    static class k extends c {
        public k() {
            super(4);
        }
    }

    static class l extends c {
        public l() {
            super(3);
        }
    }

    static class m extends y {

        private static class a implements ou3 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ou3 f20935a;

            a(ou3 ou3Var) {
                this.f20935a = ou3Var;
            }

            @Override // defpackage.ou3
            public freemarker.template.l get(int i) throws TemplateModelException {
                return this.f20935a.get((r0.size() - 1) - i);
            }

            @Override // defpackage.ou3
            public int size() throws TemplateModelException {
                return this.f20935a.size();
            }
        }

        m() {
        }

        @Override // freemarker.core.y
        freemarker.template.l p0(ou3 ou3Var) {
            return ou3Var instanceof a ? ((a) ou3Var).f20935a : new a(ou3Var);
        }
    }

    static class n extends a0 {

        private class a implements bu3 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private jt3 f20936a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Environment f20937b;

            @Override // defpackage.bu3, defpackage.au3
            public Object exec(List list) throws TemplateModelException {
                n.this.f0(list, 1);
                int i = 0;
                freemarker.template.l lVar = (freemarker.template.l) list.get(0);
                du3 it = this.f20936a.iterator();
                while (it.hasNext()) {
                    if (BuiltInsForSequences.f(i, it.next(), lVar, this.f20937b)) {
                        return freemarker.template.j.l0;
                    }
                    i++;
                }
                return freemarker.template.j.j0;
            }

            private a(jt3 jt3Var, Environment environment) {
                this.f20936a = jt3Var;
                this.f20937b = environment;
            }
        }

        private class b implements bu3 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private ou3 f20939a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Environment f20940b;

            @Override // defpackage.bu3, defpackage.au3
            public Object exec(List list) throws TemplateModelException {
                n.this.f0(list, 1);
                freemarker.template.l lVar = (freemarker.template.l) list.get(0);
                int size = this.f20939a.size();
                for (int i = 0; i < size; i++) {
                    if (BuiltInsForSequences.f(i, this.f20939a.get(i), lVar, this.f20940b)) {
                        return freemarker.template.j.l0;
                    }
                }
                return freemarker.template.j.j0;
            }

            private b(ou3 ou3Var, Environment environment) {
                this.f20939a = ou3Var;
                this.f20940b = environment;
            }
        }

        n() {
        }

        @Override // freemarker.core.f5
        freemarker.template.l F(Environment environment) throws TemplateException {
            freemarker.template.l lVarK = this.g.K(environment);
            if ((lVarK instanceof ou3) && !BuiltInsForSequences.e(lVarK)) {
                return new b((ou3) lVarK, environment);
            }
            if (lVarK instanceof jt3) {
                return new a((jt3) lVarK, environment);
            }
            throw new NonSequenceOrCollectionException(this.g, lVarK, environment);
        }

        @Override // freemarker.core.a0
        protected void p0() {
            this.g.J();
        }
    }

    static class o extends a0 {
        private boolean l;

        private class a implements bu3 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            protected final ou3 f20942a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            protected final jt3 f20943b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            protected final Environment f20944c;

            private int h(freemarker.template.l lVar, int i) throws TemplateModelException {
                int size = this.f20942a.size();
                if (!o.this.l) {
                    if (i >= size) {
                        i = size - 1;
                    }
                    if (i < 0) {
                        return -1;
                    }
                } else {
                    if (i >= size) {
                        return -1;
                    }
                    if (i < 0) {
                        i = 0;
                    }
                }
                return j(lVar, i, size);
            }

            private int j(freemarker.template.l lVar, int i, int i2) throws TemplateModelException {
                if (o.this.l) {
                    while (i < i2) {
                        if (BuiltInsForSequences.f(i, this.f20942a.get(i), lVar, this.f20944c)) {
                            return i;
                        }
                        i++;
                    }
                    return -1;
                }
                while (i >= 0) {
                    if (BuiltInsForSequences.f(i, this.f20942a.get(i), lVar, this.f20944c)) {
                        return i;
                    }
                    i--;
                }
                return -1;
            }

            int b(freemarker.template.l lVar) throws TemplateModelException {
                return e(lVar, 0, Integer.MAX_VALUE);
            }

            protected int d(freemarker.template.l lVar, int i) throws TemplateModelException {
                return o.this.l ? e(lVar, i, Integer.MAX_VALUE) : e(lVar, 0, i);
            }

            protected int e(freemarker.template.l lVar, int i, int i2) throws TemplateModelException {
                int i3 = -1;
                if (i2 < 0) {
                    return -1;
                }
                du3 it = this.f20943b.iterator();
                for (int i4 = 0; it.hasNext() && i4 <= i2; i4++) {
                    freemarker.template.l next = it.next();
                    if (i4 >= i && BuiltInsForSequences.f(i4, next, lVar, this.f20944c)) {
                        if (o.this.l) {
                            return i4;
                        }
                        i3 = i4;
                    }
                }
                return i3;
            }

            @Override // defpackage.bu3, defpackage.au3
            public final Object exec(List list) throws TemplateModelException {
                int iG;
                int size = list.size();
                o.this.e0(size, 1, 2);
                freemarker.template.l lVar = (freemarker.template.l) list.get(0);
                if (size > 1) {
                    int iIntValue = o.this.h0(list, 1).intValue();
                    iG = this.f20942a != null ? h(lVar, iIntValue) : d(lVar, iIntValue);
                } else {
                    iG = this.f20942a != null ? g(lVar) : b(lVar);
                }
                return iG == -1 ? Constants.f : new SimpleNumber(iG);
            }

            int g(freemarker.template.l lVar) throws TemplateModelException {
                int size = this.f20942a.size();
                return j(lVar, o.this.l ? 0 : size - 1, size);
            }

            private a(Environment environment) throws TemplateException {
                freemarker.template.l lVarK = o.this.g.K(environment);
                jt3 jt3Var = null;
                ou3 ou3Var = (!(lVarK instanceof ou3) || BuiltInsForSequences.e(lVarK)) ? null : (ou3) lVarK;
                this.f20942a = ou3Var;
                if (ou3Var == null && (lVarK instanceof jt3)) {
                    jt3Var = (jt3) lVarK;
                }
                this.f20943b = jt3Var;
                if (ou3Var == null && jt3Var == null) {
                    throw new NonSequenceOrCollectionException(o.this.g, lVarK, environment);
                }
                this.f20944c = environment;
            }
        }

        o(boolean z) {
            this.l = z;
        }

        @Override // freemarker.core.f5
        freemarker.template.l F(Environment environment) throws TemplateException {
            return new a(environment);
        }

        @Override // freemarker.core.a0
        protected void p0() {
            this.g.J();
        }
    }

    static class p extends freemarker.core.o {
        private boolean l;

        p() {
        }

        @Override // freemarker.core.f5
        freemarker.template.l F(Environment environment) throws TemplateException {
            freemarker.template.l lVarK = this.g.K(environment);
            if ((lVarK instanceof ou3) && !BuiltInsForSequences.e(lVarK)) {
                return lVarK;
            }
            if (!(lVarK instanceof jt3)) {
                throw new NonSequenceOrCollectionException(this.g, lVarK, environment);
            }
            jt3 jt3Var = (jt3) lVarK;
            if (this.l) {
                return jt3Var instanceof e6 ? ((e6) jt3Var).g() : jt3Var instanceof kt3 ? new h6(new k6(jt3Var), (kt3) jt3Var, true) : new j6(new k6(jt3Var), true);
            }
            SimpleSequence simpleSequence = jt3Var instanceof kt3 ? new SimpleSequence(((kt3) jt3Var).size()) : new SimpleSequence();
            du3 it = jt3Var.iterator();
            while (it.hasNext()) {
                simpleSequence.add(it.next());
            }
            return simpleSequence;
        }

        @Override // freemarker.core.f5
        void J() {
            this.l = true;
        }

        @Override // freemarker.core.o
        protected void o0(f5 f5Var) {
            super.o0(f5Var);
            f5Var.J();
        }
    }

    static class q extends sortBI {

        class a implements bu3 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            ou3 f20945a;

            a(ou3 ou3Var) {
                this.f20945a = ou3Var;
            }

            @Override // defpackage.bu3, defpackage.au3
            public Object exec(List list) throws TemplateModelException {
                String[] strArr;
                if (list.size() < 1) {
                    throw k8.j("?" + q.this.h, list.size(), 1);
                }
                Object obj = list.get(0);
                if (obj instanceof nu3) {
                    strArr = new String[]{((nu3) obj).getAsString()};
                } else {
                    if (!(obj instanceof ou3)) {
                        throw new _TemplateModelException("The argument to ?", q.this.h, "(key) must be a string (the name of the subvariable), or a sequence of strings (the \"path\" to the subvariable).");
                    }
                    ou3 ou3Var = (ou3) obj;
                    int size = ou3Var.size();
                    String[] strArr2 = new String[size];
                    for (int i = 0; i < size; i++) {
                        freemarker.template.l lVar = ou3Var.get(i);
                        try {
                            strArr2[i] = ((nu3) lVar).getAsString();
                        } catch (ClassCastException unused) {
                            if (!(lVar instanceof nu3)) {
                                throw new _TemplateModelException("The argument to ?", q.this.h, "(key), when it's a sequence, must be a sequence of strings, but the item at index ", Integer.valueOf(i), " is not a string.");
                            }
                        }
                    }
                    strArr = strArr2;
                }
                return sortBI.r0(this.f20945a, strArr);
            }
        }

        q() {
        }

        @Override // freemarker.core.BuiltInsForSequences.sortBI, freemarker.core.y
        freemarker.template.l p0(ou3 ou3Var) {
            return new a(ou3Var);
        }
    }

    static class r extends b {

        class a implements du3 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            boolean f20947a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            freemarker.template.l f20948b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            boolean f20949c;
            final /* synthetic */ du3 d;
            final /* synthetic */ v5.a e;
            final /* synthetic */ Environment f;

            a(du3 du3Var, v5.a aVar, Environment environment) {
                this.d = du3Var;
                this.e = aVar;
                this.f = environment;
            }

            private void a() throws TemplateModelException {
                if (this.f20947a) {
                    return;
                }
                if (this.d.hasNext()) {
                    freemarker.template.l next = this.d.next();
                    try {
                        if (r.this.B0(next, this.e, this.f)) {
                            this.f20948b = next;
                        } else {
                            this.f20949c = true;
                            this.f20948b = null;
                        }
                    } catch (TemplateException e) {
                        throw new _TemplateModelException(e, this.f, "Failed to transform element");
                    }
                } else {
                    this.f20949c = true;
                    this.f20948b = null;
                }
                this.f20947a = true;
            }

            @Override // defpackage.du3
            public boolean hasNext() throws TemplateModelException {
                a();
                return !this.f20949c;
            }

            @Override // defpackage.du3
            public freemarker.template.l next() throws TemplateModelException {
                a();
                if (this.f20949c) {
                    throw new IllegalStateException("next() was called when hasNext() is false");
                }
                this.f20947a = false;
                return this.f20948b;
            }
        }

        r() {
            super();
        }

        @Override // freemarker.core.v5
        protected freemarker.template.l x0(du3 du3Var, freemarker.template.l lVar, boolean z, v5.a aVar, Environment environment) throws TemplateException {
            if (A0()) {
                return new j6(new a(du3Var, aVar, environment), z);
            }
            if (!z) {
                throw k8.q(this);
            }
            ArrayList arrayList = new ArrayList();
            while (du3Var.hasNext()) {
                freemarker.template.l next = du3Var.next();
                if (!B0(next, aVar, environment)) {
                    break;
                }
                arrayList.add(next);
            }
            return new eu3(arrayList);
        }
    }

    static class sortBI extends y {

        private static class BooleanKVPComparator implements Comparator, Serializable {
            private BooleanKVPComparator() {
            }

            @Override // java.util.Comparator
            public int compare(Object obj, Object obj2) {
                boolean zBooleanValue = ((Boolean) ((a) obj).f20950a).booleanValue();
                boolean zBooleanValue2 = ((Boolean) ((a) obj2).f20950a).booleanValue();
                return zBooleanValue ? !zBooleanValue2 ? 1 : 0 : zBooleanValue2 ? -1 : 0;
            }
        }

        private static class DateKVPComparator implements Comparator, Serializable {
            private DateKVPComparator() {
            }

            @Override // java.util.Comparator
            public int compare(Object obj, Object obj2) {
                return ((Date) ((a) obj).f20950a).compareTo((Date) ((a) obj2).f20950a);
            }
        }

        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Object f20950a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Object f20951b;

            private a(Object obj, Object obj2) {
                this.f20950a = obj;
                this.f20951b = obj2;
            }
        }

        private static class b implements Comparator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Collator f20952a;

            b(Collator collator) {
                this.f20952a = collator;
            }

            @Override // java.util.Comparator
            public int compare(Object obj, Object obj2) {
                return this.f20952a.compare(((a) obj).f20950a, ((a) obj2).f20950a);
            }
        }

        private static class c implements Comparator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private freemarker.core.c f20953a;

            @Override // java.util.Comparator
            public int compare(Object obj, Object obj2) {
                try {
                    return this.f20953a.d((Number) ((a) obj).f20950a, (Number) ((a) obj2).f20950a);
                } catch (TemplateException e) {
                    throw new ClassCastException("Failed to compare numbers: " + e);
                }
            }

            private c(freemarker.core.c cVar) {
                this.f20953a = cVar;
            }
        }

        sortBI() {
        }

        static TemplateModelException q0(int i, String str, String str2, int i2, freemarker.template.l lVar) {
            String str3;
            String str4;
            if (i == 0) {
                str3 = "value";
                str4 = "values";
            } else {
                str3 = "key value";
                str4 = "key values";
            }
            return new _TemplateModelException(t0(i, i2), "All ", str4, " in the sequence must be ", str2, ", because the first ", str3, " was that. However, the ", str3, " of the current item isn't a ", str, " but a ", new bj4(lVar), ".");
        }

        static ou3 r0(ou3 ou3Var, String[] strArr) throws TemplateModelException {
            int size = ou3Var.size();
            if (size == 0) {
                return ou3Var;
            }
            ArrayList arrayList = new ArrayList(size);
            int length = strArr == null ? 0 : strArr.length;
            Comparator booleanKVPComparator = null;
            char c2 = 0;
            for (int i = 0; i < size; i++) {
                freemarker.template.l lVar = ou3Var.get(i);
                freemarker.template.l lVar2 = lVar;
                for (int i2 = 0; i2 < length; i2++) {
                    try {
                        lVar2 = ((ut3) lVar2).get(strArr[i2]);
                        if (lVar2 == null) {
                            throw new _TemplateModelException(t0(length, i), "The " + iq3.G(strArr[i2]), " subvariable was null or missing.");
                        }
                    } catch (ClassCastException e) {
                        if (lVar2 instanceof ut3) {
                            throw e;
                        }
                        Object[] objArr = new Object[6];
                        objArr[0] = t0(length, i);
                        objArr[1] = i2 == 0 ? "Sequence items must be hashes when using ?sort_by. " : "The " + iq3.G(strArr[i2 - 1]);
                        objArr[2] = " subvariable is not a hash, so ?sort_by ";
                        objArr[3] = "can't proceed with getting the ";
                        objArr[4] = new fj4(strArr[i2]);
                        objArr[5] = " subvariable.";
                        throw new _TemplateModelException(objArr);
                    }
                }
                if (c2 == 0) {
                    if (lVar2 instanceof nu3) {
                        booleanKVPComparator = new b(Environment.f2().d2());
                        c2 = 1;
                    } else if (lVar2 instanceof lu3) {
                        booleanKVPComparator = new c(Environment.f2().q());
                        c2 = 2;
                    } else {
                        if (lVar2 instanceof pt3) {
                            booleanKVPComparator = new DateKVPComparator();
                            c2 = 3;
                        } else {
                            if (!(lVar2 instanceof freemarker.template.j)) {
                                throw new _TemplateModelException(t0(length, i), "Values used for sorting must be numbers, strings, date/times or booleans.");
                            }
                            booleanKVPComparator = new BooleanKVPComparator();
                            c2 = 4;
                        }
                    }
                }
                if (c2 == 1) {
                    try {
                        arrayList.add(new a(((nu3) lVar2).getAsString(), lVar));
                    } catch (ClassCastException e2) {
                        if (lVar2 instanceof nu3) {
                            throw e2;
                        }
                        throw q0(length, ResIdentify.RES_TYPE_STRING, "strings", i, lVar2);
                    }
                } else if (c2 == 2) {
                    try {
                        arrayList.add(new a(((lu3) lVar2).getAsNumber(), lVar));
                    } catch (ClassCastException unused) {
                        if (!(lVar2 instanceof lu3)) {
                            throw q0(length, "number", "numbers", i, lVar2);
                        }
                    }
                } else if (c2 == 3) {
                    try {
                        arrayList.add(new a(((pt3) lVar2).k(), lVar));
                    } catch (ClassCastException unused2) {
                        if (!(lVar2 instanceof pt3)) {
                            throw q0(length, "date/time", "date/times", i, lVar2);
                        }
                    }
                } else {
                    if (c2 != 4) {
                        throw new BugException("Unexpected key type");
                    }
                    try {
                        arrayList.add(new a(Boolean.valueOf(((freemarker.template.j) lVar2).getAsBoolean()), lVar));
                    } catch (ClassCastException unused3) {
                        if (!(lVar2 instanceof freemarker.template.j)) {
                            throw q0(length, "boolean", "booleans", i, lVar2);
                        }
                    }
                }
            }
            try {
                Collections.sort(arrayList, booleanKVPComparator);
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList.set(i3, ((a) arrayList.get(i3)).f20951b);
                }
                return new eu3(arrayList);
            } catch (Exception e3) {
                throw new _TemplateModelException(e3, s0(length), "Unexpected error while sorting:" + e3);
            }
        }

        static Object[] s0(int i) {
            Object[] objArr = new Object[2];
            objArr[0] = i == 0 ? "?sort" : "?sort_by(...)";
            objArr[1] = " failed: ";
            return objArr;
        }

        static Object[] t0(int i, int i2) {
            Object[] objArr = new Object[4];
            objArr[0] = i == 0 ? "?sort" : "?sort_by(...)";
            objArr[1] = " failed at sequence index ";
            objArr[2] = Integer.valueOf(i2);
            objArr[3] = i2 == 0 ? ": " : " (0-based): ";
            return objArr;
        }

        @Override // freemarker.core.y
        freemarker.template.l p0(ou3 ou3Var) throws TemplateModelException {
            return r0(ou3Var, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(freemarker.template.l lVar) throws TemplateModelException {
        if (lVar instanceof RightUnboundedRangeModel) {
            throw new _TemplateModelException("The input sequence is a right-unbounded numerical range, thus, it's infinitely long, and can't processed with this built-in.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean e(freemarker.template.l lVar) {
        return (lVar instanceof freemarker.ext.beans.q) && !((freemarker.ext.beans.q) lVar).n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean f(int i2, freemarker.template.l lVar, freemarker.template.l lVar2, Environment environment) throws TemplateModelException {
        try {
            return d5.j(lVar, null, 1, null, lVar2, null, null, false, true, true, true, environment);
        } catch (TemplateException e2) {
            throw new _TemplateModelException(e2, "This error has occurred when comparing sequence item at 0-based index ", Integer.valueOf(i2), " to the searched item:\n", new dj4(e2));
        }
    }
}
