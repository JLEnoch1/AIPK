package com.mob.commons.cc;

import com.mob.commons.C0759r;

/* JADX INFO: loaded from: classes4.dex */
public class h implements t<g> {
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011f  */
    @Override // com.mob.commons.cc.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(g gVar, Class<g> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if ("new".equals(str) && objArr.length == 2) {
            objArr2[0] = new g((String) objArr[0], ((Integer) objArr[1]).intValue());
        } else if (C0759r.b("009i5cf0hYdk$h;cich;dXdi").equals(str) && objArr.length == 2) {
            gVar.a((String) objArr[0], (String) objArr[1]);
        } else if (C0759r.b("009?di+ehUdk(h cichWdWdi").equals(str) && objArr.length == 2) {
            objArr2[0] = gVar.b((String) objArr[0], (String) objArr[1]);
        } else if (C0759r.b("010iMcf1hFeicjcjSfecd").equals(str) && objArr.length == 2) {
            Object obj = objArr[1];
            if (obj instanceof Boolean) {
                gVar.a((String) objArr[0], ((Boolean) obj).booleanValue());
            }
        } else if (C0759r.b("0105di=ehVeicjcj,fecd").equals(str) && objArr.length == 2) {
            Object obj2 = objArr[1];
            if (obj2 instanceof Boolean) {
                objArr2[0] = Boolean.valueOf(gVar.b((String) objArr[0], ((Boolean) obj2).booleanValue()));
            }
        } else if (C0759r.b("007iFcfKhOedcjOd_di").equals(str) && objArr.length == 2) {
            Object obj3 = objArr[1];
            if (obj3 instanceof Long) {
                gVar.a((String) objArr[0], ((Long) obj3).longValue());
            }
        } else if (C0759r.b("0071di:eh<edcjOd_di").equals(str) && objArr.length == 2) {
            Object obj4 = objArr[1];
            if (obj4 instanceof Long) {
                objArr2[0] = Long.valueOf(gVar.b((String) objArr[0], ((Long) obj4).longValue()));
            }
        } else if (C0759r.b("006i9cfQh1ddHdh").equals(str) && objArr.length == 2) {
            Object obj5 = objArr[1];
            if (obj5 instanceof Integer) {
                gVar.a((String) objArr[0], ((Integer) obj5).intValue());
            }
        } else if (C0759r.b("006^diLehSddWdh").equals(str) && objArr.length == 2) {
            objArr2[0] = Integer.valueOf(gVar.b((String) objArr[0], ((Integer) objArr[1]).intValue()));
        } else if (C0759r.b("006iQcf?h$fgeegf").equals(str) && objArr.length == 2) {
            gVar.a((String) objArr[0], objArr[1]);
        } else {
            if (!C0759r.b("006*di5ehWfgeegf").equals(str) || objArr.length != 1) {
                return false;
            }
            objArr2[0] = gVar.a((String) objArr[0]);
        }
        return true;
    }
}
