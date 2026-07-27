package io.sentry.rrweb;

import defpackage.kl2;
import defpackage.mf1;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.xq1;
import io.sentry.rrweb.RRWebIncrementalSnapshotEvent;
import io.sentry.rrweb.b;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class RRWebInteractionEvent extends RRWebIncrementalSnapshotEvent implements pr1 {
    private InteractionType d;
    private int e;
    private float f;
    private float g;
    private int h;
    private int i;
    private Map<String, Object> j;
    private Map<String, Object> k;

    public enum InteractionType implements pr1 {
        MouseUp,
        MouseDown,
        Click,
        ContextMenu,
        DblClick,
        Focus,
        Blur,
        TouchStart,
        TouchMove_Departed,
        TouchEnd,
        TouchCancel;

        public static final class a implements xq1<InteractionType> {
            @Override // defpackage.xq1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public InteractionType a(kl2 kl2Var, mf1 mf1Var) throws Exception {
                return InteractionType.values()[kl2Var.nextInt()];
            }
        }

        @Override // defpackage.pr1
        public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
            pl2Var.a(ordinal());
        }
    }

    public static final class a implements xq1<RRWebInteractionEvent> {
        private void c(RRWebInteractionEvent rRWebInteractionEvent, kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            RRWebIncrementalSnapshotEvent.a aVar = new RRWebIncrementalSnapshotEvent.a();
            kl2Var.beginObject();
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "x":
                        rRWebInteractionEvent.f = kl2Var.e0();
                        break;
                    case "y":
                        rRWebInteractionEvent.g = kl2Var.e0();
                        break;
                    case "id":
                        rRWebInteractionEvent.e = kl2Var.nextInt();
                        break;
                    case "type":
                        rRWebInteractionEvent.d = (InteractionType) kl2Var.X(mf1Var, new InteractionType.a());
                        break;
                    case "pointerType":
                        rRWebInteractionEvent.h = kl2Var.nextInt();
                        break;
                    case "pointerId":
                        rRWebInteractionEvent.i = kl2Var.nextInt();
                        break;
                    default:
                        if (!aVar.a(rRWebInteractionEvent, strNextName, kl2Var, mf1Var)) {
                            if (map == null) {
                                map = new HashMap();
                            }
                            kl2Var.a0(mf1Var, map, strNextName);
                            break;
                        } else {
                            break;
                        }
                        break;
                }
            }
            rRWebInteractionEvent.p(map);
            kl2Var.endObject();
        }

        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RRWebInteractionEvent a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            kl2Var.beginObject();
            RRWebInteractionEvent rRWebInteractionEvent = new RRWebInteractionEvent();
            b.a aVar = new b.a();
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("data")) {
                    c(rRWebInteractionEvent, kl2Var, mf1Var);
                } else if (!aVar.a(rRWebInteractionEvent, strNextName, kl2Var, mf1Var)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    kl2Var.a0(mf1Var, map, strNextName);
                }
            }
            rRWebInteractionEvent.t(map);
            kl2Var.endObject();
            return rRWebInteractionEvent;
        }
    }

    public RRWebInteractionEvent() {
        super(RRWebIncrementalSnapshotEvent.IncrementalSource.MouseInteraction);
        this.h = 2;
    }

    private void o(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        new RRWebIncrementalSnapshotEvent.b().a(this, pl2Var, mf1Var);
        pl2Var.f("type").d(mf1Var, this.d);
        pl2Var.f("id").a(this.e);
        pl2Var.f("x").b(this.f);
        pl2Var.f("y").b(this.g);
        pl2Var.f("pointerType").a(this.h);
        pl2Var.f("pointerId").a(this.i);
        Map<String, Object> map = this.k;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.k.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    public void p(Map<String, Object> map) {
        this.k = map;
    }

    public void q(int i) {
        this.e = i;
    }

    public void r(InteractionType interactionType) {
        this.d = interactionType;
    }

    public void s(int i) {
        this.i = i;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        new b.C0696b().a(this, pl2Var, mf1Var);
        pl2Var.f("data");
        o(pl2Var, mf1Var);
        Map<String, Object> map = this.j;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.j.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    public void t(Map<String, Object> map) {
        this.j = map;
    }

    public void u(float f) {
        this.f = f;
    }

    public void v(float f) {
        this.g = f;
    }
}
