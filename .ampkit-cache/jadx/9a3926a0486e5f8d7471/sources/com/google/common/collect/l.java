package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
class l extends AbstractSet implements Serializable {
    private static final float DEFAULT_LOAD_FACTOR = 1.0f;
    private static final int DEFAULT_SIZE = 3;
    private static final long HASH_MASK = -4294967296L;
    private static final int MAXIMUM_CAPACITY = 1073741824;
    private static final long NEXT_MASK = 4294967295L;
    static final int UNSET = -1;

    @MonotonicNonNullDecl
    transient Object[] elements;

    @MonotonicNonNullDecl
    private transient long[] entries;
    transient float loadFactor;
    transient int modCount;
    private transient int size;

    @MonotonicNonNullDecl
    private transient int[] table;
    private transient int threshold;

    class a implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5798c = -1;

        a() {
            this.f5796a = l.this.modCount;
            this.f5797b = l.this.firstEntryIndex();
        }

        private void a() {
            if (l.this.modCount != this.f5796a) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f5797b >= 0;
        }

        @Override // java.util.Iterator
        public Object next() {
            a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i6 = this.f5797b;
            this.f5798c = i6;
            l lVar = l.this;
            Object obj = lVar.elements[i6];
            this.f5797b = lVar.getSuccessor(i6);
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            i.d(this.f5798c >= 0);
            this.f5796a++;
            l lVar = l.this;
            lVar.remove(lVar.elements[this.f5798c], l.getHash(lVar.entries[this.f5798c]));
            this.f5797b = l.this.adjustAfterRemove(this.f5797b, this.f5798c);
            this.f5798c = -1;
        }
    }

    l() {
        init(3, DEFAULT_LOAD_FACTOR);
    }

    public static <E> l create() {
        return new l();
    }

    public static <E> l createWithExpectedSize(int i6) {
        return new l(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getHash(long j6) {
        return (int) (j6 >>> 32);
    }

    private static int getNext(long j6) {
        return (int) j6;
    }

    private int hashTableMask() {
        return this.table.length - 1;
    }

    private static long[] newEntries(int i6) {
        long[] jArr = new long[i6];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    private static int[] newTable(int i6) {
        int[] iArr = new int[i6];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init(3, DEFAULT_LOAD_FACTOR);
        int i6 = objectInputStream.readInt();
        while (true) {
            i6--;
            if (i6 < 0) {
                return;
            } else {
                add(objectInputStream.readObject());
            }
        }
    }

    private void resizeMeMaybe(int i6) {
        int length = this.entries.length;
        if (i6 > length) {
            int iMax = Math.max(1, length >>> 1) + length;
            if (iMax < 0) {
                iMax = Integer.MAX_VALUE;
            }
            if (iMax != length) {
                resizeEntries(iMax);
            }
        }
    }

    private void resizeTable(int i6) {
        if (this.table.length >= MAXIMUM_CAPACITY) {
            this.threshold = Integer.MAX_VALUE;
            return;
        }
        int i7 = ((int) (i6 * this.loadFactor)) + 1;
        int[] iArrNewTable = newTable(i6);
        long[] jArr = this.entries;
        int length = iArrNewTable.length - 1;
        for (int i8 = 0; i8 < this.size; i8++) {
            int hash = getHash(jArr[i8]);
            int i9 = hash & length;
            int i10 = iArrNewTable[i9];
            iArrNewTable[i9] = i8;
            jArr[i8] = (((long) hash) << 32) | (((long) i10) & NEXT_MASK);
        }
        this.threshold = i7;
        this.table = iArrNewTable;
    }

    private static long swapNext(long j6, int i6) {
        return (j6 & HASH_MASK) | (NEXT_MASK & ((long) i6));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.size);
        Iterator<Object> it = iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @CanIgnoreReturnValue
    public boolean add(@NullableDecl Object obj) {
        long[] jArr = this.entries;
        Object[] objArr = this.elements;
        int iC = v.c(obj);
        int iHashTableMask = hashTableMask() & iC;
        int i6 = this.size;
        int[] iArr = this.table;
        int i7 = iArr[iHashTableMask];
        if (i7 == -1) {
            iArr[iHashTableMask] = i6;
        } else {
            while (true) {
                long j6 = jArr[i7];
                if (getHash(j6) == iC && com.google.common.base.h.a(obj, objArr[i7])) {
                    return false;
                }
                int next = getNext(j6);
                if (next == -1) {
                    jArr[i7] = swapNext(j6, i6);
                    break;
                }
                i7 = next;
            }
        }
        if (i6 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i8 = i6 + 1;
        resizeMeMaybe(i8);
        insertEntry(i6, obj, iC);
        this.size = i8;
        if (i6 >= this.threshold) {
            resizeTable(this.table.length * 2);
        }
        this.modCount++;
        return true;
    }

    int adjustAfterRemove(int i6, int i7) {
        return i6 - 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.modCount++;
        Arrays.fill(this.elements, 0, this.size, (Object) null);
        Arrays.fill(this.table, -1);
        Arrays.fill(this.entries, -1L);
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@NullableDecl Object obj) {
        int iC = v.c(obj);
        int next = this.table[hashTableMask() & iC];
        while (next != -1) {
            long j6 = this.entries[next];
            if (getHash(j6) == iC && com.google.common.base.h.a(obj, this.elements[next])) {
                return true;
            }
            next = getNext(j6);
        }
        return false;
    }

    int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    int getSuccessor(int i6) {
        int i7 = i6 + 1;
        if (i7 < this.size) {
            return i7;
        }
        return -1;
    }

    void init(int i6, float f6) {
        com.google.common.base.j.e(i6 >= 0, "Initial capacity must be non-negative");
        com.google.common.base.j.e(f6 > 0.0f, "Illegal load factor");
        int iA = v.a(i6, f6);
        this.table = newTable(iA);
        this.loadFactor = f6;
        this.elements = new Object[i6];
        this.entries = newEntries(i6);
        this.threshold = Math.max(1, (int) (iA * f6));
    }

    void insertEntry(int i6, Object obj, int i7) {
        this.entries[i6] = (((long) i7) << 32) | NEXT_MASK;
        this.elements[i6] = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<Object> iterator() {
        return new a();
    }

    void moveEntry(int i6) {
        int size = size() - 1;
        if (i6 >= size) {
            this.elements[i6] = null;
            this.entries[i6] = -1;
            return;
        }
        Object[] objArr = this.elements;
        objArr[i6] = objArr[size];
        objArr[size] = null;
        long[] jArr = this.entries;
        long j6 = jArr[size];
        jArr[i6] = j6;
        jArr[size] = -1;
        int hash = getHash(j6) & hashTableMask();
        int[] iArr = this.table;
        int i7 = iArr[hash];
        if (i7 == size) {
            iArr[hash] = i6;
            return;
        }
        while (true) {
            long j7 = this.entries[i7];
            int next = getNext(j7);
            if (next == size) {
                this.entries[i7] = swapNext(j7, i6);
                return;
            }
            i7 = next;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @CanIgnoreReturnValue
    public boolean remove(@NullableDecl Object obj) {
        return remove(obj, v.c(obj));
    }

    void resizeEntries(int i6) {
        this.elements = Arrays.copyOf(this.elements, i6);
        long[] jArr = this.entries;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i6);
        if (i6 > length) {
            Arrays.fill(jArrCopyOf, length, i6, -1L);
        }
        this.entries = jArrCopyOf;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return Arrays.copyOf(this.elements, this.size);
    }

    public void trimToSize() {
        int i6 = this.size;
        if (i6 < this.entries.length) {
            resizeEntries(i6);
        }
        int iMax = Math.max(1, Integer.highestOneBit((int) (i6 / this.loadFactor)));
        if (iMax < MAXIMUM_CAPACITY && ((double) i6) / ((double) iMax) > this.loadFactor) {
            iMax <<= 1;
        }
        if (iMax < this.table.length) {
            resizeTable(iMax);
        }
    }

    l(int i6) {
        init(i6, DEFAULT_LOAD_FACTOR);
    }

    public static <E> l create(Collection<? extends E> collection) {
        l lVarCreateWithExpectedSize = createWithExpectedSize(collection.size());
        lVarCreateWithExpectedSize.addAll(collection);
        return lVarCreateWithExpectedSize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @CanIgnoreReturnValue
    public boolean remove(Object obj, int i6) {
        int iHashTableMask = hashTableMask() & i6;
        int i7 = this.table[iHashTableMask];
        if (i7 == -1) {
            return false;
        }
        int i8 = -1;
        while (true) {
            if (getHash(this.entries[i7]) == i6 && com.google.common.base.h.a(obj, this.elements[i7])) {
                if (i8 == -1) {
                    this.table[iHashTableMask] = getNext(this.entries[i7]);
                } else {
                    long[] jArr = this.entries;
                    jArr[i8] = swapNext(jArr[i8], getNext(jArr[i7]));
                }
                moveEntry(i7);
                this.size--;
                this.modCount++;
                return true;
            }
            int next = getNext(this.entries[i7]);
            if (next == -1) {
                return false;
            }
            i8 = i7;
            i7 = next;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @CanIgnoreReturnValue
    public <T> T[] toArray(T[] tArr) {
        return (T[]) a1.e(this.elements, 0, this.size, tArr);
    }

    public static <E> l create(E... eArr) {
        l lVarCreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(lVarCreateWithExpectedSize, eArr);
        return lVarCreateWithExpectedSize;
    }
}
