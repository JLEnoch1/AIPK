package com.bytedance.sdk.component.m.cw;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.m.az;
import com.bytedance.sdk.component.m.cw.cw;
import com.bytedance.sdk.component.m.jy;
import com.bytedance.sdk.component.m.mi;
import com.bytedance.sdk.component.m.oq;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.ats.ATS;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@ATS(single = true, value = {"img_service"})
public class xt implements az {
    private volatile m j;

    private xt() {
    }

    public static az j(Context context, jy jyVar) {
        xt xtVar = new xt();
        xtVar.xt(context, jyVar);
        return xtVar;
    }

    private void xt(Context context, jy jyVar) {
        if (this.j != null) {
            vl.xt("ImageLoader", "already init!");
        }
        if (jyVar == null) {
            jyVar = up.j(context);
        }
        this.j = new m(context, jyVar);
    }

    @Override // com.bytedance.sdk.component.m.az
    @ATSMethod(4)
    public void cw(double d) {
        if (this.j != null) {
            j(this.j.cw(), d);
        }
    }

    @Override // com.bytedance.sdk.component.m.az
    @ATSMethod(1)
    public oq j(String str) {
        return new cw.xt(this.j).j(str);
    }

    @Override // com.bytedance.sdk.component.m.az
    @ATSMethod(2)
    public void j(double d) {
        xt(d);
        cw(d);
    }

    @Override // com.bytedance.sdk.component.m.az
    @ATSMethod(3)
    public void xt(double d) {
        if (this.j != null) {
            j(this.j.j(), d);
            j(this.j.xt(), d);
        }
    }

    private void j(Collection<? extends com.bytedance.sdk.component.m.j> collection, double d) {
        if (collection == null) {
            return;
        }
        Iterator<? extends com.bytedance.sdk.component.m.j> it = collection.iterator();
        while (it.hasNext()) {
            it.next().j(d);
        }
    }

    @Override // com.bytedance.sdk.component.m.az
    @ATSMethod(5)
    public void j() {
        cw(0.0d);
        xt(0.0d);
    }

    @Override // com.bytedance.sdk.component.m.az
    @ATSMethod(8)
    public boolean xt(String str, String str2, String str3) {
        if (this.j == null || TextUtils.isEmpty(str3)) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            str2 = com.bytedance.sdk.component.m.cw.cw.cw.j(str);
        }
        com.bytedance.sdk.component.m.cw cwVarJ = this.j.j(str3);
        if (cwVarJ != null) {
            return cwVarJ.xt(str2);
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.m.az
    @ATSMethod(6)
    public InputStream j(String str, String str2) {
        if (this.j != null) {
            if (TextUtils.isEmpty(str2)) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                str2 = com.bytedance.sdk.component.m.cw.cw.cw.j(str);
            }
            Collection<mi> collectionXt = this.j.xt();
            if (collectionXt != null) {
                Iterator<mi> it = collectionXt.iterator();
                while (it.hasNext()) {
                    byte[] bArrJ = it.next().j(str2);
                    if (bArrJ != null) {
                        return new ByteArrayInputStream(bArrJ);
                    }
                }
            }
            Collection<com.bytedance.sdk.component.m.cw> collectionCw = this.j.cw();
            if (collectionCw != null) {
                Iterator<com.bytedance.sdk.component.m.cw> it2 = collectionCw.iterator();
                while (it2.hasNext()) {
                    InputStream inputStreamJ = it2.next().j(str2);
                    if (inputStreamJ != null) {
                        return inputStreamJ;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.m.az
    @ATSMethod(7)
    public InputStream j(String str, String str2, String str3) {
        if (this.j == null || TextUtils.isEmpty(str3)) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            str2 = com.bytedance.sdk.component.m.cw.cw.cw.j(str);
        }
        com.bytedance.sdk.component.m.cw cwVarJ = this.j.j(str3);
        if (cwVarJ != null) {
            return cwVarJ.j(str2);
        }
        return null;
    }
}
