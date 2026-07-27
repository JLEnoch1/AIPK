package com.google.common.collect;

import com.google.common.collect.Multisets;
import com.google.common.collect.c0;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.nz2;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class TreeMultiset<E> extends g<E> implements Serializable {
    private static final long serialVersionUID = 1;
    private final transient e<E> header;
    private final transient GeneralRange<E> range;
    private final transient f<e<E>> rootReference;

    private enum Aggregate {
        SIZE { // from class: com.google.common.collect.TreeMultiset.Aggregate.1
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            int nodeAggregate(e<?> eVar) {
                return ((e) eVar).f11388b;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            long treeAggregate(@CheckForNull e<?> eVar) {
                if (eVar == null) {
                    return 0L;
                }
                return ((e) eVar).d;
            }
        },
        DISTINCT { // from class: com.google.common.collect.TreeMultiset.Aggregate.2
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            int nodeAggregate(e<?> eVar) {
                return 1;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            long treeAggregate(@CheckForNull e<?> eVar) {
                if (eVar == null) {
                    return 0L;
                }
                return ((e) eVar).f11389c;
            }
        };

        abstract int nodeAggregate(e<?> eVar);

        abstract long treeAggregate(@CheckForNull e<?> eVar);

        /* synthetic */ Aggregate(a aVar) {
            this();
        }
    }

    class a extends Multisets.b<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f11378a;

        a(e eVar) {
            this.f11378a = eVar;
        }

        @Override // com.google.common.collect.c0.a
        public int getCount() {
            int iW = this.f11378a.w();
            return iW == 0 ? TreeMultiset.this.count(getElement()) : iW;
        }

        @Override // com.google.common.collect.c0.a
        public E getElement() {
            return (E) this.f11378a.x();
        }
    }

    class b implements Iterator<c0.a<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @CheckForNull
        e<E> f11380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @CheckForNull
        c0.a<E> f11381b;

        b() {
            this.f11380a = TreeMultiset.this.firstNode();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c0.a<E> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            TreeMultiset treeMultiset = TreeMultiset.this;
            e<E> eVar = this.f11380a;
            Objects.requireNonNull(eVar);
            c0.a<E> aVarWrapEntry = treeMultiset.wrapEntry(eVar);
            this.f11381b = aVarWrapEntry;
            if (this.f11380a.L() == TreeMultiset.this.header) {
                this.f11380a = null;
            } else {
                this.f11380a = this.f11380a.L();
            }
            return aVarWrapEntry;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f11380a == null) {
                return false;
            }
            if (!TreeMultiset.this.range.tooHigh(this.f11380a.x())) {
                return true;
            }
            this.f11380a = null;
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            nz2.w(this.f11381b != null, "no calls to next() since the last call to remove()");
            TreeMultiset.this.setCount(this.f11381b.getElement(), 0);
            this.f11381b = null;
        }
    }

    class c implements Iterator<c0.a<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @CheckForNull
        e<E> f11383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @CheckForNull
        c0.a<E> f11384b = null;

        c() {
            this.f11383a = TreeMultiset.this.lastNode();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c0.a<E> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Objects.requireNonNull(this.f11383a);
            c0.a<E> aVarWrapEntry = TreeMultiset.this.wrapEntry(this.f11383a);
            this.f11384b = aVarWrapEntry;
            if (this.f11383a.z() == TreeMultiset.this.header) {
                this.f11383a = null;
            } else {
                this.f11383a = this.f11383a.z();
            }
            return aVarWrapEntry;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f11383a == null) {
                return false;
            }
            if (!TreeMultiset.this.range.tooLow(this.f11383a.x())) {
                return true;
            }
            this.f11383a = null;
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            nz2.w(this.f11384b != null, "no calls to next() since the last call to remove()");
            TreeMultiset.this.setCount(this.f11384b.getElement(), 0);
            this.f11384b = null;
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11386a;

        static {
            int[] iArr = new int[BoundType.values().length];
            f11386a = iArr;
            try {
                iArr[BoundType.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11386a[BoundType.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static final class f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @CheckForNull
        private T f11390a;

        private f() {
        }

        /* synthetic */ f(a aVar) {
            this();
        }

        public void a(@CheckForNull T t, @CheckForNull T t2) {
            if (this.f11390a != t) {
                throw new ConcurrentModificationException();
            }
            this.f11390a = t2;
        }

        void b() {
            this.f11390a = null;
        }

        @CheckForNull
        public T c() {
            return this.f11390a;
        }
    }

    TreeMultiset(f<e<E>> fVar, GeneralRange<E> generalRange, e<E> eVar) {
        super(generalRange.comparator());
        this.rootReference = fVar;
        this.range = generalRange;
        this.header = eVar;
    }

    private long aggregateAboveRange(Aggregate aggregate, @CheckForNull e<E> eVar) {
        long jTreeAggregate;
        long jAggregateAboveRange;
        if (eVar == null) {
            return 0L;
        }
        int iCompare = comparator().compare(d0.a(this.range.getUpperEndpoint()), eVar.x());
        if (iCompare > 0) {
            return aggregateAboveRange(aggregate, ((e) eVar).g);
        }
        if (iCompare == 0) {
            int i = d.f11386a[this.range.getUpperBoundType().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return aggregate.treeAggregate(((e) eVar).g);
                }
                throw new AssertionError();
            }
            jTreeAggregate = aggregate.nodeAggregate(eVar);
            jAggregateAboveRange = aggregate.treeAggregate(((e) eVar).g);
        } else {
            jTreeAggregate = aggregate.treeAggregate(((e) eVar).g) + ((long) aggregate.nodeAggregate(eVar));
            jAggregateAboveRange = aggregateAboveRange(aggregate, ((e) eVar).f);
        }
        return jTreeAggregate + jAggregateAboveRange;
    }

    private long aggregateBelowRange(Aggregate aggregate, @CheckForNull e<E> eVar) {
        long jTreeAggregate;
        long jAggregateBelowRange;
        if (eVar == null) {
            return 0L;
        }
        int iCompare = comparator().compare(d0.a(this.range.getLowerEndpoint()), eVar.x());
        if (iCompare < 0) {
            return aggregateBelowRange(aggregate, ((e) eVar).f);
        }
        if (iCompare == 0) {
            int i = d.f11386a[this.range.getLowerBoundType().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return aggregate.treeAggregate(((e) eVar).f);
                }
                throw new AssertionError();
            }
            jTreeAggregate = aggregate.nodeAggregate(eVar);
            jAggregateBelowRange = aggregate.treeAggregate(((e) eVar).f);
        } else {
            jTreeAggregate = aggregate.treeAggregate(((e) eVar).f) + ((long) aggregate.nodeAggregate(eVar));
            jAggregateBelowRange = aggregateBelowRange(aggregate, ((e) eVar).g);
        }
        return jTreeAggregate + jAggregateBelowRange;
    }

    private long aggregateForEntries(Aggregate aggregate) {
        e<E> eVarC = this.rootReference.c();
        long jTreeAggregate = aggregate.treeAggregate(eVarC);
        if (this.range.hasLowerBound()) {
            jTreeAggregate -= aggregateBelowRange(aggregate, eVarC);
        }
        return this.range.hasUpperBound() ? jTreeAggregate - aggregateAboveRange(aggregate, eVarC) : jTreeAggregate;
    }

    public static <E extends Comparable> TreeMultiset<E> create() {
        return new TreeMultiset<>(Ordering.natural());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @CheckForNull
    public e<E> firstNode() {
        e<E> eVarL;
        e<E> eVarC = this.rootReference.c();
        if (eVarC == null) {
            return null;
        }
        if (this.range.hasLowerBound()) {
            Object objA = d0.a(this.range.getLowerEndpoint());
            eVarL = eVarC.s(comparator(), objA);
            if (eVarL == null) {
                return null;
            }
            if (this.range.getLowerBoundType() == BoundType.OPEN && comparator().compare(objA, eVarL.x()) == 0) {
                eVarL = eVarL.L();
            }
        } else {
            eVarL = this.header.L();
        }
        if (eVarL == this.header || !this.range.contains(eVarL.x())) {
            return null;
        }
        return eVarL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @CheckForNull
    public e<E> lastNode() {
        e<E> eVarZ;
        e<E> eVarC = this.rootReference.c();
        if (eVarC == null) {
            return null;
        }
        if (this.range.hasUpperBound()) {
            Object objA = d0.a(this.range.getUpperEndpoint());
            eVarZ = eVarC.v(comparator(), objA);
            if (eVarZ == null) {
                return null;
            }
            if (this.range.getUpperBoundType() == BoundType.OPEN && comparator().compare(objA, eVarZ.x()) == 0) {
                eVarZ = eVarZ.z();
            }
        } else {
            eVarZ = this.header.z();
        }
        if (eVarZ == this.header || !this.range.contains(eVarZ.x())) {
            return null;
        }
        return eVarZ;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        i0.a(g.class, "comparator").b(this, comparator);
        i0.a(TreeMultiset.class, "range").b(this, GeneralRange.all(comparator));
        i0.a(TreeMultiset.class, "rootReference").b(this, new f(null));
        e eVar = new e();
        i0.a(TreeMultiset.class, "header").b(this, eVar);
        successor(eVar, eVar);
        i0.f(this, objectInputStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void successor(e<T> eVar, e<T> eVar2) {
        ((e) eVar).i = eVar2;
        ((e) eVar2).h = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c0.a<E> wrapEntry(e<E> eVar) {
        return new a(eVar);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(elementSet().comparator());
        i0.k(this, objectOutputStream);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.c0
    @CanIgnoreReturnValue
    public int add(E e2, int i) {
        k.b(i, "occurrences");
        if (i == 0) {
            return count(e2);
        }
        nz2.d(this.range.contains(e2));
        e<E> eVarC = this.rootReference.c();
        if (eVarC != null) {
            int[] iArr = new int[1];
            this.rootReference.a(eVarC, eVarC.o(comparator(), e2, i, iArr));
            return iArr[0];
        }
        comparator().compare(e2, e2);
        e<E> eVar = new e<>(e2, i);
        e<E> eVar2 = this.header;
        successor(eVar2, eVar, eVar2);
        this.rootReference.a(eVarC, eVar);
        return 0;
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        if (this.range.hasLowerBound() || this.range.hasUpperBound()) {
            Iterators.e(entryIterator());
            return;
        }
        e<E> eVarL = this.header.L();
        while (true) {
            e<E> eVar = this.header;
            if (eVarL == eVar) {
                successor(eVar, eVar);
                this.rootReference.b();
                return;
            }
            e<E> eVarL2 = eVarL.L();
            ((e) eVarL).f11388b = 0;
            ((e) eVarL).f = null;
            ((e) eVarL).g = null;
            ((e) eVarL).h = null;
            ((e) eVarL).i = null;
            eVarL = eVarL2;
        }
    }

    @Override // com.google.common.collect.g, com.google.common.collect.m0, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ Comparator comparator() {
        return super.comparator();
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.c0
    public /* bridge */ /* synthetic */ boolean contains(@CheckForNull Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.c0
    public int count(@CheckForNull Object obj) {
        try {
            e<E> eVarC = this.rootReference.c();
            if (this.range.contains(obj) && eVarC != null) {
                return eVarC.t(comparator(), obj);
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.g
    Iterator<c0.a<E>> descendingEntryIterator() {
        return new c();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.m0
    public /* bridge */ /* synthetic */ m0 descendingMultiset() {
        return super.descendingMultiset();
    }

    @Override // com.google.common.collect.d
    int distinctElements() {
        return Ints.m(aggregateForEntries(Aggregate.DISTINCT));
    }

    @Override // com.google.common.collect.d
    Iterator<E> elementIterator() {
        return Multisets.e(entryIterator());
    }

    @Override // com.google.common.collect.g, com.google.common.collect.d, com.google.common.collect.c0
    public /* bridge */ /* synthetic */ NavigableSet elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.d
    Iterator<c0.a<E>> entryIterator() {
        return new b();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.c0
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.m0
    @CheckForNull
    public /* bridge */ /* synthetic */ c0.a firstEntry() {
        return super.firstEntry();
    }

    @Override // com.google.common.collect.m0
    public m0<E> headMultiset(E e2, BoundType boundType) {
        return new TreeMultiset(this.rootReference, this.range.intersect(GeneralRange.upTo(comparator(), e2, boundType)), this.header);
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.c0
    public Iterator<E> iterator() {
        return Multisets.i(this);
    }

    @Override // com.google.common.collect.g, com.google.common.collect.m0
    @CheckForNull
    public /* bridge */ /* synthetic */ c0.a lastEntry() {
        return super.lastEntry();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.m0
    @CheckForNull
    public /* bridge */ /* synthetic */ c0.a pollFirstEntry() {
        return super.pollFirstEntry();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.m0
    @CheckForNull
    public /* bridge */ /* synthetic */ c0.a pollLastEntry() {
        return super.pollLastEntry();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.c0
    @CanIgnoreReturnValue
    public int remove(@CheckForNull Object obj, int i) {
        k.b(i, "occurrences");
        if (i == 0) {
            return count(obj);
        }
        e<E> eVarC = this.rootReference.c();
        int[] iArr = new int[1];
        try {
            if (this.range.contains(obj) && eVarC != null) {
                this.rootReference.a(eVarC, eVarC.E(comparator(), obj, i, iArr));
                return iArr[0];
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.d, com.google.common.collect.c0
    @CanIgnoreReturnValue
    public int setCount(E e2, int i) {
        k.b(i, "count");
        if (!this.range.contains(e2)) {
            nz2.d(i == 0);
            return 0;
        }
        e<E> eVarC = this.rootReference.c();
        if (eVarC == null) {
            if (i > 0) {
                add(e2, i);
            }
            return 0;
        }
        int[] iArr = new int[1];
        this.rootReference.a(eVarC, eVarC.K(comparator(), e2, i, iArr));
        return iArr[0];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.c0
    public int size() {
        return Ints.m(aggregateForEntries(Aggregate.SIZE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.g, com.google.common.collect.m0
    public /* bridge */ /* synthetic */ m0 subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return super.subMultiset(obj, boundType, obj2, boundType2);
    }

    @Override // com.google.common.collect.m0
    public m0<E> tailMultiset(E e2, BoundType boundType) {
        return new TreeMultiset(this.rootReference, this.range.intersect(GeneralRange.downTo(comparator(), e2, boundType)), this.header);
    }

    public static <E> TreeMultiset<E> create(@CheckForNull Comparator<? super E> comparator) {
        return comparator == null ? new TreeMultiset<>(Ordering.natural()) : new TreeMultiset<>(comparator);
    }

    static int distinctElements(@CheckForNull e<?> eVar) {
        if (eVar == null) {
            return 0;
        }
        return ((e) eVar).f11389c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void successor(e<T> eVar, e<T> eVar2, e<T> eVar3) {
        successor(eVar, eVar2);
        successor(eVar2, eVar3);
    }

    public static <E extends Comparable> TreeMultiset<E> create(Iterable<? extends E> iterable) {
        TreeMultiset<E> treeMultisetCreate = create();
        b0.a(treeMultisetCreate, iterable);
        return treeMultisetCreate;
    }

    TreeMultiset(Comparator<? super E> comparator) {
        super(comparator);
        this.range = GeneralRange.all(comparator);
        e<E> eVar = new e<>();
        this.header = eVar;
        successor(eVar, eVar);
        this.rootReference = new f<>(null);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.c0
    @CanIgnoreReturnValue
    public boolean setCount(E e2, int i, int i2) {
        k.b(i2, "newCount");
        k.b(i, "oldCount");
        nz2.d(this.range.contains(e2));
        e<E> eVarC = this.rootReference.c();
        if (eVarC != null) {
            int[] iArr = new int[1];
            this.rootReference.a(eVarC, eVarC.J(comparator(), e2, i, i2, iArr));
            return iArr[0] == i;
        }
        if (i != 0) {
            return false;
        }
        if (i2 > 0) {
            add(e2, i2);
        }
        return true;
    }

    private static final class e<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @CheckForNull
        private final E f11387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f11388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f11389c;
        private long d;
        private int e;

        @CheckForNull
        private e<E> f;

        @CheckForNull
        private e<E> g;

        @CheckForNull
        private e<E> h;

        @CheckForNull
        private e<E> i;

        e(E e, int i) {
            nz2.d(i > 0);
            this.f11387a = e;
            this.f11388b = i;
            this.d = i;
            this.f11389c = 1;
            this.e = 1;
            this.f = null;
            this.g = null;
        }

        private e<E> A() {
            int iR = r();
            if (iR == -2) {
                Objects.requireNonNull(this.g);
                if (this.g.r() > 0) {
                    this.g = this.g.I();
                }
                return H();
            }
            if (iR != 2) {
                C();
                return this;
            }
            Objects.requireNonNull(this.f);
            if (this.f.r() < 0) {
                this.f = this.f.H();
            }
            return I();
        }

        private void B() {
            D();
            C();
        }

        private void C() {
            this.e = Math.max(y(this.f), y(this.g)) + 1;
        }

        private void D() {
            this.f11389c = TreeMultiset.distinctElements(this.f) + 1 + TreeMultiset.distinctElements(this.g);
            this.d = ((long) this.f11388b) + M(this.f) + M(this.g);
        }

        @CheckForNull
        private e<E> F(e<E> eVar) {
            e<E> eVar2 = this.g;
            if (eVar2 == null) {
                return this.f;
            }
            this.g = eVar2.F(eVar);
            this.f11389c--;
            this.d -= (long) eVar.f11388b;
            return A();
        }

        @CheckForNull
        private e<E> G(e<E> eVar) {
            e<E> eVar2 = this.f;
            if (eVar2 == null) {
                return this.g;
            }
            this.f = eVar2.G(eVar);
            this.f11389c--;
            this.d -= (long) eVar.f11388b;
            return A();
        }

        private e<E> H() {
            nz2.v(this.g != null);
            e<E> eVar = this.g;
            this.g = eVar.f;
            eVar.f = this;
            eVar.d = this.d;
            eVar.f11389c = this.f11389c;
            B();
            eVar.C();
            return eVar;
        }

        private e<E> I() {
            nz2.v(this.f != null);
            e<E> eVar = this.f;
            this.f = eVar.g;
            eVar.g = this;
            eVar.d = this.d;
            eVar.f11389c = this.f11389c;
            B();
            eVar.C();
            return eVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public e<E> L() {
            e<E> eVar = this.i;
            Objects.requireNonNull(eVar);
            return eVar;
        }

        private static long M(@CheckForNull e<?> eVar) {
            if (eVar == null) {
                return 0L;
            }
            return ((e) eVar).d;
        }

        private e<E> p(E e, int i) {
            this.f = new e<>(e, i);
            TreeMultiset.successor(z(), this.f, this);
            this.e = Math.max(2, this.e);
            this.f11389c++;
            this.d += (long) i;
            return this;
        }

        private e<E> q(E e, int i) {
            e<E> eVar = new e<>(e, i);
            this.g = eVar;
            TreeMultiset.successor(this, eVar, L());
            this.e = Math.max(2, this.e);
            this.f11389c++;
            this.d += (long) i;
            return this;
        }

        private int r() {
            return y(this.f) - y(this.g);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        @CheckForNull
        public e<E> s(Comparator<? super E> comparator, E e) {
            int iCompare = comparator.compare(e, x());
            if (iCompare < 0) {
                e<E> eVar = this.f;
                return eVar == null ? this : (e) com.google.common.base.d.a(eVar.s(comparator, e), this);
            }
            if (iCompare == 0) {
                return this;
            }
            e<E> eVar2 = this.g;
            if (eVar2 == null) {
                return null;
            }
            return eVar2.s(comparator, e);
        }

        @CheckForNull
        private e<E> u() {
            int i = this.f11388b;
            this.f11388b = 0;
            TreeMultiset.successor(z(), L());
            e<E> eVar = this.f;
            if (eVar == null) {
                return this.g;
            }
            e<E> eVar2 = this.g;
            if (eVar2 == null) {
                return eVar;
            }
            if (eVar.e >= eVar2.e) {
                e<E> eVarZ = z();
                eVarZ.f = this.f.F(eVarZ);
                eVarZ.g = this.g;
                eVarZ.f11389c = this.f11389c - 1;
                eVarZ.d = this.d - ((long) i);
                return eVarZ.A();
            }
            e<E> eVarL = L();
            eVarL.g = this.g.G(eVarL);
            eVarL.f = this.f;
            eVarL.f11389c = this.f11389c - 1;
            eVarL.d = this.d - ((long) i);
            return eVarL.A();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        @CheckForNull
        public e<E> v(Comparator<? super E> comparator, E e) {
            int iCompare = comparator.compare(e, x());
            if (iCompare > 0) {
                e<E> eVar = this.g;
                return eVar == null ? this : (e) com.google.common.base.d.a(eVar.v(comparator, e), this);
            }
            if (iCompare == 0) {
                return this;
            }
            e<E> eVar2 = this.f;
            if (eVar2 == null) {
                return null;
            }
            return eVar2.v(comparator, e);
        }

        private static int y(@CheckForNull e<?> eVar) {
            if (eVar == null) {
                return 0;
            }
            return ((e) eVar).e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public e<E> z() {
            e<E> eVar = this.h;
            Objects.requireNonNull(eVar);
            return eVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @CheckForNull
        e<E> E(Comparator<? super E> comparator, E e, int i, int[] iArr) {
            int iCompare = comparator.compare(e, x());
            if (iCompare < 0) {
                e<E> eVar = this.f;
                if (eVar == null) {
                    iArr[0] = 0;
                    return this;
                }
                this.f = eVar.E(comparator, e, i, iArr);
                int i2 = iArr[0];
                if (i2 > 0) {
                    if (i >= i2) {
                        this.f11389c--;
                        this.d -= (long) i2;
                    } else {
                        this.d -= (long) i;
                    }
                }
                return i2 == 0 ? this : A();
            }
            if (iCompare <= 0) {
                int i3 = this.f11388b;
                iArr[0] = i3;
                if (i >= i3) {
                    return u();
                }
                this.f11388b = i3 - i;
                this.d -= (long) i;
                return this;
            }
            e<E> eVar2 = this.g;
            if (eVar2 == null) {
                iArr[0] = 0;
                return this;
            }
            this.g = eVar2.E(comparator, e, i, iArr);
            int i4 = iArr[0];
            if (i4 > 0) {
                if (i >= i4) {
                    this.f11389c--;
                    this.d -= (long) i4;
                } else {
                    this.d -= (long) i;
                }
            }
            return A();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @CheckForNull
        e<E> J(Comparator<? super E> comparator, E e, int i, int i2, int[] iArr) {
            int iCompare = comparator.compare(e, x());
            if (iCompare < 0) {
                e<E> eVar = this.f;
                if (eVar == null) {
                    iArr[0] = 0;
                    return (i != 0 || i2 <= 0) ? this : p(e, i2);
                }
                this.f = eVar.J(comparator, e, i, i2, iArr);
                int i3 = iArr[0];
                if (i3 == i) {
                    if (i2 == 0 && i3 != 0) {
                        this.f11389c--;
                    } else if (i2 > 0 && i3 == 0) {
                        this.f11389c++;
                    }
                    this.d += (long) (i2 - i3);
                }
                return A();
            }
            if (iCompare <= 0) {
                int i4 = this.f11388b;
                iArr[0] = i4;
                if (i == i4) {
                    if (i2 == 0) {
                        return u();
                    }
                    this.d += (long) (i2 - i4);
                    this.f11388b = i2;
                }
                return this;
            }
            e<E> eVar2 = this.g;
            if (eVar2 == null) {
                iArr[0] = 0;
                return (i != 0 || i2 <= 0) ? this : q(e, i2);
            }
            this.g = eVar2.J(comparator, e, i, i2, iArr);
            int i5 = iArr[0];
            if (i5 == i) {
                if (i2 == 0 && i5 != 0) {
                    this.f11389c--;
                } else if (i2 > 0 && i5 == 0) {
                    this.f11389c++;
                }
                this.d += (long) (i2 - i5);
            }
            return A();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @CheckForNull
        e<E> K(Comparator<? super E> comparator, E e, int i, int[] iArr) {
            int iCompare = comparator.compare(e, x());
            if (iCompare < 0) {
                e<E> eVar = this.f;
                if (eVar == null) {
                    iArr[0] = 0;
                    return i > 0 ? p(e, i) : this;
                }
                this.f = eVar.K(comparator, e, i, iArr);
                if (i == 0 && iArr[0] != 0) {
                    this.f11389c--;
                } else if (i > 0 && iArr[0] == 0) {
                    this.f11389c++;
                }
                this.d += (long) (i - iArr[0]);
                return A();
            }
            if (iCompare <= 0) {
                int i2 = this.f11388b;
                iArr[0] = i2;
                if (i == 0) {
                    return u();
                }
                this.d += (long) (i - i2);
                this.f11388b = i;
                return this;
            }
            e<E> eVar2 = this.g;
            if (eVar2 == null) {
                iArr[0] = 0;
                return i > 0 ? q(e, i) : this;
            }
            this.g = eVar2.K(comparator, e, i, iArr);
            if (i == 0 && iArr[0] != 0) {
                this.f11389c--;
            } else if (i > 0 && iArr[0] == 0) {
                this.f11389c++;
            }
            this.d += (long) (i - iArr[0]);
            return A();
        }

        /* JADX WARN: Multi-variable type inference failed */
        e<E> o(Comparator<? super E> comparator, E e, int i, int[] iArr) {
            int iCompare = comparator.compare(e, x());
            if (iCompare < 0) {
                e<E> eVar = this.f;
                if (eVar == null) {
                    iArr[0] = 0;
                    return p(e, i);
                }
                int i2 = eVar.e;
                e<E> eVarO = eVar.o(comparator, e, i, iArr);
                this.f = eVarO;
                if (iArr[0] == 0) {
                    this.f11389c++;
                }
                this.d += (long) i;
                return eVarO.e == i2 ? this : A();
            }
            if (iCompare <= 0) {
                int i3 = this.f11388b;
                iArr[0] = i3;
                long j = i;
                nz2.d(((long) i3) + j <= 2147483647L);
                this.f11388b += i;
                this.d += j;
                return this;
            }
            e<E> eVar2 = this.g;
            if (eVar2 == null) {
                iArr[0] = 0;
                return q(e, i);
            }
            int i4 = eVar2.e;
            e<E> eVarO2 = eVar2.o(comparator, e, i, iArr);
            this.g = eVarO2;
            if (iArr[0] == 0) {
                this.f11389c++;
            }
            this.d += (long) i;
            return eVarO2.e == i4 ? this : A();
        }

        /* JADX WARN: Multi-variable type inference failed */
        int t(Comparator<? super E> comparator, E e) {
            int iCompare = comparator.compare(e, x());
            if (iCompare < 0) {
                e<E> eVar = this.f;
                if (eVar == null) {
                    return 0;
                }
                return eVar.t(comparator, e);
            }
            if (iCompare <= 0) {
                return this.f11388b;
            }
            e<E> eVar2 = this.g;
            if (eVar2 == null) {
                return 0;
            }
            return eVar2.t(comparator, e);
        }

        public String toString() {
            return Multisets.g(x(), w()).toString();
        }

        int w() {
            return this.f11388b;
        }

        E x() {
            return (E) d0.a(this.f11387a);
        }

        e() {
            this.f11387a = null;
            this.f11388b = 1;
        }
    }
}
