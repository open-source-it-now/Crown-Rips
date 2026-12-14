package p306Z5;

import com.optimove.android.main.sdk_configs.reused_configs.EventConfigs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p319a6.AbstractC3224a;
import p344c6.C4077b;

/* JADX INFO: renamed from: Z5.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C3143b extends AbstractC3144c {

    /* JADX INFO: renamed from: b */
    private Map f11200b;

    /* JADX INFO: renamed from: c */
    private int f11201c;

    public C3143b(Map map, int i10) {
        this.f11200b = map;
        this.f11201c = i10;
    }

    /* JADX INFO: renamed from: d */
    private int m12243d(AbstractC3224a abstractC3224a) {
        return this.f11201c - (abstractC3224a.mo12517b() != null ? abstractC3224a.mo12517b().size() : 0);
    }

    @Override // p306Z5.AbstractC3144c
    /* JADX INFO: renamed from: a */
    public void mo12242a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC3224a abstractC3224a = (AbstractC3224a) it.next();
            if (this.f11200b.containsKey(abstractC3224a.mo12516a())) {
                arrayList.add(new C4077b(abstractC3224a, (EventConfigs) this.f11200b.get(abstractC3224a.mo12516a()), m12243d(abstractC3224a)));
            } else {
                arrayList.add(abstractC3224a);
            }
        }
        m12244b(arrayList);
    }
}
