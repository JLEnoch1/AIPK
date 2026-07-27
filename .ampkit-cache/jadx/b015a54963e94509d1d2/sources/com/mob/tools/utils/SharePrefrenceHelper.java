package com.mob.tools.utils;

import android.content.Context;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.mob.commons.C0759r;
import com.mob.commons.v;
import com.mob.tools.MobLog;
import com.mob.tools.log.NLog;
import com.mob.tools.proguard.PublicMemberKeeper;
import com.mob.tools.utils.MobPersistence;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class SharePrefrenceHelper implements PublicMemberKeeper {
    public static final String SP_CACHE_FOLDER = C0759r.b("003[gbcjee");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f14051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile MobPersistence f14052b;

    public SharePrefrenceHelper(Context context) {
        if (context != null) {
            this.f14051a = context.getApplicationContext();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        try {
            return Pattern.matches("^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$", str);
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return false;
        }
    }

    public static boolean isMobSpFileExist(Context context, String str, int i) {
        return a.a(context, str + HXBridgeUtil.UNDERLINE_STR + i);
    }

    public static boolean isMpfFileExist(Context context, String str, int i) {
        return MobPersistence.a(context, str + HXBridgeUtil.UNDERLINE_STR + i);
    }

    public void clear() {
        if (this.f14052b != null) {
            try {
                this.f14052b.a();
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
    }

    public Object get(String str) {
        return get(str, null);
    }

    @Deprecated
    public HashMap<String, Object> getAll() {
        if (this.f14052b != null) {
            try {
                return this.f14052b.b();
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        return new HashMap<>();
    }

    public boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    public boolean getBooleanThrowable(String str) throws MobPersistence.NoValidDataException {
        return getBooleanThrowable(str, false);
    }

    public double getDouble(String str) {
        return getDouble(str, 0.0d);
    }

    public double getDoubleThrowable(String str) throws MobPersistence.NoValidDataException {
        return getDoubleThrowable(str, 0.0d);
    }

    public int getInt(String str) {
        return getInt(str, 0);
    }

    public int getIntThrowable(String str) throws MobPersistence.NoValidDataException {
        return getIntThrowable(str, 0);
    }

    public long getLong(String str) {
        return getLong(str, 0L);
    }

    public long getLongThrowable(String str) throws MobPersistence.NoValidDataException {
        return getLongThrowable(str, 0L);
    }

    @Deprecated
    public Object getObj(String str, Object obj) {
        return get(str, obj);
    }

    public <T extends Parcelable> T getParcel(String str, Class<T> cls) {
        return (T) getParcel(str, cls, null);
    }

    public <T extends Parcelable> T[] getParcelArray(String str, Class<T> cls) {
        return (T[]) getParcelArray(str, cls, null);
    }

    public <T extends Parcelable> T[] getParcelArrayThrowable(String str, Class<T> cls) throws MobPersistence.NoValidDataException {
        return (T[]) getParcelArrayThrowable(str, cls, null);
    }

    public <T extends Parcelable> List<T> getParcelList(String str, Class<T> cls) {
        return getParcelList(str, cls, null);
    }

    public <T extends Parcelable> List<T> getParcelListThrowable(String str, Class<T> cls) throws MobPersistence.NoValidDataException {
        return getParcelListThrowable(str, cls, null);
    }

    public <T extends Parcelable> Map<String, T> getParcelMap(String str, Class<T> cls) {
        return getParcelMap(str, cls, null);
    }

    public <T extends Parcelable> Map<String, T> getParcelMapThrowable(String str, Class<T> cls) throws MobPersistence.NoValidDataException {
        return getParcelMapThrowable(str, cls, null);
    }

    public <T extends Parcelable> T getParcelThrowable(String str, Class<T> cls) throws MobPersistence.NoValidDataException {
        return (T) getParcelThrowable(str, cls, null);
    }

    public String getString(String str) {
        return getString(str, "");
    }

    public String getStringThrowable(String str) throws MobPersistence.NoValidDataException {
        return getStringThrowable(str, "");
    }

    public Object getThrowable(String str) throws MobPersistence.NoValidDataException {
        return getThrowable(str, null);
    }

    public void open(String str) {
        open(str, 0);
    }

    public void put(String str, Object obj) {
        put(str, obj, 0L);
    }

    @Deprecated
    public void putAll(HashMap<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public void putBoolean(String str, Boolean bool) {
        putBoolean(str, bool, 0L);
    }

    public void putDouble(String str, Double d) {
        putDouble(str, d, 0L);
    }

    public void putInt(String str, Integer num) {
        putInt(str, num, 0L);
    }

    public void putLong(String str, Long l) {
        putLong(str, l, 0L);
    }

    @Deprecated
    public void putObj(String str, Object obj) {
        if (obj == null && this.f14052b != null) {
            remove(str);
        } else if (this.f14052b != null) {
            put(str, obj);
        }
    }

    public void putParcel(String str, Parcelable parcelable) {
        putParcel(str, parcelable, 0L);
    }

    public <T extends Parcelable> void putParcelArray(String str, T[] tArr) {
        putParcelArray(str, tArr, 0L);
    }

    public <T extends Parcelable> void putParcelList(String str, List<T> list) {
        putParcelList(str, list, 0L);
    }

    public <T extends Parcelable> void putParcelMap(String str, Map<String, T> map) {
        putParcelMap(str, map, 0L);
    }

    public void putString(String str, String str2) {
        putString(str, str2, 0L);
    }

    public void remove(String str) {
        if (this.f14052b != null) {
            try {
                this.f14052b.a(str);
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
    }

    public Object get(String str, Object obj) {
        try {
            return getThrowable(str, obj);
        } catch (MobPersistence.NoValidDataException unused) {
            return obj;
        }
    }

    public boolean getBoolean(String str, boolean z) {
        try {
            return getBooleanThrowable(str, z);
        } catch (MobPersistence.NoValidDataException unused) {
            return z;
        }
    }

    public boolean getBooleanThrowable(String str, boolean z) throws MobPersistence.NoValidDataException {
        if (this.f14052b != null) {
            try {
                Object objA = this.f14052b.a((MobPersistence.e<Object>) new MobPersistence.e(str));
                return objA != null ? objA instanceof Boolean ? ((Boolean) objA).booleanValue() : ((Number) objA).byteValue() == 1 : z;
            } catch (MobPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        return z;
    }

    public double getDouble(String str, double d) {
        try {
            return getDoubleThrowable(str, d);
        } catch (MobPersistence.NoValidDataException unused) {
            return d;
        }
    }

    public double getDoubleThrowable(String str, double d) throws MobPersistence.NoValidDataException {
        if (this.f14052b != null) {
            try {
                Double d2 = (Double) this.f14052b.a(new MobPersistence.e(str));
                return d2 == null ? d : d2.doubleValue();
            } catch (MobPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        return d;
    }

    public int getInt(String str, int i) {
        try {
            return getIntThrowable(str, i);
        } catch (MobPersistence.NoValidDataException unused) {
            return i;
        }
    }

    public int getIntThrowable(String str, int i) throws MobPersistence.NoValidDataException {
        if (this.f14052b != null) {
            try {
                Integer num = (Integer) this.f14052b.a(new MobPersistence.e(str));
                return num == null ? i : num.intValue();
            } catch (MobPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        return i;
    }

    public long getLong(String str, long j) {
        try {
            return getLongThrowable(str, j);
        } catch (MobPersistence.NoValidDataException unused) {
            return j;
        }
    }

    public long getLongThrowable(String str, long j) throws MobPersistence.NoValidDataException {
        if (this.f14052b != null) {
            try {
                Long l = (Long) this.f14052b.a(new MobPersistence.e(str));
                return l == null ? j : l.longValue();
            } catch (MobPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        return j;
    }

    public <T extends Parcelable> T getParcel(String str, Class<T> cls, T t) {
        try {
            return (T) getParcelThrowable(str, cls, t);
        } catch (MobPersistence.NoValidDataException unused) {
            return t;
        }
    }

    public <T extends Parcelable> T[] getParcelArray(String str, Class<T> cls, T[] tArr) {
        try {
            return (T[]) getParcelArrayThrowable(str, cls, tArr);
        } catch (MobPersistence.NoValidDataException unused) {
            return tArr;
        }
    }

    public <T extends Parcelable> T[] getParcelArrayThrowable(String str, final Class<T> cls, final T[] tArr) throws MobPersistence.NoValidDataException {
        if (this.f14052b != null) {
            try {
                T[] tArr2 = (T[]) ((Parcelable[]) this.f14052b.a((MobPersistence.e) new MobPersistence.e<T[]>(str) { // from class: com.mob.tools.utils.SharePrefrenceHelper.8
                    /* JADX WARN: Incorrect return type in method signature: (Ljava/lang/Object;)[TT; */
                    @Override // com.mob.tools.utils.MobPersistence.e
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public Parcelable[] a(Object obj) {
                        if (obj == null) {
                            return tArr;
                        }
                        HashMap[] mapArr = (HashMap[]) obj;
                        Parcelable[] parcelableArr = (Parcelable[]) Array.newInstance((Class<?>) cls, mapArr.length);
                        for (int i = 0; i < parcelableArr.length; i++) {
                            parcelableArr[i] = MobPersistence.b.a((HashMap<Byte, Object>) mapArr[i]).a((Parcelable) null);
                        }
                        return parcelableArr;
                    }
                }));
                return tArr2 != null ? tArr2 : tArr;
            } catch (MobPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        return tArr;
    }

    public <T extends Parcelable> List<T> getParcelList(String str, Class<T> cls, List<T> list) {
        try {
            return getParcelListThrowable(str, cls, list);
        } catch (MobPersistence.NoValidDataException unused) {
            return list;
        }
    }

    public <T extends Parcelable> List<T> getParcelListThrowable(String str, Class<T> cls, final List<T> list) throws MobPersistence.NoValidDataException {
        if (this.f14052b != null) {
            try {
                List<T> list2 = (List) this.f14052b.a((MobPersistence.e) new MobPersistence.e<List<T>>(str) { // from class: com.mob.tools.utils.SharePrefrenceHelper.6
                    @Override // com.mob.tools.utils.MobPersistence.e
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public List<T> a(Object obj) {
                        if (obj == null) {
                            return list;
                        }
                        List list3 = (List) obj;
                        ArrayList linkedList = (!(list3 instanceof ArrayList) && (list3 instanceof LinkedList)) ? new LinkedList() : new ArrayList();
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            linkedList.add(MobPersistence.b.a((HashMap<Byte, Object>) it.next()).a((Parcelable) null));
                        }
                        return linkedList;
                    }
                });
                return list2 != null ? list2 : list;
            } catch (MobPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        return list;
    }

    public <T extends Parcelable> Map<String, T> getParcelMap(String str, Class<T> cls, Map<String, T> map) {
        try {
            return getParcelMapThrowable(str, cls, map);
        } catch (MobPersistence.NoValidDataException unused) {
            return map;
        }
    }

    public <T extends Parcelable> Map<String, T> getParcelMapThrowable(String str, Class<T> cls, final Map<String, T> map) throws MobPersistence.NoValidDataException {
        if (this.f14052b != null) {
            try {
                Map<String, T> map2 = (Map) this.f14052b.a((MobPersistence.e) new MobPersistence.e<Map<String, T>>(str) { // from class: com.mob.tools.utils.SharePrefrenceHelper.4
                    @Override // com.mob.tools.utils.MobPersistence.e
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public Map<String, T> a(Object obj) {
                        if (obj == null) {
                            return map;
                        }
                        Map map3 = (Map) obj;
                        HashMap map4 = map3 instanceof HashMap ? new HashMap() : map3 instanceof Hashtable ? new Hashtable() : map3 instanceof TreeMap ? new TreeMap() : new HashMap();
                        for (Map.Entry entry : map3.entrySet()) {
                            map4.put(entry.getKey(), MobPersistence.b.a((HashMap<Byte, Object>) entry.getValue()).a((Parcelable) null));
                        }
                        return (Map<String, T>) map4;
                    }
                });
                return map2 != null ? map2 : map;
            } catch (MobPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        return map;
    }

    public <T> T getParcelThrowable(String str, Class<T> cls, final T t) throws MobPersistence.NoValidDataException {
        if (this.f14052b != null) {
            try {
                T t2 = (T) this.f14052b.a(new MobPersistence.e<T>(str) { // from class: com.mob.tools.utils.SharePrefrenceHelper.2
                    @Override // com.mob.tools.utils.MobPersistence.e
                    public T a(Object obj) {
                        return obj != null ? (T) MobPersistence.b.a((HashMap<Byte, Object>) obj).a((Parcelable) t) : (T) t;
                    }
                });
                return t2 != null ? t2 : t;
            } catch (MobPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        return t;
    }

    public String getString(String str, String str2) {
        try {
            return getStringThrowable(str, str2);
        } catch (MobPersistence.NoValidDataException unused) {
            return str2;
        }
    }

    public String getStringThrowable(String str, String str2) throws MobPersistence.NoValidDataException {
        if (this.f14052b != null) {
            try {
                String str3 = (String) this.f14052b.a(new MobPersistence.e(str));
                return TextUtils.isEmpty(str3) ? str2 : str3;
            } catch (MobPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        return str2;
    }

    public Object getThrowable(String str, final Object obj) throws MobPersistence.NoValidDataException {
        if (this.f14052b != null) {
            try {
                Object objA = this.f14052b.a(new MobPersistence.e<Object>(str) { // from class: com.mob.tools.utils.SharePrefrenceHelper.9
                    @Override // com.mob.tools.utils.MobPersistence.e
                    public Object a(Object obj2) {
                        if (obj2 == null) {
                            return obj;
                        }
                        if (!(obj2 instanceof String) || !SharePrefrenceHelper.this.b((String) obj2)) {
                            return obj2;
                        }
                        try {
                            return SharePrefrenceHelper.this.a(Base64.decode((String) obj2, 2));
                        } catch (Throwable th) {
                            MobLog.getInstance().d("Expected exc: " + th.getMessage(), new Object[0]);
                            return obj2;
                        }
                    }
                });
                if (objA == null) {
                    return obj;
                }
                if (!(objA instanceof String) || !b((String) objA)) {
                    return objA;
                }
                try {
                    return a(Base64.decode((String) objA, 2));
                } catch (Throwable th) {
                    MobLog.getInstance().d("Expected exc: " + th.getMessage(), new Object[0]);
                    return objA;
                }
            } catch (MobPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th2) {
                MobLog.getInstance().d(th2);
            }
        }
        return obj;
    }

    public void open(String str, int i) {
        open(str, i, null);
    }

    public void put(String str, Object obj, long j) {
        if (this.f14052b != null) {
            try {
                this.f14052b.a(new MobPersistence.j(str, obj, j));
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
    }

    public void putBoolean(String str, Boolean bool, long j) {
        if (this.f14052b == null || bool == null) {
            return;
        }
        try {
            this.f14052b.a(new MobPersistence.j(str, Byte.valueOf((byte) (bool.booleanValue() ? 1 : 0)), j));
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }

    public void putDouble(String str, Double d, long j) {
        if (this.f14052b == null || d == null) {
            return;
        }
        try {
            this.f14052b.a(new MobPersistence.j(str, d, j));
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }

    public void putInt(String str, Integer num, long j) {
        if (this.f14052b == null || num == null) {
            return;
        }
        try {
            this.f14052b.a(new MobPersistence.j(str, num, j));
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }

    public void putLong(String str, Long l, long j) {
        if (this.f14052b == null || l == null) {
            return;
        }
        try {
            this.f14052b.a(new MobPersistence.j(str, l, j));
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }

    public void putParcel(String str, Parcelable parcelable, long j) {
        if (this.f14052b != null) {
            try {
                this.f14052b.a(new MobPersistence.j(str, parcelable, j) { // from class: com.mob.tools.utils.SharePrefrenceHelper.1
                    @Override // com.mob.tools.utils.MobPersistence.j
                    public Object c() {
                        Object objB = b();
                        if (objB != null) {
                            return new MobPersistence.b((Parcelable) objB).b();
                        }
                        return null;
                    }
                });
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
    }

    public <T extends Parcelable> void putParcelArray(String str, T[] tArr, long j) {
        if (this.f14052b == null || tArr == null || tArr.length <= 0) {
            return;
        }
        try {
            this.f14052b.a(new MobPersistence.j(str, tArr, j) { // from class: com.mob.tools.utils.SharePrefrenceHelper.7
                @Override // com.mob.tools.utils.MobPersistence.j
                public Object c() {
                    Object objB = b();
                    if (objB == null) {
                        return null;
                    }
                    Parcelable[] parcelableArr = (Parcelable[]) objB;
                    int length = parcelableArr.length;
                    HashMap[] mapArr = new HashMap[length];
                    for (int i = 0; i < length; i++) {
                        mapArr[i] = new MobPersistence.b(parcelableArr[i]).b();
                    }
                    return mapArr;
                }
            });
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }

    public <T extends Parcelable> void putParcelList(String str, List<T> list, long j) {
        if (this.f14052b == null || list == null || list.isEmpty()) {
            return;
        }
        this.f14052b.a(new MobPersistence.j(str, list, j) { // from class: com.mob.tools.utils.SharePrefrenceHelper.5
            @Override // com.mob.tools.utils.MobPersistence.j
            public Object c() {
                Object objB = b();
                if (objB == null) {
                    return null;
                }
                List linkedList = (!(objB instanceof ArrayList) && (objB instanceof LinkedList)) ? new LinkedList() : new ArrayList();
                Iterator it = ((List) objB).iterator();
                while (it.hasNext()) {
                    linkedList.add(new MobPersistence.b((Parcelable) it.next()).b());
                }
                return linkedList;
            }
        });
    }

    public <T extends Parcelable> void putParcelMap(String str, Map<String, T> map, long j) {
        if (this.f14052b == null || map == null || map.isEmpty()) {
            return;
        }
        try {
            this.f14052b.a(new MobPersistence.j(str, map, j) { // from class: com.mob.tools.utils.SharePrefrenceHelper.3
                @Override // com.mob.tools.utils.MobPersistence.j
                public Object c() {
                    Object objB = b();
                    if (objB == null) {
                        return null;
                    }
                    Map map2 = objB instanceof HashMap ? new HashMap() : objB instanceof Hashtable ? new Hashtable() : objB instanceof TreeMap ? new TreeMap() : new HashMap();
                    for (Map.Entry entry : ((Map) objB).entrySet()) {
                        map2.put(entry.getKey(), new MobPersistence.b((Parcelable) entry.getValue()).b());
                    }
                    return map2;
                }
            });
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }

    public void putString(String str, String str2, long j) {
        if (this.f14052b != null) {
            try {
                this.f14052b.a(new MobPersistence.j(str, str2, j));
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
    }

    private static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static File f14068c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private File f14069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private HashMap<String, Object> f14070b = new HashMap<>();

        public a(Context context, String str) {
            if (context != null) {
                try {
                    File file = new File(a(context), str);
                    this.f14069a = file;
                    if (!file.getParentFile().exists()) {
                        this.f14069a.getParentFile().mkdirs();
                    }
                    if (!this.f14069a.exists()) {
                        this.f14069a.createNewFile();
                    }
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                    return;
                }
            }
            b();
        }

        private static synchronized File a(Context context) {
            if (f14068c == null) {
                f14068c = new File(context.getFilesDir(), SharePrefrenceHelper.SP_CACHE_FOLDER);
            }
            return f14068c;
        }

        private void b() {
            InputStreamReader inputStreamReader;
            BufferedReader bufferedReader;
            Throwable th;
            FileInputStream fileInputStream;
            synchronized (this.f14070b) {
                File file = this.f14069a;
                if (file != null && file.exists()) {
                    try {
                        fileInputStream = new FileInputStream(this.f14069a);
                        try {
                            inputStreamReader = new InputStreamReader(fileInputStream, "utf-8");
                            try {
                                bufferedReader = new BufferedReader(inputStreamReader);
                                try {
                                    StringBuilder sb = new StringBuilder();
                                    for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                                        if (sb.length() > 0) {
                                            sb.append("\n");
                                        }
                                        sb.append(line);
                                    }
                                    this.f14070b = HashonHelper.fromJson(sb.toString());
                                    v.a(bufferedReader, inputStreamReader, fileInputStream);
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        MobLog.getInstance().w(th);
                                        v.a(bufferedReader, inputStreamReader, fileInputStream);
                                    } catch (Throwable th3) {
                                        v.a(bufferedReader, inputStreamReader, fileInputStream);
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                bufferedReader = null;
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            bufferedReader = null;
                            th = th5;
                            inputStreamReader = null;
                        }
                    } catch (Throwable th6) {
                        inputStreamReader = null;
                        bufferedReader = null;
                        th = th6;
                        fileInputStream = null;
                    }
                }
            }
        }

        public static synchronized boolean a(Context context, String str) {
            return new File(a(context), str).exists();
        }

        public HashMap<String, Object> a() {
            HashMap<String, Object> map;
            synchronized (this.f14070b) {
                map = new HashMap<>();
                map.putAll(this.f14070b);
            }
            return map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object a(byte[] bArr) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        ObjectInputStream objectInputStream;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    Object object = objectInputStream.readObject();
                    v.a(objectInputStream, byteArrayInputStream);
                    return object;
                } catch (Throwable th2) {
                    th = th2;
                    v.a(objectInputStream, byteArrayInputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                objectInputStream = null;
            }
        } catch (Throwable th4) {
            byteArrayInputStream = null;
            th = th4;
            objectInputStream = null;
        }
    }

    public void open(String str, int i, String str2) {
        String str3 = str + HXBridgeUtil.UNDERLINE_STR + i;
        this.f14052b = new MobPersistence(this.f14051a, str3, str2);
        a(str3);
    }

    private void a(String str) {
        HashMap<String, Object> mapA;
        if (getBoolean("k_m_sp_cpt_dn") || !a.a(this.f14051a, str)) {
            return;
        }
        MobLog.getInstance().d("[MPF][" + str + "]Compat acquire", new Object[0]);
        a aVar = new a(this.f14051a, str);
        if (this.f14052b != null) {
            mapA = aVar.a();
            if (mapA != null && !mapA.isEmpty()) {
                putAll(mapA);
            }
            putBoolean("k_m_sp_cpt_dn", Boolean.TRUE);
        } else {
            mapA = null;
        }
        NLog mobLog = MobLog.getInstance();
        StringBuilder sb = new StringBuilder();
        sb.append("[MPF][");
        sb.append(str);
        sb.append("]Compat done, mv: ");
        sb.append(mapA != null ? Integer.valueOf(mapA.size()) : null);
        mobLog.d(sb.toString(), new Object[0]);
    }
}
