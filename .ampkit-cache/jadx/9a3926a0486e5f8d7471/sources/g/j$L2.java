package g;

import e.AbstractC0227j$a;
import e.C0239j$m;
import f.C0253j$a;
import f.C0254j$b;
import f.C0256j$d;
import f.C0273j$u;
import j$.util.function.BiConsumer;
import j$.util.function.BiFunction;
import j$.util.function.Function;
import j$.util.function.ToDoubleFunction;
import j$.util.function.ToIntFunction;
import j$.util.function.ToLongFunction;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Optional;
import java.util.Spliterator;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
import java.util.stream.BaseStream;
import java.util.stream.Collector;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j$L2 implements Stream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j$M2 f10226a;

    private /* synthetic */ j$L2(j$M2 j_m2) {
        this.f10226a = j_m2;
    }

    public static /* synthetic */ j$L2 g(j$M2 j_m2) {
        if (j_m2 == null) {
            return null;
        }
        return new j$L2(j_m2);
    }

    @Override // java.util.stream.Stream
    public final boolean allMatch(Predicate predicate) {
        j$M2 j_m2 = this.f10226a;
        f.j$S j_sA = f.j$S.a(predicate);
        j$T1 j_t1 = (j$T1) j_m2;
        j_t1.getClass();
        return ((Boolean) j_t1.v0(AbstractC0350j$s0.o0(j_sA, EnumC0338j$p0.ALL))).booleanValue();
    }

    @Override // java.util.stream.Stream
    public final boolean anyMatch(Predicate predicate) {
        j$M2 j_m2 = this.f10226a;
        f.j$S j_sA = f.j$S.a(predicate);
        j$T1 j_t1 = (j$T1) j_m2;
        j_t1.getClass();
        return ((Boolean) j_t1.v0(AbstractC0350j$s0.o0(j_sA, EnumC0338j$p0.ANY))).booleanValue();
    }

    @Override // java.util.stream.BaseStream, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        ((AbstractC0285j$c) this.f10226a).close();
    }

    @Override // java.util.stream.Stream
    public final Object collect(Supplier supplier, BiConsumer biConsumer, BiConsumer biConsumer2) {
        j$M2 j_m2 = this.f10226a;
        f.j$U j_uA = f.j$U.a(supplier);
        j$.util.function.BiConsumer biConsumerConvert = BiConsumer.VivifiedWrapper.convert(biConsumer);
        j$.util.function.BiConsumer biConsumerConvert2 = BiConsumer.VivifiedWrapper.convert(biConsumer2);
        j$T1 j_t1 = (j$T1) j_m2;
        j_t1.getClass();
        j_uA.getClass();
        biConsumerConvert.getClass();
        biConsumerConvert2.getClass();
        return j_t1.v0(new C0347j$r1(1, biConsumerConvert2, biConsumerConvert, j_uA, 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004e  */
    @Override // java.util.stream.Stream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collect(Collector collector) {
        Object objV0;
        j$M2 j_m2 = this.f10226a;
        final C0313j$j c0313j$jA = C0313j$j.a(collector);
        j$T1 j_t1 = (j$T1) j_m2;
        if (j_t1.isParallel() && c0313j$jA.f10388a.characteristics().contains(EnumC0309j$i.CONCURRENT)) {
            boolean zB0 = j_t1.B0();
            Collector collector2 = c0313j$jA.f10388a;
            if (!zB0 || collector2.characteristics().contains(EnumC0309j$i.UNORDERED)) {
                objV0 = f.j$U.a(collector2.supplier()).get();
                j_t1.b(new C0321j$l(5, BiConsumer.VivifiedWrapper.convert(collector2.accumulator()), objV0));
            }
        } else {
            c0313j$jA.getClass();
            Collector collector3 = c0313j$jA.f10388a;
            final f.j$U j_uA = f.j$U.a(collector3.supplier());
            final j$.util.function.BiConsumer biConsumerConvert = BiConsumer.VivifiedWrapper.convert(collector3.accumulator());
            final C0254j$b c0254j$bA = C0254j$b.a(collector3.combiner());
            objV0 = j_t1.v0(new AbstractC0350j$s0() { // from class: g.j$A1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // g.AbstractC0350j$s0, g.j$x3
                public final int k() {
                    if (c0313j$jA.f10388a.characteristics().contains(EnumC0309j$i.UNORDERED)) {
                        return j$P2.f10269w;
                    }
                    return 0;
                }

                @Override // g.AbstractC0350j$s0
                public final j$K1 q0() {
                    return new j$B1(j_uA, biConsumerConvert, c0254j$bA);
                }
            });
        }
        return c0313j$jA.f10388a.characteristics().contains(EnumC0309j$i.IDENTITY_FINISH) ? objV0 : Function.VivifiedWrapper.convert(c0313j$jA.f10388a.finisher()).a(objV0);
    }

    @Override // java.util.stream.Stream
    public final long count() {
        j$T1 j_t1 = (j$T1) this.f10226a;
        j_t1.getClass();
        return ((AbstractC0306j$h0) j_t1.P0(new j$F0(7))).sum();
    }

    @Override // java.util.stream.Stream
    public final /* synthetic */ Stream distinct() {
        return g(((j$T1) this.f10226a).O0());
    }

    public final /* synthetic */ boolean equals(Object obj) {
        j$M2 j_m2 = this.f10226a;
        if (obj instanceof j$L2) {
            obj = ((j$L2) obj).f10226a;
        }
        return j_m2.equals(obj);
    }

    @Override // java.util.stream.Stream
    public final Stream filter(Predicate predicate) {
        j$M2 j_m2 = this.f10226a;
        f.j$S j_sA = f.j$S.a(predicate);
        j$T1 j_t1 = (j$T1) j_m2;
        j_t1.getClass();
        j_sA.getClass();
        return g(new C0353j$t(j_t1, j$P2.f10271y, j_sA, 4));
    }

    @Override // java.util.stream.Stream
    public final Optional findAny() {
        return AbstractC0227j$a.t((C0239j$m) ((j$T1) this.f10226a).v0(new j$D(false, 1, C0239j$m.a(), new j$F0(27), new C0281j$b(12))));
    }

    @Override // java.util.stream.Stream
    public final Optional findFirst() {
        return AbstractC0227j$a.t((C0239j$m) ((j$T1) this.f10226a).v0(new j$D(true, 1, C0239j$m.a(), new j$F0(27), new C0281j$b(12))));
    }

    @Override // java.util.stream.Stream
    public final Stream flatMap(java.util.function.Function function) {
        j$M2 j_m2 = this.f10226a;
        Function functionConvert = Function.VivifiedWrapper.convert(function);
        j$T1 j_t1 = (j$T1) j_m2;
        j_t1.getClass();
        functionConvert.getClass();
        return g(new j$P1(j_t1, j$P2.f10267u | j$P2.f10265s | j$P2.f10271y, functionConvert, 1));
    }

    @Override // java.util.stream.Stream
    public final DoubleStream flatMapToDouble(java.util.function.Function function) {
        j$M2 j_m2 = this.f10226a;
        Function functionConvert = Function.VivifiedWrapper.convert(function);
        j$T1 j_t1 = (j$T1) j_m2;
        j_t1.getClass();
        functionConvert.getClass();
        return j$B.g(new C0349j$s(j_t1, j$P2.f10267u | j$P2.f10265s | j$P2.f10271y, functionConvert, 7));
    }

    @Override // java.util.stream.Stream
    public final IntStream flatMapToInt(java.util.function.Function function) {
        j$M2 j_m2 = this.f10226a;
        Function functionConvert = Function.VivifiedWrapper.convert(function);
        j$T1 j_t1 = (j$T1) j_m2;
        j_t1.getClass();
        functionConvert.getClass();
        return C0277j$a0.g(new C0357j$u(j_t1, j$P2.f10267u | j$P2.f10265s | j$P2.f10271y, functionConvert, 7));
    }

    @Override // java.util.stream.Stream
    public final LongStream flatMapToLong(java.util.function.Function function) {
        j$M2 j_m2 = this.f10226a;
        Function functionConvert = Function.VivifiedWrapper.convert(function);
        j$T1 j_t1 = (j$T1) j_m2;
        j_t1.getClass();
        functionConvert.getClass();
        return C0310j$i0.g(new C0361j$v(j_t1, j$P2.f10267u | j$P2.f10265s | j$P2.f10271y, functionConvert, 6));
    }

    @Override // java.util.stream.Stream
    public final /* synthetic */ void forEach(Consumer consumer) {
        this.f10226a.b(C0256j$d.b(consumer));
    }

    @Override // java.util.stream.Stream
    public final /* synthetic */ void forEachOrdered(Consumer consumer) {
        this.f10226a.e(C0256j$d.b(consumer));
    }

    public final /* synthetic */ int hashCode() {
        return this.f10226a.hashCode();
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ boolean isParallel() {
        return ((AbstractC0285j$c) this.f10226a).isParallel();
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ Iterator iterator() {
        return ((j$T1) this.f10226a).iterator();
    }

    @Override // java.util.stream.Stream
    public final Stream limit(long j6) {
        j$T1 j_t1 = (j$T1) this.f10226a;
        j_t1.getClass();
        if (j6 >= 0) {
            return g(AbstractC0350j$s0.p0(j_t1, 0L, j6));
        }
        throw new IllegalArgumentException(Long.toString(j6));
    }

    @Override // java.util.stream.Stream
    public final Stream map(java.util.function.Function function) {
        j$M2 j_m2 = this.f10226a;
        Function functionConvert = Function.VivifiedWrapper.convert(function);
        j$T1 j_t1 = (j$T1) j_m2;
        j_t1.getClass();
        functionConvert.getClass();
        return g(new j$P1(j_t1, j$P2.f10267u | j$P2.f10265s, functionConvert, 0));
    }

    @Override // java.util.stream.Stream
    public final DoubleStream mapToDouble(ToDoubleFunction toDoubleFunction) {
        j$M2 j_m2 = this.f10226a;
        j$.util.function.ToDoubleFunction toDoubleFunctionConvert = ToDoubleFunction.VivifiedWrapper.convert(toDoubleFunction);
        j$T1 j_t1 = (j$T1) j_m2;
        j_t1.getClass();
        toDoubleFunctionConvert.getClass();
        return j$B.g(new C0349j$s(j_t1, j$P2.f10267u | j$P2.f10265s, toDoubleFunctionConvert, 6));
    }

    @Override // java.util.stream.Stream
    public final IntStream mapToInt(ToIntFunction toIntFunction) {
        j$M2 j_m2 = this.f10226a;
        j$.util.function.ToIntFunction toIntFunctionConvert = ToIntFunction.VivifiedWrapper.convert(toIntFunction);
        j$T1 j_t1 = (j$T1) j_m2;
        j_t1.getClass();
        toIntFunctionConvert.getClass();
        return C0277j$a0.g(new C0357j$u(j_t1, j$P2.f10267u | j$P2.f10265s, toIntFunctionConvert, 6));
    }

    @Override // java.util.stream.Stream
    public final /* synthetic */ LongStream mapToLong(ToLongFunction toLongFunction) {
        return C0310j$i0.g(((j$T1) this.f10226a).P0(ToLongFunction.VivifiedWrapper.convert(toLongFunction)));
    }

    @Override // java.util.stream.Stream
    public final Optional max(Comparator comparator) {
        j$T1 j_t1 = (j$T1) this.f10226a;
        j_t1.getClass();
        comparator.getClass();
        return AbstractC0227j$a.t(j_t1.Q0(new C0253j$a(comparator, 0)));
    }

    @Override // java.util.stream.Stream
    public final Optional min(Comparator comparator) {
        j$T1 j_t1 = (j$T1) this.f10226a;
        j_t1.getClass();
        comparator.getClass();
        return AbstractC0227j$a.t(j_t1.Q0(new C0253j$a(comparator, 1)));
    }

    @Override // java.util.stream.Stream
    public final boolean noneMatch(Predicate predicate) {
        j$M2 j_m2 = this.f10226a;
        f.j$S j_sA = f.j$S.a(predicate);
        j$T1 j_t1 = (j$T1) j_m2;
        j_t1.getClass();
        return ((Boolean) j_t1.v0(AbstractC0350j$s0.o0(j_sA, EnumC0338j$p0.NONE))).booleanValue();
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ BaseStream onClose(Runnable runnable) {
        AbstractC0285j$c abstractC0285j$c = (AbstractC0285j$c) this.f10226a;
        abstractC0285j$c.D0(runnable);
        return C0301j$g.g(abstractC0285j$c);
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ BaseStream parallel() {
        AbstractC0285j$c abstractC0285j$c = (AbstractC0285j$c) this.f10226a;
        abstractC0285j$c.I0();
        return C0301j$g.g(abstractC0285j$c);
    }

    @Override // java.util.stream.Stream
    public final Stream peek(Consumer consumer) {
        j$M2 j_m2 = this.f10226a;
        C0256j$d c0256j$dB = C0256j$d.b(consumer);
        j$T1 j_t1 = (j$T1) j_m2;
        j_t1.getClass();
        c0256j$dB.getClass();
        return g(new C0353j$t(j_t1, 0, c0256j$dB, 3));
    }

    @Override // java.util.stream.Stream
    public final Object reduce(Object obj, BiFunction biFunction, BinaryOperator binaryOperator) {
        j$M2 j_m2 = this.f10226a;
        j$.util.function.BiFunction biFunctionConvert = BiFunction.VivifiedWrapper.convert(biFunction);
        C0254j$b c0254j$bA = C0254j$b.a(binaryOperator);
        j$T1 j_t1 = (j$T1) j_m2;
        j_t1.getClass();
        biFunctionConvert.getClass();
        c0254j$bA.getClass();
        return j_t1.v0(new C0347j$r1(1, c0254j$bA, biFunctionConvert, obj, 2));
    }

    @Override // java.util.stream.Stream
    public final Object reduce(Object obj, BinaryOperator binaryOperator) {
        j$M2 j_m2 = this.f10226a;
        C0254j$b c0254j$bA = C0254j$b.a(binaryOperator);
        j$T1 j_t1 = (j$T1) j_m2;
        j_t1.getClass();
        c0254j$bA.getClass();
        c0254j$bA.getClass();
        return j_t1.v0(new C0347j$r1(1, c0254j$bA, c0254j$bA, obj, 2));
    }

    @Override // java.util.stream.Stream
    public final /* synthetic */ Optional reduce(BinaryOperator binaryOperator) {
        return AbstractC0227j$a.t(((j$T1) this.f10226a).Q0(C0254j$b.a(binaryOperator)));
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ BaseStream sequential() {
        AbstractC0285j$c abstractC0285j$c = (AbstractC0285j$c) this.f10226a;
        abstractC0285j$c.J0();
        return C0301j$g.g(abstractC0285j$c);
    }

    @Override // java.util.stream.Stream
    public final Stream skip(long j6) {
        j$T1 j_t1 = (j$T1) this.f10226a;
        j_t1.getClass();
        j$M2 j_m2P0 = j_t1;
        if (j6 < 0) {
            throw new IllegalArgumentException(Long.toString(j6));
        }
        if (j6 != 0) {
            j_m2P0 = AbstractC0350j$s0.p0(j_t1, j6, -1L);
        }
        return g(j_m2P0);
    }

    @Override // java.util.stream.Stream
    public final Stream sorted() {
        j$T1 j_t1 = (j$T1) this.f10226a;
        j_t1.getClass();
        return g(new C0364j$v2(j_t1));
    }

    @Override // java.util.stream.Stream
    public final Stream sorted(Comparator comparator) {
        j$T1 j_t1 = (j$T1) this.f10226a;
        j_t1.getClass();
        return g(new C0364j$v2(j_t1, comparator));
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ Spliterator spliterator() {
        return e.j$I.a(((AbstractC0285j$c) this.f10226a).spliterator());
    }

    @Override // java.util.stream.Stream
    public final Object[] toArray() {
        j$T1 j_t1 = (j$T1) this.f10226a;
        j_t1.getClass();
        j$F0 j_f0 = new j$F0(6);
        return AbstractC0350j$s0.Y(j_t1.w0(j_f0), j_f0).n(j_f0);
    }

    @Override // java.util.stream.Stream
    public final Object[] toArray(IntFunction intFunction) {
        j$M2 j_m2 = this.f10226a;
        C0273j$u c0273j$uA = C0273j$u.a(intFunction);
        return AbstractC0350j$s0.Y(((j$T1) j_m2).w0(c0273j$uA), c0273j$uA).n(c0273j$uA);
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ BaseStream unordered() {
        return C0301j$g.g(((j$T1) this.f10226a).unordered());
    }
}
