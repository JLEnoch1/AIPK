package com.mob.commons.cc;

import android.content.Intent;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes4.dex */
public class f implements t<PackageManager> {
    @Override // com.mob.commons.cc.t
    public boolean a(PackageManager packageManager, Class<PackageManager> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if (com.mob.commons.a.l.a("019DefehTgQekfdff fjgfj]fmVgVekeeejUdg(gj").equals(str) && objArr.length == 2) {
            Object obj = objArr[0];
            if (obj instanceof Intent) {
                Object obj2 = objArr[1];
                if (obj2 instanceof Integer) {
                    objArr2[0] = packageManager.queryIntentServices((Intent) obj, ((Integer) obj2).intValue());
                    return true;
                }
            }
        }
        if (com.mob.commons.a.l.a("025Kfk=gjGgf=e*eh[fdi?ff_fjgfjThdelekhmRedNfi:e@fkLg").equals(str) && objArr.length == 1) {
            Object obj3 = objArr[0];
            if (obj3 instanceof String) {
                objArr2[0] = packageManager.getLaunchIntentForPackage((String) obj3);
                return true;
            }
        }
        if (com.mob.commons.a.l.a("015<ek g@gjelChSeeNgEge>dj+ejeeejZjRfd").equals(str) && objArr.length == 2) {
            Object obj4 = objArr[0];
            if (obj4 instanceof Integer) {
                Object obj5 = objArr[1];
                if (obj5 instanceof Integer) {
                    objArr2[0] = packageManager.resolveActivity((Intent) obj4, ((Integer) obj5).intValue());
                    return true;
                }
            }
        }
        return false;
    }
}
