package com.netease.nimlib.sdk.chatroom.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.netease.nimlib.sdk.StatusCode;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class EnterChatRoomResultData implements Parcelable, Serializable {
    public static final Parcelable.Creator<EnterChatRoomResultData> CREATOR = new Parcelable.Creator<EnterChatRoomResultData>() { // from class: com.netease.nimlib.sdk.chatroom.model.EnterChatRoomResultData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EnterChatRoomResultData createFromParcel(Parcel parcel) {
            return new EnterChatRoomResultData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EnterChatRoomResultData[] newArray(int i) {
            return new EnterChatRoomResultData[i];
        }
    };
    private String account;
    private ChatRoomMember member;
    private int resCode;
    private String roomId;
    private ChatRoomInfo roomInfo;
    private StatusCode status;

    public EnterChatRoomResultData(String str, int i, StatusCode statusCode, ChatRoomInfo chatRoomInfo, ChatRoomMember chatRoomMember, String str2) {
        this.roomId = str;
        this.resCode = i;
        this.status = statusCode;
        this.roomInfo = chatRoomInfo;
        this.member = chatRoomMember;
        this.account = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAccount() {
        return this.account;
    }

    public ChatRoomMember getMember() {
        return this.member;
    }

    public int getResCode() {
        return this.resCode;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public ChatRoomInfo getRoomInfo() {
        return this.roomInfo;
    }

    public StatusCode getStatus() {
        return this.status;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.roomId);
        parcel.writeInt(this.resCode);
        parcel.writeInt(this.status.getValue());
        parcel.writeParcelable(this.roomInfo, i);
        parcel.writeParcelable(this.member, i);
        parcel.writeString(this.account);
    }

    protected EnterChatRoomResultData(Parcel parcel) {
        this.roomId = parcel.readString();
        this.resCode = parcel.readInt();
        this.status = StatusCode.typeOfValue(parcel.readInt());
        this.roomInfo = (ChatRoomInfo) parcel.readParcelable(getClass().getClassLoader());
        this.member = (ChatRoomMember) parcel.readParcelable(getClass().getClassLoader());
        this.account = parcel.readString();
    }
}
