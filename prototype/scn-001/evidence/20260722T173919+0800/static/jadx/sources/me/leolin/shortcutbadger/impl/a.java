package me.leolin.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.litepal_n.parser.LitePalParser;
import com.umeng.analytics.pro.bx;
import defpackage.tx;
import defpackage.uj;
import java.util.Arrays;
import java.util.List;
import me.leolin.shortcutbadger.ShortcutBadgeException;

/* JADX INFO: loaded from: classes5.dex */
public class a implements uj {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f24195b = {bx.d, LitePalParser.ATTR_CLASS};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DefaultBadger f24196a = new DefaultBadger();

    private ContentValues c(ComponentName componentName, int i, boolean z) {
        ContentValues contentValues = new ContentValues();
        if (z) {
            contentValues.put("package", componentName.getPackageName());
            contentValues.put(LitePalParser.ATTR_CLASS, componentName.getClassName());
        }
        contentValues.put("badgecount", Integer.valueOf(i));
        return contentValues;
    }

    @Override // defpackage.uj
    public List<String> a() {
        return Arrays.asList("com.sec.android.app.launcher", "com.sec.android.app.twlauncher");
    }

    @Override // defpackage.uj
    public void b(Context context, ComponentName componentName, int i) throws ShortcutBadgeException {
        DefaultBadger defaultBadger = this.f24196a;
        if (defaultBadger != null && defaultBadger.c(context)) {
            this.f24196a.b(context, componentName, i);
            return;
        }
        Uri uri = Uri.parse("content://com.sec.badge/apps?notify=true");
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, f24195b, "package=?", new String[]{componentName.getPackageName()}, null);
            if (cursorQuery != null) {
                String className = componentName.getClassName();
                boolean z = false;
                while (cursorQuery.moveToNext()) {
                    contentResolver.update(uri, c(componentName, i, false), "_id=?", new String[]{String.valueOf(cursorQuery.getInt(0))});
                    if (className.equals(cursorQuery.getString(cursorQuery.getColumnIndex(LitePalParser.ATTR_CLASS)))) {
                        z = true;
                    }
                }
                if (!z) {
                    contentResolver.insert(uri, c(componentName, i, true));
                }
            }
        } finally {
            tx.a(cursorQuery);
        }
    }
}
