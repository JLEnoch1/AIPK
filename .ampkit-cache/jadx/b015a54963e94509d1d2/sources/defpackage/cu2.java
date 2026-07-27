package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.provider.MediaStore;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.fluttercandies.photo_manager.core.utils.IDBUtils;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import java.io.IOException;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.text.o;

/* JADX INFO: loaded from: classes3.dex */
public final class cu2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f19940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f19941c;
    private final a d;
    private final a e;
    private final Uri f;
    private final Uri g;
    private final Uri h;
    private final Uri i;
    private final MethodChannel j;

    private final class a extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f19942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Uri f19943b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ cu2 f19944c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(cu2 cu2Var, int i, Handler handler) {
            super(handler);
            pn1.f(handler, "handler");
            this.f19944c = cu2Var;
            this.f19942a = i;
            Uri uri = Uri.parse("content://media");
            pn1.e(uri, "parse(\"content://${MediaStore.AUTHORITY}\")");
            this.f19943b = uri;
        }

        private final Pair<Long, String> b(long j, int i) throws IOException {
            Cursor cursor;
            if (Build.VERSION.SDK_INT >= 29) {
                Cursor cursorQuery = a().query(this.f19944c.f, new String[]{"bucket_id", "bucket_display_name"}, "_id = ?", new String[]{String.valueOf(j)}, null);
                if (cursorQuery != null) {
                    cursor = cursorQuery;
                    try {
                        if (cursorQuery.moveToNext()) {
                            Pair<Long, String> pair = new Pair<>(Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("bucket_id"))), cursorQuery.getString(cursorQuery.getColumnIndex("bucket_display_name")));
                            wx.a(cursor, null);
                            return pair;
                        }
                        k34 k34Var = k34.f23233a;
                        wx.a(cursor, null);
                    } finally {
                    }
                }
            } else if (i == 2) {
                Cursor cursorQuery2 = a().query(this.f19944c.f, new String[]{"album_id", "album"}, "_id = ?", new String[]{String.valueOf(j)}, null);
                if (cursorQuery2 != null) {
                    cursor = cursorQuery2;
                    try {
                        if (cursorQuery2.moveToNext()) {
                            Pair<Long, String> pair2 = new Pair<>(Long.valueOf(cursorQuery2.getLong(cursorQuery2.getColumnIndex("album_id"))), cursorQuery2.getString(cursorQuery2.getColumnIndex("album")));
                            wx.a(cursor, null);
                            return pair2;
                        }
                        k34 k34Var2 = k34.f23233a;
                        wx.a(cursor, null);
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            } else {
                Cursor cursorQuery3 = a().query(this.f19944c.f, new String[]{"bucket_id", "bucket_display_name"}, "_id = ?", new String[]{String.valueOf(j)}, null);
                if (cursorQuery3 != null) {
                    cursor = cursorQuery3;
                    try {
                        if (cursorQuery3.moveToNext()) {
                            Pair<Long, String> pair3 = new Pair<>(Long.valueOf(cursorQuery3.getLong(cursorQuery3.getColumnIndex("bucket_id"))), cursorQuery3.getString(cursorQuery3.getColumnIndex("bucket_display_name")));
                            wx.a(cursor, null);
                            return pair3;
                        }
                        k34 k34Var3 = k34.f23233a;
                        wx.a(cursor, null);
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
            return new Pair<>(null, null);
        }

        public final ContentResolver a() {
            ContentResolver contentResolver = getContext().getContentResolver();
            pn1.e(contentResolver, "context.contentResolver");
            return contentResolver;
        }

        public final void c(Uri uri) {
            pn1.f(uri, "<set-?>");
            this.f19943b = uri;
        }

        public final Context getContext() {
            return this.f19944c.b();
        }

        public final int getType() {
            return this.f19942a;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) throws IOException {
            if (uri == null) {
                return;
            }
            String lastPathSegment = uri.getLastPathSegment();
            Long lK = lastPathSegment != null ? o.k(lastPathSegment) : null;
            if (lK == null) {
                if (Build.VERSION.SDK_INT >= 29 || !pn1.a(uri, this.f19943b)) {
                    this.f19944c.c(uri, "delete", null, null, this.f19942a);
                    return;
                } else {
                    this.f19944c.c(uri, "insert", null, null, this.f19942a);
                    return;
                }
            }
            Cursor cursorQuery = a().query(this.f19944c.f, new String[]{"date_added", "date_modified", "media_type"}, "_id = ?", new String[]{lK.toString()}, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                cu2 cu2Var = this.f19944c;
                try {
                    if (!cursorQuery.moveToNext()) {
                        cu2Var.c(uri, "delete", lK, null, this.f19942a);
                        wx.a(cursor, null);
                        return;
                    }
                    String str = (System.currentTimeMillis() / ((long) 1000)) - cursorQuery.getLong(cursorQuery.getColumnIndex("date_added")) < 30 ? "insert" : "update";
                    int i = cursorQuery.getInt(cursorQuery.getColumnIndex("media_type"));
                    Pair<Long, String> pairB = b(lK.longValue(), i);
                    Long lComponent1 = pairB.component1();
                    String strComponent2 = pairB.component2();
                    if (lComponent1 != null && strComponent2 != null) {
                        cu2Var.c(uri, str, lK, lComponent1, i);
                        k34 k34Var = k34.f23233a;
                        wx.a(cursor, null);
                        return;
                    }
                    wx.a(cursor, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        wx.a(cursor, th);
                        throw th2;
                    }
                }
            }
        }
    }

    public cu2(Context context, BinaryMessenger binaryMessenger, Handler handler) {
        pn1.f(context, "applicationContext");
        pn1.f(binaryMessenger, "messenger");
        pn1.f(handler, "handler");
        this.f19939a = context;
        this.f19941c = new a(this, 3, handler);
        this.d = new a(this, 1, handler);
        this.e = new a(this, 2, handler);
        this.f = IDBUtils.f9182a.a();
        this.g = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        this.h = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        this.i = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        this.j = new MethodChannel(binaryMessenger, "com.fluttercandies/photo_manager/notify");
    }

    private final void d(a aVar, Uri uri) {
        getContext().getContentResolver().registerContentObserver(uri, true, aVar);
        aVar.c(uri);
    }

    private final Context getContext() {
        return this.f19939a;
    }

    public final Context b() {
        return this.f19939a;
    }

    public final void c(Uri uri, String str, Long l, Long l2, int i) {
        pn1.f(str, "changeType");
        HashMap mapJ = b0.j(k14.a(DispatchConstants.PLATFORM, "android"), k14.a("uri", String.valueOf(uri)), k14.a("type", str), k14.a("mediaType", Integer.valueOf(i)));
        if (l != null) {
            mapJ.put("id", l);
        }
        if (l2 != null) {
            mapJ.put("galleryId", l2);
        }
        qz1.a(mapJ);
        this.j.invokeMethod("change", mapJ);
    }

    public final void e() {
        if (this.f19940b) {
            return;
        }
        a aVar = this.d;
        Uri uri = this.g;
        pn1.e(uri, "imageUri");
        d(aVar, uri);
        a aVar2 = this.f19941c;
        Uri uri2 = this.h;
        pn1.e(uri2, "videoUri");
        d(aVar2, uri2);
        a aVar3 = this.e;
        Uri uri3 = this.i;
        pn1.e(uri3, "audioUri");
        d(aVar3, uri3);
        this.f19940b = true;
    }

    public final void f() {
        if (this.f19940b) {
            this.f19940b = false;
            getContext().getContentResolver().unregisterContentObserver(this.d);
            getContext().getContentResolver().unregisterContentObserver(this.f19941c);
            getContext().getContentResolver().unregisterContentObserver(this.e);
        }
    }
}
