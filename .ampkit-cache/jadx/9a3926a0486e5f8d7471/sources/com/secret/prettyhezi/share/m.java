package com.secret.prettyhezi.share;

import android.graphics.Bitmap;
import android.os.AsyncTask;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.Server.a0;
import java.io.File;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f9233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f9234b;

    class a extends com.secret.prettyhezi.controls.h {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f9235g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f9236h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, int i6, String str2) {
            super(str);
            this.f9235g = i6;
            this.f9236h = str2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            if (bitmap != null) {
                bitmap.recycle();
                g4.f.a().q(this.f9235g == 1 ? "keyPMasker" : "keyVMasker", this.f9236h);
                g4.c.b(g4.b.g().d(this.f9236h), this.f9235g == 1 ? m.f9233a : m.f9234b);
            }
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(g4.h.j().getFilesDir().getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("photoMask.png");
        f9233a = sb.toString();
        f9234b = g4.h.j().getFilesDir().getAbsolutePath() + str + "videoMask.png";
    }

    public static void a() {
        String strI = g4.f.a().i("keyPMasker", HttpUrl.FRAGMENT_ENCODE_SET);
        String strI2 = g4.f.a().i("keyVMasker", HttpUrl.FRAGMENT_ENCODE_SET);
        a0 a0VarR = MainApplication.f6868r.r();
        if (a0VarR != null) {
            if (!a0VarR.photomask.equals(strI)) {
                b(1);
            }
            if (a0VarR.videomask.equals(strI2)) {
                return;
            }
            b(2);
        }
    }

    public static void b(int i6) {
        a0 a0VarR = MainApplication.f6868r.r();
        String str = i6 == 1 ? a0VarR.photomask : a0VarR.videomask;
        new a(com.secret.prettyhezi.controls.h.f8468e.d(str), i6, str).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, str);
    }
}
