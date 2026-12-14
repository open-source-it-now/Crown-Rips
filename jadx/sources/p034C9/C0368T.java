package p034C9;

import java.util.List;
import kotlin.jvm.functions.Function1;
import p046D9.AbstractC0473g;

/* JADX INFO: renamed from: C9.T */
/* JADX INFO: loaded from: classes3.dex */
class C0368T implements Function1 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0418v0 f1353a;

    /* JADX INFO: renamed from: b */
    private final List f1354b;

    /* JADX INFO: renamed from: c */
    private final C0410r0 f1355c;

    /* JADX INFO: renamed from: d */
    private final boolean f1356d;

    public C0368T(InterfaceC0418v0 interfaceC0418v0, List list, C0410r0 c0410r0, boolean z10) {
        this.f1353a = interfaceC0418v0;
        this.f1354b = list;
        this.f1355c = c0410r0;
        this.f1356d = z10;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return C0370V.m1413l(this.f1353a, this.f1354b, this.f1355c, this.f1356d, (AbstractC0473g) obj);
    }
}
