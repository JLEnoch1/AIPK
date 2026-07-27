package com.netease.nimlib.ipc.cp.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.text.TextUtils;
import com.netease.nimlib.c;
import com.netease.nimlib.ipc.cp.b.b;
import com.netease.nimlib.ipc.cp.c.a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbsContentProvider extends ContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, b> f15246a = new HashMap();

    private <T> MatrixCursor a(T t) {
        MatrixCursor matrixCursor = new MatrixCursor(a.f15241a, 1);
        matrixCursor.newRow().add(t);
        return matrixCursor;
    }

    private void b(String str, ContentValues contentValues) {
        if (contentValues == null) {
            throw new IllegalArgumentException(" values is null!!!");
        }
        a(str).b(contentValues.getAsString("key"), contentValues.getAsBoolean("value").booleanValue());
    }

    private void c(String str, ContentValues contentValues) {
        if (contentValues == null) {
            throw new IllegalArgumentException(" values is null!!!");
        }
        a(str).b(contentValues.getAsString("key"), contentValues.getAsInteger("value").intValue());
    }

    private void d(String str, ContentValues contentValues) {
        if (contentValues == null) {
            throw new IllegalArgumentException(" values is null!!!");
        }
        a(str).b(contentValues.getAsString("key"), contentValues.getAsLong("value").longValue());
    }

    private void e(String str, ContentValues contentValues) {
        if (contentValues == null) {
            throw new IllegalArgumentException(" values is null!!!");
        }
        a(str).b(contentValues.getAsString("key"), contentValues.getAsFloat("value").floatValue());
    }

    private void f(String str, ContentValues contentValues) {
        if (contentValues == null) {
            throw new IllegalArgumentException(" values is null!!!");
        }
        a(str).b(contentValues.getAsString("key"), contentValues.getAsString("value"));
    }

    public abstract b a(Context context, String str);

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        if (!c.s()) {
            return -1;
        }
        int iA = a.a(getContext(), uri);
        if (iA == 1 || iA == 2 || iA == 3 || iA == 4 || iA == 5) {
            a.C0549a c0549aA = a(uri);
            a(c0549aA.a()).b(c0549aA.b());
            return 0;
        }
        throw new IllegalStateException("unsupported uri : " + uri);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new IllegalStateException("insert unsupported!!!");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (!c.s()) {
            return null;
        }
        a.C0549a c0549aA = a(uri);
        int iA = a.a(getContext(), uri);
        if (iA == 1) {
            if (a(c0549aA.a()).a(c0549aA.b())) {
                return a(a(c0549aA.a()).a(c0549aA.b(), ""));
            }
            return null;
        }
        if (iA == 2) {
            if (a(c0549aA.a()).a(c0549aA.b())) {
                return a(Integer.valueOf(a(c0549aA.a()).a(c0549aA.b(), false) ? 1 : 0));
            }
            return null;
        }
        if (iA == 3) {
            if (a(c0549aA.a()).a(c0549aA.b())) {
                return a(Integer.valueOf(a(c0549aA.a()).a(c0549aA.b(), 0)));
            }
            return null;
        }
        if (iA != 4) {
            if (iA != 5) {
                return null;
            }
            return a(Float.valueOf(a(c0549aA.a()).a(c0549aA.b(), 0.0f)));
        }
        long jA = a(c0549aA.a()).a(c0549aA.b(), 0L);
        if (jA == -1) {
            return null;
        }
        return a(Long.valueOf(jA));
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (!c.s()) {
            return -1;
        }
        try {
            a.C0549a c0549aA = a(uri);
            switch (a.a(getContext(), uri)) {
                case 1:
                    return a(c0549aA.a(), contentValues);
                case 2:
                    b(c0549aA.a(), contentValues);
                    return 1;
                case 3:
                    c(c0549aA.a(), contentValues);
                    return 1;
                case 4:
                    d(c0549aA.a(), contentValues);
                    return 1;
                case 5:
                    e(c0549aA.a(), contentValues);
                    return 1;
                case 6:
                    f(c0549aA.a(), contentValues);
                    return 1;
                default:
                    throw new IllegalStateException("update error, as unsupported uri : " + uri);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return -2;
        }
    }

    private a.C0549a a(Uri uri) {
        if (uri != null && uri.getPathSegments().size() == 3) {
            return new a.C0549a(uri.getPathSegments().get(1), uri.getPathSegments().get(2));
        }
        throw new IllegalArgumentException("getKeyInfoFromUri uri is wrong : " + uri);
    }

    private int a(String str, ContentValues contentValues) {
        if (contentValues != null) {
            return a(str).c(contentValues.getAsString("key"), contentValues.getAsString("value"));
        }
        throw new IllegalArgumentException(" values is null!!!");
    }

    protected b a(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.f15246a.get(str) == null) {
                this.f15246a.put(str, a(getContext(), str));
            }
            return this.f15246a.get(str);
        }
        throw new IllegalArgumentException("getDataHandler name is null!!!");
    }
}
