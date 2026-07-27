package com.netease.nimlib.qchat.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelMode;
import com.netease.nimlib.sdk.qchat.model.QChatChannelCategory;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class d implements QChatChannelCategory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16555c;
    private String d;
    private String e;
    private QChatChannelMode f;
    private boolean g;
    private long h;
    private long i;
    private int j;

    public static d a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        d dVar = new d();
        dVar.f16553a = cVar.e(1);
        dVar.f16554b = cVar.e(2);
        dVar.f16555c = cVar.c(4);
        dVar.d = cVar.c(5);
        if (cVar.g(8)) {
            dVar.g = cVar.d(8) != 0;
        } else {
            dVar.g = true;
        }
        dVar.e = cVar.c(6);
        dVar.f = QChatChannelMode.typeOfValue(cVar.d(7));
        dVar.h = cVar.e(9);
        dVar.i = cVar.e(10);
        dVar.j = cVar.d(11);
        return dVar;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategory
    public long getCategoryId() {
        return this.f16553a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategory
    public int getChannelNumber() {
        return this.j;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategory
    public long getCreateTime() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategory
    public String getCustom() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategory
    public String getName() {
        return this.f16555c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategory
    public String getOwner() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategory
    public long getServerId() {
        return this.f16554b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategory
    public long getUpdateTime() {
        return this.i;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategory
    public QChatChannelMode getViewMode() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannelCategory
    public boolean isValid() {
        return this.g;
    }

    public static QChatChannelCategory a(@NonNull JSONObject jSONObject) {
        d dVar = new d();
        boolean z = true;
        try {
            String strOptString = jSONObject.optString(String.valueOf(1));
            if (!TextUtils.isEmpty(strOptString)) {
                dVar.f16553a = Long.parseLong(strOptString);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            String strOptString2 = jSONObject.optString(String.valueOf(2));
            if (!TextUtils.isEmpty(strOptString2)) {
                dVar.f16554b = Long.parseLong(strOptString2);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            dVar.f16555c = jSONObject.optString(String.valueOf(4));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        try {
            dVar.d = jSONObject.optString(String.valueOf(5));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        try {
            String strOptString3 = jSONObject.optString(String.valueOf(8));
            if (!TextUtils.isEmpty(strOptString3)) {
                if (Integer.parseInt(strOptString3) == 0) {
                    z = false;
                }
                dVar.g = z;
            } else {
                dVar.g = true;
            }
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        try {
            String strOptString4 = jSONObject.optString(String.valueOf(9));
            if (!TextUtils.isEmpty(strOptString4)) {
                dVar.h = Long.parseLong(strOptString4);
            }
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        try {
            String strOptString5 = jSONObject.optString(String.valueOf(10));
            if (!TextUtils.isEmpty(strOptString5)) {
                dVar.i = Long.parseLong(strOptString5);
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        try {
            dVar.e = jSONObject.optString(String.valueOf(6));
        } catch (Exception e8) {
            e8.printStackTrace();
        }
        try {
            String strOptString6 = jSONObject.optString(String.valueOf(7));
            if (!TextUtils.isEmpty(strOptString6)) {
                dVar.f = QChatChannelMode.typeOfValue(Integer.parseInt(strOptString6));
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
        try {
            String strOptString7 = jSONObject.optString(String.valueOf(11));
            if (!TextUtils.isEmpty(strOptString7)) {
                dVar.j = Integer.parseInt(strOptString7);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return dVar;
    }
}
