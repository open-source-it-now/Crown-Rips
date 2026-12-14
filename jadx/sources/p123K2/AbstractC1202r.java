package p123K2;

import p098I1.InterfaceC0927n;
import p134L1.InterfaceC1292d;
import p134L1.InterfaceC1296h;

/* JADX INFO: renamed from: K2.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1202r {

    /* JADX INFO: renamed from: K2.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC1184D {
        a() {
        }

        @Override // p123K2.InterfaceC1184D
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int mo4434a(InterfaceC1296h interfaceC1296h) {
            return interfaceC1296h.size();
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC1198n m4487a(InterfaceC0927n interfaceC0927n, InterfaceC1292d interfaceC1292d, InterfaceC1208x.a aVar) {
        C1207w c1207w = new C1207w(new a(), aVar, interfaceC0927n, null, false, false);
        interfaceC1292d.mo4851a(c1207w);
        return c1207w;
    }
}
