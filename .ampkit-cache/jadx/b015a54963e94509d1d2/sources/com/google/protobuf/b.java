package com.google.protobuf;

import com.google.protobuf.k0;
import defpackage.eq2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b<MessageType extends k0> implements eq2<MessageType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o f11686a = o.b();

    private MessageType c(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.h()) {
            return messagetype;
        }
        throw d(messagetype).asInvalidProtocolBufferException().setUnfinishedMessage(messagetype);
    }

    private UninitializedMessageException d(MessageType messagetype) {
        return messagetype instanceof a ? ((a) messagetype).l() : new UninitializedMessageException(messagetype);
    }

    @Override // defpackage.eq2
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public MessageType a(ByteString byteString, o oVar) throws InvalidProtocolBufferException {
        return (MessageType) c(f(byteString, oVar));
    }

    public MessageType f(ByteString byteString, o oVar) throws InvalidProtocolBufferException {
        try {
            i iVarNewCodedInput = byteString.newCodedInput();
            MessageType messagetypeB = b(iVarNewCodedInput, oVar);
            try {
                iVarNewCodedInput.a(0);
                return messagetypeB;
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(messagetypeB);
            }
        } catch (InvalidProtocolBufferException e2) {
            throw e2;
        }
    }
}
