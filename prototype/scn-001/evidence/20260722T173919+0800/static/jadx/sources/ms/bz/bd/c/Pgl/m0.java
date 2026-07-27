package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.view.InputDeviceCompat;
import java.util.HashMap;
import java.util.Map;
import ms.bz.bd.c.Pgl.n0;

/* JADX INFO: loaded from: classes5.dex */
public final class m0 implements n0.pgla {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f24332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f24333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pblu f24334c;

    m0(pblu pbluVar, Context context, long j) {
        if (context == null) {
            throw new NullPointerException("context could not be null");
        }
        this.f24334c = pbluVar;
        this.f24333b = context.getApplicationContext();
        this.f24332a = j;
    }

    @Override // ms.bz.bd.c.Pgl.n0.pgla
    public final Map<String, String> a(String str, byte[] bArr) {
        HashMap map = new HashMap();
        if (str != null && str.length() != 0) {
            long j = this.f24332a;
            int i = pbly.f24383b;
            String[] strArr = (String[]) com.volcengine.mobsecBiz.matrix.pgla.a(33554438, 0, j, str, bArr);
            if (strArr != null && strArr.length % 2 == 0) {
                for (int i2 = 0; i2 < strArr.length; i2 += 2) {
                    String str2 = strArr[i2];
                    String str3 = strArr[i2 + 1];
                    if (str2 != null && str3 != null) {
                        map.put(str2, str3);
                    }
                }
            }
        }
        return map;
    }

    @Override // ms.bz.bd.c.Pgl.n0.pgla
    public final void b(String str) {
        if (this.f24332a == -1 || TextUtils.isEmpty(str)) {
            return;
        }
        long j = this.f24332a;
        Context context = this.f24333b;
        int i = pbly.f24383b;
        com.volcengine.mobsecBiz.matrix.pgla.a(InputDeviceCompat.SOURCE_HDMI, 0, j, str, context);
    }

    @Override // ms.bz.bd.c.Pgl.n0.pgla
    public final void c(String str) {
        this.f24334c.f24376c = str;
        long j = this.f24332a;
        if (j != -1) {
            Context context = this.f24333b;
            int i = pbly.f24383b;
            com.volcengine.mobsecBiz.matrix.pgla.a(33554434, 0, j, str, context);
        }
    }
}
