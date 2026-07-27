package defpackage;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.fluttercandies.photo_manager.constant.AssetType;
import com.fluttercandies.photo_manager.core.entity.filter.CommonFilterOption;
import com.fluttercandies.photo_manager.core.entity.filter.CustomOption;
import com.litepal_n.parser.LitePalParser;
import com.umeng.analytics.pro.bx;
import defpackage.ww0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.o;
import xyz.adscope.common.v2.persistent.db.IBaseDBOperator;

/* JADX INFO: loaded from: classes3.dex */
public final class u40 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u40 f26706a = new u40();

    private u40() {
    }

    private final ww0 f(Map<?, ?> map) {
        ww0 ww0Var = new ww0();
        Object obj = map.get("title");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
        ww0Var.f(((Boolean) obj).booleanValue());
        Object obj2 = map.get("size");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        Map map2 = (Map) obj2;
        ww0.c cVar = new ww0.c();
        Object obj3 = map2.get("minWidth");
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.Int");
        cVar.j(((Integer) obj3).intValue());
        Object obj4 = map2.get("maxWidth");
        pn1.d(obj4, "null cannot be cast to non-null type kotlin.Int");
        cVar.h(((Integer) obj4).intValue());
        Object obj5 = map2.get("minHeight");
        pn1.d(obj5, "null cannot be cast to non-null type kotlin.Int");
        cVar.i(((Integer) obj5).intValue());
        Object obj6 = map2.get("maxHeight");
        pn1.d(obj6, "null cannot be cast to non-null type kotlin.Int");
        cVar.g(((Integer) obj6).intValue());
        Object obj7 = map2.get("ignoreSize");
        pn1.d(obj7, "null cannot be cast to non-null type kotlin.Boolean");
        cVar.f(((Boolean) obj7).booleanValue());
        ww0Var.g(cVar);
        Object obj8 = map.get("duration");
        pn1.d(obj8, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        Map map3 = (Map) obj8;
        ww0.b bVar = new ww0.b();
        pn1.d(map3.get("min"), "null cannot be cast to non-null type kotlin.Int");
        bVar.f(((Integer) r3).intValue());
        pn1.d(map3.get("max"), "null cannot be cast to non-null type kotlin.Int");
        bVar.e(((Integer) r3).intValue());
        Object obj9 = map3.get("allowNullable");
        pn1.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
        bVar.d(((Boolean) obj9).booleanValue());
        ww0Var.e(bVar);
        return ww0Var;
    }

    public final Map<String, Object> a(of ofVar) {
        pn1.f(ofVar, "entity");
        HashMap mapJ = b0.j(k14.a("id", String.valueOf(ofVar.e())), k14.a("duration", Long.valueOf(ofVar.c() / ((long) 1000))), k14.a("type", Integer.valueOf(ofVar.getType())), k14.a("createDt", Long.valueOf(ofVar.a())), k14.a(MediaFormat.KEY_WIDTH, Integer.valueOf(ofVar.n())), k14.a(MediaFormat.KEY_HEIGHT, Integer.valueOf(ofVar.d())), k14.a("orientation", Integer.valueOf(ofVar.j())), k14.a("modifiedDt", Long.valueOf(ofVar.i())), k14.a("lat", ofVar.f()), k14.a("lng", ofVar.g()), k14.a("title", ofVar.b()), k14.a("relativePath", ofVar.l()));
        if (ofVar.h() != null) {
            mapJ.put("mimeType", ofVar.h());
        }
        return mapJ;
    }

    public final Map<String, Object> b(List<of> list) {
        pn1.f(list, LitePalParser.NODE_LIST);
        ArrayList arrayList = new ArrayList();
        Iterator<of> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return a0.f(k14.a("data", arrayList));
    }

    public final Map<String, Object> c(List<qf> list) {
        pn1.f(list, LitePalParser.NODE_LIST);
        ArrayList arrayList = new ArrayList();
        for (qf qfVar : list) {
            if (qfVar.a() != 0) {
                Map mapL = b0.l(k14.a("id", qfVar.b()), k14.a("name", qfVar.d()), k14.a("assetCount", Integer.valueOf(qfVar.a())), k14.a("isAll", Boolean.valueOf(qfVar.e())));
                if (qfVar.c() != null) {
                    Long lC = qfVar.c();
                    pn1.c(lC);
                    mapL.put("modified", lC);
                }
                arrayList.add(mapL);
            }
        }
        return a0.f(k14.a("data", arrayList));
    }

    public final x80 d(Map<?, ?> map) {
        pn1.f(map, "map");
        return new x80(Long.parseLong(String.valueOf(map.get("min"))), Long.parseLong(String.valueOf(map.get("max"))), Boolean.parseBoolean(String.valueOf(map.get("ignore"))));
    }

    public final xw0 e(Map<?, ?> map) {
        pn1.f(map, "map");
        Object obj = map.get("type");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj).intValue();
        Object obj2 = map.get(MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        Map map2 = (Map) obj2;
        if (iIntValue == 0) {
            return new CommonFilterOption(map2);
        }
        if (iIntValue == 1) {
            return new CustomOption(map2);
        }
        throw new IllegalStateException("Unknown type " + iIntValue + " for filter option.");
    }

    public final List<vo2> g(List<?> list) {
        pn1.f(list, "orders");
        ArrayList arrayList = new ArrayList();
        if (list.isEmpty()) {
            return o.f(new vo2(bx.d, false));
        }
        for (Object obj : list) {
            pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            Map map = (Map) obj;
            Object obj2 = map.get("type");
            pn1.d(obj2, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj2).intValue();
            Object obj3 = map.get(IBaseDBOperator.ORDER_BY_ASC);
            pn1.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
            String str = iIntValue != 0 ? iIntValue != 1 ? null : "date_modified" : "date_added";
            if (str != null) {
                arrayList.add(new vo2(str, zBooleanValue));
            }
        }
        return arrayList;
    }

    public final ww0 h(Map<?, ?> map, AssetType assetType) {
        pn1.f(map, "map");
        pn1.f(assetType, "type");
        String lowerCase = assetType.name().toLowerCase(Locale.ROOT);
        pn1.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (map.containsKey(lowerCase)) {
            Object obj = map.get(lowerCase);
            if (obj instanceof Map) {
                return f((Map) obj);
            }
        }
        return new ww0();
    }
}
