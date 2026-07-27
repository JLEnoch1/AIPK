package com.example.flutter_official_webview.download;

import android.annotation.SuppressLint;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import defpackage.km2;
import defpackage.ow0;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f8967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f8968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f8969c;
    private com.example.flutter_official_webview.download.a d;
    private DownloadManager e;
    private C0404b f;
    private final DownloadManager.Request g;

    @SuppressLint({"HandlerLeak"})
    private Handler h = new a();
    private c i;

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            b bVar = b.this;
            int[] iArrG = bVar.g(bVar.f8967a);
            int i = (int) ((iArrG[0] * 100.0f) / iArrG[1]);
            b.c(b.this);
            if (b.this.i != null) {
                b.this.i.a(i);
            }
        }
    }

    /* JADX INFO: renamed from: com.example.flutter_official_webview.download.b$b, reason: collision with other inner class name */
    class C0404b extends BroadcastReceiver {
        C0404b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (b.this.i == null || TextUtils.isEmpty(b.this.f8969c)) {
                return;
            }
            b.this.i.onComplete(b.this.f8969c);
        }
    }

    public interface c {
        void a(float f);

        void b(String str);

        void onComplete(String str);

        void onStart();
    }

    b(Context context, String str) {
        this.f8968b = context;
        this.e = (DownloadManager) context.getSystemService("download");
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        this.g = request;
        request.setNotificationVisibility(1);
    }

    static /* synthetic */ km2 c(b bVar) {
        bVar.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] g(long j) {
        int[] iArr = {-1, -1, 0};
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.e.query(new DownloadManager.Query().setFilterById(j));
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                iArr[0] = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("bytes_so_far"));
                iArr[1] = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("total_size"));
                iArr[2] = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
            }
            return iArr;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    public void f() {
        if (this.f != null) {
            try {
                LocalBroadcastManager.getInstance(this.f8968b).unregisterReceiver(this.f);
            } catch (Exception unused) {
            }
        }
        if (this.d != null) {
            try {
                this.f8968b.getContentResolver().unregisterContentObserver(this.d);
            } catch (Exception unused2) {
            }
        }
    }

    b h(c cVar) {
        if (cVar != null) {
            this.i = cVar;
        }
        return this;
    }

    @NonNull
    b i(@NonNull String str, @NonNull String str2) {
        this.f8969c = ow0.e(str) + File.separator + str2;
        ow0.a(new File(ow0.e(str)));
        this.g.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str2);
        return this;
    }

    b j(String str, String str2) {
        this.g.setTitle(str);
        this.g.setDescription(str2);
        return this;
    }

    public b k(km2 km2Var) {
        this.d = new com.example.flutter_official_webview.download.a(this.h);
        this.f8968b.getContentResolver().registerContentObserver(Uri.parse("content://downloads/my_downloads"), true, this.d);
        return this;
    }

    b startService() {
        c cVar = this.i;
        if (cVar != null) {
            cVar.onStart();
        }
        this.f8967a = this.e.enqueue(this.g);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.DOWNLOAD_COMPLETE");
        this.f = new C0404b();
        LocalBroadcastManager.getInstance(this.f8968b).registerReceiver(this.f, intentFilter);
        return this;
    }
}
