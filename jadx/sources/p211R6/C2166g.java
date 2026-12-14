package p211R6;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R6.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2166g {

    /* JADX INFO: renamed from: a */
    private final long[] f7326a;

    /* JADX INFO: renamed from: b */
    private final int[] f7327b;

    /* JADX INFO: renamed from: c */
    private final long[] f7328c;

    public C2166g(long[] timings, int[] amplitudes, long[] oldSDKPattern) {
        Intrinsics.checkNotNullParameter(timings, "timings");
        Intrinsics.checkNotNullParameter(amplitudes, "amplitudes");
        Intrinsics.checkNotNullParameter(oldSDKPattern, "oldSDKPattern");
        this.f7326a = timings;
        this.f7327b = amplitudes;
        this.f7328c = oldSDKPattern;
    }

    /* JADX INFO: renamed from: a */
    public final int[] m8230a() {
        return this.f7327b;
    }

    /* JADX INFO: renamed from: b */
    public final long[] m8231b() {
        return this.f7326a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.m34617b(C2166g.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.haptics.arguments.HapticsVibrationType");
        C2166g c2166g = (C2166g) obj;
        return Arrays.equals(this.f7326a, c2166g.f7326a) && Arrays.equals(this.f7327b, c2166g.f7327b) && Arrays.equals(this.f7328c, c2166g.f7328c);
    }

    public int hashCode() {
        return (((Arrays.hashCode(this.f7326a) * 31) + Arrays.hashCode(this.f7327b)) * 31) + Arrays.hashCode(this.f7328c);
    }

    public String toString() {
        return "HapticsVibrationType(timings=" + Arrays.toString(this.f7326a) + ", amplitudes=" + Arrays.toString(this.f7327b) + ", oldSDKPattern=" + Arrays.toString(this.f7328c) + ")";
    }
}
