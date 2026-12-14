package p523q7;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q7.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8784k {
    /* JADX INFO: renamed from: a */
    public static final Class m37640a(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        if (Intrinsics.m34617b(cls, Integer.TYPE)) {
            return Integer.class;
        }
        if (Intrinsics.m34617b(cls, Long.TYPE)) {
            return Long.class;
        }
        if (Intrinsics.m34617b(cls, Double.TYPE)) {
            return Double.class;
        }
        if (Intrinsics.m34617b(cls, Float.TYPE)) {
            return Float.class;
        }
        if (Intrinsics.m34617b(cls, Boolean.TYPE)) {
            return Boolean.class;
        }
        if (Intrinsics.m34617b(cls, Byte.TYPE)) {
            return Byte.class;
        }
        if (Intrinsics.m34617b(cls, Short.TYPE)) {
            return Short.class;
        }
        return Intrinsics.m34617b(cls, Character.TYPE) ? Character.class : cls;
    }
}
