package p347c9;

import kotlin.jvm.functions.Function1;
import p082G9.InterfaceC0839r;

/* JADX INFO: renamed from: c9.c */
/* JADX INFO: loaded from: classes3.dex */
class C4118c implements Function1 {

    /* JADX INFO: renamed from: a */
    private final AbstractC4120d f16835a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0839r f16836b;

    public C4118c(AbstractC4120d abstractC4120d, InterfaceC0839r interfaceC0839r) {
        this.f16835a = abstractC4120d;
        this.f16836b = interfaceC0839r;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractC4120d.m18498I(this.f16835a, this.f16836b, (AbstractC4120d.a) obj);
    }
}
