package com.bytedance.sdk.component.tl.xt.j.j.xt;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.bx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xt extends com.bytedance.sdk.component.tl.xt.j.j implements cw {
    private com.bytedance.sdk.component.tl.j.up cw;
    private com.bytedance.sdk.component.tl.xt.r.xt.j r;
    private final Context xt;
    protected final List<com.bytedance.sdk.component.tl.j.xt> j = new ArrayList();
    private boolean up = false;
    private final Runnable m = new Runnable() { // from class: com.bytedance.sdk.component.tl.xt.j.j.xt.xt.1
        @Override // java.lang.Runnable
        public void run() {
            synchronized (xt.this) {
                if (xt.this.j.isEmpty()) {
                    xt.this.up = false;
                    return;
                }
                ArrayList arrayList = new ArrayList(xt.this.j);
                xt.this.j.clear();
                xt.this.up = false;
                xt.this.xt(arrayList);
            }
        }
    };

    public xt(Context context, com.bytedance.sdk.component.tl.j.up upVar, com.bytedance.sdk.component.tl.xt.r.xt.j jVar) {
        this.xt = context;
        this.cw = upVar;
        this.r = jVar;
    }

    private void xt() {
        if (this.up) {
            return;
        }
        com.bytedance.sdk.component.tl.xt.ae.j.j(r()).j().postDelayed(this.m, r0.xt());
        this.up = true;
    }

    public Context getContext() {
        return this.xt;
    }

    public abstract String j();

    abstract com.bytedance.sdk.component.tl.j.up r();

    /* JADX WARN: Removed duplicated region for block: B:20:0x0026 A[EXC_TOP_SPLITTER, PHI: r0 r1
      0x0026: PHI (r0v3 android.database.Cursor) = (r0v2 android.database.Cursor), (r0v4 android.database.Cursor) binds: [B:13:0x0031, B:6:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x0026: PHI (r1v3 int) = (r1v0 int), (r1v5 int) binds: [B:13:0x0031, B:6:0x0024] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int up() {
        /*
            r11 = this;
            r0 = 0
            r1 = 0
            android.content.Context r2 = r11.getContext()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L31
            java.lang.String r3 = r11.j()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L31
            java.lang.String r4 = "count(1)"
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L31
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            com.bytedance.sdk.component.tl.j.up r10 = r11.cw     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L31
            android.database.Cursor r0 = com.bytedance.sdk.component.tl.xt.j.j.xt.query(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L31
            if (r0 == 0) goto L24
            r0.moveToFirst()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L31
            int r1 = r0.getInt(r1)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L31
        L24:
            if (r0 == 0) goto L34
        L26:
            r0.close()     // Catch: java.lang.Exception -> L34
            goto L34
        L2a:
            r1 = move-exception
            if (r0 == 0) goto L30
            r0.close()     // Catch: java.lang.Exception -> L30
        L30:
            throw r1
        L31:
            if (r0 == 0) goto L34
            goto L26
        L34:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.tl.xt.j.j.xt.xt.up():int");
    }

    public List<com.bytedance.sdk.component.tl.j.xt> j(int i, int i2, com.bytedance.sdk.component.tl.j.xt xtVar, boolean z) {
        int iXt;
        if (this.r == null || xtVar == null || !com.bytedance.sdk.component.tl.xt.cw.j.j(i) || !j(xtVar) || (iXt = this.r.xt()) <= i2) {
            return null;
        }
        return j(iXt - i2, bx.d, i, z);
    }

    public synchronized void xt(com.bytedance.sdk.component.tl.j.xt xtVar) {
        if (j(xtVar) && xtVar.ae() != null && !TextUtils.isEmpty(xtVar.cw())) {
            this.j.add(xtVar);
            xt();
        }
    }

    public com.bytedance.sdk.component.tl.xt.j.xt j(int i, List<com.bytedance.sdk.component.tl.j.xt> list) {
        com.bytedance.sdk.component.tl.xt.j.xt xtVar = new com.bytedance.sdk.component.tl.xt.j.xt();
        if (list != null && list.size() != 0 && list.get(0) != null && j(list.get(0))) {
            if (i != 200 && i != -1 && i != -3) {
                xtVar.j("code:".concat(String.valueOf(i)));
            } else {
                xtVar.j(delete(list));
            }
            xtVar.j(true);
            return xtVar;
        }
        xtVar.j(false);
        return xtVar;
    }

    public void xt(List<com.bytedance.sdk.component.tl.j.xt> list) {
        com.bytedance.sdk.component.tl.xt.j.j.xt.insert(getContext(), j(), list, this.cw);
        Iterator<com.bytedance.sdk.component.tl.j.xt> it = list.iterator();
        while (it.hasNext()) {
            com.bytedance.sdk.component.tl.xt.cw.j.j(it.next(), this.cw, "_db");
        }
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.j
    public List<com.bytedance.sdk.component.tl.j.xt> xt(int i, com.bytedance.sdk.component.tl.j.xt xtVar, boolean z, List<String> list, String str) {
        List<com.bytedance.sdk.component.tl.j.xt> listJ = j(bx.d, i, z);
        if (!j(listJ, list)) {
            return null;
        }
        j();
        listJ.size();
        return listJ;
    }

    protected void j(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            Iterator<com.bytedance.sdk.component.tl.j.xt> it = this.j.iterator();
            while (it.hasNext()) {
                com.bytedance.sdk.component.tl.j.xt next = it.next();
                if (next != null) {
                    String strCw = next.cw();
                    if (!TextUtils.isEmpty(strCw) && list.contains(strCw)) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.tl.xt.cw.cw.j("DBInsertMemRepo", j() + "deleteMemList: " + th.getMessage(), this.cw.up());
        }
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.j
    public boolean xt(int i, String str, com.bytedance.sdk.component.tl.j.xt xtVar) {
        if (this.r == null) {
            return false;
        }
        int iUp = up();
        int iJ = this.r.j();
        com.bytedance.sdk.component.tl.xt.cw.cw.j("check db " + j() + " count:" + iUp + " MaxCacheCount:" + iJ + " message:" + com.bytedance.sdk.component.tl.xt.cw.j.xt(i), this.cw);
        return iUp >= iJ;
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.j
    public boolean j(String str) {
        if (this.r == null) {
            return false;
        }
        int iUp = up();
        com.bytedance.sdk.component.tl.xt.cw.cw.j("check flush db " + j() + " count:" + iUp, this.cw);
        return iUp > 0;
    }

    private boolean j(List<com.bytedance.sdk.component.tl.j.xt> list, List<String> list2) {
        if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty()) {
            try {
                Iterator<com.bytedance.sdk.component.tl.j.xt> it = list.iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.tl.j.xt next = it.next();
                    if (next != null) {
                        String strCw = next.cw();
                        if (!TextUtils.isEmpty(strCw) && list2.contains(strCw)) {
                            it.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.tl.xt.cw.cw.j("DBInsertMemRepo", "deleteMemList: " + th.getMessage(), this.cw);
            }
        }
        return (list == null || list.isEmpty()) ? false : true;
    }
}
