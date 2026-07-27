package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class l1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static l1 f24329c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f24331b = new ArrayList();

    private l1(Context context) {
        this.f24330a = null;
        this.f24330a = context;
    }

    public static l1 c(Context context) {
        if (f24329c == null) {
            synchronized (l1.class) {
                if (f24329c == null) {
                    f24329c = new l1(context);
                }
            }
        }
        return f24329c;
    }

    public final int a() {
        Intent intentRegisterReceiver = this.f24330a.registerReceiver(null, new IntentFilter((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "034497", new byte[]{32, 63, 67, 82, 9, 41, 55, 92, 108, 106, 53, 52, 73, 84, 72, Framer.ENTER_FRAME_PREFIX, 48, 6, 108, 107, 47, 127, 101, 97, Framer.STDERR_FRAME_PREFIX, 20, 22, 32, 92, 91, 2, 25, 102, 110, Framer.ENTER_FRAME_PREFIX, 5, 23})));
        if (intentRegisterReceiver == null) {
            return -1;
        }
        return intentRegisterReceiver.getIntExtra((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "b9faad", new byte[]{99, 55, 0, 18, 89, 118, 101}), -1);
    }

    public final int b() {
        if (this.f24330a.registerReceiver(null, new IntentFilter((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "f6668b", new byte[]{118, 58, 65, 80, 8, 124, 97, 89, 110, 104, 99, Framer.STDOUT_FRAME_PREFIX, 75, 86, 73, 116, 102, 3, 110, 105, 121, 122, 103, 99, 51, 65, 64, 37, 94, 89, 84, 28, 100, 108, 32, 80, 65}))) == null) {
            return -1;
        }
        return Math.round(((r0.getIntExtra((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "34228b", new byte[]{46, 51, 87, 67, 11}), -1) / r0.getIntExtra((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "cb09c5", new byte[]{97, 99, 66, 65, 89}), -1)) * 100.0f) * 10.0f) / 10;
    }

    public final void d() {
        byte b2;
        int i;
        int iA;
        int iB;
        try {
            b2 = pble.b() != null ? (byte) 1 : (byte) 0;
        } catch (Throwable unused) {
            b2 = -1;
        }
        if (b2 != 1) {
            com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "bc673e", new byte[]{112, 105, 64, 64, 7, Framer.STDERR_FRAME_PREFIX, 103, 71, 115, 100, 123, 67, 68, 87, 24, 119, 115, 91, 84, 115, 114, 117, 80, 80, 63, 102, 115, 75, 105, 96, 51, 104, 75, 3, ei.l, 115, 98, 73, 96, 117, 124, 116, 75, 71});
            return;
        }
        try {
            synchronized (this) {
                iA = a();
                iB = b();
            }
            i = (iA * 10000) + iB;
        } catch (Exception unused2) {
            i = -10001;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf == null) {
            return;
        }
        this.f24331b.add(numValueOf);
        try {
            int size = this.f24331b.size();
            if (size > 20) {
                ArrayList arrayList = new ArrayList(this.f24331b.subList(size - 10, size));
                this.f24331b.clear();
                this.f24331b = arrayList;
            }
        } catch (Throwable unused3) {
        }
    }

    public final synchronized int[] e() {
        int size = this.f24331b.size();
        if (size <= 0) {
            return new int[0];
        }
        if (size == 1) {
            return new int[]{((Integer) this.f24331b.get(0)).intValue()};
        }
        try {
            ArrayList arrayList = this.f24331b;
            int i = size - 10;
            if (i <= 0) {
                i = 0;
            }
            List listSubList = arrayList.subList(i, size);
            int[] iArr = new int[listSubList.size()];
            for (int i2 = 0; i2 < listSubList.size(); i2++) {
                iArr[i2] = ((Integer) listSubList.get(i2)).intValue();
            }
            return iArr;
        } catch (Throwable unused) {
            return new int[0];
        }
    }

    public final int f() {
        Intent intentRegisterReceiver = this.f24330a.registerReceiver(null, new IntentFilter((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "809a2d", new byte[]{40, 60, 78, 7, 2, 122, 63, Framer.STDIN_REQUEST_FRAME_PREFIX, 97, 63, 61, 55, 68, 1, 67, 114, 56, 5, 97, 62, 39, 124, 104, 52, 57, 71, 30, 35, 81, ei.l, 10, 26, 107, 59, 42, 86, 31})));
        if (intentRegisterReceiver == null) {
            return -1;
        }
        int intExtra = intentRegisterReceiver.getIntExtra((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "88c189", new byte[]{58, 46, 17, 81, 18, 61}), -1);
        return (intExtra == 2 || intExtra == 5) ? 1 : 0;
    }
}
