package p309Z8;

import kotlin.jvm.functions.Function1;
import p034C9.AbstractC0382d0;
import p046D9.AbstractC0473g;
import p141L8.InterfaceC1393e;

/* JADX INFO: renamed from: Z8.h */
/* JADX INFO: loaded from: classes3.dex */
class C3166h implements Function1 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1393e f11287a;

    /* JADX INFO: renamed from: b */
    private final C3167i f11288b;

    /* JADX INFO: renamed from: c */
    private final AbstractC0382d0 f11289c;

    /* JADX INFO: renamed from: d */
    private final C3159a f11290d;

    public C3166h(InterfaceC1393e interfaceC1393e, C3167i c3167i, AbstractC0382d0 abstractC0382d0, C3159a c3159a) {
        this.f11287a = interfaceC1393e;
        this.f11288b = c3167i;
        this.f11289c = abstractC0382d0;
        this.f11290d = c3159a;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return C3167i.m12329k(this.f11287a, this.f11288b, this.f11289c, this.f11290d, (AbstractC0473g) obj);
    }
}
