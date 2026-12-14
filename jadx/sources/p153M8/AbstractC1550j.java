package p153M8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M8.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1550j {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC1548h m5840a(InterfaceC1548h first, InterfaceC1548h second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (first.isEmpty()) {
            return second;
        }
        return second.isEmpty() ? first : new C1555o(first, second);
    }
}
