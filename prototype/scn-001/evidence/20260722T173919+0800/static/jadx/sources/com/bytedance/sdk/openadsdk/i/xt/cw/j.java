package com.bytedance.sdk.openadsdk.i.xt.cw;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.EventListener;
import com.bykv.vk.openvk.api.proto.Result;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.i.xt.cw;
import com.bytedance.sdk.openadsdk.i.xt.r;
import com.bytedance.sdk.openadsdk.i.xt.up;
import com.bytedance.sdk.openadsdk.i.xt.xt;
import defpackage.xk5;
import defpackage.xy4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.LongSupplier;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    public static Object cw(Object obj) {
        final HashMap map = new HashMap();
        ((Map) obj).forEach(new BiConsumer<Object, Object>() { // from class: com.bytedance.sdk.openadsdk.i.xt.cw.j.2
            @Override // java.util.function.BiConsumer
            public void accept(Object obj2, Object obj3) {
                if (obj3 instanceof Function) {
                    if ((obj3 instanceof LongSupplier) && ((LongSupplier) obj3).getAsLong() == -99999981) {
                        map.put(obj2, new up((Function) obj3));
                        return;
                    } else {
                        map.put(obj2, new xt((Function) obj3));
                        return;
                    }
                }
                if (obj3 instanceof SparseArray) {
                    map.put(obj2, j.xt((SparseArray<Object>) obj3));
                    return;
                }
                if (obj3 == Function.class) {
                    map.put(obj2, Bridge.class);
                } else if (obj3 == SparseArray.class) {
                    map.put(obj2, ValueSet.class);
                } else {
                    map.put(obj2, obj3);
                }
            }
        });
        return map;
    }

    public static Result j(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        ValueSet valueSetK = xy4.j(sparseArray).k();
        return xk5.a().b(valueSetK.intValue(-999900)).d(valueSetK.stringValue(-999901)).e(valueSetK.booleanValue(-999903)).c(xt((SparseArray<Object>) valueSetK.objectValue(-999902, SparseArray.class))).f();
    }

    public static Object r(Object obj) {
        final HashMap map = new HashMap();
        ((Map) obj).forEach(new BiConsumer<Object, Object>() { // from class: com.bytedance.sdk.openadsdk.i.xt.cw.j.3
            @Override // java.util.function.BiConsumer
            public void accept(Object obj2, Object obj3) {
                if (obj3 instanceof Bridge) {
                    map.put(obj2, new cw((Bridge) obj3));
                    return;
                }
                if (obj3 instanceof ValueSet) {
                    map.put(obj2, new com.bytedance.sdk.openadsdk.i.xt.j((ValueSet) obj3));
                    return;
                }
                if (obj3 instanceof EventListener) {
                    map.put(obj2, new r((EventListener) obj3));
                    return;
                }
                if (obj3 == Bridge.class) {
                    map.put(obj2, Function.class);
                } else if (obj3 == ValueSet.class) {
                    map.put(obj2, SparseArray.class);
                } else {
                    map.put(obj2, obj3);
                }
            }
        });
        return map;
    }

    public static ValueSet xt(SparseArray<Object> sparseArray) {
        SparseArray<Object> sparseArrayJ;
        if (sparseArray == null) {
            return null;
        }
        xy4 xy4VarA = xy4.a();
        for (int i = 0; i < sparseArray.size(); i++) {
            int iKeyAt = sparseArray.keyAt(i);
            j(xy4VarA, iKeyAt, sparseArray.get(iKeyAt));
        }
        if ((sparseArray instanceof com.bytedance.sdk.openadsdk.i.xt) && (sparseArrayJ = ((com.bytedance.sdk.openadsdk.i.xt) sparseArray).j()) != null && sparseArrayJ.size() > 0) {
            for (int i2 = 0; i2 < sparseArrayJ.size(); i2++) {
                int iKeyAt2 = sparseArrayJ.keyAt(i2);
                j(xy4VarA, iKeyAt2, sparseArrayJ.get(iKeyAt2));
            }
        }
        return xy4VarA.k();
    }

    private static void j(xy4 xy4Var, int i, final Object obj) {
        boolean z = obj instanceof Function;
        if (z) {
            if ((obj instanceof LongSupplier) && ((LongSupplier) obj).getAsLong() == -99999981) {
                xy4Var.g(i, new up((Function) obj));
                return;
            } else {
                xy4Var.g(i, new xt((Function) obj));
                return;
            }
        }
        if (obj instanceof SparseArray) {
            if (i == -99999979) {
                xy4Var.g(i, j((SparseArray<Object>) obj));
                return;
            } else {
                xy4Var.g(i, xt((SparseArray<Object>) obj));
                return;
            }
        }
        if ((obj instanceof Supplier) && !z && !(obj instanceof ValueSet)) {
            xy4Var.g(i, new Supplier<Object>() { // from class: com.bytedance.sdk.openadsdk.i.xt.cw.j.1
                @Override // java.util.function.Supplier
                public Object get() {
                    return j.xt(((Supplier) obj).get());
                }
            });
            return;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (!list.isEmpty() && (list.get(0) instanceof Function)) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new xt((Function) it.next()));
                }
                xy4Var.g(i, arrayList);
                return;
            }
            xy4Var.g(i, obj);
            return;
        }
        if (obj instanceof Map) {
            xy4Var.g(i, cw(obj));
        } else {
            xy4Var.g(i, obj);
        }
    }

    public static Object xt(Object obj) {
        if (obj instanceof Function) {
            return new xt((Function) obj);
        }
        if (obj instanceof SparseArray) {
            return xt((SparseArray<Object>) obj);
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (list.isEmpty() || !(list.get(0) instanceof Function)) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new xt((Function) it.next()));
            }
            return arrayList;
        }
        if (obj instanceof Map) {
            return cw(obj);
        }
        if (obj == Function.class) {
            return Bridge.class;
        }
        return obj == SparseArray.class ? ValueSet.class : obj;
    }

    public static SparseArray<Object> j(Function<SparseArray<Object>, Object> function) {
        if (function == null) {
            return new SparseArray<>();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, -99999986);
        sparseArray.put(-99999985, SparseArray.class);
        Object objApply = function.apply(sparseArray);
        if (objApply instanceof SparseArray) {
            return (SparseArray) objApply;
        }
        return new SparseArray<>();
    }

    public static Object j(Object obj) {
        if (obj instanceof Bridge) {
            return new cw((Bridge) obj);
        }
        if (obj instanceof ValueSet) {
            return new com.bytedance.sdk.openadsdk.i.xt.j((ValueSet) obj);
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (list.isEmpty() || !(list.get(0) instanceof Bridge)) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new cw((Bridge) it.next()));
            }
            return arrayList;
        }
        if (obj instanceof Map) {
            return r(obj);
        }
        if (obj == Bridge.class) {
            return Function.class;
        }
        return obj == ValueSet.class ? SparseArray.class : obj;
    }

    public static SparseArray<Object> j(Result result) {
        if (result == null) {
            return null;
        }
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-999900, Integer.valueOf(result.code()));
        sparseArray.put(-999901, result.message());
        sparseArray.put(-999903, Boolean.valueOf(result.isSuccess()));
        sparseArray.put(-999902, new com.bytedance.sdk.openadsdk.i.xt.j(result.values()));
        return sparseArray;
    }
}
