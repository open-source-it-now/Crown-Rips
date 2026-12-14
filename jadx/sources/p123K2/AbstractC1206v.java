package p123K2;

import p014B1.InterfaceC0123d;

/* JADX INFO: renamed from: K2.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1206v {

    /* JADX INFO: renamed from: K2.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC1210z {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC1204t f3878a;

        a(InterfaceC1204t interfaceC1204t) {
            this.f3878a = interfaceC1204t;
        }

        @Override // p123K2.InterfaceC1210z
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo4490a(InterfaceC0123d interfaceC0123d) {
            this.f3878a.mo4423l(interfaceC0123d);
        }

        @Override // p123K2.InterfaceC1210z
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo4491b(InterfaceC0123d interfaceC0123d) {
            this.f3878a.mo4425n(interfaceC0123d);
        }

        @Override // p123K2.InterfaceC1210z
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo4492c(InterfaceC0123d interfaceC0123d) {
            this.f3878a.mo4417f(interfaceC0123d);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C1205u m4500a(InterfaceC1208x interfaceC1208x, InterfaceC1204t interfaceC1204t) {
        interfaceC1204t.mo4422k(interfaceC1208x);
        return new C1205u(interfaceC1208x, new a(interfaceC1204t));
    }
}
