package okio;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: okio.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8535C {

    /* JADX INFO: renamed from: a */
    public static final C8535C f32258a = new C8535C();

    /* JADX INFO: renamed from: b */
    private static final int f32259b = 65536;

    /* JADX INFO: renamed from: c */
    private static final C8534B f32260c = new C8534B(new byte[0], 0, 0, false, false);

    /* JADX INFO: renamed from: d */
    private static final int f32261d;

    /* JADX INFO: renamed from: e */
    private static final AtomicReference[] f32262e;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f32261d = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i10 = 0; i10 < iHighestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference();
        }
        f32262e = atomicReferenceArr;
    }

    private C8535C() {
    }

    /* JADX INFO: renamed from: a */
    private final AtomicReference m36890a() {
        return f32262e[(int) (Thread.currentThread().getId() & (((long) f32261d) - 1))];
    }

    /* JADX INFO: renamed from: b */
    public static final void m36891b(C8534B segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        if (segment.f32256f != null || segment.f32257g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.f32254d) {
            return;
        }
        AtomicReference atomicReferenceM36890a = f32258a.m36890a();
        C8534B c8534b = f32260c;
        C8534B c8534b2 = (C8534B) atomicReferenceM36890a.getAndSet(c8534b);
        if (c8534b2 == c8534b) {
            return;
        }
        int i10 = c8534b2 != null ? c8534b2.f32253c : 0;
        if (i10 >= f32259b) {
            atomicReferenceM36890a.set(c8534b2);
            return;
        }
        segment.f32256f = c8534b2;
        segment.f32252b = 0;
        segment.f32253c = i10 + 8192;
        atomicReferenceM36890a.set(segment);
    }

    /* JADX INFO: renamed from: c */
    public static final C8534B m36892c() {
        AtomicReference atomicReferenceM36890a = f32258a.m36890a();
        C8534B c8534b = f32260c;
        C8534B c8534b2 = (C8534B) atomicReferenceM36890a.getAndSet(c8534b);
        if (c8534b2 == c8534b) {
            return new C8534B();
        }
        if (c8534b2 == null) {
            atomicReferenceM36890a.set(null);
            return new C8534B();
        }
        atomicReferenceM36890a.set(c8534b2.f32256f);
        c8534b2.f32256f = null;
        c8534b2.f32253c = 0;
        return c8534b2;
    }
}
