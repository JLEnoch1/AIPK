package com.secret.prettyhezi.controls;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Environment;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends AsyncTask {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static g4.b f8468e = g4.b.g();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static StringBuilder f8469f = new StringBuilder("DownloadImageTask \r\n");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f8470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f8471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f8472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    b f8473d = null;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f8474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f8475b;

        a(int i6, String str) {
            this.f8474a = i6;
            this.f8475b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i6 = this.f8474a;
            if (i6 != 404) {
                MainApplication.f6868r.v(i6, h.this.f8471b);
            }
            h hVar = h.this;
            b bVar = hVar.f8473d;
            if (bVar != null) {
                bVar.a(this.f8474a, hVar.f8471b, hVar.f8472c, this.f8475b);
            }
        }
    }

    public interface b {
        void a(int i6, String str, String str2, String str3);
    }

    public h(String str) {
        this.f8470a = str;
    }

    public void a(b bVar) {
        this.f8473d = bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bitmap doInBackground(String... strArr) {
        String str = strArr[0];
        this.f8471b = str;
        if (str.indexOf("static.allsexbox.com/images/absolute.png") >= 0 || str.indexOf("/static/img/absolute.png") >= 0) {
            return BitmapFactory.decodeResource(g4.h.j().getResources(), R.drawable.absolute);
        }
        String str2 = this.f8470a;
        Bitmap bitmapDecodeFile = str2 != null ? BitmapFactory.decodeFile(str2) : (str.startsWith(Environment.getExternalStorageDirectory().getPath()) || (str.startsWith("/") && str.startsWith(g4.h.j().getFilesDir().getAbsolutePath()))) ? BitmapFactory.decodeFile(str) : null;
        if (bitmapDecodeFile != null) {
            return bitmapDecodeFile;
        }
        this.f8472c = MainApplication.f6868r.s(str);
        String strN = g4.c.n();
        int iE = com.secret.prettyhezi.j.e(this.f8472c, strN);
        if (iE != 200) {
            c(iE);
            return null;
        }
        if (str.endsWith(".pd")) {
            g4.h.T(strN);
        }
        if (isCancelled()) {
            f8468e.a(this.f8471b, strN, true);
            return null;
        }
        Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(strN);
        if (bitmapDecodeFile2 != null) {
            f8468e.a(this.f8471b, strN, true);
        }
        return bitmapDecodeFile2;
    }

    void c(int i6) {
        if (isCancelled()) {
            return;
        }
        String strL = this.f8473d != null ? g4.h.L(this.f8472c) : null;
        if (g4.h.j() != null) {
            g4.h.j().runOnUiThread(new a(i6, strL));
        }
    }
}
