package p034C9;

import kotlin.jvm.internal.Intrinsics;
import p153M8.InterfaceC1548h;

/* JADX INFO: renamed from: C9.s0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0412s0 {
    /* JADX INFO: renamed from: a */
    public static final C0410r0 m1564a(C0410r0 c0410r0, InterfaceC1548h newAnnotations) {
        C0410r0 c0410r0M1556q;
        Intrinsics.checkNotNullParameter(c0410r0, "<this>");
        Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
        if (AbstractC0413t.m1566a(c0410r0) == newAnnotations) {
            return c0410r0;
        }
        C0411s c0411sM1567b = AbstractC0413t.m1567b(c0410r0);
        if (c0411sM1567b != null && (c0410r0M1556q = c0410r0.m1556q(c0411sM1567b)) != null) {
            c0410r0 = c0410r0M1556q;
        }
        return (newAnnotations.iterator().hasNext() || !newAnnotations.isEmpty()) ? c0410r0.m1555n(new C0411s(newAnnotations)) : c0410r0;
    }

    /* JADX INFO: renamed from: b */
    public static final C0410r0 m1565b(InterfaceC1548h interfaceC1548h) {
        Intrinsics.checkNotNullParameter(interfaceC1548h, "<this>");
        return InterfaceC0408q0.a.m1548a(C0421x.f1459a, interfaceC1548h, null, null, 6, null);
    }
}
