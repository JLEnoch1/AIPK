package com.bytedance.sdk.component.g.xt;

import android.text.TextUtils;
import com.bytedance.sdk.component.xt.j.av;
import com.bytedance.sdk.component.xt.j.az;
import com.bytedance.sdk.component.xt.j.i;
import com.bytedance.sdk.component.xt.j.m;
import com.bytedance.sdk.component.xt.j.oq;
import com.bytedance.sdk.component.xt.j.up;
import com.bytedance.sdk.component.xt.j.vl;
import com.bytedance.sdk.component.xt.j.ws;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class up extends r {
    az j;

    public up(vl vlVar) {
        super(vlVar);
        this.j = null;
    }

    public void cw(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "{}";
        }
        this.j = az.j(oq.j("application/json; charset=utf-8"), str);
    }

    public void j(JSONObject jSONObject) {
        this.j = az.j(oq.j("application/json; charset=utf-8"), jSONObject != null ? jSONObject.toString() : "{}");
    }

    public void j(Map<String, String> map) {
        up.j jVar = new up.j();
        if (map != null && !map.isEmpty()) {
            for (String str : map.keySet()) {
                jVar.j(str, map.get(str));
            }
        }
        this.j = jVar.j();
    }

    public void j(String str, byte[] bArr) {
        this.j = az.j(oq.j(str), bArr);
    }

    public void j(final com.bytedance.sdk.component.g.j.j jVar) {
        try {
            ws.j jVar2 = new ws.j();
            if (TextUtils.isEmpty(this.m)) {
                jVar.j(this, new IOException("Url is Empty"));
                return;
            }
            jVar2.j(this.m);
            if (this.j == null) {
                if (jVar != null) {
                    jVar.j(this, new IOException("RequestBody is null, content type is not support!!"));
                }
            } else {
                j(jVar2);
                jVar2.j((Object) xt());
                this.cw.j(jVar2.j(this.j).xt()).j(new com.bytedance.sdk.component.xt.j.cw() { // from class: com.bytedance.sdk.component.g.xt.up.1
                    @Override // com.bytedance.sdk.component.xt.j.cw
                    public void onFailure(com.bytedance.sdk.component.xt.j.xt xtVar, IOException iOException) {
                        com.bytedance.sdk.component.g.j.j jVar3 = jVar;
                        if (jVar3 != null) {
                            jVar3.j(up.this, iOException);
                        }
                    }

                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // com.bytedance.sdk.component.xt.j.cw
                    public void onResponse(com.bytedance.sdk.component.xt.j.xt xtVar, av avVar) throws IOException {
                        com.bytedance.sdk.component.g.xt xtVar2;
                        HashMap map;
                        com.bytedance.sdk.component.g.j.j jVar3 = jVar;
                        if (jVar3 != null) {
                            if (avVar == null) {
                                jVar3.j(up.this, new IOException("No response"));
                                return;
                            }
                            com.bytedance.sdk.component.g.xt xtVar3 = null;
                            IOException iOException = null;
                            try {
                                map = new HashMap();
                                m mVarAe = avVar.ae();
                                if (mVarAe != null) {
                                    for (int i = 0; i < mVarAe.j(); i++) {
                                        String strJ = mVarAe.j(i);
                                        String strXt = mVarAe.xt(i);
                                        map.put(strJ, strXt);
                                        if (strJ != null && strJ.equalsIgnoreCase("content-type")) {
                                            map.put("content-type", strXt == null ? "" : strXt.toLowerCase());
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                            }
                            try {
                                if (com.bytedance.sdk.component.g.r.j.j(map)) {
                                    byte[] bArrR = avVar.m().r();
                                    xtVar2 = new com.bytedance.sdk.component.g.xt(avVar.r(), avVar.cw(), avVar.up(), map, null, avVar.xt(), avVar.j());
                                    xtVar2.j(bArrR);
                                } else if (up.this.ae) {
                                    byte[] bArrR2 = avVar.m().r();
                                    up upVar = up.this;
                                    xtVar2 = new com.bytedance.sdk.component.g.xt(avVar.r(), avVar.cw(), avVar.up(), map, new String(bArrR2, upVar.j(upVar.j(avVar.m()))), avVar.xt(), avVar.j());
                                    xtVar2.j(bArrR2);
                                } else {
                                    xtVar2 = new com.bytedance.sdk.component.g.xt(avVar.r(), avVar.cw(), avVar.up(), map, avVar.m().xt(), avVar.xt(), avVar.j());
                                }
                                up.this.j(xtVar2, avVar);
                            } catch (Throwable th2) {
                                th = th2;
                                xtVar3 = xtVar2;
                                xtVar2 = xtVar3;
                                iOException = new IOException(th);
                            }
                            if (xtVar2 != null) {
                                jVar.j(up.this, xtVar2);
                                return;
                            }
                            com.bytedance.sdk.component.g.j.j jVar4 = jVar;
                            up upVar2 = up.this;
                            if (iOException == null) {
                                iOException = new IOException("Unexpected exception");
                            }
                            jVar4.j(upVar2, iOException);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
            jVar.j(this, new IOException(th.getMessage()));
        }
    }

    @Override // com.bytedance.sdk.component.g.xt.r
    public com.bytedance.sdk.component.g.xt j() {
        com.bytedance.sdk.component.g.xt xtVar;
        try {
            ws.j jVar = new ws.j();
            if (TextUtils.isEmpty(this.m)) {
                com.bytedance.sdk.component.g.r.up.j("PostExecutor", "execute: Url is Empty");
                return new com.bytedance.sdk.component.g.xt(false, 5000, "URL_NULL_MSG", null, "URL_NULL_BODY", 1L, 1L);
            }
            jVar.j(this.m);
            if (this.j == null) {
                com.bytedance.sdk.component.g.r.up.j("PostExecutor", "RequestBody is null, content type is not support!!");
                return new com.bytedance.sdk.component.g.xt(false, 5000, "BODY_NULL_MSG", null, "BODY_NULL_BODY", 1L, 1L);
            }
            j(jVar);
            jVar.j((Object) xt());
            av avVarJ = this.cw.j(jVar.j(this.j).xt()).j();
            if (avVarJ == null) {
                return null;
            }
            HashMap map = new HashMap();
            m mVarAe = avVarJ.ae();
            if (mVarAe != null) {
                for (int i = 0; i < mVarAe.j(); i++) {
                    String strJ = mVarAe.j(i);
                    String strXt = mVarAe.xt(i);
                    map.put(strJ, strXt);
                    if (strJ != null && strJ.equalsIgnoreCase("content-type")) {
                        map.put("content-type", strXt == null ? "" : strXt.toLowerCase());
                    }
                }
            }
            if (com.bytedance.sdk.component.g.r.j.j(map)) {
                byte[] bArrR = avVarJ.m().r();
                xtVar = new com.bytedance.sdk.component.g.xt(avVarJ.r(), avVarJ.cw(), avVarJ.up(), map, null, avVarJ.xt(), avVarJ.j());
                xtVar.j(bArrR);
            } else if (this.ae) {
                byte[] bArrR2 = avVarJ.m().r();
                xtVar = new com.bytedance.sdk.component.g.xt(avVarJ.r(), avVarJ.cw(), avVarJ.up(), map, new String(bArrR2, j(j(avVarJ.m()))), avVarJ.xt(), avVarJ.j());
                xtVar.j(bArrR2);
            } else {
                xtVar = new com.bytedance.sdk.component.g.xt(avVarJ.r(), avVarJ.cw(), avVarJ.up(), map, avVarJ.m().xt(), avVarJ.xt(), avVarJ.j());
            }
            j(xtVar, avVarJ);
            return xtVar;
        } catch (Throwable th) {
            return new com.bytedance.sdk.component.g.xt(false, 5001, th.getMessage(), null, "BODY_NULL_BODY", 1L, 1L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Charset j(oq oqVar) {
        try {
            return oqVar != null ? oqVar.j(com.bytedance.sdk.component.xt.j.xt.oq.j) : com.bytedance.sdk.component.xt.j.xt.oq.j;
        } catch (Exception unused) {
            return com.bytedance.sdk.component.xt.j.xt.oq.j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public oq j(i iVar) {
        try {
            return iVar.up();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.component.g.xt xtVar, av avVar) {
        if (xtVar == null || avVar == null) {
            return;
        }
        xtVar.j(avVar.g());
    }
}
