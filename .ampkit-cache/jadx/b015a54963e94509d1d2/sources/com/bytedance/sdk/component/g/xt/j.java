package com.bytedance.sdk.component.g.xt;

import android.text.TextUtils;
import com.bytedance.sdk.component.xt.j.av;
import com.bytedance.sdk.component.xt.j.m;
import com.bytedance.sdk.component.xt.j.vl;
import com.bytedance.sdk.component.xt.j.ws;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes2.dex */
public class j extends r {
    public j(vl vlVar) {
        super(vlVar);
    }

    public void j(final com.bytedance.sdk.component.g.j.j jVar) {
        try {
            ws.j jVar2 = new ws.j();
            jVar2.j((Object) xt());
            xt(Headers.KEY_RANGE, "bytes=0-");
            if (TextUtils.isEmpty(this.m)) {
                jVar.j(this, new IOException("Url is Empty"));
                return;
            }
            jVar2.j(this.m);
            j(jVar2);
            this.cw.j(jVar2.j().xt()).j(new com.bytedance.sdk.component.xt.j.cw() { // from class: com.bytedance.sdk.component.g.xt.j.1
                @Override // com.bytedance.sdk.component.xt.j.cw
                public void onFailure(com.bytedance.sdk.component.xt.j.xt xtVar, IOException iOException) {
                    com.bytedance.sdk.component.g.j.j jVar3 = jVar;
                    if (jVar3 != null) {
                        jVar3.j(j.this, iOException);
                    }
                }

                @Override // com.bytedance.sdk.component.xt.j.cw
                public void onResponse(com.bytedance.sdk.component.xt.j.xt xtVar, av avVar) throws IOException {
                    int iIntValue;
                    byte[] bArr;
                    InputStream inputStreamCw;
                    if (jVar != null) {
                        HashMap map = new HashMap();
                        if (avVar != null) {
                            com.bytedance.sdk.component.g.xt xtVar2 = new com.bytedance.sdk.component.g.xt(avVar.r(), avVar.cw(), avVar.up(), map, null, avVar.xt(), avVar.j());
                            if (!avVar.r()) {
                                jVar.j(j.this, xtVar2);
                                return;
                            }
                            InputStream inputStream = null;
                            try {
                                m mVarAe = avVar.ae();
                                if (mVarAe != null) {
                                    for (int i = 0; i < mVarAe.j(); i++) {
                                        map.put(mVarAe.j(i), mVarAe.xt(i));
                                    }
                                }
                                iIntValue = Long.valueOf(avVar.m().j()).intValue();
                                bArr = new byte[iIntValue];
                                inputStreamCw = avVar.m().cw();
                            } catch (Throwable th) {
                                th = th;
                            }
                            try {
                                if (inputStreamCw.read(bArr) == iIntValue) {
                                    xtVar2.j(bArr);
                                } else {
                                    xtVar2 = new com.bytedance.sdk.component.g.xt(false, avVar.cw(), "Byte opt fail", map, null, avVar.xt(), avVar.j());
                                }
                                jVar.j(j.this, xtVar2);
                                try {
                                    inputStreamCw.close();
                                } catch (Throwable unused) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream = inputStreamCw;
                                try {
                                    com.bytedance.sdk.component.utils.vl.j(th);
                                    jVar.j(j.this, new IOException(th.getMessage()));
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                } catch (Throwable th3) {
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable unused3) {
                                        }
                                    }
                                    throw th3;
                                }
                            }
                        }
                    }
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    @Override // com.bytedance.sdk.component.g.xt.r
    public com.bytedance.sdk.component.g.xt j() {
        InputStream inputStreamCw;
        try {
            ws.j jVar = new ws.j();
            jVar.j((Object) xt());
            xt(Headers.KEY_RANGE, "bytes=0-");
            if (TextUtils.isEmpty(this.m)) {
                com.bytedance.sdk.component.utils.vl.r("ByteDownloadExecutor", "execute: Url is Empty");
                return null;
            }
            jVar.j(this.m);
            j(jVar);
            av avVarJ = this.cw.j(jVar.j().xt()).j();
            if (avVarJ == null || !avVarJ.r()) {
                return null;
            }
            HashMap map = new HashMap();
            m mVarAe = avVarJ.ae();
            if (mVarAe != null) {
                for (int i = 0; i < mVarAe.j(); i++) {
                    map.put(mVarAe.j(i), mVarAe.xt(i));
                }
            }
            long j = avVarJ.m().j();
            byte[] bArr = new byte[Long.valueOf(j).intValue()];
            inputStreamCw = avVarJ.m().cw();
            try {
                if (inputStreamCw.read(bArr) == j) {
                    com.bytedance.sdk.component.g.xt xtVar = new com.bytedance.sdk.component.g.xt(avVarJ.r(), avVarJ.cw(), avVarJ.up(), map, null, avVarJ.xt(), avVarJ.j());
                    xtVar.j(bArr);
                    try {
                        inputStreamCw.close();
                    } catch (Throwable unused) {
                    }
                    return xtVar;
                }
                com.bytedance.sdk.component.g.xt xtVar2 = new com.bytedance.sdk.component.g.xt(false, avVarJ.cw(), "Byte opt fail", map, null, avVarJ.xt(), avVarJ.j());
                try {
                    inputStreamCw.close();
                } catch (Throwable unused2) {
                }
                return xtVar2;
            } catch (Throwable th) {
                th = th;
                try {
                    com.bytedance.sdk.component.utils.vl.j(th);
                    if (inputStreamCw != null) {
                        try {
                            inputStreamCw.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    if (inputStreamCw != null) {
                        try {
                            inputStreamCw.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamCw = null;
        }
    }
}
