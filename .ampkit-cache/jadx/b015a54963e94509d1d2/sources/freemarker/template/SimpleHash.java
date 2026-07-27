package freemarker.template;

import defpackage.fj4;
import defpackage.jt3;
import freemarker.core._TemplateModelException;
import freemarker.template.k;
import java.io.Serializable;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes5.dex */
public class SimpleHash extends m implements k, Serializable {
    private final Map map;
    private boolean putFailed;
    private Map unwrappedMap;

    private class SynchronizedHash extends SimpleHash {
        private SynchronizedHash() {
        }

        @Override // freemarker.template.SimpleHash, defpackage.ut3
        public l get(String str) throws TemplateModelException {
            l lVar;
            synchronized (SimpleHash.this) {
                lVar = SimpleHash.this.get(str);
            }
            return lVar;
        }

        @Override // freemarker.template.SimpleHash, defpackage.ut3
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (SimpleHash.this) {
                zIsEmpty = SimpleHash.this.isEmpty();
            }
            return zIsEmpty;
        }

        @Override // freemarker.template.SimpleHash, freemarker.template.k
        public k.b keyValuePairIterator() {
            k.b bVarKeyValuePairIterator;
            synchronized (SimpleHash.this) {
                bVarKeyValuePairIterator = SimpleHash.this.keyValuePairIterator();
            }
            return bVarKeyValuePairIterator;
        }

        @Override // freemarker.template.SimpleHash, defpackage.vt3
        public jt3 keys() {
            jt3 jt3VarKeys;
            synchronized (SimpleHash.this) {
                jt3VarKeys = SimpleHash.this.keys();
            }
            return jt3VarKeys;
        }

        @Override // freemarker.template.SimpleHash
        public void put(String str, Object obj) {
            synchronized (SimpleHash.this) {
                SimpleHash.this.put(str, obj);
            }
        }

        @Override // freemarker.template.SimpleHash
        public void remove(String str) {
            synchronized (SimpleHash.this) {
                SimpleHash.this.remove(str);
            }
        }

        @Override // freemarker.template.SimpleHash, defpackage.vt3
        public int size() {
            int size;
            synchronized (SimpleHash.this) {
                size = SimpleHash.this.size();
            }
            return size;
        }

        @Override // freemarker.template.SimpleHash
        public Map toMap() throws TemplateModelException {
            Map map;
            synchronized (SimpleHash.this) {
                map = SimpleHash.this.toMap();
            }
            return map;
        }

        @Override // freemarker.template.SimpleHash, defpackage.vt3
        public jt3 values() {
            jt3 jt3VarValues;
            synchronized (SimpleHash.this) {
                jt3VarValues = SimpleHash.this.values();
            }
            return jt3VarValues;
        }
    }

    @Deprecated
    public SimpleHash() {
        this((h) null);
    }

    public boolean containsKey(String str) {
        return this.map.containsKey(str);
    }

    protected Map copyMap(Map map) {
        return map instanceof HashMap ? (Map) ((HashMap) map).clone() : map instanceof SortedMap ? map instanceof TreeMap ? (Map) ((TreeMap) map).clone() : new TreeMap((SortedMap) map) : new HashMap(map);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l get(String str) throws TemplateModelException {
        Object obj;
        Character chValueOf;
        Object obj2;
        try {
            Object obj3 = this.map.get(str);
            Object obj4 = str;
            if (obj3 == null) {
                if (str.length() != 1 || (this.map instanceof SortedMap)) {
                    obj = obj3;
                } else {
                    chValueOf = Character.valueOf(str.charAt(0));
                    try {
                        obj = this.map.get(chValueOf);
                        if (obj == null) {
                            if (!this.map.containsKey(chValueOf)) {
                            }
                        }
                        if (chValueOf != null) {
                            boolean zContainsKey = this.map.containsKey(str);
                            obj2 = str;
                            if (!zContainsKey) {
                                return null;
                            }
                        } else {
                            obj2 = chValueOf;
                        }
                        obj3 = obj;
                        obj4 = obj2;
                    } catch (ClassCastException e) {
                        throw new _TemplateModelException(e, "ClassCastException while getting Map entry with Character key ", new fj4(str));
                    } catch (NullPointerException e2) {
                        throw new _TemplateModelException(e2, "NullPointerException while getting Map entry with Character key ", new fj4(str));
                    }
                }
                chValueOf = null;
                if (chValueOf != null) {
                }
                obj3 = obj;
                obj4 = obj2;
            }
            if (obj3 instanceof l) {
                return (l) obj3;
            }
            l lVarWrap = wrap(obj3);
            if (!this.putFailed) {
                try {
                    this.map.put(obj4, lVarWrap);
                } catch (Exception unused) {
                    this.putFailed = true;
                }
            }
            return lVarWrap;
        } catch (ClassCastException e3) {
            throw new _TemplateModelException(e3, "ClassCastException while getting Map entry with String key ", new fj4(str));
        } catch (NullPointerException e4) {
            throw new _TemplateModelException(e4, "NullPointerException while getting Map entry with String key ", new fj4(str));
        }
    }

    public boolean isEmpty() {
        Map map = this.map;
        return map == null || map.isEmpty();
    }

    public k.b keyValuePairIterator() {
        return new g(this.map, getObjectWrapper());
    }

    public jt3 keys() {
        return new SimpleCollection((Collection) this.map.keySet(), getObjectWrapper());
    }

    public void put(String str, Object obj) {
        this.map.put(str, obj);
        this.unwrappedMap = null;
    }

    public void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put((String) entry.getKey(), entry.getValue());
        }
    }

    public void remove(String str) {
        this.map.remove(str);
    }

    public int size() {
        return this.map.size();
    }

    public SimpleHash synchronizedWrapper() {
        return new SynchronizedHash();
    }

    public Map toMap() throws TemplateModelException {
        if (this.unwrappedMap == null) {
            Class<?> cls = this.map.getClass();
            try {
                Map map = (Map) cls.newInstance();
                freemarker.ext.beans.f fVarP = freemarker.ext.beans.f.p();
                for (Map.Entry entry : this.map.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof l) {
                        value = fVarP.c((l) value);
                    }
                    map.put(key, value);
                }
                this.unwrappedMap = map;
            } catch (Exception e) {
                throw new TemplateModelException("Error instantiating map of type " + cls.getName() + "\n" + e.getMessage());
            }
        }
        return this.unwrappedMap;
    }

    public String toString() {
        return this.map.toString();
    }

    public jt3 values() {
        return new SimpleCollection(this.map.values(), getObjectWrapper());
    }

    @Deprecated
    public SimpleHash(Map map) {
        this(map, null);
    }

    public SimpleHash(h hVar) {
        super(hVar);
        this.map = new HashMap();
    }

    public void put(String str, boolean z) {
        put(str, z ? j.l0 : j.j0);
    }

    public SimpleHash(Map map, h hVar) {
        Map mapCopyMap;
        super(hVar);
        try {
            mapCopyMap = copyMap(map);
        } catch (ConcurrentModificationException unused) {
            try {
                Thread.sleep(5L);
            } catch (InterruptedException unused2) {
            }
            synchronized (map) {
                mapCopyMap = copyMap(map);
            }
        }
        this.map = mapCopyMap;
    }
}
