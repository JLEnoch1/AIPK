package com.ss.android.downloadlib.addownload.compliance;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.az.tl;
import com.ss.android.socialbase.downloader.g.g;
import defpackage.cz4;
import defpackage.ij5;
import defpackage.nz4;
import defpackage.u95;
import defpackage.wa5;
import java.io.BufferedInputStream;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class r extends tl<Long, Bitmap> {
    private final Map<Long, SoftReference<c>> j;

    class a implements nz4.a<Object, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f17773a;

        a(long j) {
            this.f17773a = j;
        }

        @Override // nz4.a
        public Object j(Object obj) {
            SoftReference softReference = (SoftReference) r.this.j.remove(Long.valueOf(this.f17773a));
            if (softReference == null || softReference.get() == null) {
                return null;
            }
            ((c) softReference.get()).j(r.this.get(Long.valueOf(this.f17773a)));
            return null;
        }
    }

    class b implements nz4.a<Object, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f17775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f17776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f17777c;

        b(String str, long j, long j2) {
            this.f17775a = str;
            this.f17776b = j;
            this.f17777c = j2;
        }

        @Override // nz4.a
        public Object j(Object obj) throws Throwable {
            BufferedInputStream bufferedInputStream;
            Throwable th;
            g gVarJ;
            try {
                gVarJ = com.ss.android.socialbase.downloader.downloader.cw.j(true, 0, this.f17775a, null);
            } catch (Exception e) {
                e = e;
                bufferedInputStream = null;
            } catch (Throwable th2) {
                bufferedInputStream = null;
                th = th2;
                m.j(bufferedInputStream);
                throw th;
            }
            if (gVarJ == null) {
                m.j(null);
                return null;
            }
            bufferedInputStream = new BufferedInputStream(gVarJ.j());
            try {
                try {
                    bufferedInputStream.mark(bufferedInputStream.available());
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeStream(bufferedInputStream, null, options);
                    int i = options.outWidth;
                    int i2 = options.outHeight;
                    int iF = wa5.f(ij5.getContext(), 60.0f);
                    options.inSampleSize = r.xt(iF, iF, options);
                    options.inJustDecodeBounds = false;
                    bufferedInputStream.reset();
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(bufferedInputStream, null, options);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.putOpt("ttdownloader_type", "load_bitmap");
                        jSONObject.putOpt("bm_original_w", Integer.valueOf(i));
                        jSONObject.putOpt("bm_original_h", Integer.valueOf(i2));
                        jSONObject.putOpt("bm_bytes", Integer.valueOf(bitmapDecodeStream == null ? -1 : bitmapDecodeStream.getByteCount()));
                    } catch (Exception e2) {
                        vl.j(e2);
                    }
                    u95.a().p("ttd_pref_monitor", jSONObject, this.f17776b);
                    r.this.put(Long.valueOf(this.f17777c), bitmapDecodeStream);
                    m.j(bufferedInputStream);
                } catch (Exception e3) {
                    e = e3;
                    cz4.a().j(e, "BitmapCache loadBitmap");
                    m.j(bufferedInputStream);
                }
                return null;
            } catch (Throwable th3) {
                th = th3;
                m.j(bufferedInputStream);
                throw th;
            }
            cz4.a().j(e, "BitmapCache loadBitmap");
            m.j(bufferedInputStream);
            return null;
        }
    }

    public interface c {
        void j(Bitmap bitmap);
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static r f17778a = new r(null);
    }

    /* synthetic */ r(a aVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int xt(int i, int i2, BitmapFactory.Options options) {
        int i3 = options.outWidth;
        if (i3 > i || options.outHeight > i2) {
            return Math.min(Math.round(i3 / i), Math.round(options.outHeight / i2));
        }
        return 1;
    }

    private r() {
        super(8, 8);
        this.j = new HashMap();
    }

    public static r j() {
        return d.f17778a;
    }

    public void j(long j, @NonNull c cVar) {
        if (get(Long.valueOf(j)) != null) {
            cVar.j(get(Long.valueOf(j)));
        } else {
            this.j.put(Long.valueOf(j), new SoftReference<>(cVar));
        }
    }

    public void j(long j, long j2, String str) {
        if (get(Long.valueOf(j)) != null) {
            SoftReference<c> softReferenceRemove = this.j.remove(Long.valueOf(j));
            if (softReferenceRemove == null || softReferenceRemove.get() == null) {
                return;
            }
            softReferenceRemove.get().j(get(Long.valueOf(j)));
            return;
        }
        if (TextUtils.isEmpty(str)) {
            com.ss.android.downloadlib.addownload.compliance.a.a(12, j2);
        } else {
            nz4.c(new b(str, j2, j), null).b(new a(j)).d();
        }
    }
}
