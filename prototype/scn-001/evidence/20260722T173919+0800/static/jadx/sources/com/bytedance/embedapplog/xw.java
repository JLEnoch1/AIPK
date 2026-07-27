package com.bytedance.embedapplog;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.embedapplog.tk;

/* JADX INFO: loaded from: classes2.dex */
final class xw implements tk {
    private wf<Boolean> j = new wf<Boolean>() { // from class: com.bytedance.embedapplog.xw.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bytedance.embedapplog.wf
        /* JADX INFO: renamed from: cw, reason: merged with bridge method [inline-methods] */
        public Boolean j(Object... objArr) {
            try {
                PackageManager packageManager = ((Context) objArr[0]).getPackageManager();
                if (packageManager != null) {
                    return Boolean.valueOf(packageManager.resolveContentProvider("com.meizu.flyme.openidsdk", 0) != null);
                }
            } catch (Exception unused) {
            }
            return Boolean.FALSE;
        }
    };

    xw() {
    }

    @Override // com.bytedance.embedapplog.tk
    public boolean j(Context context) {
        if (context == null) {
            return false;
        }
        return this.j.xt(context).booleanValue();
    }

    @Override // com.bytedance.embedapplog.tk
    public tk.j xt(Context context) {
        Cursor cursorQuery;
        try {
            cursorQuery = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"oaid"}, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                tk.j jVar = new tk.j();
                jVar.xt = j(cursorQuery);
                return jVar;
            } catch (Throwable th) {
                th = th;
                try {
                    uc.j(th);
                    return null;
                } finally {
                    ri.j(cursorQuery);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
    }

    private String j(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return null;
        }
        cursor.moveToFirst();
        int columnIndex = cursor.getColumnIndex("value");
        if (columnIndex >= 0) {
            return cursor.getString(columnIndex);
        }
        return null;
    }
}
