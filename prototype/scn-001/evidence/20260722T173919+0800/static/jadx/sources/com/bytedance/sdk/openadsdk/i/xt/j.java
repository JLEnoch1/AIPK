package com.bytedance.sdk.openadsdk.i.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.EventListener;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bykv.vk.openvk.api.proto.Result;
import com.bykv.vk.openvk.api.proto.ValueSet;
import defpackage.o95;
import defpackage.xy4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class j<E> extends SparseArray<E> {
    private final ValueSet j;
    private final PluginValueSet xt;

    public j(ValueSet valueSet) {
        this.j = valueSet == null ? xy4.f27907c : valueSet;
        this.xt = o95.f24767c;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [E, java.util.ArrayList, java.util.List] */
    private E j(int i) {
        List list = (E) this.j.objectValue(i, Object.class);
        if (list == null) {
            list = (E) this.xt.objectValue(i, Object.class);
        }
        if (list != null) {
            if (i == 9) {
                if (list == Bridge.class) {
                    return Function.class;
                }
                if (list == ValueSet.class) {
                    return SparseArray.class;
                }
            } else {
                if (list instanceof Bridge) {
                    return (E) new cw((Bridge) list);
                }
                if (list instanceof ValueSet) {
                    return (E) new j((ValueSet) list);
                }
                if (list instanceof EventListener) {
                    return (E) new r((EventListener) list);
                }
                if (list instanceof Result) {
                    return (E) com.bytedance.sdk.openadsdk.i.xt.cw.j.j((Result) list);
                }
                if (list instanceof List) {
                    List list2 = list;
                    if (!list2.isEmpty() && (list2.get(0) instanceof Bridge)) {
                        ?? r0 = (E) new ArrayList();
                        Iterator<E> it = list2.iterator();
                        while (it.hasNext()) {
                            r0.add(new cw((Bridge) it.next()));
                        }
                        return r0;
                    }
                } else if (list instanceof Map) {
                    return (E) com.bytedance.sdk.openadsdk.i.xt.cw.j.r(list);
                }
            }
        }
        return (E) list;
    }

    @Override // android.util.SparseArray
    public boolean contains(int i) {
        return super.contains(i) || this.j.containsKey(i) || this.xt.containsKey(i);
    }

    @Override // android.util.SparseArray
    public E get(int i, E e) {
        E e2 = (E) super.get(i, null);
        if (e2 != null) {
            return e2;
        }
        E eJ = j(i);
        return eJ != null ? eJ : e;
    }

    public j(PluginValueSet pluginValueSet) {
        this.xt = pluginValueSet == null ? o95.f24767c : pluginValueSet;
        this.j = xy4.f27907c;
    }
}
