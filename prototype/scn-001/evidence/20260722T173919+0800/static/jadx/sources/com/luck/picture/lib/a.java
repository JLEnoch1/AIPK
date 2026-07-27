package com.luck.picture.lib;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class a implements MediaScannerConnection.MediaScannerConnectionClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaScannerConnection f13056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f13057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0493a f13058c;

    /* JADX INFO: renamed from: com.luck.picture.lib.a$a, reason: collision with other inner class name */
    public interface InterfaceC0493a {
        void a();
    }

    public a(Context context, String str, InterfaceC0493a interfaceC0493a) {
        this.f13058c = interfaceC0493a;
        this.f13057b = str;
        MediaScannerConnection mediaScannerConnection = new MediaScannerConnection(context.getApplicationContext(), this);
        this.f13056a = mediaScannerConnection;
        mediaScannerConnection.connect();
    }

    @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
    public void onMediaScannerConnected() {
        if (TextUtils.isEmpty(this.f13057b)) {
            return;
        }
        this.f13056a.scanFile(this.f13057b, null);
    }

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public void onScanCompleted(String str, Uri uri) {
        this.f13056a.disconnect();
        InterfaceC0493a interfaceC0493a = this.f13058c;
        if (interfaceC0493a != null) {
            interfaceC0493a.a();
        }
    }

    public a(Context context, String str) {
        this.f13057b = str;
        MediaScannerConnection mediaScannerConnection = new MediaScannerConnection(context.getApplicationContext(), this);
        this.f13056a = mediaScannerConnection;
        mediaScannerConnection.connect();
    }
}
