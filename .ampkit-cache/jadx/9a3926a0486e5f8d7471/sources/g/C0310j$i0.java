package g;

import e.AbstractC0227j$a;
import e.AbstractC0238j$l;
import e.C0237j$k;
import e.C0240j$n;
import e.C0242j$p;
import e.C0250j$x;
import f.InterfaceC0274j$v;
import j$.util.function.BiConsumer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LongSummaryStatistics;
import java.util.OptionalDouble;
import java.util.OptionalLong;
import java.util.Spliterator;
import java.util.function.BiConsumer;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.LongPredicate;
import java.util.function.LongToDoubleFunction;
import java.util.function.LongToIntFunction;
import java.util.function.LongUnaryOperator;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
import java.util.stream.BaseStream;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

/* JADX INFO: renamed from: g.j$i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0310j$i0 implements LongStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0314j$j0 f10383a;

    private /* synthetic */ C0310j$i0(InterfaceC0314j$j0 interfaceC0314j$j0) {
        this.f10383a = interfaceC0314j$j0;
    }

    public static /* synthetic */ C0310j$i0 g(InterfaceC0314j$j0 interfaceC0314j$j0) {
        if (interfaceC0314j$j0 == null) {
            return null;
        }
        return new C0310j$i0(interfaceC0314j$j0);
    }

    @Override // java.util.stream.LongStream
    public final boolean allMatch(LongPredicate longPredicate) {
        InterfaceC0314j$j0 interfaceC0314j$j0 = this.f10383a;
        f.j$H j_hA = f.j$H.a(longPredicate);
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) interfaceC0314j$j0;
        abstractC0306j$h0.getClass();
        return ((Boolean) abstractC0306j$h0.v0(AbstractC0350j$s0.m0(j_hA, EnumC0338j$p0.ALL))).booleanValue();
    }

    @Override // java.util.stream.LongStream
    public final boolean anyMatch(LongPredicate longPredicate) {
        InterfaceC0314j$j0 interfaceC0314j$j0 = this.f10383a;
        f.j$H j_hA = f.j$H.a(longPredicate);
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) interfaceC0314j$j0;
        abstractC0306j$h0.getClass();
        return ((Boolean) abstractC0306j$h0.v0(AbstractC0350j$s0.m0(j_hA, EnumC0338j$p0.ANY))).booleanValue();
    }

    @Override // java.util.stream.LongStream
    public final DoubleStream asDoubleStream() {
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) this.f10383a;
        abstractC0306j$h0.getClass();
        return j$B.g(new C0365j$w(abstractC0306j$h0, j$P2.f10267u | j$P2.f10265s, 2));
    }

    @Override // java.util.stream.LongStream
    public final OptionalDouble average() {
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) this.f10383a;
        abstractC0306j$h0.getClass();
        long j6 = ((long[]) abstractC0306j$h0.Q0(new C0281j$b(25), new C0281j$b(26), new C0281j$b(27)))[0];
        return AbstractC0227j$a.u(j6 > 0 ? C0240j$n.d(r0[1] / j6) : C0240j$n.a());
    }

    @Override // java.util.stream.LongStream
    public final Stream boxed() {
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) this.f10383a;
        abstractC0306j$h0.getClass();
        return j$L2.g(new C0353j$t(abstractC0306j$h0, j$P2.f10267u | j$P2.f10265s, new j$S(6), 2));
    }

    @Override // java.util.stream.BaseStream, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        ((AbstractC0285j$c) this.f10383a).close();
    }

    @Override // java.util.stream.LongStream
    public final /* synthetic */ Object collect(Supplier supplier, ObjLongConsumer objLongConsumer, BiConsumer biConsumer) {
        return ((AbstractC0306j$h0) this.f10383a).Q0(f.j$U.a(supplier), f.j$Q.a(objLongConsumer), BiConsumer.VivifiedWrapper.convert(biConsumer));
    }

    @Override // java.util.stream.LongStream
    public final long count() {
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) this.f10383a;
        abstractC0306j$h0.getClass();
        return new C0361j$v(abstractC0306j$h0, j$P2.f10267u | j$P2.f10265s, new C0281j$b(22), 2).sum();
    }

    @Override // java.util.stream.LongStream
    public final LongStream distinct() {
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) this.f10383a;
        abstractC0306j$h0.getClass();
        return g(((j$T1) new C0353j$t(abstractC0306j$h0, j$P2.f10267u | j$P2.f10265s, new j$S(6), 2).O0()).P0(new C0281j$b(23)));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC0314j$j0 interfaceC0314j$j0 = this.f10383a;
        if (obj instanceof C0310j$i0) {
            obj = ((C0310j$i0) obj).f10383a;
        }
        return interfaceC0314j$j0.equals(obj);
    }

    @Override // java.util.stream.LongStream
    public final LongStream filter(LongPredicate longPredicate) {
        InterfaceC0314j$j0 interfaceC0314j$j0 = this.f10383a;
        f.j$H j_hA = f.j$H.a(longPredicate);
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) interfaceC0314j$j0;
        abstractC0306j$h0.getClass();
        j_hA.getClass();
        return g(new C0361j$v(abstractC0306j$h0, j$P2.f10271y, j_hA, 4));
    }

    @Override // java.util.stream.LongStream
    public final OptionalLong findAny() {
        return AbstractC0227j$a.w((C0242j$p) ((AbstractC0306j$h0) this.f10383a).v0(new j$D(false, 3, C0242j$p.a(), new j$F0(26), new C0281j$b(11))));
    }

    @Override // java.util.stream.LongStream
    public final OptionalLong findFirst() {
        return AbstractC0227j$a.w((C0242j$p) ((AbstractC0306j$h0) this.f10383a).v0(new j$D(true, 3, C0242j$p.a(), new j$F0(26), new C0281j$b(11))));
    }

    @Override // java.util.stream.LongStream
    public final LongStream flatMap(LongFunction longFunction) {
        InterfaceC0314j$j0 interfaceC0314j$j0 = this.f10383a;
        f.j$F j_fA = f.j$F.a(longFunction);
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) interfaceC0314j$j0;
        abstractC0306j$h0.getClass();
        return g(new C0361j$v(abstractC0306j$h0, j$P2.f10267u | j$P2.f10265s | j$P2.f10271y, j_fA, 3));
    }

    @Override // java.util.stream.LongStream
    public final /* synthetic */ void forEach(LongConsumer longConsumer) {
        this.f10383a.c(f.j$D.b(longConsumer));
    }

    @Override // java.util.stream.LongStream
    public final /* synthetic */ void forEachOrdered(LongConsumer longConsumer) {
        this.f10383a.f(f.j$D.b(longConsumer));
    }

    public final /* synthetic */ int hashCode() {
        return this.f10383a.hashCode();
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ boolean isParallel() {
        return ((AbstractC0285j$c) this.f10383a).isParallel();
    }

    @Override // java.util.stream.LongStream, java.util.stream.BaseStream
    public final Iterator<Long> iterator() {
        return e.j$X.h(((AbstractC0306j$h0) this.f10383a).spliterator());
    }

    @Override // java.util.stream.LongStream, java.util.stream.BaseStream
    /* JADX INFO: renamed from: iterator, reason: avoid collision after fix types in other method */
    public final Iterator<Long> iterator2() {
        return C0250j$x.a(e.j$X.h(((AbstractC0306j$h0) this.f10383a).spliterator()));
    }

    @Override // java.util.stream.LongStream
    public final LongStream limit(long j6) {
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) this.f10383a;
        abstractC0306j$h0.getClass();
        if (j6 >= 0) {
            return g(AbstractC0350j$s0.l0(abstractC0306j$h0, 0L, j6));
        }
        throw new IllegalArgumentException(Long.toString(j6));
    }

    @Override // java.util.stream.LongStream
    public final LongStream map(LongUnaryOperator longUnaryOperator) {
        InterfaceC0314j$j0 interfaceC0314j$j0 = this.f10383a;
        f.j$K j_kA = f.j$K.a(longUnaryOperator);
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) interfaceC0314j$j0;
        abstractC0306j$h0.getClass();
        j_kA.getClass();
        return g(new C0361j$v(abstractC0306j$h0, j$P2.f10267u | j$P2.f10265s, j_kA, 2));
    }

    @Override // java.util.stream.LongStream
    public final DoubleStream mapToDouble(LongToDoubleFunction longToDoubleFunction) {
        InterfaceC0314j$j0 interfaceC0314j$j0 = this.f10383a;
        f.j$I j_iA = f.j$I.a(longToDoubleFunction);
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) interfaceC0314j$j0;
        abstractC0306j$h0.getClass();
        j_iA.getClass();
        return j$B.g(new C0349j$s(abstractC0306j$h0, j$P2.f10267u | j$P2.f10265s, j_iA, 5));
    }

    @Override // java.util.stream.LongStream
    public final IntStream mapToInt(LongToIntFunction longToIntFunction) {
        InterfaceC0314j$j0 interfaceC0314j$j0 = this.f10383a;
        f.j$J j_jA = f.j$J.a(longToIntFunction);
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) interfaceC0314j$j0;
        abstractC0306j$h0.getClass();
        j_jA.getClass();
        return C0277j$a0.g(new C0357j$u(abstractC0306j$h0, j$P2.f10267u | j$P2.f10265s, j_jA, 5));
    }

    @Override // java.util.stream.LongStream
    public final Stream mapToObj(LongFunction longFunction) {
        InterfaceC0314j$j0 interfaceC0314j$j0 = this.f10383a;
        f.j$F j_fA = f.j$F.a(longFunction);
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) interfaceC0314j$j0;
        abstractC0306j$h0.getClass();
        j_fA.getClass();
        return j$L2.g(new C0353j$t(abstractC0306j$h0, j$P2.f10267u | j$P2.f10265s, j_fA, 2));
    }

    @Override // java.util.stream.LongStream
    public final OptionalLong max() {
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) this.f10383a;
        abstractC0306j$h0.getClass();
        return AbstractC0227j$a.w(abstractC0306j$h0.R0(new j$S(5)));
    }

    @Override // java.util.stream.LongStream
    public final OptionalLong min() {
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) this.f10383a;
        abstractC0306j$h0.getClass();
        return AbstractC0227j$a.w(abstractC0306j$h0.R0(new j$S(4)));
    }

    @Override // java.util.stream.LongStream
    public final boolean noneMatch(LongPredicate longPredicate) {
        InterfaceC0314j$j0 interfaceC0314j$j0 = this.f10383a;
        f.j$H j_hA = f.j$H.a(longPredicate);
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) interfaceC0314j$j0;
        abstractC0306j$h0.getClass();
        return ((Boolean) abstractC0306j$h0.v0(AbstractC0350j$s0.m0(j_hA, EnumC0338j$p0.NONE))).booleanValue();
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ BaseStream onClose(Runnable runnable) {
        AbstractC0285j$c abstractC0285j$c = (AbstractC0285j$c) this.f10383a;
        abstractC0285j$c.D0(runnable);
        return C0301j$g.g(abstractC0285j$c);
    }

    @Override // java.util.stream.LongStream, java.util.stream.BaseStream
    public final /* synthetic */ BaseStream parallel() {
        AbstractC0285j$c abstractC0285j$c = (AbstractC0285j$c) this.f10383a;
        abstractC0285j$c.I0();
        return C0301j$g.g(abstractC0285j$c);
    }

    @Override // java.util.stream.LongStream, java.util.stream.BaseStream
    public final /* synthetic */ LongStream parallel() {
        return g(this.f10383a.parallel());
    }

    @Override // java.util.stream.LongStream
    public final LongStream peek(LongConsumer longConsumer) {
        InterfaceC0314j$j0 interfaceC0314j$j0 = this.f10383a;
        f.j$D j_dB = f.j$D.b(longConsumer);
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) interfaceC0314j$j0;
        abstractC0306j$h0.getClass();
        j_dB.getClass();
        return g(new C0361j$v(abstractC0306j$h0, 0, j_dB, 5));
    }

    @Override // java.util.stream.LongStream
    public final long reduce(long j6, LongBinaryOperator longBinaryOperator) {
        InterfaceC0314j$j0 interfaceC0314j$j0 = this.f10383a;
        f.j$B j_bA = f.j$B.a(longBinaryOperator);
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) interfaceC0314j$j0;
        abstractC0306j$h0.getClass();
        j_bA.getClass();
        return ((Long) abstractC0306j$h0.v0(new j$H1(j_bA, j6))).longValue();
    }

    @Override // java.util.stream.LongStream
    public final /* synthetic */ OptionalLong reduce(LongBinaryOperator longBinaryOperator) {
        return AbstractC0227j$a.w(((AbstractC0306j$h0) this.f10383a).R0(f.j$B.a(longBinaryOperator)));
    }

    @Override // java.util.stream.LongStream, java.util.stream.BaseStream
    public final /* synthetic */ BaseStream sequential() {
        AbstractC0285j$c abstractC0285j$c = (AbstractC0285j$c) this.f10383a;
        abstractC0285j$c.J0();
        return C0301j$g.g(abstractC0285j$c);
    }

    @Override // java.util.stream.LongStream, java.util.stream.BaseStream
    public final /* synthetic */ LongStream sequential() {
        return g(this.f10383a.sequential());
    }

    @Override // java.util.stream.LongStream
    public final LongStream skip(long j6) {
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) this.f10383a;
        abstractC0306j$h0.getClass();
        InterfaceC0314j$j0 interfaceC0314j$j0L0 = abstractC0306j$h0;
        if (j6 < 0) {
            throw new IllegalArgumentException(Long.toString(j6));
        }
        if (j6 != 0) {
            interfaceC0314j$j0L0 = AbstractC0350j$s0.l0(abstractC0306j$h0, j6, -1L);
        }
        return g(interfaceC0314j$j0L0);
    }

    @Override // java.util.stream.LongStream
    public final LongStream sorted() {
        final AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) this.f10383a;
        abstractC0306j$h0.getClass();
        return g(new AbstractC0298j$f0(abstractC0306j$h0) { // from class: g.j$u2
            {
                int i6 = j$P2.f10268v | j$P2.f10266t;
            }

            @Override // g.AbstractC0285j$c
            public final j$B0 E0(e.j$J j_j, InterfaceC0274j$v interfaceC0274j$v, AbstractC0285j$c abstractC0285j$c) {
                if (j$P2.f10253g.d(abstractC0285j$c.c0())) {
                    return abstractC0285j$c.u0(j_j, false, interfaceC0274j$v);
                }
                long[] jArr = (long[]) ((InterfaceC0378j$z0) abstractC0285j$c.u0(j_j, true, interfaceC0274j$v)).k();
                Arrays.sort(jArr);
                return new C0299j$f1(jArr);
            }

            @Override // g.AbstractC0285j$c
            public final InterfaceC0284j$b2 H0(int i6, final InterfaceC0284j$b2 interfaceC0284j$b2) {
                interfaceC0284j$b2.getClass();
                return j$P2.f10253g.d(i6) ? interfaceC0284j$b2 : j$P2.f10255i.d(i6) ? new AbstractC0332j$n2(interfaceC0284j$b2) { // from class: g.j$z2

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private long[] f10520c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    private int f10521d;

                    @Override // g.InterfaceC0284j$b2
                    public final void f(long j6) {
                        long[] jArr = this.f10520c;
                        int i7 = this.f10521d;
                        this.f10521d = i7 + 1;
                        jArr[i7] = j6;
                    }

                    @Override // g.j$W1, g.InterfaceC0284j$b2
                    public final void h() {
                        int i7 = 0;
                        Arrays.sort(this.f10520c, 0, this.f10521d);
                        long j6 = this.f10521d;
                        InterfaceC0284j$b2 interfaceC0284j$b22 = this.f10306a;
                        interfaceC0284j$b22.i(j6);
                        if (this.f10427b) {
                            while (i7 < this.f10521d && !interfaceC0284j$b22.o()) {
                                interfaceC0284j$b22.f(this.f10520c[i7]);
                                i7++;
                            }
                        } else {
                            while (i7 < this.f10521d) {
                                interfaceC0284j$b22.f(this.f10520c[i7]);
                                i7++;
                            }
                        }
                        interfaceC0284j$b22.h();
                        this.f10520c = null;
                    }

                    @Override // g.InterfaceC0284j$b2
                    public final void i(long j6) {
                        if (j6 >= 2147483639) {
                            throw new IllegalArgumentException("Stream size exceeds max array size");
                        }
                        this.f10520c = new long[(int) j6];
                    }
                } : new AbstractC0332j$n2(interfaceC0284j$b2) { // from class: g.j$r2

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private j$H2 f10465c;

                    @Override // g.InterfaceC0284j$b2
                    public final void f(long j6) {
                        this.f10465c.f(j6);
                    }

                    @Override // g.j$W1, g.InterfaceC0284j$b2
                    public final void h() {
                        long[] jArr = (long[]) this.f10465c.k();
                        Arrays.sort(jArr);
                        long length = jArr.length;
                        InterfaceC0284j$b2 interfaceC0284j$b22 = this.f10306a;
                        interfaceC0284j$b22.i(length);
                        int i7 = 0;
                        if (this.f10427b) {
                            int length2 = jArr.length;
                            while (i7 < length2) {
                                long j6 = jArr[i7];
                                if (interfaceC0284j$b22.o()) {
                                    break;
                                }
                                interfaceC0284j$b22.f(j6);
                                i7++;
                            }
                        } else {
                            int length3 = jArr.length;
                            while (i7 < length3) {
                                interfaceC0284j$b22.f(jArr[i7]);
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
                        this.f10465c = j6 > 0 ? new j$H2((int) j6) : new j$H2();
                    }
                };
            }
        });
    }

    @Override // java.util.stream.LongStream, java.util.stream.BaseStream
    public final /* synthetic */ Spliterator<Long> spliterator() {
        return e.j$E.a(((AbstractC0306j$h0) this.f10383a).spliterator());
    }

    @Override // java.util.stream.LongStream, java.util.stream.BaseStream
    /* JADX INFO: renamed from: spliterator, reason: avoid collision after fix types in other method */
    public final /* synthetic */ Spliterator<Long> spliterator2() {
        return e.j$I.a(((AbstractC0306j$h0) this.f10383a).spliterator());
    }

    @Override // java.util.stream.LongStream
    public final /* synthetic */ long sum() {
        return ((AbstractC0306j$h0) this.f10383a).sum();
    }

    @Override // java.util.stream.LongStream
    public final LongSummaryStatistics summaryStatistics() {
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) this.f10383a;
        abstractC0306j$h0.getClass();
        return AbstractC0238j$l.a((C0237j$k) abstractC0306j$h0.Q0(new j$F0(16), new j$S(7), new j$S(8)));
    }

    @Override // java.util.stream.LongStream
    public final long[] toArray() {
        AbstractC0306j$h0 abstractC0306j$h0 = (AbstractC0306j$h0) this.f10383a;
        abstractC0306j$h0.getClass();
        return (long[]) AbstractC0350j$s0.b0((InterfaceC0378j$z0) abstractC0306j$h0.w0(new C0281j$b(24))).k();
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ BaseStream unordered() {
        return C0301j$g.g(((AbstractC0306j$h0) this.f10383a).unordered());
    }
}
