package com.netease.nimlib.v2.j;

import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import com.netease.nimlib.sdk.v2.notification.V2NIMCustomNotification;
import com.netease.nimlib.sdk.v2.notification.config.V2NIMNotificationAntispamConfig;
import com.netease.nimlib.sdk.v2.notification.config.V2NIMNotificationConfig;
import com.netease.nimlib.sdk.v2.notification.config.V2NIMNotificationPushConfig;
import com.netease.nimlib.sdk.v2.notification.config.V2NIMNotificationRouteConfig;

/* JADX INFO: loaded from: classes4.dex */
public class b implements V2NIMCustomNotification {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private V2NIMConversationType f17370c;
    private long d;
    private String e;
    private V2NIMNotificationConfig f;
    private V2NIMNotificationPushConfig g;
    private V2NIMNotificationAntispamConfig h;
    private V2NIMNotificationRouteConfig i;

    public void a(String str) {
        this.f17368a = str;
    }

    public void b(String str) {
        this.f17369b = str;
    }

    public void c(String str) {
        this.e = str;
    }

    @Override // com.netease.nimlib.sdk.v2.notification.V2NIMCustomNotification
    public V2NIMNotificationAntispamConfig getAntispamConfig() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.v2.notification.V2NIMCustomNotification
    public String getContent() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.v2.notification.V2NIMCustomNotification
    public V2NIMConversationType getConversationType() {
        return this.f17370c;
    }

    @Override // com.netease.nimlib.sdk.v2.notification.V2NIMCustomNotification
    public V2NIMNotificationConfig getNotificationConfig() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.v2.notification.V2NIMCustomNotification
    public V2NIMNotificationPushConfig getPushConfig() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.v2.notification.V2NIMCustomNotification
    public String getReceiverId() {
        return this.f17369b;
    }

    @Override // com.netease.nimlib.sdk.v2.notification.V2NIMCustomNotification
    public V2NIMNotificationRouteConfig getRouteConfig() {
        return this.i;
    }

    @Override // com.netease.nimlib.sdk.v2.notification.V2NIMCustomNotification
    public String getSenderId() {
        return this.f17368a;
    }

    @Override // com.netease.nimlib.sdk.v2.notification.V2NIMCustomNotification
    public long getTimestamp() {
        return this.d;
    }

    public String toString() {
        return "V2NIMCustomNotificationImpl{senderId='" + this.f17368a + "', receiverId='" + this.f17369b + "', conversationType=" + this.f17370c + ", timestamp=" + this.d + ", content='" + this.e + "', notificationConfig=" + this.f + ", pushConfig=" + this.g + ", antispamConfig=" + this.h + ", routeConfig=" + this.i + '}';
    }

    public void a(V2NIMConversationType v2NIMConversationType) {
        this.f17370c = v2NIMConversationType;
    }

    public void a(long j) {
        this.d = j;
    }

    public void a(V2NIMNotificationConfig v2NIMNotificationConfig) {
        this.f = v2NIMNotificationConfig;
    }

    public void a(V2NIMNotificationPushConfig v2NIMNotificationPushConfig) {
        this.g = v2NIMNotificationPushConfig;
    }

    public void a(V2NIMNotificationAntispamConfig v2NIMNotificationAntispamConfig) {
        this.h = v2NIMNotificationAntispamConfig;
    }

    public void a(V2NIMNotificationRouteConfig v2NIMNotificationRouteConfig) {
        this.i = v2NIMNotificationRouteConfig;
    }
}
