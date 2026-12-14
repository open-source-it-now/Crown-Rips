package kotlin.time;

import kotlin.jvm.internal.Intrinsics;
import p178O9.EnumC1888b;

/* JADX INFO: renamed from: kotlin.time.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C8137c {
    /* JADX INFO: renamed from: a */
    public static final double m35071a(double d10, EnumC1888b sourceUnit, EnumC1888b targetUnit) {
        Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
        Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
        long jConvert = targetUnit.m7353b().convert(1L, sourceUnit.m7353b());
        return jConvert > 0 ? d10 * jConvert : d10 / sourceUnit.m7353b().convert(1L, targetUnit.m7353b());
    }

    /* JADX INFO: renamed from: b */
    public static final long m35072b(long j10, EnumC1888b sourceUnit, EnumC1888b targetUnit) {
        Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
        Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
        return targetUnit.m7353b().convert(j10, sourceUnit.m7353b());
    }

    /* JADX INFO: renamed from: c */
    public static final long m35073c(long j10, EnumC1888b sourceUnit, EnumC1888b targetUnit) {
        Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
        Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
        return targetUnit.m7353b().convert(j10, sourceUnit.m7353b());
    }
}
