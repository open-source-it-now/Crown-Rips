package kotlin.time;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p178O9.EnumC1888b;
import p636z8.AbstractC9503a;

/* JADX INFO: renamed from: kotlin.time.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8136b {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final long m35063d(long j10, int i10) {
        return C8135a.m35038e((j10 << 1) + ((long) i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final long m35064e(long j10) {
        return C8135a.m35038e((j10 << 1) + 1);
    }

    /* JADX INFO: renamed from: f */
    private static final long m35065f(long j10) {
        return (-4611686018426L > j10 || j10 >= 4611686018427L) ? m35064e(AbstractC8056f.m34717l(j10, -4611686018427387903L, 4611686018427387903L)) : m35066g(m35067h(j10));
    }

    /* JADX INFO: renamed from: g */
    private static final long m35066g(long j10) {
        return C8135a.m35038e(j10 << 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final long m35067h(long j10) {
        return j10 * ((long) 1000000);
    }

    /* JADX INFO: renamed from: i */
    public static final long m35068i(double d10, EnumC1888b unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        double dM35071a = C8137c.m35071a(d10, unit, EnumC1888b.NANOSECONDS);
        if (Double.isNaN(dM35071a)) {
            throw new IllegalArgumentException("Duration value cannot be NaN.");
        }
        long jD = AbstractC9503a.m40372d(dM35071a);
        return (-4611686018426999999L > jD || jD >= 4611686018427000000L) ? m35065f(AbstractC9503a.m40372d(C8137c.m35071a(d10, unit, EnumC1888b.MILLISECONDS))) : m35066g(jD);
    }

    /* JADX INFO: renamed from: j */
    public static final long m35069j(int i10, EnumC1888b unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return unit.compareTo(EnumC1888b.SECONDS) <= 0 ? m35066g(C8137c.m35073c(i10, unit, EnumC1888b.NANOSECONDS)) : m35070k(i10, unit);
    }

    /* JADX INFO: renamed from: k */
    public static final long m35070k(long j10, EnumC1888b unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        EnumC1888b enumC1888b = EnumC1888b.NANOSECONDS;
        long jM35073c = C8137c.m35073c(4611686018426999999L, enumC1888b, unit);
        return ((-jM35073c) > j10 || j10 > jM35073c) ? m35064e(AbstractC8056f.m34717l(C8137c.m35072b(j10, unit, EnumC1888b.MILLISECONDS), -4611686018427387903L, 4611686018427387903L)) : m35066g(C8137c.m35073c(j10, unit, enumC1888b));
    }
}
