package defpackage;

import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class da4 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f20072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f20073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f20074c;
    private String d;
    private Double e;
    private Double f;
    private Double g;
    private Double h;
    private String i;
    private Double j;
    private List<da4> k;
    private Map<String, Object> l;

    public static final class a implements xq1<da4> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public da4 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            da4 da4Var = new da4();
            kl2Var.beginObject();
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "rendering_system":
                        da4Var.f20072a = kl2Var.f0();
                        break;
                    case "identifier":
                        da4Var.f20074c = kl2Var.f0();
                        break;
                    case "height":
                        da4Var.f = kl2Var.v();
                        break;
                    case "x":
                        da4Var.g = kl2Var.v();
                        break;
                    case "y":
                        da4Var.h = kl2Var.v();
                        break;
                    case "tag":
                        da4Var.d = kl2Var.f0();
                        break;
                    case "type":
                        da4Var.f20073b = kl2Var.f0();
                        break;
                    case "alpha":
                        da4Var.j = kl2Var.v();
                        break;
                    case "width":
                        da4Var.e = kl2Var.v();
                        break;
                    case "children":
                        da4Var.k = kl2Var.j0(mf1Var, this);
                        break;
                    case "visibility":
                        da4Var.i = kl2Var.f0();
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        kl2Var.a0(mf1Var, map, strNextName);
                        break;
                }
            }
            kl2Var.endObject();
            da4Var.q(map);
            return da4Var;
        }
    }

    public String getIdentifier() {
        return this.f20074c;
    }

    public String getType() {
        return this.f20073b;
    }

    public void l(Double d) {
        this.j = d;
    }

    public void m(List<da4> list) {
        this.k = list;
    }

    public void n(Double d) {
        this.f = d;
    }

    public void o(String str) {
        this.f20074c = str;
    }

    public void p(String str) {
        this.f20073b = str;
    }

    public void q(Map<String, Object> map) {
        this.l = map;
    }

    public void r(String str) {
        this.i = str;
    }

    public void s(Double d) {
        this.e = d;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f20072a != null) {
            pl2Var.f("rendering_system").h(this.f20072a);
        }
        if (this.f20073b != null) {
            pl2Var.f("type").h(this.f20073b);
        }
        if (this.f20074c != null) {
            pl2Var.f("identifier").h(this.f20074c);
        }
        if (this.d != null) {
            pl2Var.f(RemoteMessageConst.Notification.TAG).h(this.d);
        }
        if (this.e != null) {
            pl2Var.f(MediaFormat.KEY_WIDTH).j(this.e);
        }
        if (this.f != null) {
            pl2Var.f(MediaFormat.KEY_HEIGHT).j(this.f);
        }
        if (this.g != null) {
            pl2Var.f("x").j(this.g);
        }
        if (this.h != null) {
            pl2Var.f("y").j(this.h);
        }
        if (this.i != null) {
            pl2Var.f(RemoteMessageConst.Notification.VISIBILITY).h(this.i);
        }
        if (this.j != null) {
            pl2Var.f("alpha").j(this.j);
        }
        List<da4> list = this.k;
        if (list != null && !list.isEmpty()) {
            pl2Var.f("children").d(mf1Var, this.k);
        }
        Map<String, Object> map = this.l;
        if (map != null) {
            for (String str : map.keySet()) {
                pl2Var.f(str).d(mf1Var, this.l.get(str));
            }
        }
        pl2Var.endObject();
    }

    public void t(Double d) {
        this.g = d;
    }

    public void u(Double d) {
        this.h = d;
    }
}
