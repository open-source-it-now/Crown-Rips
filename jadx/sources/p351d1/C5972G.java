package p351d1;

import p364e1.AbstractC6100c;
import p391g1.C6646d;

/* JADX INFO: renamed from: d1.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5972G implements InterfaceC5979N {

    /* JADX INFO: renamed from: a */
    public static final C5972G f22770a = new C5972G();

    private C5972G() {
    }

    @Override // p351d1.InterfaceC5979N
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C6646d mo25432a(AbstractC6100c abstractC6100c, float f10) {
        boolean z10 = abstractC6100c.mo25867i() == AbstractC6100c.b.BEGIN_ARRAY;
        if (z10) {
            abstractC6100c.mo25875z();
        }
        float fNextDouble = (float) abstractC6100c.nextDouble();
        float fNextDouble2 = (float) abstractC6100c.nextDouble();
        while (abstractC6100c.hasNext()) {
            abstractC6100c.mo25865O();
        }
        if (z10) {
            abstractC6100c.mo25874w();
        }
        return new C6646d((fNextDouble / 100.0f) * f10, (fNextDouble2 / 100.0f) * f10);
    }
}
