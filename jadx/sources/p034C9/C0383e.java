package p034C9;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import p082G9.InterfaceC0831j;
import p082G9.InterfaceC0839r;

/* JADX INFO: renamed from: C9.e */
/* JADX INFO: loaded from: classes3.dex */
class C0383e implements Function1 {

    /* JADX INFO: renamed from: a */
    private final Collection f1376a;

    /* JADX INFO: renamed from: b */
    private final C0416u0 f1377b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0839r f1378c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0831j f1379d;

    public C0383e(Collection collection, C0416u0 c0416u0, InterfaceC0839r interfaceC0839r, InterfaceC0831j interfaceC0831j) {
        this.f1376a = collection;
        this.f1377b = c0416u0;
        this.f1378c = interfaceC0839r;
        this.f1379d = interfaceC0831j;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return C0387g.m1464x(this.f1376a, this.f1377b, this.f1378c, this.f1379d, (C0416u0.a) obj);
    }
}
