package p034C9;

import java.util.List;
import kotlin.jvm.functions.Function1;
import p046D9.AbstractC0473g;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: C9.U */
/* JADX INFO: loaded from: classes3.dex */
class C0369U implements Function1 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0418v0 f1357a;

    /* JADX INFO: renamed from: b */
    private final List f1358b;

    /* JADX INFO: renamed from: c */
    private final C0410r0 f1359c;

    /* JADX INFO: renamed from: d */
    private final boolean f1360d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC9262k f1361e;

    public C0369U(InterfaceC0418v0 interfaceC0418v0, List list, C0410r0 c0410r0, boolean z10, InterfaceC9262k interfaceC9262k) {
        this.f1357a = interfaceC0418v0;
        this.f1358b = list;
        this.f1359c = c0410r0;
        this.f1360d = z10;
        this.f1361e = interfaceC9262k;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return C0370V.m1416o(this.f1357a, this.f1358b, this.f1359c, this.f1360d, this.f1361e, (AbstractC0473g) obj);
    }
}
