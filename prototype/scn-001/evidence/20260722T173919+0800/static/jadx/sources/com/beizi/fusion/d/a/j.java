package com.beizi.fusion.d.a;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f7253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7254c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f7252a = null;

    public j(Context context) {
        this.f7253b = context;
    }

    public String a() {
        Cursor cursorQuery = this.f7253b.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
        if (cursorQuery != null) {
            string = cursorQuery.moveToNext() ? cursorQuery.getString(cursorQuery.getColumnIndex("value")) : null;
            cursorQuery.close();
        }
        return string;
    }
}
