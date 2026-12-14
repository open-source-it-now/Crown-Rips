package p306Z5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p319a6.AbstractC3224a;
import p333b6.InterfaceC3994b;
import p344c6.C4076a;

/* JADX INFO: renamed from: Z5.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C3146e extends AbstractC3144c {

    /* JADX INFO: renamed from: b */
    private int f11205b;

    public C3146e(int i10) {
        this.f11205b = i10;
    }

    /* JADX INFO: renamed from: d */
    private int m12248d(AbstractC3224a abstractC3224a) {
        return this.f11205b - (abstractC3224a.mo12517b() != null ? abstractC3224a.mo12517b().size() : 0);
    }

    @Override // p306Z5.AbstractC3144c
    /* JADX INFO: renamed from: a */
    public void mo12242a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC3224a abstractC3224a = (AbstractC3224a) it.next();
            if (abstractC3224a instanceof InterfaceC3994b) {
                arrayList.add(abstractC3224a);
            } else {
                arrayList.add(new C4076a(abstractC3224a, m12248d(abstractC3224a)));
            }
        }
        m12244b(arrayList);
    }
}
