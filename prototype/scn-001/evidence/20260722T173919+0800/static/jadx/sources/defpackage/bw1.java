package defpackage;

import android.content.ContentResolver;
import android.media.ExifInterface;
import android.net.Uri;
import android.util.Pair;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class bw1 implements fx3<io0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f2283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dy2 f2284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentResolver f2285c;

    class a extends hp3<io0> {
        final /* synthetic */ ImageRequest f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(w20 w20Var, f13 f13Var, String str, String str2, ImageRequest imageRequest) {
            super(w20Var, f13Var, str, str2);
            this.f = imageRequest;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.ip3
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void b(io0 io0Var) {
            io0.q(io0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.hp3
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Map<String, String> i(io0 io0Var) {
            return ImmutableMap.of("createdThumbnail", Boolean.toString(io0Var != null));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.ip3
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public io0 c() throws Exception {
            ExifInterface exifInterfaceF = bw1.this.f(this.f.o());
            if (exifInterfaceF == null || !exifInterfaceF.hasThumbnail()) {
                return null;
            }
            return bw1.this.d(bw1.this.f2284b.d(exifInterfaceF.getThumbnail()), exifInterfaceF);
        }
    }

    class b extends dl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ hp3 f2286a;

        b(hp3 hp3Var) {
            this.f2286a = hp3Var;
        }

        @Override // defpackage.d13
        public void b() {
            this.f2286a.a();
        }
    }

    public bw1(Executor executor, dy2 dy2Var, ContentResolver contentResolver) {
        this.f2283a = executor;
        this.f2284b = dy2Var;
        this.f2285c = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public io0 d(PooledByteBuffer pooledByteBuffer, ExifInterface exifInterface) {
        Pair<Integer, Integer> pairA = go.a(new ey2(pooledByteBuffer));
        int iG = g(exifInterface);
        int iIntValue = pairA != null ? ((Integer) pairA.first).intValue() : -1;
        int iIntValue2 = pairA != null ? ((Integer) pairA.second).intValue() : -1;
        yx yxVarH = yx.H(pooledByteBuffer);
        try {
            io0 io0Var = new io0((yx<PooledByteBuffer>) yxVarH);
            yx.w(yxVarH);
            io0Var.v0(jf0.f23052a);
            io0Var.y0(iG);
            io0Var.C0(iIntValue);
            io0Var.t0(iIntValue2);
            return io0Var;
        } catch (Throwable th) {
            yx.w(yxVarH);
            throw th;
        }
    }

    private int g(ExifInterface exifInterface) {
        return vp1.a(Integer.parseInt(exifInterface.getAttribute(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION)));
    }

    @Override // defpackage.b13
    public void a(w20<io0> w20Var, c13 c13Var) {
        a aVar = new a(w20Var, c13Var.e(), "LocalExifThumbnailProducer", c13Var.getId(), c13Var.c());
        c13Var.g(new b(aVar));
        this.f2283a.execute(aVar);
    }

    boolean e(String str) throws IOException {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.canRead();
    }

    @Nullable
    ExifInterface f(Uri uri) throws Throwable {
        String strA = r44.a(this.f2285c, uri);
        try {
            if (e(strA)) {
                return new ExifInterface(strA);
            }
            return null;
        } catch (IOException unused) {
            return null;
        } catch (StackOverflowError unused2) {
            su0.d(bw1.class, "StackOverflowError in ExifInterface constructor");
            return null;
        }
    }
}
