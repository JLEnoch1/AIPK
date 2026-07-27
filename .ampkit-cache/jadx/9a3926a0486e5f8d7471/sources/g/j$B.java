package g;

import e.AbstractC0227j$a;
import e.AbstractC0233j$g;
import e.C0232j$f;
import e.C0240j$n;
import e.C0244j$r;
import f.C0258j$f;
import f.C0260j$h;
import f.C0262j$j;
import f.C0264j$l;
import f.C0265j$m;
import f.C0266j$n;
import f.C0268j$p;
import f.InterfaceC0274j$v;
import j$.util.function.BiConsumer;
import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.Iterator;
import java.util.OptionalDouble;
import java.util.Spliterator;
import java.util.function.BiConsumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.DoublePredicate;
import java.util.function.DoubleToIntFunction;
import java.util.function.DoubleToLongFunction;
import java.util.function.DoubleUnaryOperator;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;
import java.util.stream.BaseStream;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j$B implements DoubleStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j$C f10160a;

    private /* synthetic */ j$B(j$C j_c) {
        this.f10160a = j_c;
    }

    public static /* synthetic */ j$B g(j$C j_c) {
        if (j_c == null) {
            return null;
        }
        return new j$B(j_c);
    }

    @Override // java.util.stream.DoubleStream
    public final boolean allMatch(DoublePredicate doublePredicate) {
        j$C j_c = this.f10160a;
        C0264j$l c0264j$lA = C0264j$l.a(doublePredicate);
        j$A j_a = (j$A) j_c;
        j_a.getClass();
        return ((Boolean) j_a.v0(AbstractC0350j$s0.i0(c0264j$lA, EnumC0338j$p0.ALL))).booleanValue();
    }

    @Override // java.util.stream.DoubleStream
    public final boolean anyMatch(DoublePredicate doublePredicate) {
        j$C j_c = this.f10160a;
        C0264j$l c0264j$lA = C0264j$l.a(doublePredicate);
        j$A j_a = (j$A) j_c;
        j_a.getClass();
        return ((Boolean) j_a.v0(AbstractC0350j$s0.i0(c0264j$lA, EnumC0338j$p0.ANY))).booleanValue();
    }

    @Override // java.util.stream.DoubleStream
    public final OptionalDouble average() {
        C0240j$n c0240j$nA;
        j$A j_a = (j$A) this.f10160a;
        j_a.getClass();
        double[] dArr = (double[]) j_a.Q0(new C0281j$b(5), new C0281j$b(6), new C0281j$b(7));
        if (dArr[2] > 0.0d) {
            int i6 = AbstractC0317j$k.f10393a;
            double d6 = dArr[0] + dArr[1];
            double d7 = dArr[dArr.length - 1];
            if (Double.isNaN(d6) && Double.isInfinite(d7)) {
                d6 = d7;
            }
            c0240j$nA = C0240j$n.d(d6 / dArr[2]);
        } else {
            c0240j$nA = C0240j$n.a();
        }
        return AbstractC0227j$a.u(c0240j$nA);
    }

    @Override // java.util.stream.DoubleStream
    public final Stream boxed() {
        j$A j_a = (j$A) this.f10160a;
        j_a.getClass();
        return j$L2.g(new C0353j$t(j_a, j$P2.f10267u | j$P2.f10265s, new j$F0(22), 0));
    }

    @Override // java.util.stream.BaseStream, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        ((AbstractC0285j$c) this.f10160a).close();
    }

    @Override // java.util.stream.DoubleStream
    public final /* synthetic */ Object collect(Supplier supplier, ObjDoubleConsumer objDoubleConsumer, BiConsumer biConsumer) {
        return ((j$A) this.f10160a).Q0(f.j$U.a(supplier), f.j$M.a(objDoubleConsumer), BiConsumer.VivifiedWrapper.convert(biConsumer));
    }

    @Override // java.util.stream.DoubleStream
    public final long count() {
        j$A j_a = (j$A) this.f10160a;
        j_a.getClass();
        return new C0361j$v(j_a, j$P2.f10267u | j$P2.f10265s, new C0281j$b(4), 0).sum();
    }

    @Override // java.util.stream.DoubleStream
    public final DoubleStream distinct() {
        j$A j_a = (j$A) this.f10160a;
        j_a.getClass();
        j$F0 j_f0 = new j$F0(22);
        int i6 = j$P2.f10267u;
        int i7 = j$P2.f10265s;
        return g(new C0349j$s((j$T1) new C0353j$t(j_a, i6 | i7, j_f0, 0).O0(), i6 | i7, new C0281j$b(8), 6));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        j$C j_c = this.f10160a;
        if (obj instanceof j$B) {
            obj = ((j$B) obj).f10160a;
        }
        return j_c.equals(obj);
    }

    @Override // java.util.stream.DoubleStream
    public final DoubleStream filter(DoublePredicate doublePredicate) {
        j$C j_c = this.f10160a;
        C0264j$l c0264j$lA = C0264j$l.a(doublePredicate);
        j$A j_a = (j$A) j_c;
        j_a.getClass();
        c0264j$lA.getClass();
        return g(new C0349j$s(j_a, j$P2.f10271y, c0264j$lA, 2));
    }

    @Override // java.util.stream.DoubleStream
    public final OptionalDouble findAny() {
        return AbstractC0227j$a.u((C0240j$n) ((j$A) this.f10160a).v0(new j$D(false, 4, C0240j$n.a(), new j$F0(25), new C0281j$b(10))));
    }

    @Override // java.util.stream.DoubleStream
    public final OptionalDouble findFirst() {
        return AbstractC0227j$a.u((C0240j$n) ((j$A) this.f10160a).v0(new j$D(true, 4, C0240j$n.a(), new j$F0(25), new C0281j$b(10))));
    }

    @Override // java.util.stream.DoubleStream
    public final DoubleStream flatMap(DoubleFunction doubleFunction) {
        j$C j_c = this.f10160a;
        C0262j$j c0262j$jA = C0262j$j.a(doubleFunction);
        j$A j_a = (j$A) j_c;
        j_a.getClass();
        return g(new C0349j$s(j_a, j$P2.f10267u | j$P2.f10265s | j$P2.f10271y, c0262j$jA, 1));
    }

    @Override // java.util.stream.DoubleStream
    public final /* synthetic */ void forEach(DoubleConsumer doubleConsumer) {
        this.f10160a.d(C0260j$h.b(doubleConsumer));
    }

    @Override // java.util.stream.DoubleStream
    public final /* synthetic */ void forEachOrdered(DoubleConsumer doubleConsumer) {
        this.f10160a.h(C0260j$h.b(doubleConsumer));
    }

    public final /* synthetic */ int hashCode() {
        return this.f10160a.hashCode();
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ boolean isParallel() {
        return ((AbstractC0285j$c) this.f10160a).isParallel();
    }

    @Override // java.util.stream.DoubleStream, java.util.stream.BaseStream
    public final Iterator<Double> iterator() {
        return e.j$X.f(((j$A) this.f10160a).spliterator());
    }

    @Override // java.util.stream.DoubleStream, java.util.stream.BaseStream
    /* JADX INFO: renamed from: iterator, reason: avoid collision after fix types in other method */
    public final Iterator<Double> iterator2() {
        return C0244j$r.a(e.j$X.f(((j$A) this.f10160a).spliterator()));
    }

    @Override // java.util.stream.DoubleStream
    public final DoubleStream limit(long j6) {
        j$A j_a = (j$A) this.f10160a;
        j_a.getClass();
        if (j6 >= 0) {
            return g(AbstractC0350j$s0.h0(j_a, 0L, j6));
        }
        throw new IllegalArgumentException(Long.toString(j6));
    }

    @Override // java.util.stream.DoubleStream
    public final DoubleStream map(DoubleUnaryOperator doubleUnaryOperator) {
        j$C j_c = this.f10160a;
        C0268j$p c0268j$pA = C0268j$p.a(doubleUnaryOperator);
        j$A j_a = (j$A) j_c;
        j_a.getClass();
        c0268j$pA.getClass();
        return g(new C0349j$s(j_a, j$P2.f10267u | j$P2.f10265s, c0268j$pA, 0));
    }

    @Override // java.util.stream.DoubleStream
    public final IntStream mapToInt(DoubleToIntFunction doubleToIntFunction) {
        j$C j_c = this.f10160a;
        C0265j$m c0265j$mA = C0265j$m.a(doubleToIntFunction);
        j$A j_a = (j$A) j_c;
        j_a.getClass();
        c0265j$mA.getClass();
        return C0277j$a0.g(new C0357j$u(j_a, j$P2.f10267u | j$P2.f10265s, c0265j$mA, 0));
    }

    @Override // java.util.stream.DoubleStream
    public final LongStream mapToLong(DoubleToLongFunction doubleToLongFunction) {
        j$C j_c = this.f10160a;
        C0266j$n c0266j$nA = C0266j$n.a(doubleToLongFunction);
        j$A j_a = (j$A) j_c;
        j_a.getClass();
        c0266j$nA.getClass();
        return C0310j$i0.g(new C0361j$v(j_a, j$P2.f10267u | j$P2.f10265s, c0266j$nA, 0));
    }

    @Override // java.util.stream.DoubleStream
    public final Stream mapToObj(DoubleFunction doubleFunction) {
        j$C j_c = this.f10160a;
        C0262j$j c0262j$jA = C0262j$j.a(doubleFunction);
        j$A j_a = (j$A) j_c;
        j_a.getClass();
        c0262j$jA.getClass();
        return j$L2.g(new C0353j$t(j_a, j$P2.f10267u | j$P2.f10265s, c0262j$jA, 0));
    }

    @Override // java.util.stream.DoubleStream
    public final OptionalDouble max() {
        j$A j_a = (j$A) this.f10160a;
        j_a.getClass();
        return AbstractC0227j$a.u(j_a.R0(new j$F0(21)));
    }

    @Override // java.util.stream.DoubleStream
    public final OptionalDouble min() {
        j$A j_a = (j$A) this.f10160a;
        j_a.getClass();
        return AbstractC0227j$a.u(j_a.R0(new j$F0(20)));
    }

    @Override // java.util.stream.DoubleStream
    public final boolean noneMatch(DoublePredicate doublePredicate) {
        j$C j_c = this.f10160a;
        C0264j$l c0264j$lA = C0264j$l.a(doublePredicate);
        j$A j_a = (j$A) j_c;
        j_a.getClass();
        return ((Boolean) j_a.v0(AbstractC0350j$s0.i0(c0264j$lA, EnumC0338j$p0.NONE))).booleanValue();
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ BaseStream onClose(Runnable runnable) {
        AbstractC0285j$c abstractC0285j$c = (AbstractC0285j$c) this.f10160a;
        abstractC0285j$c.D0(runnable);
        return C0301j$g.g(abstractC0285j$c);
    }

    @Override // java.util.stream.DoubleStream, java.util.stream.BaseStream
    public final /* synthetic */ BaseStream parallel() {
        AbstractC0285j$c abstractC0285j$c = (AbstractC0285j$c) this.f10160a;
        abstractC0285j$c.I0();
        return C0301j$g.g(abstractC0285j$c);
    }

    @Override // java.util.stream.DoubleStream, java.util.stream.BaseStream
    public final /* synthetic */ DoubleStream parallel() {
        return g(this.f10160a.parallel());
    }

    @Override // java.util.stream.DoubleStream
    public final DoubleStream peek(DoubleConsumer doubleConsumer) {
        j$C j_c = this.f10160a;
        C0260j$h c0260j$hB = C0260j$h.b(doubleConsumer);
        j$A j_a = (j$A) j_c;
        j_a.getClass();
        c0260j$hB.getClass();
        return g(new C0349j$s(j_a, 0, c0260j$hB, 3));
    }

    @Override // java.util.stream.DoubleStream
    public final double reduce(final double d6, DoubleBinaryOperator doubleBinaryOperator) {
        j$C j_c = this.f10160a;
        final C0258j$f c0258j$fA = C0258j$f.a(doubleBinaryOperator);
        j$A j_a = (j$A) j_c;
        j_a.getClass();
        c0258j$fA.getClass();
        return ((Double) j_a.v0(new AbstractC0350j$s0() { // from class: g.j$t1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // g.AbstractC0350j$s0
            public final j$K1 q0() {
                return new C0359j$u1(d6, c0258j$fA);
            }
        })).doubleValue();
    }

    @Override // java.util.stream.DoubleStream
    public final /* synthetic */ OptionalDouble reduce(DoubleBinaryOperator doubleBinaryOperator) {
        return AbstractC0227j$a.u(((j$A) this.f10160a).R0(C0258j$f.a(doubleBinaryOperator)));
    }

    @Override // java.util.stream.DoubleStream, java.util.stream.BaseStream
    public final /* synthetic */ BaseStream sequential() {
        AbstractC0285j$c abstractC0285j$c = (AbstractC0285j$c) this.f10160a;
        abstractC0285j$c.J0();
        return C0301j$g.g(abstractC0285j$c);
    }

    @Override // java.util.stream.DoubleStream, java.util.stream.BaseStream
    public final /* synthetic */ DoubleStream sequential() {
        return g(this.f10160a.sequential());
    }

    @Override // java.util.stream.DoubleStream
    public final DoubleStream skip(long j6) {
        j$A j_a = (j$A) this.f10160a;
        j_a.getClass();
        j$C j_cH0 = j_a;
        if (j6 < 0) {
            throw new IllegalArgumentException(Long.toString(j6));
        }
        if (j6 != 0) {
            j_cH0 = AbstractC0350j$s0.h0(j_a, j6, -1L);
        }
        return g(j_cH0);
    }

    @Override // java.util.stream.DoubleStream
    public final DoubleStream sorted() {
        final j$A j_a = (j$A) this.f10160a;
        j_a.getClass();
        return g(new AbstractC0373j$y(j_a) { // from class: g.j$s2
            {
                int i6 = j$P2.f10268v | j$P2.f10266t;
            }

            @Override // g.AbstractC0285j$c
            public final j$B0 E0(e.j$J j_j, InterfaceC0274j$v interfaceC0274j$v, AbstractC0285j$c abstractC0285j$c) {
                if (j$P2.f10253g.d(abstractC0285j$c.c0())) {
                    return abstractC0285j$c.u0(j_j, false, interfaceC0274j$v);
                }
                double[] dArr = (double[]) ((InterfaceC0370j$x0) abstractC0285j$c.u0(j_j, true, interfaceC0274j$v)).k();
                Arrays.sort(dArr);
                return new j$N0(dArr);
            }

            @Override // g.AbstractC0285j$c
            public final InterfaceC0284j$b2 H0(int i6, final InterfaceC0284j$b2 interfaceC0284j$b2) {
                interfaceC0284j$b2.getClass();
                return j$P2.f10253g.d(i6) ? interfaceC0284j$b2 : j$P2.f10255i.d(i6) ? new AbstractC0324j$l2(interfaceC0284j$b2) { // from class: g.j$x2

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private double[] f10510c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    private int f10511d;

                    @Override // g.InterfaceC0284j$b2
                    public final void d(double d6) {
                        double[] dArr = this.f10510c;
                        int i7 = this.f10511d;
                        this.f10511d = i7 + 1;
                        dArr[i7] = d6;
                    }

                    @Override // g.j$U1, g.InterfaceC0284j$b2
                    public final void h() {
                        int i7 = 0;
                        Arrays.sort(this.f10510c, 0, this.f10511d);
                        long j6 = this.f10511d;
                        InterfaceC0284j$b2 interfaceC0284j$b22 = this.f10300a;
                        interfaceC0284j$b22.i(j6);
                        if (this.f10409b) {
                            while (i7 < this.f10511d && !interfaceC0284j$b22.o()) {
                                interfaceC0284j$b22.d(this.f10510c[i7]);
                                i7++;
                            }
                        } else {
                            while (i7 < this.f10511d) {
                                interfaceC0284j$b22.d(this.f10510c[i7]);
                                i7++;
                            }
                        }
                        interfaceC0284j$b22.h();
                        this.f10510c = null;
                    }

                    @Override // g.InterfaceC0284j$b2
                    public final void i(long j6) {
                        if (j6 >= 2147483639) {
                            throw new IllegalArgumentException("Stream size exceeds max array size");
                        }
                        this.f10510c = new double[(int) j6];
                    }
                } : new AbstractC0324j$l2(interfaceC0284j$b2) { // from class: g.j$p2

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private j$D2 f10448c;

                    @Override // g.InterfaceC0284j$b2
                    public final void d(double d6) {
                        this.f10448c.d(d6);
                    }

                    @Override // g.j$U1, g.InterfaceC0284j$b2
                    public final void h() {
                        double[] dArr = (double[]) this.f10448c.k();
                        Arrays.sort(dArr);
                        long length = dArr.length;
                        InterfaceC0284j$b2 interfaceC0284j$b22 = this.f10300a;
                        interfaceC0284j$b22.i(length);
                        int i7 = 0;
                        if (this.f10409b) {
                            int length2 = dArr.length;
                            while (i7 < length2) {
                                double d6 = dArr[i7];
                                if (interfaceC0284j$b22.o()) {
                                    break;
                                }
                                interfaceC0284j$b22.d(d6);
                                i7++;
                            }
                        } else {
                            int length3 = dArr.length;
                            while (i7 < length3) {
                                interfaceC0284j$b22.d(dArr[i7]);
                                i7++;
                            }
                        }
                        interfaceC0284j$b22.h();
                    }

                    @Override // g.InterfaceC0284j$b2
                    public final void i(long j6) {
                        if (j6 >= 2147483639) {
                            throw new IllegalArgumentException("Stream size exceeds max array size");
                        }
                        this.f10448c = j6 > 0 ? new j$D2((int) j6) : new j$D2();
                    }
                };
            }
        });
    }

    @Override // java.util.stream.DoubleStream, java.util.stream.BaseStream
    public final /* synthetic */ Spliterator<Double> spliterator() {
        return e.j$A.a(((j$A) this.f10160a).spliterator());
    }

    @Override // java.util.stream.DoubleStream, java.util.stream.BaseStream
    /* JADX INFO: renamed from: spliterator, reason: avoid collision after fix types in other method */
    public final /* synthetic */ Spliterator<Double> spliterator2() {
        return e.j$I.a(((j$A) this.f10160a).spliterator());
    }

    @Override // java.util.stream.DoubleStream
    public final double sum() {
        j$A j_a = (j$A) this.f10160a;
        j_a.getClass();
        double[] dArr = (double[]) j_a.Q0(new C0281j$b(9), new C0281j$b(2), new C0281j$b(3));
        int i6 = AbstractC0317j$k.f10393a;
        double d6 = dArr[0] + dArr[1];
        double d7 = dArr[dArr.length - 1];
        return (Double.isNaN(d6) && Double.isInfinite(d7)) ? d7 : d6;
    }

    @Override // java.util.stream.DoubleStream
    public final DoubleSummaryStatistics summaryStatistics() {
        j$A j_a = (j$A) this.f10160a;
        j_a.getClass();
        return AbstractC0233j$g.a((C0232j$f) j_a.Q0(new j$F0(14), new j$F0(23), new j$F0(24)));
    }

    @Override // java.util.stream.DoubleStream
    public final double[] toArray() {
        j$A j_a = (j$A) this.f10160a;
        j_a.getClass();
        return (double[]) AbstractC0350j$s0.Z((InterfaceC0370j$x0) j_a.w0(new C0281j$b(1))).k();
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ BaseStream unordered() {
        return C0301j$g.g(((j$A) this.f10160a).unordered());
    }
}
