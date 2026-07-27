package com.netease.nimlib.search.a;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.search.model.MsgIndexRecord;
import com.netease.nimlib.search.model.NIMIndexRecord;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f16621a = {SessionTypeEnum.P2P.getValue(), SessionTypeEnum.Team.getValue(), SessionTypeEnum.SUPER_TEAM.getValue()};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f16622b = {MsgTypeEnum.text.getValue(), MsgTypeEnum.custom.getValue()};

    public static String a(SessionTypeEnum sessionTypeEnum, String str) {
        return sessionTypeEnum.getValue() + HXBridgeUtil.UNDERLINE_STR + str;
    }

    public static String b(String str) {
        int iIndexOf = str.indexOf(HXBridgeUtil.UNDERLINE_STR);
        if (iIndexOf == -1) {
            return null;
        }
        try {
            return str.substring(iIndexOf + 1);
        } catch (Throwable th) {
            th.printStackTrace();
            com.netease.nimlib.log.c.b.a.d("MsgIndexHelper", "getSessionIdFromNIMRecordId error, e=" + th.getMessage(), th);
            return null;
        }
    }

    public static String a(IMMessageImpl iMMessageImpl) {
        return iMMessageImpl.getSessionType().getValue() + HXBridgeUtil.UNDERLINE_STR + iMMessageImpl.getSessionId();
    }

    public static SessionTypeEnum a(String str) {
        int iIndexOf = str.indexOf(HXBridgeUtil.UNDERLINE_STR);
        if (iIndexOf == -1) {
            return null;
        }
        try {
            return SessionTypeEnum.typeOfValue(Integer.parseInt(str.substring(0, iIndexOf)));
        } catch (Throwable th) {
            th.printStackTrace();
            com.netease.nimlib.log.c.b.a.d("MsgIndexHelper", "getSessionTypeFromNIMRecordId error, e=" + th.getMessage(), th);
            return null;
        }
    }

    public static NIMIndexRecord b(IMMessageImpl iMMessageImpl) {
        NIMIndexRecord nIMIndexRecord = new NIMIndexRecord();
        nIMIndexRecord.type = 65536L;
        nIMIndexRecord.subtype = iMMessageImpl.getMsgType().getValue();
        nIMIndexRecord.dataid = iMMessageImpl.getMessageId();
        nIMIndexRecord.id = a(iMMessageImpl);
        nIMIndexRecord.time = iMMessageImpl.getTime();
        nIMIndexRecord.content = iMMessageImpl.getContent();
        return nIMIndexRecord;
    }

    public static boolean a(com.netease.nimlib.v2.i.a.a aVar) {
        int[] iArr;
        int[] iArr2;
        int value = aVar.getConversationTypeV1().getValue();
        int i = 0;
        while (true) {
            iArr = f16621a;
            if (i >= iArr.length || iArr[i] == value) {
                break;
            }
            i++;
        }
        if (i == iArr.length) {
            return false;
        }
        int value2 = aVar.getMessageTypeV1().getValue();
        int i2 = 0;
        while (true) {
            iArr2 = f16622b;
            if (i2 >= iArr2.length || iArr2[i2] == value2) {
                break;
            }
            i2++;
        }
        return i2 != iArr2.length;
    }

    public static List<NIMIndexRecord> a(long j, long j2) {
        List<IMMessageImpl> listQueryMessageListInSeqIdRange = MsgDBHelper.queryMessageListInSeqIdRange(j, j2, f16621a, f16622b);
        ArrayList arrayList = null;
        if (listQueryMessageListInSeqIdRange != null && !listQueryMessageListInSeqIdRange.isEmpty()) {
            for (IMMessageImpl iMMessageImpl : listQueryMessageListInSeqIdRange) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(b(iMMessageImpl));
            }
        }
        return arrayList;
    }

    public static List<MsgIndexRecord> a(List<NIMIndexRecord> list, String str) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<NIMIndexRecord> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new MsgIndexRecord(it.next(), str));
        }
        return arrayList;
    }
}
