package io.sentry;

import com.huawei.hms.push.constant.RemoteMessageConst;
import defpackage.d12;
import defpackage.kl2;
import defpackage.mf1;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.tl2;
import defpackage.xq1;
import io.sentry.rrweb.RRWebEventType;
import io.sentry.rrweb.RRWebIncrementalSnapshotEvent;
import io.sentry.rrweb.RRWebInteractionEvent;
import io.sentry.rrweb.a;
import io.sentry.rrweb.c;
import io.sentry.rrweb.d;
import io.sentry.rrweb.f;
import io.sentry.rrweb.g;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f22621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<? extends io.sentry.rrweb.b> f22622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Object> f22623c;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f22625b;

        static {
            int[] iArr = new int[RRWebEventType.values().length];
            f22625b = iArr;
            try {
                iArr[RRWebEventType.IncrementalSnapshot.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22625b[RRWebEventType.Meta.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22625b[RRWebEventType.Custom.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[RRWebIncrementalSnapshotEvent.IncrementalSource.values().length];
            f22624a = iArr2;
            try {
                iArr2[RRWebIncrementalSnapshotEvent.IncrementalSource.MouseInteraction.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22624a[RRWebIncrementalSnapshotEvent.IncrementalSource.TouchMove.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static final class b implements xq1<c0> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c0 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            c0 c0Var = new c0();
            kl2Var.beginObject();
            ArrayList arrayList = null;
            HashMap map = null;
            Integer numW = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("segment_id")) {
                    numW = kl2Var.W();
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    kl2Var.a0(mf1Var, map, strNextName);
                }
            }
            kl2Var.endObject();
            kl2Var.setLenient(true);
            List list = (List) kl2Var.x0();
            kl2Var.setLenient(false);
            if (list != null) {
                arrayList = new ArrayList(list.size());
                for (Object obj : list) {
                    if (obj instanceof Map) {
                        Map map2 = (Map) obj;
                        d12 d12Var = new d12(map2);
                        for (Map.Entry entry : map2.entrySet()) {
                            String str = (String) entry.getKey();
                            Object value = entry.getValue();
                            if (str.equals("type")) {
                                RRWebEventType rRWebEventType = RRWebEventType.values()[((Integer) value).intValue()];
                                int i = a.f22625b[rRWebEventType.ordinal()];
                                if (i == 1) {
                                    Map mapEmptyMap = (Map) map2.get("data");
                                    if (mapEmptyMap == null) {
                                        mapEmptyMap = Collections.emptyMap();
                                    }
                                    Integer num = (Integer) mapEmptyMap.get("source");
                                    if (num != null) {
                                        RRWebIncrementalSnapshotEvent.IncrementalSource incrementalSource = RRWebIncrementalSnapshotEvent.IncrementalSource.values()[num.intValue()];
                                        int i2 = a.f22624a[incrementalSource.ordinal()];
                                        if (i2 == 1) {
                                            arrayList.add(new RRWebInteractionEvent.a().a(d12Var, mf1Var));
                                        } else if (i2 != 2) {
                                            mf1Var.c(SentryLevel.DEBUG, "Unsupported rrweb incremental snapshot type %s", incrementalSource);
                                        } else {
                                            arrayList.add(new c.a().a(d12Var, mf1Var));
                                        }
                                    }
                                } else if (i == 2) {
                                    arrayList.add(new d.a().a(d12Var, mf1Var));
                                } else if (i != 3) {
                                    mf1Var.c(SentryLevel.DEBUG, "Unsupported rrweb event type %s", rRWebEventType);
                                } else {
                                    Map mapEmptyMap2 = (Map) map2.get("data");
                                    if (mapEmptyMap2 == null) {
                                        mapEmptyMap2 = Collections.emptyMap();
                                    }
                                    String str2 = (String) mapEmptyMap2.get(RemoteMessageConst.Notification.TAG);
                                    if (str2 != null) {
                                        switch (str2) {
                                            case "performanceSpan":
                                                arrayList.add(new f.a().a(d12Var, mf1Var));
                                                break;
                                            case "video":
                                                arrayList.add(new g.a().a(d12Var, mf1Var));
                                                break;
                                            case "breadcrumb":
                                                arrayList.add(new a.C0695a().a(d12Var, mf1Var));
                                                break;
                                            default:
                                                mf1Var.c(SentryLevel.DEBUG, "Unsupported rrweb event type %s", rRWebEventType);
                                                break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            c0Var.c(numW);
            c0Var.b(arrayList);
            c0Var.d(map);
            return c0Var;
        }
    }

    public List<? extends io.sentry.rrweb.b> a() {
        return this.f22622b;
    }

    public void b(List<? extends io.sentry.rrweb.b> list) {
        this.f22622b = list;
    }

    public void c(Integer num) {
        this.f22621a = num;
    }

    public void d(Map<String, Object> map) {
        this.f22623c = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c0.class != obj.getClass()) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return tl2.a(this.f22621a, c0Var.f22621a) && tl2.a(this.f22622b, c0Var.f22622b);
    }

    public int hashCode() {
        return tl2.b(this.f22621a, this.f22622b);
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f22621a != null) {
            pl2Var.f("segment_id").j(this.f22621a);
        }
        Map<String, Object> map = this.f22623c;
        if (map != null) {
            for (String str : map.keySet()) {
                pl2Var.f(str).d(mf1Var, this.f22623c.get(str));
            }
        }
        pl2Var.endObject();
        pl2Var.setLenient(true);
        if (this.f22621a != null) {
            pl2Var.i("\n");
        }
        List<? extends io.sentry.rrweb.b> list = this.f22622b;
        if (list != null) {
            pl2Var.d(mf1Var, list);
        }
        pl2Var.setLenient(false);
    }
}
