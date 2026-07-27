package com.netease.nimflutter;

import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.netease.nimlib.sdk.NotificationFoldStyle;
import com.netease.nimlib.sdk.misc.DirCacheFileType;
import com.netease.nimlib.sdk.msg.constant.ChatRoomQueueChangeType;
import com.netease.nimlib.sdk.msg.constant.NotificationExtraTypeEnum;
import com.netease.nimlib.sdk.robot.model.RobotMsgType;
import defpackage.k14;
import defpackage.pn1;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes4.dex */
public final class EnumTypeMappingRegistry {
    public static final EnumTypeMappingRegistry INSTANCE = new EnumTypeMappingRegistry();
    private static final Map<Class<?>, Map<?, Object>> enumTypeMappingRegistry = b0.k(k14.a(NotificationFoldStyle.class, b0.k(k14.a(NotificationFoldStyle.ALL, "all"), k14.a(NotificationFoldStyle.EXPAND, "expand"), k14.a(NotificationFoldStyle.CONTACT, "contact"))), k14.a(NotificationExtraTypeEnum.class, b0.k(k14.a(NotificationExtraTypeEnum.MESSAGE, "message"), k14.a(NotificationExtraTypeEnum.JSON_ARR_STR, "jsonArrStr"))), k14.a(RobotMsgType.class, b0.k(k14.a("01", "text"), k14.a(RobotMsgType.LINK, "link"), k14.a(RobotMsgType.WELCOME, "welcome"))), k14.a(ChatRoomQueueChangeType.class, b0.k(k14.a(ChatRoomQueueChangeType.undefined, "undefined"), k14.a(ChatRoomQueueChangeType.OFFER, "offer"), k14.a(ChatRoomQueueChangeType.POLL, "poll"), k14.a(ChatRoomQueueChangeType.DROP, "drop"), k14.a(ChatRoomQueueChangeType.PARTCLEAR, "partialClear"), k14.a(ChatRoomQueueChangeType.BATCH_UPDATE, "batchUpdate"))), k14.a(DirCacheFileType.class, b0.k(k14.a(DirCacheFileType.IMAGE, "image"), k14.a(DirCacheFileType.VIDEO, "video"), k14.a(DirCacheFileType.THUMB, "thumb"), k14.a(DirCacheFileType.AUDIO, MediaFormat.KEY_AUDIO), k14.a(DirCacheFileType.LOG, "log"), k14.a(DirCacheFileType.OTHER, "other"))));

    private EnumTypeMappingRegistry() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ <TYPE, V> TYPE enumFromValue(V v) {
        Map<Class<?>, Map<?, Object>> enumTypeMappingRegistry2 = getEnumTypeMappingRegistry();
        pn1.l(4, "TYPE");
        Map<?, Object> map = enumTypeMappingRegistry2.get(Object.class);
        pn1.d(map, "null cannot be cast to non-null type kotlin.collections.Map<TYPE of com.netease.nimflutter.EnumTypeMappingRegistry.enumFromValue, V of com.netease.nimflutter.EnumTypeMappingRegistry.enumFromValue>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<?, Object> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), v)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (TYPE) CollectionsKt___CollectionsKt.L(linkedHashMap.keySet());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ <TYPE, V> TYPE enumFromValueOrDefault(V v, TYPE type) {
        Map<Class<?>, Map<?, Object>> enumTypeMappingRegistry2 = getEnumTypeMappingRegistry();
        pn1.l(4, "TYPE");
        Map<?, Object> map = enumTypeMappingRegistry2.get(Object.class);
        Map<?, Object> map2 = map instanceof Map ? map : null;
        if (map2 == null) {
            return type;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<?, Object> entry : map2.entrySet()) {
            if (pn1.a(entry.getValue(), v)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Object objN = CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        if (objN == null) {
            objN = type;
        }
        return objN == null ? type : (TYPE) objN;
    }

    public final /* synthetic */ <TYPE, V> V enumToValue(TYPE type) {
        Map<Class<?>, Map<?, Object>> enumTypeMappingRegistry2 = getEnumTypeMappingRegistry();
        pn1.l(4, "TYPE");
        Map<?, Object> map = enumTypeMappingRegistry2.get(Object.class);
        if (map != null) {
            return (V) map.get(type);
        }
        return null;
    }

    public final Map<Class<?>, Map<?, Object>> getEnumTypeMappingRegistry() {
        return enumTypeMappingRegistry;
    }
}
