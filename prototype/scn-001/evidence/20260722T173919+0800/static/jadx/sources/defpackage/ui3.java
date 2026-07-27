package defpackage;

import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class ui3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f26804a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final void a(JSONObject jSONObject, ni3 ni3Var) {
            pn1.f(jSONObject, RemoteMessageConst.MessageBody.PARAM);
            pn1.f(ni3Var, "shareCompleteHandler");
            new pi3(ni3Var).a(jSONObject);
        }
    }
}
