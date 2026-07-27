package com.bytedance.msdk.tl.j;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private static volatile cw j;
    private Uri xt;

    private cw() {
        if (com.bytedance.msdk.core.xt.getContext() != null) {
            this.xt = Uri.parse("content://" + com.bytedance.msdk.core.xt.getContext().getPackageName() + ".TTMultiProvider/gromore_prime_rit_adn_perform");
        }
    }

    public static cw j() {
        if (j == null) {
            synchronized (cw.class) {
                if (j == null) {
                    j = new cw();
                }
            }
        }
        return j;
    }

    public void insert(String str, String str2, String str3, String str4) {
        if (com.bytedance.msdk.core.xt.getContext() == null || this.xt == null) {
            return;
        }
        ContentResolver contentResolver = com.bytedance.msdk.core.xt.getContext().getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put(MediationConstant.EXTRA_ADN_NAME, str);
        contentValues.put(MediationConstant.KEY_GM_PRIME_RIT, str2);
        contentValues.put("adn_rit", str3);
        contentValues.put("ad_action", str4);
        contentValues.put("time_stamp", Long.valueOf(System.currentTimeMillis()));
        contentResolver.insert(this.xt, contentValues);
    }

    public List<xt> query(String str, String str2, long j2, long j3) {
        String str3;
        String[] strArr;
        if (com.bytedance.msdk.core.xt.getContext() == null || this.xt == null) {
            return null;
        }
        ContentResolver contentResolver = com.bytedance.msdk.core.xt.getContext().getContentResolver();
        String[] strArr2 = {str, str2, String.valueOf(j2), String.valueOf(j3)};
        if (TextUtils.isEmpty(str)) {
            strArr = new String[]{str2, String.valueOf(j2), String.valueOf(j3)};
            str3 = "prime_rit=? AND time_stamp>=? AND time_stamp<?";
        } else {
            str3 = "adn_name=? AND prime_rit=? AND time_stamp>=? AND time_stamp<?";
            strArr = strArr2;
        }
        Cursor cursorQuery = contentResolver.query(this.xt, null, str3, strArr, null);
        if (cursorQuery == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        while (cursorQuery.moveToNext()) {
            try {
                String string = cursorQuery.getString(cursorQuery.getColumnIndex(MediationConstant.EXTRA_ADN_NAME));
                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex(MediationConstant.KEY_GM_PRIME_RIT));
                String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("adn_rit"));
                String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("ad_action"));
                long j4 = cursorQuery.getLong(cursorQuery.getColumnIndex("time_stamp"));
                xt xtVar = new xt();
                xtVar.cw(string);
                xtVar.j(string2);
                xtVar.xt(string3);
                xtVar.r(string4);
                xtVar.j(j4);
                linkedList.add(xtVar);
            } finally {
                cursorQuery.close();
            }
        }
        return linkedList;
    }

    public void j(String str, long j2) {
        if (com.bytedance.msdk.core.xt.getContext() == null || this.xt == null || j2 <= 0) {
            return;
        }
        try {
            com.bytedance.msdk.core.xt.getContext().getContentResolver().delete(this.xt, "prime_rit=? AND time_stamp<?", new String[]{str, String.valueOf(j2)});
        } catch (IllegalStateException unused) {
        }
    }
}
