package com.vivo.push.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f19144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile SharedPreferences f19146c;
    private HashMap<String, String> d = new HashMap<>();
    private HashMap<String, Long> e = new HashMap<>();
    private HashMap<String, Integer> f = new HashMap<>();
    private HashMap<String, Boolean> g = new HashMap<>();

    private List<String> c(String str) {
        String[] strArrSplit;
        if (this.f19144a == null) {
            p.c("BaseSharePreference", " parsLocalIv error mContext is null ");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            Context context = this.f19144a;
            Object objA = z.a(context, context.getPackageName(), str);
            if (objA == null) {
                return null;
            }
            String str2 = new String(Base64.decode(objA.toString(), 2));
            if (!TextUtils.isEmpty(str2) && (strArrSplit = str2.split(",#@")) != null && strArrSplit.length >= 4) {
                for (String str3 : strArrSplit) {
                    arrayList.add(str3.replace(",#@", ""));
                }
                if (arrayList.size() < 4) {
                }
            }
            return null;
        } catch (Exception e) {
            p.c("BaseSharePreference", " parsLocalIv error e =" + e.getMessage());
            e.printStackTrace();
        }
        return arrayList;
    }

    public final void a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("sharedFileName can't be null");
        }
        this.f19145b = str;
        this.f19146c = context.getSharedPreferences(str, 0);
        this.f19144a = context;
        List<String> listC = c("local_iv");
        if (listC == null || listC.size() < 4) {
            p.a("BaseSharePreference", " initSecureCode error list is null ");
            return;
        }
        HashMap map = new HashMap();
        map.put("com.vivo.push.secure_sub_iv", listC.get(1));
        map.put("com.vivo.push.secure_sub_key", listC.get(2));
        map.put("com.vivo.push.secure_cache_iv", listC.get(3));
        map.put("com.vivo.push.secure_cache_key", listC.get(0));
        a(map);
    }

    public final String b(String str, String str2) {
        String string = this.d.get(str);
        if (string != null) {
            return string;
        }
        b();
        if (this.f19146c != null) {
            string = this.f19146c.getString(str, str2);
            if (!TextUtils.isEmpty(string) && !string.equals(str2)) {
                this.d.put(str, string);
            }
        }
        return string;
    }

    public final long b(String str, long j) {
        Long lValueOf = this.e.get(str);
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        b();
        if (this.f19146c != null) {
            lValueOf = Long.valueOf(this.f19146c.getLong(str, j));
            if (!lValueOf.equals(Long.valueOf(j))) {
                this.e.put(str, lValueOf);
            }
        }
        return lValueOf.longValue();
    }

    public final void a(String str, String str2) {
        this.d.put(str, str2);
        b();
        if (this.f19146c != null) {
            SharedPreferences.Editor editorEdit = this.f19146c.edit();
            editorEdit.putString(str, str2);
            a(editorEdit);
        }
    }

    public final void b(String str) {
        this.e.remove(str);
        this.f.remove(str);
        this.g.remove(str);
        this.d.remove(str);
        b();
        if (this.f19146c != null) {
            SharedPreferences.Editor editorEdit = this.f19146c.edit();
            if (this.f19146c.contains(str)) {
                editorEdit.remove(str);
                a(editorEdit);
            }
        }
    }

    private void a(Map<String, String> map) {
        if (map.size() > 0) {
            b();
            if (this.f19146c != null) {
                SharedPreferences.Editor editorEdit = this.f19146c.edit();
                for (String str : map.keySet()) {
                    String str2 = map.get(str);
                    this.d.put(str, str2);
                    editorEdit.putString(str, str2);
                }
                a(editorEdit);
            }
        }
    }

    private void b() {
        if (this.f19146c == null) {
            Context context = this.f19144a;
            if (context != null) {
                this.f19146c = context.getSharedPreferences(this.f19145b, 0);
                return;
            }
            throw new RuntimeException("SharedPreferences is not init", new Throwable());
        }
    }

    public final void a(String str, int i) {
        this.f.put(str, Integer.valueOf(i));
        b();
        if (this.f19146c != null) {
            SharedPreferences.Editor editorEdit = this.f19146c.edit();
            editorEdit.putInt(str, i);
            a(editorEdit);
        }
    }

    public final void a(String str, long j) {
        this.e.put(str, Long.valueOf(j));
        b();
        if (this.f19146c != null) {
            SharedPreferences.Editor editorEdit = this.f19146c.edit();
            editorEdit.putLong(str, j);
            a(editorEdit);
        }
    }

    public final int a(String str) {
        Integer numValueOf = this.f.get(str);
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        b();
        if (this.f19146c != null) {
            numValueOf = Integer.valueOf(this.f19146c.getInt(str, 0));
            if (!numValueOf.equals(0)) {
                this.f.put(str, numValueOf);
            }
        }
        return numValueOf.intValue();
    }

    public static void a(SharedPreferences.Editor editor) {
        if (editor == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            editor.apply();
        } else {
            editor.commit();
        }
    }

    public final void a() {
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.d.clear();
        b();
        if (this.f19146c != null) {
            SharedPreferences.Editor editorEdit = this.f19146c.edit();
            editorEdit.clear();
            a(editorEdit);
        }
    }
}
