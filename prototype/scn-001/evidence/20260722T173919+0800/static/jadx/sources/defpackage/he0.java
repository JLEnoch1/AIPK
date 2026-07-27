package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.google.android.exoplayer2.upstream.AssetDataSource;
import com.google.android.exoplayer2.upstream.ContentDataSource;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.RawResourceDataSource;
import com.google.android.exoplayer2.upstream.UdpDataSource;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.ef0;
import defpackage.x70;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class he0 implements x70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f21836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<xz3> f21837b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x70 f21838c;

    @Nullable
    private x70 d;

    @Nullable
    private x70 e;

    @Nullable
    private x70 f;

    @Nullable
    private x70 g;

    @Nullable
    private x70 h;

    @Nullable
    private x70 i;

    @Nullable
    private x70 j;

    @Nullable
    private x70 k;

    public static final class a implements x70.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f21839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final x70.a f21840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private xz3 f21841c;

        public a(Context context) {
            this(context, new ef0.b());
        }

        @Override // x70.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public he0 a() {
            he0 he0Var = new he0(this.f21839a, this.f21840b.a());
            xz3 xz3Var = this.f21841c;
            if (xz3Var != null) {
                he0Var.g(xz3Var);
            }
            return he0Var;
        }

        @CanIgnoreReturnValue
        public a c(@Nullable xz3 xz3Var) {
            this.f21841c = xz3Var;
            return this;
        }

        public a(Context context, x70.a aVar) {
            this.f21839a = context.getApplicationContext();
            this.f21840b = aVar;
        }
    }

    public he0(Context context, x70 x70Var) {
        this.f21836a = context.getApplicationContext();
        this.f21838c = (x70) mf.e(x70Var);
    }

    private void h(x70 x70Var) {
        for (int i = 0; i < this.f21837b.size(); i++) {
            x70Var.g(this.f21837b.get(i));
        }
    }

    private x70 p() {
        if (this.e == null) {
            AssetDataSource assetDataSource = new AssetDataSource(this.f21836a);
            this.e = assetDataSource;
            h(assetDataSource);
        }
        return this.e;
    }

    private x70 q() {
        if (this.f == null) {
            ContentDataSource contentDataSource = new ContentDataSource(this.f21836a);
            this.f = contentDataSource;
            h(contentDataSource);
        }
        return this.f;
    }

    private x70 r() {
        if (this.i == null) {
            u70 u70Var = new u70();
            this.i = u70Var;
            h(u70Var);
        }
        return this.i;
    }

    private x70 s() {
        if (this.d == null) {
            FileDataSource fileDataSource = new FileDataSource();
            this.d = fileDataSource;
            h(fileDataSource);
        }
        return this.d;
    }

    private x70 t() {
        if (this.j == null) {
            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.f21836a);
            this.j = rawResourceDataSource;
            h(rawResourceDataSource);
        }
        return this.j;
    }

    private x70 u() {
        if (this.g == null) {
            try {
                x70 x70Var = (x70) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                this.g = x70Var;
                h(x70Var);
            } catch (ClassNotFoundException unused) {
                yy1.i("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating RTMP extension", e);
            }
            if (this.g == null) {
                this.g = this.f21838c;
            }
        }
        return this.g;
    }

    private x70 v() {
        if (this.h == null) {
            UdpDataSource udpDataSource = new UdpDataSource();
            this.h = udpDataSource;
            h(udpDataSource);
        }
        return this.h;
    }

    private void w(@Nullable x70 x70Var, xz3 xz3Var) {
        if (x70Var != null) {
            x70Var.g(xz3Var);
        }
    }

    @Override // defpackage.x70
    public long a(com.google.android.exoplayer2.upstream.a aVar) throws IOException {
        mf.g(this.k == null);
        String scheme = aVar.f10131a.getScheme();
        if (p54.y0(aVar.f10131a)) {
            String path = aVar.f10131a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.k = s();
            } else {
                this.k = p();
            }
        } else if ("asset".equals(scheme)) {
            this.k = p();
        } else if ("content".equals(scheme)) {
            this.k = q();
        } else if (LiveConfigKey.RTMP.equals(scheme)) {
            this.k = u();
        } else if ("udp".equals(scheme)) {
            this.k = v();
        } else if ("data".equals(scheme)) {
            this.k = r();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.k = t();
        } else {
            this.k = this.f21838c;
        }
        return this.k.a(aVar);
    }

    @Override // defpackage.x70
    public void close() throws IOException {
        x70 x70Var = this.k;
        if (x70Var != null) {
            try {
                x70Var.close();
            } finally {
                this.k = null;
            }
        }
    }

    @Override // defpackage.x70
    public Map<String, List<String>> d() {
        x70 x70Var = this.k;
        return x70Var == null ? Collections.emptyMap() : x70Var.d();
    }

    @Override // defpackage.x70
    public void g(xz3 xz3Var) {
        mf.e(xz3Var);
        this.f21838c.g(xz3Var);
        this.f21837b.add(xz3Var);
        w(this.d, xz3Var);
        w(this.e, xz3Var);
        w(this.f, xz3Var);
        w(this.g, xz3Var);
        w(this.h, xz3Var);
        w(this.i, xz3Var);
        w(this.j, xz3Var);
    }

    @Override // defpackage.x70
    @Nullable
    public Uri getUri() {
        x70 x70Var = this.k;
        if (x70Var == null) {
            return null;
        }
        return x70Var.getUri();
    }

    @Override // defpackage.t70
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return ((x70) mf.e(this.k)).read(bArr, i, i2);
    }
}
