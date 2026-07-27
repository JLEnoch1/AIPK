package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class cg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile cg f19333a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f316a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private cf f317a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final HashMap<String, ce> f319a = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ThreadPoolExecutor f320a = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final ArrayList<a> f318a = new ArrayList<>();

    public static abstract class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private a f322a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f323a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private WeakReference<Context> f324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected String f19335b;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        protected ce f321a = null;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private Random f325a = new Random();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19334a = 0;

        public a(String str) {
            this.f323a = str;
        }

        public SQLiteDatabase a() {
            return this.f321a.getWritableDatabase();
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public Object mo294a() {
            return null;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m295a() {
            return this.f323a;
        }

        void a(Context context) {
            a aVar = this.f322a;
            if (aVar != null) {
                aVar.a(context, mo294a());
            }
            b(context);
        }

        public abstract void a(Context context, SQLiteDatabase sQLiteDatabase);

        public void a(Context context, Object obj) {
            cg.a(context).a(this);
        }

        void a(ce ceVar, Context context) {
            this.f321a = ceVar;
            this.f19335b = ceVar.a();
            this.f324a = new WeakReference<>(context);
        }

        public void a(a aVar) {
            this.f322a = aVar;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m296a() {
            return this.f321a == null || TextUtils.isEmpty(this.f19335b) || this.f324a == null;
        }

        public void b(Context context) {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context;
            WeakReference<Context> weakReference = this.f324a;
            if (weakReference == null || (context = weakReference.get()) == null || context.getFilesDir() == null || this.f321a == null || TextUtils.isEmpty(this.f323a)) {
                return;
            }
            File file = new File(this.f323a);
            v.a(context, new File(file.getParentFile(), bl.b(file.getAbsolutePath())), new ci(this, context));
        }
    }

    public static abstract class b<T> extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19336a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f326a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private List<String> f327a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String[] f328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<T> f19337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f19338c;
        private String d;
        private String e;

        public b(String str, List<String> list, String str2, String[] strArr, String str3, String str4, String str5, int i) {
            super(str);
            this.f19337b = new ArrayList();
            this.f327a = list;
            this.f326a = str2;
            this.f328a = strArr;
            this.f19338c = str3;
            this.d = str4;
            this.e = str5;
            this.f19336a = i;
        }

        @Override // com.xiaomi.push.cg.a
        public SQLiteDatabase a() {
            return ((a) this).f321a.getReadableDatabase();
        }

        public abstract T a(Context context, Cursor cursor);

        @Override // com.xiaomi.push.cg.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            String[] strArr;
            this.f19337b.clear();
            List<String> list = this.f327a;
            if (list == null || list.size() <= 0) {
                strArr = null;
            } else {
                String[] strArr2 = new String[this.f327a.size()];
                this.f327a.toArray(strArr2);
                strArr = strArr2;
            }
            int i = this.f19336a;
            Cursor cursorQuery = sQLiteDatabase.query(super.f19335b, strArr, this.f326a, this.f328a, this.f19338c, this.d, this.e, i > 0 ? String.valueOf(i) : null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                do {
                    T tA = a(context, cursorQuery);
                    if (tA != null) {
                        this.f19337b.add(tA);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
            }
            a(context, (List) this.f19337b);
        }

        public abstract void a(Context context, List<T> list);
    }

    public static class c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ArrayList<a> f19339a;

        public c(String str, ArrayList<a> arrayList) {
            super(str);
            ArrayList<a> arrayList2 = new ArrayList<>();
            this.f19339a = arrayList2;
            arrayList2.addAll(arrayList);
        }

        @Override // com.xiaomi.push.cg.a
        public final void a(Context context) {
            super.a(context);
            for (a aVar : this.f19339a) {
                if (aVar != null) {
                    aVar.a(context);
                }
            }
        }

        @Override // com.xiaomi.push.cg.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            for (a aVar : this.f19339a) {
                if (aVar != null) {
                    aVar.a(context, sQLiteDatabase);
                }
            }
        }
    }

    public static class d extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f19340a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        protected String[] f329a;

        public d(String str, String str2, String[] strArr) {
            super(str);
            this.f19340a = str2;
            this.f329a = strArr;
        }

        @Override // com.xiaomi.push.cg.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.delete(this.f19335b, this.f19340a, this.f329a);
        }
    }

    public static class e extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ContentValues f19341a;

        public e(String str, ContentValues contentValues) {
            super(str);
            this.f19341a = contentValues;
        }

        @Override // com.xiaomi.push.cg.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.insert(this.f19335b, null, this.f19341a);
        }
    }

    private cg(Context context) {
        this.f316a = context;
    }

    private ce a(String str) {
        ce ceVarA = this.f319a.get(str);
        if (ceVarA == null) {
            synchronized (this.f319a) {
                if (ceVarA == null) {
                    ceVarA = this.f317a.a(this.f316a, str);
                    this.f319a.put(str, ceVarA);
                }
            }
        }
        return ceVarA;
    }

    public static cg a(Context context) {
        if (f19333a == null) {
            synchronized (cg.class) {
                if (f19333a == null) {
                    f19333a = new cg(context);
                }
            }
        }
        return f19333a;
    }

    private void a() {
        ai.a(this.f316a).b(new ch(this), com.xiaomi.push.service.aq.a(this.f316a).a(hk.StatDataProcessFrequency.a(), 5));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m293a(String str) {
        return a(str).a();
    }

    public void a(a aVar) {
        ce ceVarA;
        if (aVar == null) {
            return;
        }
        if (this.f317a == null) {
            throw new IllegalStateException("should exec init method first!");
        }
        String strM295a = aVar.m295a();
        synchronized (this.f319a) {
            ceVarA = this.f319a.get(strM295a);
            if (ceVarA == null) {
                ceVarA = this.f317a.a(this.f316a, strM295a);
                this.f319a.put(strM295a, ceVarA);
            }
        }
        if (this.f320a.isShutdown()) {
            return;
        }
        aVar.a(ceVarA, this.f316a);
        synchronized (this.f318a) {
            this.f318a.add(aVar);
            a();
        }
    }

    public void a(Runnable runnable) {
        if (this.f320a.isShutdown()) {
            return;
        }
        this.f320a.execute(runnable);
    }

    public void a(ArrayList<a> arrayList) {
        if (this.f317a == null) {
            throw new IllegalStateException("should exec setDbHelperFactory method first!");
        }
        HashMap map = new HashMap();
        if (this.f320a.isShutdown()) {
            return;
        }
        for (a aVar : arrayList) {
            if (aVar.m296a()) {
                aVar.a(a(aVar.m295a()), this.f316a);
            }
            ArrayList arrayList2 = (ArrayList) map.get(aVar.m295a());
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(aVar.m295a(), arrayList2);
            }
            arrayList2.add(aVar);
        }
        for (String str : map.keySet()) {
            ArrayList arrayList3 = (ArrayList) map.get(str);
            if (arrayList3 != null && arrayList3.size() > 0) {
                c cVar = new c(str, arrayList3);
                cVar.a(((a) arrayList3.get(0)).f321a, this.f316a);
                this.f320a.execute(cVar);
            }
        }
    }

    public void b(a aVar) {
        ce ceVarA;
        if (aVar == null) {
            return;
        }
        if (this.f317a == null) {
            throw new IllegalStateException("should exec init method first!");
        }
        String strM295a = aVar.m295a();
        synchronized (this.f319a) {
            ceVarA = this.f319a.get(strM295a);
            if (ceVarA == null) {
                ceVarA = this.f317a.a(this.f316a, strM295a);
                this.f319a.put(strM295a, ceVarA);
            }
        }
        if (this.f320a.isShutdown()) {
            return;
        }
        aVar.a(ceVarA, this.f316a);
        a((Runnable) aVar);
    }
}
