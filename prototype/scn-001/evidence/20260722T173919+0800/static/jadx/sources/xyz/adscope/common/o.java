package xyz.adscope.common;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import xyz.adscope.common.analyse.model.impl.HistoryDbModel;
import xyz.adscope.common.v2.conn.IBaseEncryptRequest;
import xyz.adscope.common.v2.conn.IBaseHttpResponseCallback;
import xyz.adscope.common.v2.encrypt.ILinkedEncrypt;
import xyz.adscope.common.v2.encrypt.LinkedEncryptManager;

/* JADX INFO: loaded from: classes6.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f28210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f28211b;

    private static class a extends IBaseEncryptRequest {
        public a(Context context, boolean z) {
            super(context, z);
        }
    }

    o(Context context) {
        this.f28211b = context.getApplicationContext();
        this.f28210a = new a(context, true);
    }

    void a(String str, String str2, List<HistoryDbModel> list, IBaseHttpResponseCallback iBaseHttpResponseCallback) {
        this.f28210a.setEncryptPatten(str2);
        this.f28210a.requestWithPostMethod(str, LinkedEncryptManager.getInstance().getOrCreateImplement(this.f28211b).encrypt(a(list), str2, ILinkedEncrypt.B64Model.AS_LAST_OR_FIRST, true), iBaseHttpResponseCallback);
    }

    private String a(List<HistoryDbModel> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator<HistoryDbModel> it = list.iterator();
        while (it.hasNext()) {
            String macros = it.next().getMacros();
            if (!TextUtils.isEmpty(macros)) {
                sb.append(macros);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        if (sb.length() > 1) {
            sb.setCharAt(sb.length() - 1, ']');
        } else {
            sb.append("]");
        }
        return sb.toString();
    }
}
