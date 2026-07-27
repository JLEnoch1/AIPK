package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public class kt4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f23717a;

    public kt4(Context context, String str) {
        SharedPreferences sharedPreferences;
        if (context == null) {
            throw new NullPointerException("context is null!");
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
            SharedPreferences sharedPreferences2 = contextCreateDeviceProtectedStorageContext.getSharedPreferences("move_to_de_records", 0);
            if (!sharedPreferences2.getBoolean(str, false) && contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, str)) {
                SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
                editorEdit.putBoolean(str, true);
                editorEdit.apply();
            }
            sharedPreferences = contextCreateDeviceProtectedStorageContext.getSharedPreferences(str, 0);
        } else {
            sharedPreferences = context.getSharedPreferences(str, 0);
        }
        this.f23717a = sharedPreferences;
    }

    public boolean a(String str) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = this.f23717a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return false;
        }
        return editorEdit.remove(str).commit();
    }

    public boolean b(String str, String str2) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = this.f23717a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return false;
        }
        return editorEdit.putString(str, str2).commit();
    }
}
