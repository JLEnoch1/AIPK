package com.bytedance.sdk.openadsdk.i.cw.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class m implements Function<SparseArray<Object>, Object> {
    private Function<SparseArray<Object>, Object> j;

    public m(Function<SparseArray<Object>, Object> function) {
        Function<SparseArray<Object>, Object> function2 = o95.d;
        this.j = function2;
        this.j = function == null ? function2 : function;
    }

    public boolean cw() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 241105);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.j.apply(sparseArray)).booleanValue();
    }

    public String j() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 241103);
        sparseArray.put(-99999985, String.class);
        return (String) this.j.apply(sparseArray);
    }

    public boolean m() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 241106);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.j.apply(sparseArray)).booleanValue();
    }

    public List<m> r() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 241108);
        sparseArray.put(-99999985, List.class);
        List arrayList = (List) this.j.apply(sparseArray);
        if (arrayList == null) {
            arrayList = new ArrayList(0);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new m(com.bytedance.sdk.openadsdk.p.cw.j(it.next())));
        }
        return arrayList2;
    }

    public boolean up() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 241107);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.j.apply(sparseArray)).booleanValue();
    }

    public String xt() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 241104);
        sparseArray.put(-99999985, String.class);
        return (String) this.j.apply(sparseArray);
    }

    public void j(m mVar) {
        SparseArray sparseArray = new SparseArray(3);
        sparseArray.put(0, mVar);
        sparseArray.put(-99999987, 241101);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void j(boolean z) {
        SparseArray sparseArray = new SparseArray(3);
        sparseArray.put(0, Boolean.valueOf(z));
        sparseArray.put(-99999987, 241102);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        int iIntValue = pluginValueSetK.intValue(-99999987);
        pluginValueSetK.objectValue(-99999985, Class.class);
        if (iIntValue != -99999986) {
            switch (iIntValue) {
                case 241101:
                    j(new m((Function) pluginValueSetK.objectValue(0, Function.class)));
                    return null;
                case 241102:
                    j(pluginValueSetK.booleanValue(0));
                    return null;
                case 241103:
                    return j();
                case 241104:
                    return xt();
                case 241105:
                    return Boolean.class.cast(Boolean.valueOf(cw()));
                case 241106:
                    return Boolean.class.cast(Boolean.valueOf(m()));
                case 241107:
                    return Boolean.class.cast(Boolean.valueOf(up()));
                case 241108:
                    return r();
                default:
                    return null;
            }
        }
        return new SparseArray();
    }
}
