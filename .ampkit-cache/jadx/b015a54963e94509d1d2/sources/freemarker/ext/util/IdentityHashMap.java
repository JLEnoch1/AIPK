package freemarker.ext.util;

import com.huawei.hms.framework.common.ContainerUtils;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class IdentityHashMap extends AbstractMap implements Map, Cloneable, Serializable {
    private static final int ENTRIES = 2;
    private static final int KEYS = 0;
    private static final int VALUES = 1;
    private static d emptyHashIterator = new d();
    public static final long serialVersionUID = 362498820763181265L;
    private transient int count;
    private transient Set entrySet;
    private transient Set keySet;
    private float loadFactor;
    private transient int modCount;
    private transient e[] table;
    private int threshold;
    private transient Collection values;

    class a extends AbstractSet {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            IdentityHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return IdentityHashMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return IdentityHashMap.this.getHashIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int i = IdentityHashMap.this.count;
            IdentityHashMap.this.remove(obj);
            return IdentityHashMap.this.count != i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return IdentityHashMap.this.count;
        }
    }

    class b extends AbstractCollection {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            IdentityHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return IdentityHashMap.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return IdentityHashMap.this.getHashIterator(1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return IdentityHashMap.this.count;
        }
    }

    class c extends AbstractSet {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            IdentityHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            e[] eVarArr = IdentityHashMap.this.table;
            int iIdentityHashCode = key == null ? 0 : System.identityHashCode(key);
            for (e eVar = eVarArr[(Integer.MAX_VALUE & iIdentityHashCode) % eVarArr.length]; eVar != null; eVar = eVar.d) {
                if (eVar.f21302a == iIdentityHashCode && eVar.equals(entry)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return IdentityHashMap.this.getHashIterator(2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            e[] eVarArr = IdentityHashMap.this.table;
            int iIdentityHashCode = key == null ? 0 : System.identityHashCode(key);
            int length = (Integer.MAX_VALUE & iIdentityHashCode) % eVarArr.length;
            e eVar = null;
            for (e eVar2 = eVarArr[length]; eVar2 != null; eVar2 = eVar2.d) {
                if (eVar2.f21302a == iIdentityHashCode && eVar2.equals(entry)) {
                    IdentityHashMap.access$308(IdentityHashMap.this);
                    if (eVar != null) {
                        eVar.d = eVar2.d;
                    } else {
                        eVarArr[length] = eVar2.d;
                    }
                    IdentityHashMap.access$110(IdentityHashMap.this);
                    eVar2.f21304c = null;
                    return true;
                }
                eVar = eVar2;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return IdentityHashMap.this.count;
        }
    }

    private static class d implements Iterator {
        d() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new IllegalStateException();
        }
    }

    private static class e implements Map.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f21303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f21304c;
        e d;

        e(int i, Object obj, Object obj2, e eVar) {
            this.f21302a = i;
            this.f21303b = obj;
            this.f21304c = obj2;
            this.d = eVar;
        }

        protected Object clone() {
            int i = this.f21302a;
            Object obj = this.f21303b;
            Object obj2 = this.f21304c;
            e eVar = this.d;
            return new e(i, obj, obj2, eVar == null ? null : (e) eVar.clone());
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (this.f21303b != entry.getKey()) {
                return false;
            }
            Object obj2 = this.f21304c;
            if (obj2 == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!obj2.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f21303b;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f21304c;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int i = this.f21302a;
            Object obj = this.f21304c;
            return i ^ (obj == null ? 0 : obj.hashCode());
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object obj2 = this.f21304c;
            this.f21304c = obj;
            return obj2;
        }

        public String toString() {
            return this.f21303b + ContainerUtils.KEY_VALUE_DELIMITER + this.f21304c;
        }
    }

    private class f implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e[] f21305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f21306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e f21307c;
        e d;
        int e;
        private int f;

        f(int i) {
            e[] eVarArr = IdentityHashMap.this.table;
            this.f21305a = eVarArr;
            this.f21306b = eVarArr.length;
            this.f21307c = null;
            this.d = null;
            this.f = IdentityHashMap.this.modCount;
            this.e = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            e eVar = this.f21307c;
            int i = this.f21306b;
            e[] eVarArr = this.f21305a;
            while (eVar == null && i > 0) {
                i--;
                eVar = eVarArr[i];
            }
            this.f21307c = eVar;
            this.f21306b = i;
            return eVar != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (IdentityHashMap.this.modCount != this.f) {
                throw new ConcurrentModificationException();
            }
            e eVar = this.f21307c;
            int i = this.f21306b;
            e[] eVarArr = this.f21305a;
            while (eVar == null && i > 0) {
                i--;
                eVar = eVarArr[i];
            }
            this.f21307c = eVar;
            this.f21306b = i;
            if (eVar == null) {
                throw new NoSuchElementException();
            }
            this.d = eVar;
            this.f21307c = eVar.d;
            int i2 = this.e;
            return i2 == 0 ? eVar.f21303b : i2 == 1 ? eVar.f21304c : eVar;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.d == null) {
                throw new IllegalStateException();
            }
            if (IdentityHashMap.this.modCount != this.f) {
                throw new ConcurrentModificationException();
            }
            e[] eVarArr = IdentityHashMap.this.table;
            int length = (this.d.f21302a & Integer.MAX_VALUE) % eVarArr.length;
            e eVar = null;
            for (e eVar2 = eVarArr[length]; eVar2 != null; eVar2 = eVar2.d) {
                if (eVar2 == this.d) {
                    IdentityHashMap.access$308(IdentityHashMap.this);
                    this.f++;
                    if (eVar == null) {
                        eVarArr[length] = eVar2.d;
                    } else {
                        eVar.d = eVar2.d;
                    }
                    IdentityHashMap.access$110(IdentityHashMap.this);
                    this.d = null;
                    return;
                }
                eVar = eVar2;
            }
            throw new ConcurrentModificationException();
        }
    }

    public IdentityHashMap(int i, float f2) {
        this.modCount = 0;
        this.keySet = null;
        this.entrySet = null;
        this.values = null;
        if (i < 0) {
            throw new IllegalArgumentException("Illegal Initial Capacity: " + i);
        }
        if (f2 <= 0.0f || Float.isNaN(f2)) {
            throw new IllegalArgumentException("Illegal Load factor: " + f2);
        }
        i = i == 0 ? 1 : i;
        this.loadFactor = f2;
        this.table = new e[i];
        this.threshold = (int) (i * f2);
    }

    static /* synthetic */ int access$110(IdentityHashMap identityHashMap) {
        int i = identityHashMap.count;
        identityHashMap.count = i - 1;
        return i;
    }

    static /* synthetic */ int access$308(IdentityHashMap identityHashMap) {
        int i = identityHashMap.modCount;
        identityHashMap.modCount = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Iterator getHashIterator(int i) {
        return this.count == 0 ? emptyHashIterator : new f(i);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.table = new e[objectInputStream.readInt()];
        int i = objectInputStream.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void rehash() {
        e[] eVarArr = this.table;
        int length = eVarArr.length;
        int i = (length * 2) + 1;
        e[] eVarArr2 = new e[i];
        this.modCount++;
        this.threshold = (int) (i * this.loadFactor);
        this.table = eVarArr2;
        while (true) {
            int i2 = length - 1;
            if (length <= 0) {
                return;
            }
            e eVar = eVarArr[i2];
            while (eVar != null) {
                e eVar2 = eVar.d;
                int i3 = (eVar.f21302a & Integer.MAX_VALUE) % i;
                eVar.d = eVarArr2[i3];
                eVarArr2[i3] = eVar;
                eVar = eVar2;
            }
            length = i2;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.table.length);
        objectOutputStream.writeInt(this.count);
        for (int length = this.table.length - 1; length >= 0; length--) {
            for (e eVar = this.table[length]; eVar != null; eVar = eVar.d) {
                objectOutputStream.writeObject(eVar.f21303b);
                objectOutputStream.writeObject(eVar.f21304c);
            }
        }
    }

    int capacity() {
        return this.table.length;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        e[] eVarArr = this.table;
        this.modCount++;
        int length = eVarArr.length;
        while (true) {
            length--;
            if (length < 0) {
                this.count = 0;
                return;
            }
            eVarArr[length] = null;
        }
    }

    @Override // java.util.AbstractMap
    public Object clone() {
        try {
            IdentityHashMap identityHashMap = (IdentityHashMap) super.clone();
            identityHashMap.table = new e[this.table.length];
            int length = this.table.length;
            while (true) {
                int i = length - 1;
                e eVar = null;
                if (length <= 0) {
                    identityHashMap.keySet = null;
                    identityHashMap.entrySet = null;
                    identityHashMap.values = null;
                    identityHashMap.modCount = 0;
                    return identityHashMap;
                }
                e[] eVarArr = identityHashMap.table;
                e eVar2 = this.table[i];
                if (eVar2 != null) {
                    eVar = (e) eVar2.clone();
                }
                eVarArr[i] = eVar;
                length = i;
            }
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        e[] eVarArr = this.table;
        if (obj != null) {
            int iIdentityHashCode = System.identityHashCode(obj);
            for (e eVar = eVarArr[(Integer.MAX_VALUE & iIdentityHashCode) % eVarArr.length]; eVar != null; eVar = eVar.d) {
                if (eVar.f21302a == iIdentityHashCode && obj == eVar.f21303b) {
                    return true;
                }
            }
        } else {
            for (e eVar2 = eVarArr[0]; eVar2 != null; eVar2 = eVar2.d) {
                if (eVar2.f21303b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        e[] eVarArr = this.table;
        if (obj == null) {
            int length = eVarArr.length;
            while (true) {
                int i = length - 1;
                if (length <= 0) {
                    return false;
                }
                for (e eVar = eVarArr[i]; eVar != null; eVar = eVar.d) {
                    if (eVar.f21304c == null) {
                        return true;
                    }
                }
                length = i;
            }
        } else {
            int length2 = eVarArr.length;
            while (true) {
                int i2 = length2 - 1;
                if (length2 <= 0) {
                    return false;
                }
                for (e eVar2 = eVarArr[i2]; eVar2 != null; eVar2 = eVar2.d) {
                    if (obj.equals(eVar2.f21304c)) {
                        return true;
                    }
                }
                length2 = i2;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.entrySet == null) {
            this.entrySet = new c();
        }
        return this.entrySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        e[] eVarArr = this.table;
        if (obj == null) {
            for (e eVar = eVarArr[0]; eVar != null; eVar = eVar.d) {
                if (eVar.f21303b == null) {
                    return eVar.f21304c;
                }
            }
            return null;
        }
        int iIdentityHashCode = System.identityHashCode(obj);
        for (e eVar2 = eVarArr[(Integer.MAX_VALUE & iIdentityHashCode) % eVarArr.length]; eVar2 != null; eVar2 = eVar2.d) {
            if (eVar2.f21302a == iIdentityHashCode && obj == eVar2.f21303b) {
                return eVar2.f21304c;
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.count == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        if (this.keySet == null) {
            this.keySet = new a();
        }
        return this.keySet;
    }

    float loadFactor() {
        return this.loadFactor;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        int iIdentityHashCode;
        int length;
        e[] eVarArr = this.table;
        if (obj != null) {
            iIdentityHashCode = System.identityHashCode(obj);
            length = (iIdentityHashCode & Integer.MAX_VALUE) % eVarArr.length;
            for (e eVar = eVarArr[length]; eVar != null; eVar = eVar.d) {
                if (eVar.f21302a == iIdentityHashCode && obj == eVar.f21303b) {
                    Object obj3 = eVar.f21304c;
                    eVar.f21304c = obj2;
                    return obj3;
                }
            }
        } else {
            iIdentityHashCode = 0;
            for (e eVar2 = eVarArr[0]; eVar2 != null; eVar2 = eVar2.d) {
                if (eVar2.f21303b == null) {
                    Object obj4 = eVar2.f21304c;
                    eVar2.f21304c = obj2;
                    return obj4;
                }
            }
            length = 0;
        }
        this.modCount++;
        if (this.count >= this.threshold) {
            rehash();
            eVarArr = this.table;
            length = (Integer.MAX_VALUE & iIdentityHashCode) % eVarArr.length;
        }
        eVarArr[length] = new e(iIdentityHashCode, obj, obj2, eVarArr[length]);
        this.count++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        e[] eVarArr = this.table;
        if (obj != null) {
            int iIdentityHashCode = System.identityHashCode(obj);
            int length = (Integer.MAX_VALUE & iIdentityHashCode) % eVarArr.length;
            e eVar = null;
            for (e eVar2 = eVarArr[length]; eVar2 != null; eVar2 = eVar2.d) {
                if (eVar2.f21302a == iIdentityHashCode && obj == eVar2.f21303b) {
                    this.modCount++;
                    if (eVar != null) {
                        eVar.d = eVar2.d;
                    } else {
                        eVarArr[length] = eVar2.d;
                    }
                    this.count--;
                    Object obj2 = eVar2.f21304c;
                    eVar2.f21304c = null;
                    return obj2;
                }
                eVar = eVar2;
            }
        } else {
            e eVar3 = null;
            for (e eVar4 = eVarArr[0]; eVar4 != null; eVar4 = eVar4.d) {
                if (eVar4.f21303b == null) {
                    this.modCount++;
                    if (eVar3 != null) {
                        eVar3.d = eVar4.d;
                    } else {
                        eVarArr[0] = eVar4.d;
                    }
                    this.count--;
                    Object obj3 = eVar4.f21304c;
                    eVar4.f21304c = null;
                    return obj3;
                }
                eVar3 = eVar4;
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.count;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        if (this.values == null) {
            this.values = new b();
        }
        return this.values;
    }

    public IdentityHashMap(int i) {
        this(i, 0.75f);
    }

    public IdentityHashMap() {
        this(11, 0.75f);
    }

    public IdentityHashMap(Map map) {
        this(Math.max(map.size() * 2, 11), 0.75f);
        putAll(map);
    }
}
