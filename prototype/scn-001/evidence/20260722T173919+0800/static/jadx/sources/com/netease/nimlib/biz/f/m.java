package com.netease.nimlib.biz.f;

import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.msg.SystemMessageService;
import com.netease.nimlib.sdk.msg.constant.SystemMessageStatus;
import com.netease.nimlib.sdk.msg.constant.SystemMessageType;
import com.netease.nimlib.sdk.msg.model.SystemMessage;
import com.netease.nimlib.session.MsgDBHelper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class m extends com.netease.nimlib.i.k implements SystemMessageService {
    @Override // com.netease.nimlib.sdk.msg.SystemMessageService
    public void clearSystemMessages() {
        MsgDBHelper.clearSystemMessages();
    }

    @Override // com.netease.nimlib.sdk.msg.SystemMessageService
    public void clearSystemMessagesByType(List<SystemMessageType> list) {
        MsgDBHelper.clearSystemMessages(list);
    }

    @Override // com.netease.nimlib.sdk.msg.SystemMessageService
    public void deleteSystemMessage(long j) {
        MsgDBHelper.deleteSystemMessage(j);
    }

    @Override // com.netease.nimlib.sdk.msg.SystemMessageService
    public InvocationFuture<List<SystemMessage>> querySystemMessageByType(List<SystemMessageType> list, int i, int i2) {
        ArrayList<SystemMessage> arrayListQuerySystemMessage = MsgDBHelper.querySystemMessage(list, i, i2);
        com.netease.nimlib.session.j.a(arrayListQuerySystemMessage);
        com.netease.nimlib.session.j.b(arrayListQuerySystemMessage);
        b().b(arrayListQuerySystemMessage).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.SystemMessageService
    public List<SystemMessage> querySystemMessageByTypeBlock(List<SystemMessageType> list, int i, int i2) {
        ArrayList<SystemMessage> arrayListQuerySystemMessage = MsgDBHelper.querySystemMessage(list, i, i2);
        com.netease.nimlib.session.j.a(arrayListQuerySystemMessage);
        com.netease.nimlib.session.j.b(arrayListQuerySystemMessage);
        return arrayListQuerySystemMessage;
    }

    @Override // com.netease.nimlib.sdk.msg.SystemMessageService
    public InvocationFuture<List<SystemMessage>> querySystemMessageUnread() {
        ArrayList<SystemMessage> arrayListQuerySystemMessageUnread = MsgDBHelper.querySystemMessageUnread();
        com.netease.nimlib.session.j.a(arrayListQuerySystemMessageUnread);
        com.netease.nimlib.session.j.b(arrayListQuerySystemMessageUnread);
        b().b(arrayListQuerySystemMessageUnread).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.SystemMessageService
    public InvocationFuture<Integer> querySystemMessageUnreadCount() {
        b().b(Integer.valueOf(querySystemMessageUnreadCountBlock())).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.SystemMessageService
    public int querySystemMessageUnreadCountBlock() {
        return MsgDBHelper.querySystemMessageUnreadNum();
    }

    @Override // com.netease.nimlib.sdk.msg.SystemMessageService
    public int querySystemMessageUnreadCountByType(List<SystemMessageType> list) {
        return MsgDBHelper.querySystemMessageUnreadNum(list);
    }

    @Override // com.netease.nimlib.sdk.msg.SystemMessageService
    public InvocationFuture<List<SystemMessage>> querySystemMessages(int i, int i2) {
        ArrayList<SystemMessage> arrayListQuerySystemMessages = MsgDBHelper.querySystemMessages(i, i2);
        com.netease.nimlib.session.j.a(arrayListQuerySystemMessages);
        com.netease.nimlib.session.j.b(arrayListQuerySystemMessages);
        b().b(arrayListQuerySystemMessages).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.SystemMessageService
    public List<SystemMessage> querySystemMessagesBlock(int i, int i2) {
        ArrayList<SystemMessage> arrayListQuerySystemMessages = MsgDBHelper.querySystemMessages(i, i2);
        com.netease.nimlib.session.j.a(arrayListQuerySystemMessages);
        com.netease.nimlib.session.j.b(arrayListQuerySystemMessages);
        return arrayListQuerySystemMessages;
    }

    @Override // com.netease.nimlib.sdk.msg.SystemMessageService
    public void resetSystemMessageUnreadCount() {
        MsgDBHelper.setAllSystemMessageRead();
        com.netease.nimlib.i.c.a(0);
    }

    @Override // com.netease.nimlib.sdk.msg.SystemMessageService
    public void resetSystemMessageUnreadCountByType(List<SystemMessageType> list) {
        MsgDBHelper.setAllSystemMessageRead(list);
    }

    @Override // com.netease.nimlib.sdk.msg.SystemMessageService
    public void setSystemMessageRead(long j) {
        MsgDBHelper.setSystemMessageRead(j);
        com.netease.nimlib.i.c.a(querySystemMessageUnreadCountBlock());
    }

    @Override // com.netease.nimlib.sdk.msg.SystemMessageService
    public void setSystemMessageStatus(long j, SystemMessageStatus systemMessageStatus) {
        MsgDBHelper.setSystemMessageStatus(j, systemMessageStatus);
    }
}
