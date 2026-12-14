package p298Y9;

import p250U9.AbstractC2574H;
import p250U9.C2571E;

/* JADX INFO: renamed from: Y9.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3068l {

    /* JADX INFO: renamed from: a */
    private static final int f10958a = AbstractC2574H.m10016e("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);

    /* JADX INFO: renamed from: b */
    private static final C2571E f10959b = new C2571E("PERMIT");

    /* JADX INFO: renamed from: c */
    private static final C2571E f10960c = new C2571E("TAKEN");

    /* JADX INFO: renamed from: d */
    private static final C2571E f10961d = new C2571E("BROKEN");

    /* JADX INFO: renamed from: e */
    private static final C2571E f10962e = new C2571E("CANCELLED");

    /* JADX INFO: renamed from: f */
    private static final int f10963f = AbstractC2574H.m10016e("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    /* JADX INFO: renamed from: a */
    public static final InterfaceC3064h m11878a(int i10, int i11) {
        return new C3067k(i10, i11);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC3064h m11879b(int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return m11878a(i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final C3069m m11887j(long j10, C3069m c3069m) {
        return new C3069m(j10, c3069m, 0);
    }
}
