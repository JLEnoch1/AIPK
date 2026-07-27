package defpackage;

import freemarker.core.Environment;
import freemarker.template.TemplateModelException;
import freemarker.template.h;
import freemarker.template.j;
import freemarker.template.k;
import freemarker.template.l;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class ga0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class f21497a = Object.class;

    public static Object a(l lVar) throws TemplateModelException {
        return c(lVar, false);
    }

    private static Object b(l lVar, l lVar2, boolean z) throws TemplateModelException {
        if (lVar instanceof e5) {
            return ((e5) lVar).getAdaptedObject(f21497a);
        }
        if (lVar instanceof rg4) {
            return ((rg4) lVar).getWrappedObject();
        }
        if (lVar == lVar2) {
            return null;
        }
        if (lVar instanceof nu3) {
            return ((nu3) lVar).getAsString();
        }
        if (lVar instanceof lu3) {
            return ((lu3) lVar).getAsNumber();
        }
        if (lVar instanceof pt3) {
            return ((pt3) lVar).k();
        }
        if (lVar instanceof j) {
            return Boolean.valueOf(((j) lVar).getAsBoolean());
        }
        if (lVar instanceof ou3) {
            ou3 ou3Var = (ou3) lVar;
            int size = ou3Var.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                arrayList.add(b(ou3Var.get(i), lVar2, z));
            }
            return arrayList;
        }
        if (lVar instanceof jt3) {
            ArrayList arrayList2 = new ArrayList();
            du3 it = ((jt3) lVar).iterator();
            while (it.hasNext()) {
                arrayList2.add(b(it.next(), lVar2, z));
            }
            return arrayList2;
        }
        if (!(lVar instanceof vt3)) {
            if (z) {
                return lVar;
            }
            throw new TemplateModelException("Cannot deep-unwrap model of type " + lVar.getClass().getName());
        }
        vt3 vt3Var = (vt3) lVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (lVar instanceof k) {
            k.b bVarKeyValuePairIterator = ((k) lVar).keyValuePairIterator();
            while (bVarKeyValuePairIterator.hasNext()) {
                k.a next = bVarKeyValuePairIterator.next();
                linkedHashMap.put(b(next.getKey(), lVar2, z), b(next.getValue(), lVar2, z));
            }
        } else {
            du3 it2 = vt3Var.keys().iterator();
            while (it2.hasNext()) {
                String str = (String) b(it2.next(), lVar2, z);
                linkedHashMap.put(str, b(vt3Var.get(str), lVar2, z));
            }
        }
        return linkedHashMap;
    }

    private static Object c(l lVar, boolean z) throws TemplateModelException {
        h hVarY;
        Environment environmentF2 = Environment.f2();
        l lVarB = null;
        if (environmentF2 != null && (hVarY = environmentF2.Y()) != null) {
            lVarB = hVarY.b(null);
        }
        return b(lVar, lVarB, z);
    }
}
