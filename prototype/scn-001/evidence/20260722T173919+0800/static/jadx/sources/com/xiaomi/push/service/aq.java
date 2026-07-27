package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import com.xiaomi.push.hk;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class aq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile aq f19750a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected SharedPreferences f1041a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private HashSet<a> f1042a = new HashSet<>();

    public static abstract class a implements Runnable {
        private String mDescription;
        private int mId;

        public a(int i, String str) {
            this.mId = i;
            this.mDescription = str;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && this.mId == ((a) obj).mId;
        }

        public int hashCode() {
            return this.mId;
        }

        protected abstract void onCallback();

        @Override // java.lang.Runnable
        public final void run() {
            onCallback();
        }
    }

    private aq(Context context) {
        this.f1041a = context.getSharedPreferences("mipush_oc", 0);
    }

    public static aq a(Context context) {
        if (f19750a == null) {
            synchronized (aq.class) {
                if (f19750a == null) {
                    f19750a = new aq(context);
                }
            }
        }
        return f19750a;
    }

    private String a(int i) {
        return "normal_oc_" + i;
    }

    private void a(SharedPreferences.Editor editor, Pair<Integer, Object> pair, String str) {
        Object obj = pair.second;
        if (obj instanceof Integer) {
            editor.putInt(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            editor.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Boolean) {
                editor.putBoolean(str, ((Boolean) obj).booleanValue());
            }
        } else {
            String strA = (String) obj;
            if (str.equals(a(hk.AppIsInstalledList.a()))) {
                strA = com.xiaomi.push.bj.a(strA);
            }
            editor.putString(str, strA);
        }
    }

    private String b(int i) {
        return "custom_oc_" + i;
    }

    public int a(int i, int i2) {
        try {
            String strB = b(i);
            if (this.f1041a.contains(strB)) {
                return this.f1041a.getInt(strB, 0);
            }
            String strA = a(i);
            return this.f1041a.contains(strA) ? this.f1041a.getInt(strA, 0) : i2;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m148a(i + " oc int error " + e);
            return i2;
        }
    }

    public String a(int i, String str) {
        try {
            String strB = b(i);
            if (this.f1041a.contains(strB)) {
                return this.f1041a.getString(strB, null);
            }
            String strA = a(i);
            return this.f1041a.contains(strA) ? this.f1041a.getString(strA, null) : str;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m148a(i + " oc string error " + e);
            return str;
        }
    }

    public synchronized void a() {
        this.f1042a.clear();
    }

    public synchronized void a(a aVar) {
        if (!this.f1042a.contains(aVar)) {
            this.f1042a.add(aVar);
        }
    }

    public void a(List<Pair<Integer, Object>> list) {
        if (com.xiaomi.push.ad.a(list)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f1041a.edit();
        for (Pair<Integer, Object> pair : list) {
            Object obj = pair.first;
            if (obj != null && pair.second != null) {
                a(editorEdit, pair, a(((Integer) obj).intValue()));
            }
        }
        editorEdit.commit();
    }

    public boolean a(int i, boolean z) {
        try {
            String strB = b(i);
            if (this.f1041a.contains(strB)) {
                return this.f1041a.getBoolean(strB, false);
            }
            String strA = a(i);
            return this.f1041a.contains(strA) ? this.f1041a.getBoolean(strA, false) : z;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m148a(i + " oc boolean error " + e);
            return z;
        }
    }

    void b() {
        com.xiaomi.channel.commonutils.logger.b.c("OC_Callback : receive new oc data");
        HashSet<a> hashSet = new HashSet();
        synchronized (this) {
            hashSet.addAll(this.f1042a);
        }
        for (a aVar : hashSet) {
            if (aVar != null) {
                aVar.run();
            }
        }
        hashSet.clear();
    }

    public void b(List<Pair<Integer, Object>> list) {
        if (com.xiaomi.push.ad.a(list)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f1041a.edit();
        for (Pair<Integer, Object> pair : list) {
            Object obj = pair.first;
            if (obj != null) {
                String strB = b(((Integer) obj).intValue());
                if (pair.second == null) {
                    editorEdit.remove(strB);
                } else {
                    a(editorEdit, pair, strB);
                }
            }
        }
        editorEdit.commit();
    }
}
