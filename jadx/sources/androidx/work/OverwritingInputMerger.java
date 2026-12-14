package androidx.work;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class OverwritingInputMerger extends AbstractC3951k {
    @Override // androidx.work.AbstractC3951k
    /* JADX INFO: renamed from: b */
    public C3926e mo17775b(List list) {
        C3926e.a aVar = new C3926e.a();
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            map.putAll(((C3926e) it.next()).m17841h());
        }
        aVar.m17847c(map);
        return aVar.m17845a();
    }
}
