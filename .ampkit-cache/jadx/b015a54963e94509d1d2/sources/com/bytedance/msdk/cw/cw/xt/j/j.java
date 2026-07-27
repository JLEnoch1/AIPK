package com.bytedance.msdk.cw.cw.xt.j;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.media2.session.SessionCommand;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.core.j.j.up;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.cw.j.ae;
import com.bytedance.msdk.cw.j.g;
import com.bytedance.msdk.cw.j.m;
import com.bytedance.msdk.cw.j.tl;
import defpackage.o95;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class j implements Function<SparseArray<Object>, Object> {
    private oq ae;
    private int cw;
    private cw j;
    private com.bytedance.msdk.api.j.xt m;
    private Function<SparseArray<Object>, Object> r;
    private com.bytedance.msdk.cw.m.xt.xt up;
    private int xt;

    public j(com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.cw.m.xt.xt xtVar2, cw cwVar) {
        this.xt = xtVar.f();
        this.m = xtVar;
        this.cw = xtVar2.az();
        this.up = xtVar2;
        this.j = cwVar;
        this.ae = xtVar2.tl();
    }

    public String j(Context context, String str, Object obj) {
        if (this.r != null) {
            Object objApply = this.r.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8139).j(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context).j(AVMDLDataLoader.KeyIsLiveCacheThresholdP2pToHttp, str).j(8044, obj).j(String.class).xt());
            if (objApply instanceof String) {
                return objApply.toString();
            }
        }
        return null;
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        com.bytedance.msdk.core.j.j.j.j jVarXt;
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        int iIntValue = pluginValueSetK.intValue(-99999987);
        Class cls = (Class) pluginValueSetK.objectValue(-99999985, Class.class);
        if (iIntValue == 8108) {
            this.j.j(new com.bytedance.msdk.api.j(pluginValueSetK.intValue(8014), pluginValueSetK.stringValue(8015)));
        } else if (iIntValue == 8112) {
            Function function = (Function) pluginValueSetK.objectValue(8303, Function.class);
            int iIntValue2 = pluginValueSetK.intValue(8014);
            String strStringValue = pluginValueSetK.stringValue(8015);
            ArrayList arrayList = new ArrayList(1);
            if (function instanceof com.bytedance.msdk.xt.cw) {
                arrayList.add((com.bytedance.msdk.xt.cw) function);
            } else if (function instanceof Function) {
                Object objApply = function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(-99999977).xt());
                if (objApply instanceof com.bytedance.msdk.xt.cw) {
                    arrayList.add((com.bytedance.msdk.xt.cw) objApply);
                }
            }
            this.j.j(arrayList, new com.bytedance.msdk.api.j(iIntValue2, strStringValue));
        } else if (iIntValue == 8107) {
            List list = (List) pluginValueSetK.objectValue(8303, List.class);
            ArrayList arrayList2 = new ArrayList();
            if (list != null && !list.isEmpty()) {
                for (Object obj : list) {
                    if (obj instanceof com.bytedance.msdk.xt.cw) {
                        arrayList2.add((com.bytedance.msdk.xt.cw) obj);
                    } else if (obj instanceof Function) {
                        Object objApply2 = ((Function) obj).apply(com.bytedance.sdk.openadsdk.i.r.j().j(-99999977).xt());
                        if (objApply2 instanceof com.bytedance.msdk.xt.cw) {
                            arrayList2.add((com.bytedance.msdk.xt.cw) objApply2);
                        }
                    }
                }
            }
            this.j.j(arrayList2);
        } else {
            if (iIntValue == 8127) {
                return j();
            }
            if (iIntValue == 8110) {
                return Boolean.valueOf(this.up.j());
            }
            if (iIntValue == 8136) {
                return Boolean.valueOf(this.up.v());
            }
            if (iIntValue == 8141) {
                return Boolean.valueOf(this.up.x());
            }
            if (iIntValue == 8137) {
                return this.up.ch();
            }
            if (iIntValue == 8226) {
                return Integer.valueOf(this.up.mi());
            }
            if (iIntValue == 8138) {
                this.r = (Function) pluginValueSetK.objectValue(8043, Function.class);
            } else {
                if (iIntValue == 8210) {
                    return Boolean.valueOf(this.j.j());
                }
                if (iIntValue == 20000) {
                    Function<SparseArray<Object>, Object> function2 = (Function) pluginValueSetK.objectValue(SessionCommand.COMMAND_CODE_PLAYER_SET_SHUFFLE_MODE, Function.class);
                    String str = (String) pluginValueSetK.objectValue(SessionCommand.COMMAND_CODE_PLAYER_SET_REPEAT_MODE, String.class);
                    Context context = (Context) pluginValueSetK.objectValue(10000, Context.class);
                    if (function2 != null && !TextUtils.isEmpty(str) && this.m != null && this.ae != null && (jVarXt = up.xt(str, this.xt, this.cw)) != null) {
                        up.j(this.m);
                        jVarXt.j(context, function2, this.m, this.ae, new com.bytedance.msdk.core.j.j.j.xt() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.1
                            @Override // com.bytedance.msdk.core.j.j.j.xt
                            public void j(List<com.bytedance.msdk.xt.cw> list2) {
                                if (j.this.j != null) {
                                    j.this.j.j(list2);
                                }
                            }

                            @Override // com.bytedance.msdk.core.j.j.j.xt
                            public void j(com.bytedance.msdk.xt.cw cwVar, com.bytedance.msdk.api.j jVar) {
                                if (j.this.j != null) {
                                    j.this.j.j(cwVar, jVar);
                                }
                            }

                            @Override // com.bytedance.msdk.core.j.j.j.xt
                            public void j(int i, String str2) {
                                if (j.this.j != null) {
                                    j.this.j.j(new com.bytedance.msdk.api.j(i, str2));
                                }
                            }
                        });
                    } else {
                        up.xt(this.m);
                    }
                }
            }
        }
        return com.bytedance.msdk.core.av.j.j(cls);
    }

    private com.bytedance.msdk.xt.cw j() {
        switch (this.xt) {
            case 1:
                return new com.bytedance.msdk.cw.j.cw(this.up);
            case 2:
                return new m(this.up);
            case 3:
                return new g(this.up);
            case 4:
            case 6:
            default:
                return null;
            case 5:
                int i = this.cw;
                if (i == 4) {
                    return new ae(this.up, this.j);
                }
                if (i == 3) {
                    return new com.bytedance.msdk.cw.j.cw(this.up);
                }
                if (i == 5) {
                    return new ae(this.up, this.j);
                }
                return new ae(this.up, this.j);
            case 7:
                int i2 = this.cw;
                if (i2 == 6) {
                    return new tl(this.up);
                }
                if (i2 == 7) {
                    return new com.bytedance.msdk.cw.j.up(this.up);
                }
                return new tl(this.up);
            case 8:
                return new com.bytedance.msdk.cw.j.up(this.up);
            case 9:
                return new ae(this.up, this.j);
            case 10:
                int i3 = this.cw;
                if (i3 == 1) {
                    return new m(this.up);
                }
                if (i3 == 2) {
                    return new com.bytedance.msdk.cw.j.up(this.up);
                }
                return null;
        }
    }
}
