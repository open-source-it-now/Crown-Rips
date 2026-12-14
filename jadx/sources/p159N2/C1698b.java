package p159N2;

import com.facebook.imagepipeline.producers.C4424i0;
import com.facebook.imagepipeline.producers.InterfaceC4408a0;
import com.facebook.imagepipeline.producers.InterfaceC4410b0;
import p146M1.AbstractC1460a;
import p218S1.InterfaceC2295c;
import p231T2.InterfaceC2360d;
import p291Y2.C2918b;

/* JADX INFO: renamed from: N2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1698b extends AbstractC1697a {
    private C1698b(InterfaceC4408a0 interfaceC4408a0, C4424i0 c4424i0, InterfaceC2360d interfaceC2360d) {
        super(interfaceC4408a0, c4424i0, interfaceC2360d);
    }

    /* JADX INFO: renamed from: G */
    public static InterfaceC2295c m6569G(InterfaceC4408a0 interfaceC4408a0, C4424i0 c4424i0, InterfaceC2360d interfaceC2360d) {
        if (C2918b.m11442d()) {
            C2918b.m11439a("CloseableProducerToDataSourceAdapter#create");
        }
        C1698b c1698b = new C1698b(interfaceC4408a0, c4424i0, interfaceC2360d);
        if (C2918b.m11442d()) {
            C2918b.m11440b();
        }
        return c1698b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p218S1.AbstractC2293a
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo6573g(AbstractC1460a abstractC1460a) {
        AbstractC1460a.m5390v(abstractC1460a);
    }

    @Override // p218S1.AbstractC2293a, p218S1.InterfaceC2295c
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public AbstractC1460a getResult() {
        return AbstractC1460a.m5388o((AbstractC1460a) super.getResult());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p159N2.AbstractC1697a
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void mo6564E(AbstractC1460a abstractC1460a, int i10, InterfaceC4410b0 interfaceC4410b0) {
        super.mo6564E(AbstractC1460a.m5388o(abstractC1460a), i10, interfaceC4410b0);
    }
}
