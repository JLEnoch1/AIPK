package com.baidu.liantian;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.provider.FontsContractCompat;
import com.baidu.liantian.g.h;

/* JADX INFO: loaded from: classes.dex */
public class LiantianProvider extends ContentProvider {
    private static boolean a(String str, Bundle bundle) {
        try {
            b.a();
            LiantianProvider.class.getClassLoader().loadClass("com.baidu.liantian.active.Active").getMethod("touchActive", String.class, Bundle.class).invoke(null, str, bundle);
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
        return false;
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        try {
            String callingPackage = getCallingPackage();
            if (callingPackage != null && !callingPackage.equals(getContext().getPackageName())) {
                return null;
            }
            if (!"joinActive".equals(str) && !"triggerActive".equals(str)) {
                if (!"getRemoteZid".equals(str)) {
                    return com.baidu.liantian.core.d.a(getContext().getApplicationContext(), str, bundle);
                }
                String strB = h.b(getContext());
                Bundle bundle2 = new Bundle();
                if (!TextUtils.isEmpty(strB)) {
                    bundle2.putString("_zid", strB);
                }
                return bundle2;
            }
            a(str, bundle);
            Bundle bundle3 = new Bundle();
            bundle3.putInt(FontsContractCompat.Columns.RESULT_CODE, 1);
            return bundle3;
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        b.a();
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
