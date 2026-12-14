package p034C9;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1409m;
import p153M8.InterfaceC1548h;

/* JADX INFO: renamed from: C9.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0421x implements InterfaceC0408q0 {

    /* JADX INFO: renamed from: a */
    public static final C0421x f1459a = new C0421x();

    private C0421x() {
    }

    @Override // p034C9.InterfaceC0408q0
    /* JADX INFO: renamed from: a */
    public C0410r0 mo1547a(InterfaceC1548h annotations, InterfaceC0418v0 interfaceC0418v0, InterfaceC1409m interfaceC1409m) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return annotations.isEmpty() ? C0410r0.f1427b.m1560k() : C0410r0.f1427b.m1559j(CollectionsKt.m34519e(new C0411s(annotations)));
    }
}
