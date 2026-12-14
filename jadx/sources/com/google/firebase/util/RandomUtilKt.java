package com.google.firebase.util;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.AbstractC7941I;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.AbstractC8048d;
import kotlin.ranges.AbstractC8056f;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u001a\u0010\u0006\u001a\u00020\u00038\u0002X\u0082T¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u0012\u0004\b\b\u0010\t¨\u0006\n"}, m34231d2 = {"Lkotlin/random/d;", "", "length", "", "nextAlphanumericString", "(Lkotlin/random/d;I)Ljava/lang/String;", "ALPHANUMERIC_ALPHABET", "Ljava/lang/String;", "getALPHANUMERIC_ALPHABET$annotations", "()V", "com.google.firebase-firebase-common"}, m34232k = 2, m34233mv = {2, 0, 0}, m34235xi = 48)
public final class RandomUtilKt {
    private static final String ALPHANUMERIC_ALPHABET = "23456789abcdefghjkmnpqrstvwxyz";

    public static final String nextAlphanumericString(AbstractC8048d abstractC8048d, int i10) {
        Intrinsics.checkNotNullParameter(abstractC8048d, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("invalid length: " + i10).toString());
        }
        IntRange intRangeP = AbstractC8056f.m34721p(0, i10);
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(intRangeP, 10));
        Iterator it = intRangeP.iterator();
        while (it.hasNext()) {
            ((AbstractC7941I) it).nextInt();
            arrayList.add(Character.valueOf(StringsKt.m35029j1(ALPHANUMERIC_ALPHABET, abstractC8048d)));
        }
        return CollectionsKt.m34297s0(arrayList, "", null, null, 0, null, null, 62, null);
    }

    private static /* synthetic */ void getALPHANUMERIC_ALPHABET$annotations() {
    }
}
