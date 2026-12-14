package p123K2;

import p098I1.InterfaceC0925l;
import p146M1.AbstractC1460a;

/* JADX INFO: renamed from: K2.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1205u implements InterfaceC1208x {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1208x f3876a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1210z f3877b;

    public C1205u(InterfaceC1208x interfaceC1208x, InterfaceC1210z interfaceC1210z) {
        this.f3876a = interfaceC1208x;
        this.f3877b = interfaceC1210z;
    }

    @Override // p123K2.InterfaceC1208x
    /* JADX INFO: renamed from: b */
    public void mo4496b(Object obj) {
        this.f3876a.mo4496b(obj);
    }

    @Override // p123K2.InterfaceC1208x
    /* JADX INFO: renamed from: c */
    public boolean mo4497c(InterfaceC0925l interfaceC0925l) {
        return this.f3876a.mo4497c(interfaceC0925l);
    }

    @Override // p123K2.InterfaceC1208x
    /* JADX INFO: renamed from: e */
    public AbstractC1460a mo4498e(Object obj, AbstractC1460a abstractC1460a) {
        this.f3877b.mo4492c(obj);
        return this.f3876a.mo4498e(obj, abstractC1460a);
    }

    @Override // p123K2.InterfaceC1208x
    /* JADX INFO: renamed from: g */
    public int mo4499g(InterfaceC0925l interfaceC0925l) {
        return this.f3876a.mo4499g(interfaceC0925l);
    }

    @Override // p123K2.InterfaceC1208x
    public AbstractC1460a get(Object obj) {
        AbstractC1460a abstractC1460a = this.f3876a.get(obj);
        if (abstractC1460a == null) {
            this.f3877b.mo4491b(obj);
            return abstractC1460a;
        }
        this.f3877b.mo4490a(obj);
        return abstractC1460a;
    }
}
