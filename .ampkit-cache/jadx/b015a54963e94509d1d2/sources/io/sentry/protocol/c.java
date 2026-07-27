package io.sentry.protocol;

import defpackage.kl2;
import defpackage.mf1;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.xq1;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.g;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f22740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<DebugImage> f22741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Object> f22742c;

    public static final class a implements xq1<c> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            c cVar = new c();
            kl2Var.beginObject();
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("images")) {
                    cVar.f22741b = kl2Var.j0(mf1Var, new DebugImage.a());
                } else if (strNextName.equals("sdk_info")) {
                    cVar.f22740a = (g) kl2Var.X(mf1Var, new g.a());
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    kl2Var.a0(mf1Var, map, strNextName);
                }
            }
            kl2Var.endObject();
            cVar.e(map);
            return cVar;
        }
    }

    public List<DebugImage> c() {
        return this.f22741b;
    }

    public void d(List<DebugImage> list) {
        this.f22741b = list != null ? new ArrayList(list) : null;
    }

    public void e(Map<String, Object> map) {
        this.f22742c = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f22740a != null) {
            pl2Var.f("sdk_info").d(mf1Var, this.f22740a);
        }
        if (this.f22741b != null) {
            pl2Var.f("images").d(mf1Var, this.f22741b);
        }
        Map<String, Object> map = this.f22742c;
        if (map != null) {
            for (String str : map.keySet()) {
                pl2Var.f(str).d(mf1Var, this.f22742c.get(str));
            }
        }
        pl2Var.endObject();
    }
}
