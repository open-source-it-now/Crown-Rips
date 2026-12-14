package com.google.firebase.datastorage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p288Y.AbstractC2895f;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34231d2 = {"T", "LY/f;", "LY/f$a;", "key", "defaultValue", "getOrDefault", "(LY/f;LY/f$a;Ljava/lang/Object;)Ljava/lang/Object;", "com.google.firebase-firebase-common"}, m34232k = 2, m34233mv = {2, 0, 0}, m34235xi = 48)
public final class JavaDataStorageKt {
    public static final <T> T getOrDefault(AbstractC2895f abstractC2895f, AbstractC2895f.a key, T t10) {
        Intrinsics.checkNotNullParameter(abstractC2895f, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        T t11 = (T) abstractC2895f.mo11314c(key);
        return t11 == null ? t10 : t11;
    }
}
