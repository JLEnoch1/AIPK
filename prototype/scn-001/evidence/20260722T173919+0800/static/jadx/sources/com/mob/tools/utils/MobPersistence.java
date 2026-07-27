package com.mob.tools.utils;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.text.TextUtils;
import com.mob.commons.a.l;
import com.mob.commons.o;
import com.mob.commons.p;
import com.mob.commons.v;
import com.mob.commons.z;
import com.mob.tools.MobLog;
import com.mob.tools.proguard.EverythingKeeper;
import com.netease.nimlib.sdk.SDKOptions;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes4.dex */
public class MobPersistence {
    private static final int h = Process.myPid();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f13988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f13989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, j> f13990c = new HashMap();
    private final ReentrantReadWriteLock d;
    private final ReentrantReadWriteLock.WriteLock e;
    private final ReentrantReadWriteLock.ReadLock f;
    private final f g;

    private static final class KVEntry<T> implements EverythingKeeper, Serializable {
        private static final long serialVersionUID = -1538971823189206429L;
        private String key;
        private T value;

        public KVEntry(String str, T t) {
            this.key = str;
            this.value = t;
        }

        public String getKey() {
            return this.key;
        }

        public T getValue() {
            return this.value;
        }

        public void setKey(String str) {
            this.key = str;
        }

        public void setValue(T t) {
            this.value = t;
        }
    }

    public static class NoValidDataException extends Exception {
        public NoValidDataException() {
            this(l.a("019>fheljgeeTeh+ejedjged+eje^jgfgelehYf$ed"));
        }

        public NoValidDataException(String str) {
            super(str);
        }
    }

    public static final class SerializableParcel<T extends Parcelable> implements EverythingKeeper, Serializable {
        private static final long serialVersionUID = -2769878423373647357L;
        private Class<T> clazz;
        private byte[] data;

        public SerializableParcel(Parcelable parcelable) {
            this.clazz = (Class<T>) parcelable.getClass();
            this.data = parcelable2Byte(parcelable);
        }

        private T byte2Parcelable(byte[] bArr, Class<T> cls, T t) {
            if (bArr != null && bArr.length != 0) {
                try {
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.unmarshall(bArr, 0, bArr.length);
                    parcelObtain.setDataPosition(0);
                    return (T) ((Parcelable.Creator) cls.getDeclaredField(l.a("007=fehkhjgegdhihk")).get(null)).createFromParcel(parcelObtain);
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                }
            }
            return t;
        }

        private byte[] parcelable2Byte(Parcelable parcelable) {
            if (parcelable == null) {
                return new byte[0];
            }
            Parcel parcelObtain = Parcel.obtain();
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        }

        private void setClazz(Class cls) {
            this.clazz = cls;
        }

        private void setData(byte[] bArr) {
            this.data = bArr;
        }

        public Class getClazz() {
            return this.clazz;
        }

        public byte[] getData() {
            return this.data;
        }

        public T getParcel(T t) {
            return (T) byte2Parcelable(this.data, this.clazz, t);
        }
    }

    private static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f13993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private T f13994b;

        public a(String str, T t) {
            this.f13993a = str;
            this.f13994b = t;
        }

        public HashMap<Byte, Object> b() {
            HashMap<Byte, Object> map = new HashMap<>();
            map.put((byte) 0, this.f13993a);
            map.put((byte) 1, this.f13994b);
            return map;
        }

        public T a() {
            return this.f13994b;
        }

        public static <T> a<T> a(HashMap<Byte, Object> map) {
            if (map != null) {
                return new a<>((String) map.get((byte) 0), map.get((byte) 1));
            }
            return null;
        }
    }

    public static final class b<T extends Parcelable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Class<T> f13995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f13996b;

        public b(Parcelable parcelable) {
            this.f13995a = (Class<T>) parcelable.getClass();
            this.f13996b = b(parcelable);
        }

        public Class a() {
            return this.f13995a;
        }

        public HashMap<Byte, Object> b() {
            HashMap<Byte, Object> map = new HashMap<>();
            map.put((byte) 0, this.f13995a);
            map.put((byte) 1, this.f13996b);
            return map;
        }

        public T a(T t) {
            return (T) a(this.f13996b, this.f13995a, t);
        }

        public static <T extends Parcelable> b<T> a(HashMap<Byte, Object> map) {
            if (map != null) {
                return new b<>((Class) map.get((byte) 0), (byte[]) map.get((byte) 1));
            }
            return null;
        }

        public b(Class<T> cls, byte[] bArr) {
            this.f13995a = cls;
            this.f13996b = bArr;
        }

        private byte[] b(Parcelable parcelable) {
            if (parcelable == null) {
                return new byte[0];
            }
            Parcel parcelObtain = Parcel.obtain();
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        }

        private T a(byte[] bArr, Class<T> cls, T t) {
            if (bArr != null && bArr.length != 0) {
                try {
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.unmarshall(bArr, 0, bArr.length);
                    parcelObtain.setDataPosition(0);
                    return (T) ((Parcelable.Creator) cls.getDeclaredField(l.a("0072fehkhjgegdhihk")).get(null)).createFromParcel(parcelObtain);
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                }
            }
            return t;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f13997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f13998b;

        private c(long j, Object obj) {
            this.f13997a = j;
            this.f13998b = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a() {
            long j = this.f13997a;
            return j != 0 && j <= System.currentTimeMillis();
        }
    }

    private class d implements Runnable {
        private d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList;
            Throwable th;
            try {
                try {
                    MobPersistence.this.e.lock();
                    ArrayList arrayList2 = null;
                    try {
                        if (!MobPersistence.this.f13990c.isEmpty()) {
                            arrayList = new ArrayList(MobPersistence.this.f13990c.values());
                            try {
                                MobPersistence.this.f13990c.clear();
                                if (!arrayList.isEmpty()) {
                                    MobPersistence.this.f13988a.b().lock();
                                }
                                arrayList2 = arrayList;
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    MobPersistence.b(th, MobPersistence.this.f13988a.j);
                                    try {
                                    } catch (Throwable th3) {
                                        MobPersistence.b(th3, MobPersistence.this.f13988a.j);
                                    }
                                    arrayList2 = arrayList;
                                } finally {
                                    try {
                                    } catch (Throwable th4) {
                                        MobPersistence.b(th4, MobPersistence.this.f13988a.j);
                                    }
                                }
                            }
                        }
                    } catch (Throwable th5) {
                        arrayList = null;
                        th = th5;
                    }
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        try {
                            List<j> listA = MobPersistence.this.f13988a.a(arrayList2);
                            if (!listA.isEmpty()) {
                                MobPersistence.this.e.lock();
                                try {
                                    for (j jVar : listA) {
                                        MobPersistence.this.f13990c.put(jVar.f14027a, jVar);
                                    }
                                    MobPersistence.this.e.unlock();
                                } finally {
                                    MobPersistence.this.e.unlock();
                                }
                            }
                            MobPersistence.this.f13988a.b().unlock();
                        } catch (Throwable th6) {
                            MobPersistence.this.f13988a.b().unlock();
                            throw th6;
                        }
                    }
                    MobPersistence.this.f13989b.schedule(this, SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL, TimeUnit.MILLISECONDS);
                } catch (Throwable th7) {
                    try {
                        MobPersistence.b(th7, MobPersistence.this.f13988a.j);
                        MobPersistence.this.f13989b.schedule(this, SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL, TimeUnit.MILLISECONDS);
                    } catch (Throwable th8) {
                        try {
                            MobPersistence.this.f13989b.schedule(this, SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL, TimeUnit.MILLISECONDS);
                        } catch (Throwable th9) {
                            MobPersistence.b(th9, MobPersistence.this.f13988a.j);
                        }
                        throw th8;
                    }
                }
            } catch (Throwable th10) {
                MobPersistence.b(th10, MobPersistence.this.f13988a.j);
            }
        }
    }

    public static class e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f14000a;

        public e(String str) {
            this.f14000a = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public T a(Object obj) {
            return obj;
        }

        public String a() {
            return this.f14000a;
        }
    }

    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private byte[] f14001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f14002b;

        private static Object b(byte[] bArr) throws Throwable {
            ByteArrayInputStream byteArrayInputStream;
            Throwable th;
            ObjectInputStream objectInputStream;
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

        private f(String str) {
            if (TextUtils.isEmpty(str)) {
                this.f14002b = false;
                return;
            }
            this.f14002b = true;
            try {
                this.f14001a = str.getBytes("utf-8");
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object a(byte[] bArr, Object obj) {
            try {
                return a(bArr);
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
                return obj;
            }
        }

        private Object a(byte[] bArr) throws Throwable {
            if (bArr == null || bArr.length == 0) {
                return null;
            }
            if (this.f14002b) {
                if (bArr.length % 16 == 0) {
                    try {
                        return b(Data.paddingDecode(this.f14001a, bArr));
                    } catch (Throwable unused) {
                        MobPersistence.d("decode fail ", "ENCIPER");
                        return b(bArr);
                    }
                }
                return b(bArr);
            }
            return b(bArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte[] a(Object obj) throws Throwable {
            ByteArrayOutputStream byteArrayOutputStream;
            if (obj == null) {
                return new byte[0];
            }
            ObjectOutputStream objectOutputStream = null;
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                    try {
                        objectOutputStream2.writeObject(obj);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        if (!this.f14002b) {
                            v.a(objectOutputStream2, byteArrayOutputStream);
                            return byteArray;
                        }
                        byte[] bArrAES128Encode = Data.AES128Encode(this.f14001a, byteArray);
                        v.a(objectOutputStream2, byteArrayOutputStream);
                        return bArrAES128Encode;
                    } catch (Throwable th) {
                        th = th;
                        objectOutputStream = objectOutputStream2;
                        v.a(objectOutputStream, byteArrayOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream = null;
            }
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f14003a;

        public g(byte[] bArr) {
            this.f14003a = bArr;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || g.class != obj.getClass()) {
                return false;
            }
            return Arrays.equals(this.f14003a, ((g) obj).f14003a);
        }

        public int hashCode() {
            return Arrays.hashCode(this.f14003a);
        }
    }

    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f14004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile LinkedHashMap<g, c> f14005b;

        private h(int i) {
            this.f14004a = i;
            this.f14005b = new LinkedHashMap<g, c>(i, 0.75f, true) { // from class: com.mob.tools.utils.MobPersistence.h.1
                @Override // java.util.LinkedHashMap
                protected boolean removeEldestEntry(Map.Entry<g, c> entry) {
                    return size() > h.this.f14004a;
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(g gVar) {
            this.f14005b.remove(gVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public c a(g gVar) {
            return this.f14005b.get(gVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(g gVar, c cVar) {
            this.f14005b.put(gVar, cVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            this.f14005b.clear();
        }
    }

    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ReentrantReadWriteLock f14007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ReentrantReadWriteLock.WriteLock f14008b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ReentrantReadWriteLock.ReadLock f14009c;
        private File d;
        private volatile RandomAccessFile e;
        private volatile long f;
        private volatile LinkedList<a> g;
        private volatile HashMap<g, a> h;
        private final Context i;
        private final String j;
        private final File k;
        private final f l;
        private final h m;

        private static class a implements Comparable<a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f14024a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private byte f14025b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private byte[] f14026c;
            private long d;
            private long e;
            private long f;
            private long g;

            public a(int i) {
                this.f14024a = i;
                this.g = (((long) i) * 41) + 1024;
            }

            public boolean e() {
                return d() != 0 && d() <= System.currentTimeMillis();
            }

            public void f() {
                this.f14025b = (byte) 1;
                this.f14026c = null;
                this.f = -1L;
                this.d = 0L;
                this.e = 0L;
            }

            public long b() {
                return this.d;
            }

            public long c() {
                return this.e;
            }

            public long d() {
                return this.f;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void b(long j) {
                this.e = j;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void c(long j) {
                this.f = j;
            }

            public long a() {
                return this.g;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a(byte b2) {
                this.f14025b = b2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a(byte[] bArr) {
                this.f14026c = bArr;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a(long j) {
                this.d = j;
            }

            public void a(byte b2, byte[] bArr, long j, long j2) {
                this.f14025b = b2;
                this.f14026c = bArr;
                this.e = j;
                this.f = j2;
            }

            @Override // java.lang.Comparable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compareTo(a aVar) {
                return Long.compare(b(), aVar.b());
            }
        }

        public i(Context context, String str, f fVar) {
            ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
            this.f14007a = reentrantReadWriteLock;
            this.f14008b = reentrantReadWriteLock.writeLock();
            this.f14009c = reentrantReadWriteLock.readLock();
            this.i = context;
            this.j = str;
            this.k = p.a(p.h + str);
            this.l = fVar;
            this.m = new h(60);
            f();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k() throws Throwable {
            if (new Random().nextInt(10) < 1) {
                g();
            }
            this.f = System.currentTimeMillis();
            this.e.seek(0L);
            this.e.writeLong(this.f);
        }

        private long l() throws Throwable {
            this.e.seek(0L);
            return this.e.readLong();
        }

        private long d(long j) throws Throwable {
            try {
                this.e.seek(j + 33);
                return this.e.readLong();
            } catch (Throwable th) {
                MobPersistence.b(th, a());
                return 0L;
            }
        }

        private void f() {
            this.f14008b.lock();
            try {
                p.a(this.k.getAbsolutePath(), true, 1500L, 50L, new o() { // from class: com.mob.tools.utils.MobPersistence.i.1
                    @Override // com.mob.commons.o
                    public boolean a(FileLocker fileLocker) {
                        try {
                            if (i.this.i == null) {
                                return false;
                            }
                            i.this.d = new File(MobPersistence.a(i.this.i), i.this.j);
                            if (!i.this.d.getParentFile().exists()) {
                                i.this.d.getParentFile().mkdirs();
                            }
                            if (i.this.d.exists() && i.this.d.length() < 43008) {
                                MobPersistence.c("Del dirty, size: " + i.this.d.length() + ", min: 43008", i.this.j);
                                i.this.d.delete();
                            }
                            if (!i.this.d.exists()) {
                                i.this.d.createNewFile();
                                i.this.e = new RandomAccessFile(i.this.d, l.a("002?ekgh"));
                                i.this.b(1024);
                                return false;
                            }
                            i.this.e = new RandomAccessFile(i.this.d, l.a("002'ekgh"));
                            i.this.i();
                            MobPersistence.d("ava sz " + i.this.g.size() + " useds " + i.this.h.size(), i.this.j);
                            return false;
                        } catch (Throwable th) {
                            MobPersistence.b(th, i.this.j);
                            return false;
                        }
                    }
                });
            } finally {
                this.f14008b.unlock();
            }
        }

        private void g() throws Throwable {
            long jC;
            MobPersistence.d(" [trim] try ", this.j);
            long size = (((long) (this.h.size() + this.g.size())) * 41) + 1024;
            long length = this.e.length();
            double dC = 0.0d;
            while (this.h.values().iterator().hasNext()) {
                dC += r4.next().c();
            }
            long j = length - size;
            if (dC / j <= 0.5d) {
                long j2 = size;
                for (a aVar : h()) {
                    if (aVar.e()) {
                        e(aVar);
                    } else {
                        if (aVar.b() == j2) {
                            jC = aVar.c();
                        } else if (aVar.b() > j2) {
                            a(aVar, j2);
                            jC = aVar.c();
                        }
                        j2 += jC;
                    }
                }
                this.e.setLength(j2);
                MobPersistence.d(" [trim] real over  before dataBlockSize " + j + " cur " + (j2 - size), this.j);
            }
        }

        private ArrayList<a> h() {
            ArrayList<a> arrayList = new ArrayList<>(this.h.values());
            Collections.sort(arrayList);
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean i() throws Throwable {
            boolean[] zArr = {false};
            long jL = l();
            if (jL != this.f) {
                this.f14008b.lock();
                try {
                    this.m.a();
                    this.f = jL;
                    this.g = new LinkedList<>();
                    this.h = new HashMap<>();
                    int iC = c();
                    for (int i = 0; i < iC; i++) {
                        a aVar = new a(i);
                        if (b(aVar) == 1) {
                            this.g.add(aVar);
                        } else {
                            a(aVar);
                            this.h.put(new g(aVar.f14026c), aVar);
                        }
                    }
                    MobPersistence.d("update lstt " + this.f + " a " + this.g.size() + " u " + this.h.size(), this.j);
                    zArr[0] = true;
                } finally {
                    this.f14008b.unlock();
                }
            }
            return zArr[0];
        }

        private void j() throws Throwable {
            int iC = c();
            int i = iC + 1024;
            MobPersistence.d("[exp] old " + iC + " new " + i, this.j);
            long j = (((long) i) * 41) + 1024;
            if ((((long) (this.h.size() + this.g.size())) * 41) + 1024 < j) {
                for (a aVar : h()) {
                    if (aVar.b() >= j) {
                        break;
                    }
                    long jB = aVar.b() + aVar.c();
                    if (aVar.e()) {
                        e(aVar);
                    } else {
                        a(aVar, this.e.length());
                    }
                    if (jB >= j) {
                        break;
                    }
                }
            }
            this.e.seek(j);
            for (int i2 = iC - 1; i2 < i; i2++) {
                a aVar2 = new a(i2);
                this.g.add(aVar2);
                a(aVar2.g, (byte) 1);
            }
            MobPersistence.d("[exp] ovr", this.j);
            a(i);
        }

        public List<byte[]> e() {
            this.f14008b.lock();
            final ArrayList arrayList = new ArrayList();
            try {
                p.a(this.k.getAbsolutePath(), true, 1500L, 50L, new o() { // from class: com.mob.tools.utils.MobPersistence.i.5
                    @Override // com.mob.commons.o
                    public boolean a(FileLocker fileLocker) {
                        try {
                            i.this.i();
                            if (i.this.h == null) {
                                return false;
                            }
                            Iterator it = i.this.h.values().iterator();
                            while (it.hasNext()) {
                                arrayList.add(i.this.f((a) it.next()));
                            }
                            return false;
                        } catch (Throwable th) {
                            MobPersistence.b(th, i.this.a());
                            return false;
                        }
                    }
                });
                return arrayList;
            } finally {
                this.f14008b.unlock();
            }
        }

        private long c(long j) throws Throwable {
            try {
                this.e.seek(j + 25);
                return this.e.readLong();
            } catch (Throwable th) {
                MobPersistence.b(th, a());
                return -1L;
            }
        }

        public ReentrantReadWriteLock.WriteLock b() {
            return this.f14008b;
        }

        private long b(long j) throws Throwable {
            try {
                this.e.seek(j + 17);
                return this.e.readLong();
            } catch (Throwable th) {
                MobPersistence.b(th, a());
                return -1L;
            }
        }

        public boolean d() {
            this.f14008b.lock();
            final boolean[] zArr = new boolean[1];
            try {
                p.a(this.k.getAbsolutePath(), true, 1500L, 50L, new o() { // from class: com.mob.tools.utils.MobPersistence.i.3
                    @Override // com.mob.commons.o
                    public boolean a(FileLocker fileLocker) {
                        try {
                            for (a aVar : i.this.h.values()) {
                                i.this.e.seek(aVar.a());
                                i.this.e.writeByte(1);
                                aVar.f();
                            }
                            i.this.g.addAll(i.this.h.values());
                            i.this.h.clear();
                            i.this.e.setLength((((long) i.this.g.size()) * 41) + 1024);
                            zArr[0] = true;
                            i.this.k();
                            MobPersistence.d("Clear done, new size: ", i.this.j);
                        } catch (Throwable th) {
                            MobPersistence.b(th, i.this.j);
                        }
                        return false;
                    }
                });
                this.f14008b.unlock();
                return zArr[0];
            } catch (Throwable th) {
                this.f14008b.unlock();
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte[] f(a aVar) throws Throwable {
            this.e.seek(aVar.b());
            byte[] bArr = new byte[(int) aVar.e];
            this.e.readFully(bArr);
            return bArr;
        }

        public int c() {
            try {
                this.e.seek(8L);
                return this.e.readInt();
            } catch (Throwable th) {
                MobPersistence.b(th, this.j);
                return 0;
            }
        }

        private void e(a aVar) throws Throwable {
            this.h.remove(new g(aVar.f14026c));
            this.e.seek(aVar.a());
            this.e.writeByte(1);
            this.g.add(aVar);
            aVar.f();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(int i) throws Throwable {
            this.g = new LinkedList<>();
            this.h = new HashMap<>();
            a(0, i);
            a(i);
            this.f = System.currentTimeMillis();
            this.e.seek(0L);
            this.e.writeLong(this.f);
            MobPersistence.d("new a " + this.g.size() + " u " + this.h.size(), this.j);
        }

        private void c(int i) {
            if (i >= 0) {
                int iC = c();
                if (i >= iC) {
                    throw new IndexOutOfBoundsException(b(i, iC));
                }
            } else {
                throw new IllegalArgumentException("index : " + i);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(a aVar) throws Throwable {
            this.f14008b.lock();
            try {
                e(aVar);
                k();
            } finally {
                this.f14008b.unlock();
            }
        }

        public String a() {
            return this.j;
        }

        public void a(a aVar) {
            try {
                c(aVar.f14024a);
                this.e.seek(aVar.a());
                aVar.a(this.e.readByte());
                aVar.a(a(aVar.g));
                aVar.a(b(aVar.g));
                aVar.b(c(aVar.g));
                aVar.c(d(aVar.g));
            } catch (Throwable th) {
                MobPersistence.b(th, this.j);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean c(a aVar) {
            try {
                byte[] bArr = new byte[41];
                bArr[0] = 0;
                System.arraycopy(aVar.f14026c, 0, bArr, 1, 16);
                a(aVar.d, bArr, 17);
                a(aVar.e, bArr, 25);
                a(aVar.f, bArr, 33);
                this.e.seek(aVar.g);
                this.e.write(bArr);
                return true;
            } catch (Throwable th) {
                MobPersistence.b(th, this.j);
                return false;
            }
        }

        public byte b(a aVar) throws Throwable {
            try {
                this.e.seek(aVar.g);
                return this.e.readByte();
            } catch (Throwable th) {
                MobPersistence.b(th, this.j);
                return (byte) 0;
            }
        }

        private byte[] a(long j) throws Throwable {
            byte[] bArr = new byte[16];
            this.e.seek(j + 1);
            this.e.read(bArr, 0, 16);
            return bArr;
        }

        private String b(int i, int i2) {
            return "Index: " + i + ", Size: " + i2;
        }

        private void a(a aVar, long j) throws Throwable {
            byte[] bArr = new byte[(int) aVar.e];
            this.e.seek(aVar.d);
            this.e.readFully(bArr);
            this.e.seek(j);
            this.e.write(bArr);
            this.e.seek(aVar.g + 17);
            this.e.writeLong(j);
            aVar.a(j);
            this.h.put(new g(aVar.f14026c), aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean b(g gVar) {
            try {
                i();
                a aVar = this.h.get(gVar);
                if (aVar != null) {
                    d(aVar);
                }
                this.m.b(gVar);
                return true;
            } catch (Throwable th) {
                MobPersistence.b(th, a());
                return false;
            }
        }

        public void a(int i) {
            if (i > 0) {
                try {
                    this.e.seek(8L);
                    this.e.writeInt(i);
                    return;
                } catch (Throwable th) {
                    try {
                        MobPersistence.b(th, this.j);
                        return;
                    } catch (Throwable th2) {
                        MobPersistence.b(th2, this.j);
                        return;
                    }
                }
            }
            throw new IllegalArgumentException("indexNum : " + i);
        }

        private void a(int i, int i2) {
            while (i < i2) {
                a aVar = new a(i);
                this.g.add(aVar);
                a(aVar.g, (byte) 1);
                i++;
            }
        }

        public void a(long j, byte b2) {
            try {
                this.e.seek(j);
                this.e.writeByte(b2);
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(a aVar, j jVar) throws Throwable {
            FileOutputStream fileOutputStream;
            byte[] bArrA = this.l.a(new a(jVar.a(), jVar.c()).b());
            long length = this.e.length();
            BufferedOutputStream bufferedOutputStream = null;
            try {
                fileOutputStream = new FileOutputStream(this.e.getFD());
                try {
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(fileOutputStream);
                    try {
                        this.e.seek(length);
                        bufferedOutputStream2.write(bArrA);
                        bufferedOutputStream2.flush();
                        v.a(bufferedOutputStream2, fileOutputStream);
                        aVar.a((byte) 0, jVar.d, bArrA.length, jVar.f14029c);
                        aVar.d = length;
                        c(aVar);
                    } catch (Throwable th) {
                        th = th;
                        bufferedOutputStream = bufferedOutputStream2;
                        v.a(bufferedOutputStream, fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a a(g gVar) throws Throwable {
            a aVar = this.h.get(gVar);
            if (aVar != null) {
                return aVar;
            }
            if (this.g.isEmpty()) {
                j();
            }
            a aVarRemoveFirst = this.g.removeFirst();
            aVarRemoveFirst.a((byte) 0);
            this.h.put(gVar, aVarRemoveFirst);
            return aVarRemoveFirst;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public List<j> a(final List<j> list) {
            this.f14008b.lock();
            final ArrayList arrayList = new ArrayList();
            try {
                p.a(this.k.getAbsolutePath(), true, 2000L, 50L, new o() { // from class: com.mob.tools.utils.MobPersistence.i.2
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v24, types: [java.io.Closeable[]] */
                    /* JADX WARN: Type inference failed for: r10v0, types: [com.mob.tools.utils.MobPersistence$1] */
                    /* JADX WARN: Type inference failed for: r10v1 */
                    /* JADX WARN: Type inference failed for: r10v2 */
                    /* JADX WARN: Type inference failed for: r10v8 */
                    /* JADX WARN: Type inference failed for: r2v18, types: [java.io.Closeable[]] */
                    @Override // com.mob.commons.o
                    public boolean a(FileLocker fileLocker) {
                        long j;
                        ?? r10;
                        FileOutputStream fileOutputStream;
                        boolean z;
                        try {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            i.this.i();
                            if (list.size() > 1) {
                                LinkedList<a> linkedList = new LinkedList();
                                int size = list.size();
                                byte[][] bArr = new byte[size][];
                                int size2 = list.size();
                                int i = 0;
                                while (true) {
                                    r10 = 0;
                                    r10 = 0;
                                    if (i >= size2) {
                                        break;
                                    }
                                    j jVar = (j) list.get(i);
                                    g gVar = new g(jVar.d);
                                    byte[] bArrA = i.this.l.a(new a(jVar.a(), jVar.c()).b());
                                    a aVarA = i.this.a(gVar);
                                    aVarA.a((byte) 0, jVar.d, bArrA.length, jVar.f14029c);
                                    i.this.m.a(new g(jVar.f()), new c(jVar.f14029c, jVar.f14028b));
                                    linkedList.add(aVarA);
                                    bArr[i] = bArrA;
                                    i++;
                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                }
                                j = jCurrentTimeMillis;
                                long length = i.this.e.length();
                                try {
                                    fileOutputStream = new FileOutputStream(i.this.e.getFD());
                                    try {
                                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                                        try {
                                            i.this.e.seek(i.this.e.length());
                                            for (int i2 = 0; i2 < size; i2++) {
                                                byte[] bArr2 = bArr[i2];
                                                bufferedOutputStream.write(bArr2, 0, bArr2.length);
                                            }
                                            bufferedOutputStream.flush();
                                            v.a(bufferedOutputStream, fileOutputStream);
                                            z = true;
                                        } catch (Throwable th) {
                                            th = th;
                                            r10 = bufferedOutputStream;
                                            try {
                                                MobPersistence.b(th, i.this.j);
                                                MobPersistence.c("sta err sz " + list.size(), i.this.j);
                                                for (a aVar : linkedList) {
                                                    if (aVar.f14025b == 0) {
                                                        i.this.d(aVar);
                                                    }
                                                }
                                                arrayList.addAll(list);
                                                v.a((Closeable[]) new Closeable[]{r10, fileOutputStream});
                                                z = false;
                                            } catch (Throwable th2) {
                                                v.a((Closeable[]) new Closeable[]{r10, fileOutputStream});
                                                throw th2;
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    fileOutputStream = null;
                                }
                                if (z) {
                                    for (int i3 = 0; i3 < size2; i3++) {
                                        a aVar2 = (a) linkedList.get(i3);
                                        aVar2.d = length;
                                        if (i.this.c(aVar2)) {
                                            length += (long) bArr[i3].length;
                                        } else {
                                            i.this.d(aVar2);
                                            arrayList.add(list.get(i3));
                                        }
                                    }
                                }
                                linkedList.clear();
                            } else {
                                j = jCurrentTimeMillis;
                                j jVar2 = (j) list.get(0);
                                a aVarA2 = i.this.a(new g(jVar2.d));
                                try {
                                    i.this.a(aVarA2, jVar2);
                                } catch (Throwable th5) {
                                    MobPersistence.d("set fail " + th5, i.this.j);
                                    i.this.d(aVarA2);
                                    arrayList.add(jVar2);
                                }
                            }
                            i.this.k();
                            MobPersistence.d(" all cost " + (System.currentTimeMillis() - j) + " size " + list.size(), i.this.j);
                            return false;
                        } catch (Throwable th6) {
                            MobPersistence.b(th6, i.this.j);
                            return false;
                        }
                    }
                });
                return arrayList;
            } finally {
                this.f14008b.unlock();
            }
        }

        private void a(long j, byte[] bArr, int i) {
            for (int i2 = i + 7; i2 >= i; i2--) {
                bArr[i2] = (byte) (255 & j);
                j >>= 8;
            }
        }

        public <T> T a(final g gVar, e<T> eVar) throws Throwable {
            a aVarA;
            final byte[][] bArr = new byte[1][];
            final long[] jArr = new long[1];
            final int[] iArr = new int[1];
            final Object[] objArr = new Object[1];
            this.f14008b.lock();
            try {
                p.a(this.k.getAbsolutePath(), true, 1500L, 50L, new o() { // from class: com.mob.tools.utils.MobPersistence.i.4
                    @Override // com.mob.commons.o
                    public boolean a(FileLocker fileLocker) {
                        c cVarA;
                        try {
                            if (!i.this.i() && (cVarA = i.this.m.a(gVar)) != null && cVarA.f13998b != null) {
                                if (cVarA.a()) {
                                    i.this.a(gVar, false);
                                    iArr[0] = 2;
                                } else {
                                    iArr[0] = 4;
                                    objArr[0] = cVarA.f13998b;
                                }
                            }
                            a aVar = (a) i.this.h.get(gVar);
                            if (aVar == null) {
                                iArr[0] = 1;
                            } else if (aVar.e()) {
                                i.this.d(aVar);
                                iArr[0] = 2;
                            } else {
                                jArr[0] = aVar.f;
                                bArr[0] = i.this.f(aVar);
                                iArr[0] = 3;
                            }
                        } catch (Throwable th) {
                            MobPersistence.b(th, i.this.j);
                        }
                        return false;
                    }
                });
                this.f14008b.unlock();
                int i = iArr[0];
                if (i == 4) {
                    return (T) objArr[0];
                }
                if (i == 3) {
                    Object objA = this.l.a(bArr[0], (Object) null);
                    if (objA instanceof KVEntry) {
                        KVEntry kVEntry = (KVEntry) objA;
                        aVarA = new a(kVEntry.getKey(), kVEntry.getValue());
                    } else {
                        aVarA = a.a((HashMap<Byte, Object>) objA);
                    }
                    if (aVarA != null) {
                        T tA = eVar.a(aVarA.a());
                        this.m.a(gVar, new c(Long.valueOf(jArr[0]).longValue(), tA));
                        return tA;
                    }
                    throw new NoValidDataException();
                }
                throw new NoValidDataException();
            } catch (Throwable th) {
                this.f14008b.unlock();
                throw th;
            }
        }

        public boolean a(final g gVar, boolean z) {
            this.f14008b.lock();
            final boolean[] zArr = new boolean[1];
            try {
                if (z) {
                    p.a(this.k.getAbsolutePath(), true, 1500L, 50L, new o() { // from class: com.mob.tools.utils.MobPersistence.i.6
                        @Override // com.mob.commons.o
                        public boolean a(FileLocker fileLocker) {
                            zArr[0] = i.this.b(gVar);
                            return false;
                        }
                    });
                } else {
                    zArr[0] = b(gVar);
                }
                this.f14008b.unlock();
                return zArr[0];
            } catch (Throwable th) {
                this.f14008b.unlock();
                throw th;
            }
        }
    }

    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f14027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f14028b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f14029c;
        private byte[] d;

        public j(String str, Object obj, long j) {
            this.f14027a = str;
            this.f14028b = obj;
            this.f14029c = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte[] f() {
            return this.d;
        }

        public Object b() {
            return this.f14028b;
        }

        public Object c() {
            return this.f14028b;
        }

        public long d() {
            return this.f14029c;
        }

        public boolean e() {
            return d() != 0 && d() <= System.currentTimeMillis();
        }

        public String a() {
            return this.f14027a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(byte[] bArr) {
            this.d = bArr;
        }
    }

    public MobPersistence(Context context, final String str, String str2) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.d = reentrantReadWriteLock;
        this.e = reentrantReadWriteLock.writeLock();
        this.f = reentrantReadWriteLock.readLock();
        f fVar = new f(str2);
        this.g = fVar;
        this.f13988a = new i(context, str, fVar);
        if (str != null && str.startsWith(".") && str.length() > 1) {
            str = str.substring(1);
        }
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.mob.tools.utils.MobPersistence.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, z.f13534b + "MP-" + str);
            }
        });
        this.f13989b = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.schedule(new d(), SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(String str, String str2) {
        a(str, true, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(String str, String str2) {
        a(str, false, str2);
    }

    public HashMap<String, Object> b() {
        a aVarA;
        Object objA;
        Map map;
        List arrayList;
        HashMap map2 = new HashMap();
        this.f.lock();
        try {
            if (!this.f13990c.isEmpty()) {
                Iterator<Map.Entry<String, j>> it = this.f13990c.entrySet().iterator();
                while (it.hasNext()) {
                    j value = it.next().getValue();
                    if (!value.e()) {
                        map2.put(value.a(), value.b());
                    }
                }
            }
        } finally {
            try {
            } finally {
            }
        }
        HashMap<String, Object> map3 = new HashMap<>();
        HashMap map4 = new HashMap();
        List<byte[]> listE = this.f13988a.e();
        if (listE.size() > 0) {
            Iterator<byte[]> it2 = listE.iterator();
            while (it2.hasNext()) {
                Object objA2 = this.g.a(it2.next(), (Object) null);
                if (objA2 instanceof KVEntry) {
                    KVEntry kVEntry = (KVEntry) objA2;
                    aVarA = new a(kVEntry.getKey(), kVEntry.getValue());
                } else {
                    aVarA = a.a((HashMap<Byte, Object>) objA2);
                }
                Object objA3 = aVarA.a();
                if (objA3 != null) {
                    try {
                        objA = ((b) objA3).a((Parcelable) null);
                    } catch (Throwable unused) {
                        objA = null;
                    }
                } else {
                    objA = null;
                }
                if (objA3 != null && objA == null) {
                    try {
                        b[] bVarArr = (b[]) objA3;
                        if (bVarArr.length > 0) {
                            Parcelable[] parcelableArr = (Parcelable[]) Array.newInstance((Class<?>) bVarArr[0].a(), bVarArr.length);
                            for (int i2 = 0; i2 < parcelableArr.length; i2++) {
                                parcelableArr[i2] = bVarArr[i2].a((Parcelable) null);
                            }
                            objA = parcelableArr;
                        }
                    } catch (Throwable unused2) {
                    }
                }
                if (objA3 != null && objA == null) {
                    try {
                        List list = (List) objA3;
                        if (!list.isEmpty()) {
                            if (!(list instanceof ArrayList) && (list instanceof LinkedList)) {
                                arrayList = new LinkedList();
                            } else {
                                arrayList = new ArrayList();
                            }
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                arrayList.add(((b) it3.next()).a((Parcelable) null));
                            }
                            objA = arrayList;
                        }
                    } catch (Throwable unused3) {
                    }
                }
                if (objA3 != null && objA == null) {
                    try {
                        Map map5 = (Map) objA3;
                        if (!map5.isEmpty()) {
                            if (map5 instanceof HashMap) {
                                map = new HashMap();
                            } else if (map5 instanceof Hashtable) {
                                map = new Hashtable();
                            } else if (map5 instanceof TreeMap) {
                                map = new TreeMap();
                            } else {
                                map = new HashMap();
                            }
                            for (Map.Entry entry : map5.entrySet()) {
                                map.put(entry.getKey(), ((b) entry.getValue()).a((Parcelable) null));
                            }
                            objA = map;
                        }
                    } catch (Throwable unused4) {
                    }
                }
                if (objA != null) {
                    objA3 = objA;
                }
                map4.put(aVarA.f13993a, objA3);
            }
        }
        map3.putAll(map4);
        map3.putAll(map2);
        d("GetA done: " + map3.size(), this.f13988a.j);
        return map3;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized boolean a(android.content.Context r4, java.lang.String r5) {
        /*
            java.lang.Class<com.mob.tools.utils.MobPersistence> r0 = com.mob.tools.utils.MobPersistence.class
            monitor-enter(r0)
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L21
            java.io.File r4 = a(r4)     // Catch: java.lang.Throwable -> L21
            r1.<init>(r4, r5)     // Catch: java.lang.Throwable -> L21
            boolean r4 = r1.exists()     // Catch: java.lang.Throwable -> L21
            if (r4 == 0) goto L1e
            long r4 = r1.length()     // Catch: java.lang.Throwable -> L21
            r1 = 0
            int r3 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r3 <= 0) goto L1e
            r4 = 1
            goto L1f
        L1e:
            r4 = 0
        L1f:
            monitor-exit(r0)
            return r4
        L21:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mob.tools.utils.MobPersistence.a(android.content.Context, java.lang.String):boolean");
    }

    public static synchronized File a(Context context) {
        return new File(context.getFilesDir(), l.a("0077idelgghmQg)ekgj"));
    }

    public void a(j jVar) {
        if (jVar != null) {
            String strA = jVar.a();
            long jD = jVar.d();
            if (!TextUtils.isEmpty(strA) && jD >= 0) {
                jVar.a(Data.rawMD5(strA));
                this.e.lock();
                try {
                    this.f13990c.put(strA, jVar);
                } finally {
                    try {
                    } finally {
                    }
                }
                return;
            }
            throw new IllegalArgumentException("Key: " + strA + ", expAt: " + jD);
        }
        throw new IllegalArgumentException("dataEntry is null");
    }

    public boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            byte[] bArrRawMD5 = Data.rawMD5(str);
            boolean[] zArr = {false};
            String[] strArr = {"f"};
            this.e.lock();
            try {
                if (!this.f13990c.isEmpty() && this.f13990c.containsKey(str)) {
                    this.f13990c.remove(str);
                    zArr[0] = true;
                    strArr[0] = "m";
                }
            } finally {
                try {
                } finally {
                }
            }
            zArr[0] = this.f13988a.a(new g(bArrRawMD5), true);
            d("rmv: " + str + ", from: " + strArr[0] + ", succ is " + zArr[0], this.f13988a.j);
            return zArr[0];
        }
        throw new IllegalArgumentException("Key: " + str);
    }

    public boolean a() {
        d("cln", this.f13988a.j);
        this.e.lock();
        try {
            if (!this.f13990c.isEmpty()) {
                this.f13990c.clear();
            }
        } finally {
            try {
            } finally {
            }
        }
        return this.f13988a.d();
    }

    public <T> T a(e<T> eVar) throws NoValidDataException {
        if (eVar != null) {
            String strA = eVar.a();
            if (!TextUtils.isEmpty(strA)) {
                this.f.lock();
                try {
                    try {
                        if (!this.f13990c.isEmpty() && this.f13990c.containsKey(strA)) {
                            j jVar = this.f13990c.get(strA);
                            if (!jVar.e()) {
                                return (T) jVar.b();
                            }
                            this.f13990c.remove(strA);
                            d("Get done, exp-m: " + strA, this.f13988a.j);
                            throw new NoValidDataException();
                        }
                    } finally {
                        this.f.unlock();
                    }
                } catch (NoValidDataException e2) {
                    throw e2;
                } catch (Throwable th) {
                    b(th, this.f13988a.j);
                }
                return (T) this.f13988a.a(new g(Data.rawMD5(strA)), eVar);
            }
            throw new IllegalArgumentException("Key: " + strA);
        }
        throw new IllegalArgumentException("deserializer is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Throwable th, String str) {
        a(th, true, str);
    }

    private static void a(Throwable th, boolean z, String str) {
        if (z) {
            String str2 = "[MPF][" + h + "]";
            if (str != null) {
                str2 = str2 + "[" + str + "]";
            }
            MobLog.getInstance().d(th, str2, new Object[0]);
        }
    }

    private static void a(String str, boolean z, String str2) {
        if (z) {
            String str3 = "[MPF][" + h + "]";
            if (str2 != null) {
                str3 = str3 + "[" + str2 + "]";
            }
            MobLog.getInstance().d(str3 + str, new Object[0]);
        }
    }
}
