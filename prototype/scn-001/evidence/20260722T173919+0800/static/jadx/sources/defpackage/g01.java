package defpackage;

import android.content.Context;
import com.umeng.analytics.pro.f;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class g01 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f21411a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public static /* synthetic */ Pair b(a aVar, Context context, BinaryMessenger binaryMessenger, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "m.zcygov.cn";
            }
            return aVar.a(context, binaryMessenger, str);
        }

        public final Pair<f01, mh0> a(Context context, BinaryMessenger binaryMessenger, String str) {
            pn1.f(context, f.X);
            pn1.f(binaryMessenger, "messenger");
            pn1.f(str, "channelName");
            MethodChannel methodChannel = new MethodChannel(binaryMessenger, str);
            return k14.a(f01.f.a(context, methodChannel), new mh0(p01.f25093c.a(context, methodChannel)));
        }
    }
}
