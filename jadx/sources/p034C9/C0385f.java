package p034C9;

import kotlin.jvm.functions.Function0;
import p082G9.InterfaceC0831j;
import p082G9.InterfaceC0839r;

/* JADX INFO: renamed from: C9.f */
/* JADX INFO: loaded from: classes3.dex */
class C0385f implements Function0 {

    /* JADX INFO: renamed from: a */
    private final C0416u0 f1385a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0839r f1386b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0831j f1387c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0831j f1388d;

    public C0385f(C0416u0 c0416u0, InterfaceC0839r interfaceC0839r, InterfaceC0831j interfaceC0831j, InterfaceC0831j interfaceC0831j2) {
        this.f1385a = c0416u0;
        this.f1386b = interfaceC0839r;
        this.f1387c = interfaceC0831j;
        this.f1388d = interfaceC0831j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return Boolean.valueOf(C0387g.m1465y(this.f1385a, this.f1386b, this.f1387c, this.f1388d));
    }
}
