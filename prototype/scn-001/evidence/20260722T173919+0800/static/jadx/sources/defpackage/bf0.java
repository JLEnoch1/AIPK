package defpackage;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry;
import com.google.android.exoplayer2.v0;
import com.google.common.primitives.Ints;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class bf0 implements qd1 {
    private static final int[] d = {8, 13, 11, 2, 0, 1, 7};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f2090c;

    public bf0() {
        this(0, true);
    }

    private static void b(int i, List<Integer> list) {
        if (Ints.i(d, i) == -1 || list.contains(Integer.valueOf(i))) {
            return;
        }
        list.add(Integer.valueOf(i));
    }

    @Nullable
    @SuppressLint({"SwitchIntDef"})
    private ns0 d(int i, v0 v0Var, @Nullable List<v0> list, wx3 wx3Var) {
        if (i == 0) {
            return new s0();
        }
        if (i == 1) {
            return new w0();
        }
        if (i == 2) {
            return new m5();
        }
        if (i == 7) {
            return new gc2(0, 0L);
        }
        if (i == 8) {
            return e(wx3Var, v0Var, list);
        }
        if (i == 11) {
            return f(this.f2089b, this.f2090c, v0Var, list, wx3Var);
        }
        if (i != 13) {
            return null;
        }
        return new ld4(v0Var.f10201c, wx3Var);
    }

    private static k21 e(wx3 wx3Var, v0 v0Var, @Nullable List<v0> list) {
        int i = g(v0Var) ? 4 : 0;
        if (list == null) {
            list = Collections.emptyList();
        }
        return new k21(i, wx3Var, null, list);
    }

    private static b14 f(int i, boolean z, v0 v0Var, @Nullable List<v0> list, wx3 wx3Var) {
        int i2 = i | 16;
        if (list != null) {
            i2 |= 32;
        } else {
            list = z ? Collections.singletonList(new v0.b().g0("application/cea-608").G()) : Collections.emptyList();
        }
        String str = v0Var.i;
        if (!TextUtils.isEmpty(str)) {
            if (!eb2.b(str, "audio/mp4a-latm")) {
                i2 |= 2;
            }
            if (!eb2.b(str, "video/avc")) {
                i2 |= 4;
            }
        }
        return new b14(2, wx3Var, new ch0(i2, list));
    }

    private static boolean g(v0 v0Var) {
        Metadata metadata = v0Var.j;
        if (metadata == null) {
            return false;
        }
        for (int i = 0; i < metadata.e(); i++) {
            if (metadata.d(i) instanceof HlsTrackMetadataEntry) {
                return !((HlsTrackMetadataEntry) r2).f9768c.isEmpty();
            }
        }
        return false;
    }

    private static boolean h(ns0 ns0Var, os0 os0Var) throws IOException {
        try {
            boolean zE = ns0Var.e(os0Var);
            os0Var.e();
            return zE;
        } catch (EOFException unused) {
            os0Var.e();
            return false;
        } catch (Throwable th) {
            os0Var.e();
            throw th;
        }
    }

    @Override // defpackage.qd1
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public tq a(Uri uri, v0 v0Var, @Nullable List<v0> list, wx3 wx3Var, Map<String, List<String>> map, os0 os0Var, qx2 qx2Var) throws IOException {
        int iA = bw0.a(v0Var.l);
        int iB = bw0.b(map);
        int iC = bw0.c(uri);
        int[] iArr = d;
        ArrayList arrayList = new ArrayList(iArr.length);
        b(iA, arrayList);
        b(iB, arrayList);
        b(iC, arrayList);
        for (int i : iArr) {
            b(i, arrayList);
        }
        os0Var.e();
        ns0 ns0Var = null;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            int iIntValue = ((Integer) arrayList.get(i2)).intValue();
            ns0 ns0Var2 = (ns0) mf.e(d(iIntValue, v0Var, list, wx3Var));
            if (h(ns0Var2, os0Var)) {
                return new tq(ns0Var2, v0Var, wx3Var);
            }
            if (ns0Var == null && (iIntValue == iA || iIntValue == iB || iIntValue == iC || iIntValue == 11)) {
                ns0Var = ns0Var2;
            }
        }
        return new tq((ns0) mf.e(ns0Var), v0Var, wx3Var);
    }

    public bf0(int i, boolean z) {
        this.f2089b = i;
        this.f2090c = z;
    }
}
