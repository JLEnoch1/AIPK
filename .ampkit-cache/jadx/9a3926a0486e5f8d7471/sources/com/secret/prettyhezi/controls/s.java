package com.secret.prettyhezi.controls;

import android.content.Context;
import android.graphics.Bitmap;
import com.secret.prettyhezi.controls.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class s extends w0.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f8582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    h f8583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    h.b f8584h;

    class a extends h {
        a(String str) {
            super(str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            if (s.this.f8582f == null || isCancelled()) {
                return;
            }
            s.this.f(bitmap);
        }
    }

    public s(Context context, String str) {
        super(context);
        this.f8583g = null;
        this.f8584h = null;
        if (str != null) {
            e(str);
        }
    }

    public void d(h.b bVar) {
        this.f8584h = bVar;
    }

    public void e(String str) {
        String str2 = this.f8582f;
        if (str == str2) {
            return;
        }
        if (str == null || str2 == null || !str.equals(str2)) {
            h hVar = this.f8583g;
            if (hVar != null) {
                hVar.cancel(false);
                this.f8583g = null;
            }
            this.f8582f = str;
            if (str == null || str.length() <= 0) {
                f(null);
                return;
            }
            String strD = h.f8468e.d(str);
            a aVar = new a(strD);
            this.f8583g = aVar;
            aVar.a(this.f8584h);
            this.f8583g.executeOnExecutor(strD == null ? r.f8563e : r.f8564f, str);
        }
    }

    protected abstract void f(Bitmap bitmap);
}
