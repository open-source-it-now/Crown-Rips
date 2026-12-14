package p123K2;

import p014B1.InterfaceC0123d;

/* JADX INFO: renamed from: K2.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1203s {

    /* JADX INFO: renamed from: K2.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC1210z {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC1204t f3875a;

        a(InterfaceC1204t interfaceC1204t) {
            this.f3875a = interfaceC1204t;
        }

        @Override // p123K2.InterfaceC1210z
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo4490a(InterfaceC0123d interfaceC0123d) {
            this.f3875a.mo4420i(interfaceC0123d);
        }

        @Override // p123K2.InterfaceC1210z
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo4491b(InterfaceC0123d interfaceC0123d) {
            this.f3875a.mo4412a(interfaceC0123d);
        }

        @Override // p123K2.InterfaceC1210z
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo4492c(InterfaceC0123d interfaceC0123d) {
            this.f3875a.mo4415d(interfaceC0123d);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C1205u m4489a(InterfaceC1208x interfaceC1208x, InterfaceC1204t interfaceC1204t) {
        interfaceC1204t.mo4424m(interfaceC1208x);
        return new C1205u(interfaceC1208x, new a(interfaceC1204t));
    }
}
