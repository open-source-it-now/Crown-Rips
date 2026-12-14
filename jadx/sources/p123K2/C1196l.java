package p123K2;

import p098I1.InterfaceC0927n;
import p134L1.InterfaceC1292d;
import p207R2.InterfaceC2135e;

/* JADX INFO: renamed from: K2.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1196l implements InterfaceC1185a {

    /* JADX INFO: renamed from: K2.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC1184D {
        a() {
        }

        @Override // p123K2.InterfaceC1184D
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int mo4434a(InterfaceC2135e interfaceC2135e) {
            return interfaceC2135e.mo8176y();
        }
    }

    @Override // p123K2.InterfaceC1185a
    /* JADX INFO: renamed from: a */
    public InterfaceC1198n mo4435a(InterfaceC0927n interfaceC0927n, InterfaceC1292d interfaceC1292d, InterfaceC1208x.a aVar, boolean z10, boolean z11, InterfaceC1198n.b bVar) {
        C1207w c1207w = new C1207w(new a(), aVar, interfaceC0927n, bVar, z10, z11);
        interfaceC1292d.mo4851a(c1207w);
        return c1207w;
    }
}
