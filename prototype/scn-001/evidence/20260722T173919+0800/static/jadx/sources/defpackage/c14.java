package defpackage;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface c14 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f2368c;

        public a(String str, int i, byte[] bArr) {
            this.f2366a = str;
            this.f2367b = i;
            this.f2368c = bArr;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f2370b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<a> f2371c;
        public final byte[] d;

        public b(int i, @Nullable String str, @Nullable List<a> list, byte[] bArr) {
            this.f2369a = i;
            this.f2370b = str;
            this.f2371c = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
            this.d = bArr;
        }
    }

    public interface c {
        SparseArray<c14> a();

        @Nullable
        c14 b(int i, b bVar);
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f2372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f2373b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f2374c;
        private int d;
        private String e;

        public d(int i, int i2) {
            this(Integer.MIN_VALUE, i, i2);
        }

        private void d() {
            if (this.d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public void a() {
            int i = this.d;
            this.d = i == Integer.MIN_VALUE ? this.f2373b : i + this.f2374c;
            this.e = this.f2372a + this.d;
        }

        public String b() {
            d();
            return this.e;
        }

        public int c() {
            d();
            return this.d;
        }

        public d(int i, int i2, int i3) {
            String str;
            if (i != Integer.MIN_VALUE) {
                str = i + HXBridgeUtil.SPLIT_MARK;
            } else {
                str = "";
            }
            this.f2372a = str;
            this.f2373b = i2;
            this.f2374c = i3;
            this.d = Integer.MIN_VALUE;
            this.e = "";
        }
    }

    void a(cq2 cq2Var, int i) throws ParserException;

    void b(wx3 wx3Var, ps0 ps0Var, d dVar);

    void c();
}
