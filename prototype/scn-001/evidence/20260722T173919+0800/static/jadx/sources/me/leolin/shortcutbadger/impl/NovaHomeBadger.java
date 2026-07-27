package me.leolin.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import defpackage.uj;
import java.util.Arrays;
import java.util.List;
import me.leolin.shortcutbadger.ShortcutBadgeException;

/* JADX INFO: loaded from: classes5.dex */
public class NovaHomeBadger implements uj {
    @Override // defpackage.uj
    public List<String> a() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }

    @Override // defpackage.uj
    public void b(Context context, ComponentName componentName, int i) throws ShortcutBadgeException {
        ContentValues contentValues = new ContentValues();
        contentValues.put(RemoteMessageConst.Notification.TAG, componentName.getPackageName() + HXBridgeUtil.SPLIT_MARK + componentName.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        context.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }
}
