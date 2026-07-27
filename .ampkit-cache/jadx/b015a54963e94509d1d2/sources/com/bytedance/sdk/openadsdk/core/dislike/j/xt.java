package com.bytedance.sdk.openadsdk.core.dislike.j;

import android.app.Dialog;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ListView;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.i.cw.xt.m;
import java.lang.reflect.Field;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private final com.bytedance.sdk.openadsdk.core.dislike.cw.xt j;

    private static final class j implements AdapterView.OnItemClickListener {
        private final xt j;
        private final AdapterView.OnItemClickListener xt;

        private com.bytedance.sdk.openadsdk.core.dislike.cw.cw j(Object obj) {
            if (obj == null) {
                return null;
            }
            Field[] declaredFields = obj.getClass().getDeclaredFields();
            for (int i = 0; i < declaredFields.length; i++) {
                try {
                    declaredFields[i].setAccessible(true);
                    Object obj2 = declaredFields[i].get(obj);
                    if (obj2 instanceof m) {
                        return new com.bytedance.sdk.openadsdk.core.dislike.cw.cw(((m) obj2).j(), ((m) obj2).xt());
                    }
                    continue;
                } catch (Exception e) {
                    vl.j(e);
                }
            }
            return null;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            Adapter adapter = adapterView.getAdapter();
            if (adapter != null) {
                Object item = adapter.getItem(i);
                if (item instanceof Function) {
                    this.j.j(j(item));
                }
            }
            AdapterView.OnItemClickListener onItemClickListener = this.xt;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(adapterView, view, i, j);
            }
        }

        private j(AdapterView.OnItemClickListener onItemClickListener, xt xtVar) {
            this.j = xtVar;
            this.xt = onItemClickListener;
        }
    }

    public xt(com.bytedance.sdk.openadsdk.core.dislike.cw.xt xtVar) {
        this.j = xtVar;
    }

    public void j(m mVar) {
        if (this.j == null || mVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.dislike.j.j.j().j(this.j, mVar);
    }

    public static final void j(com.bytedance.sdk.openadsdk.core.dislike.cw.xt xtVar, Dialog dialog, Integer[] numArr) {
        if (numArr == null || numArr.length <= 0) {
            return;
        }
        xt xtVar2 = new xt(xtVar);
        for (Integer num : numArr) {
            View viewFindViewById = dialog.findViewById(num.intValue());
            if (viewFindViewById instanceof ListView) {
                ListView listView = (ListView) viewFindViewById;
                listView.setOnItemClickListener(new j(listView.getOnItemClickListener(), xtVar2));
            }
        }
    }
}
