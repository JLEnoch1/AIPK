package com.google.gson;

import defpackage.lr1;
import defpackage.zq1;

/* JADX INFO: loaded from: classes4.dex */
public enum LongSerializationPolicy {
    DEFAULT { // from class: com.google.gson.LongSerializationPolicy.1
        @Override // com.google.gson.LongSerializationPolicy
        public zq1 serialize(Long l) {
            return new lr1(l);
        }
    },
    STRING { // from class: com.google.gson.LongSerializationPolicy.2
        @Override // com.google.gson.LongSerializationPolicy
        public zq1 serialize(Long l) {
            return new lr1(String.valueOf(l));
        }
    };

    public abstract zq1 serialize(Long l);
}
