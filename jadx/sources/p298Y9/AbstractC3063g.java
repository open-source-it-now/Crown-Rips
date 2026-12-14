package p298Y9;

import p250U9.C2571E;

/* JADX INFO: renamed from: Y9.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3063g {

    /* JADX INFO: renamed from: a */
    private static final C2571E f10946a = new C2571E("NO_OWNER");

    /* JADX INFO: renamed from: b */
    private static final C2571E f10947b = new C2571E("ALREADY_LOCKED_BY_OWNER");

    /* JADX INFO: renamed from: a */
    public static final InterfaceC3057a m11854a(boolean z10) {
        return new C3062f(z10);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC3057a m11855b(boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return m11854a(z10);
    }
}
