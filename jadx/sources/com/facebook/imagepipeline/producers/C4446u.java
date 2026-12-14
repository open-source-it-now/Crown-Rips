package com.facebook.imagepipeline.producers;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p123K2.C1194j;
import p279X2.C2807b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4446u {

    /* JADX INFO: renamed from: a */
    public static final C4446u f17991a = new C4446u();

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    private C4446u() {
    }

    /* JADX INFO: renamed from: a */
    public static final C1194j m19768a(C2807b imageRequest, C1194j c1194j, C1194j c1194j2, Map map) {
        String strM10920f;
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        if (imageRequest.m10917c() == C2807b.b.SMALL) {
            return c1194j;
        }
        if (imageRequest.m10917c() == C2807b.b.DEFAULT) {
            return c1194j2;
        }
        if (imageRequest.m10917c() != C2807b.b.DYNAMIC || map == null || (strM10920f = imageRequest.m10920f()) == null) {
            return null;
        }
        return (C1194j) map.get(strM10920f);
    }
}
