package cn.sharesdk.framework.loopshare;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f2780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SharedPreferences.Editor f2781b;

    public a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        this.f2780a = sharedPreferences;
        this.f2781b = sharedPreferences.edit();
    }

    public void a(String str, Object obj) {
        if (obj instanceof String) {
            this.f2781b.putString(str, (String) obj);
        } else if (obj instanceof Integer) {
            this.f2781b.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Boolean) {
            this.f2781b.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Float) {
            this.f2781b.putFloat(str, ((Float) obj).floatValue());
        } else if (obj instanceof Long) {
            this.f2781b.putLong(str, ((Long) obj).longValue());
        } else {
            this.f2781b.putString(str, obj.toString());
        }
        this.f2781b.commit();
    }

    public Object b(String str, Object obj) {
        return obj instanceof String ? this.f2780a.getString(str, (String) obj) : obj instanceof Integer ? Integer.valueOf(this.f2780a.getInt(str, ((Integer) obj).intValue())) : obj instanceof Boolean ? Boolean.valueOf(this.f2780a.getBoolean(str, ((Boolean) obj).booleanValue())) : obj instanceof Float ? Float.valueOf(this.f2780a.getFloat(str, ((Float) obj).floatValue())) : obj instanceof Long ? Long.valueOf(this.f2780a.getLong(str, ((Long) obj).longValue())) : this.f2780a.getString(str, null);
    }
}
