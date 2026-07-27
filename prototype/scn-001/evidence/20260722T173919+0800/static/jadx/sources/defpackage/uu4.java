package defpackage;

import android.os.Build;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes5.dex */
public class uu4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final uu4 f26895b = new uu4();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ho4 f26896a = b();

    public static uu4 a() {
        return f26895b;
    }

    public final ho4 b() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return new lt4();
        }
        if (i >= 26) {
            if (AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI.equals(qo4.a().f25660a)) {
                return new w25();
            }
            if (AgooConstants.MESSAGE_SYSTEM_SOURCE_OPPO.equals(qo4.a().f25660a)) {
                return new bx4();
            }
            if (AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO.equals(qo4.a().f25660a)) {
                return new w25();
            }
            if ("xiaomi".equals(qo4.a().f25660a)) {
                return new mo4();
            }
        }
        return null;
    }
}
