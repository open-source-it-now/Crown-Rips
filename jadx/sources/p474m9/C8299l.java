package p474m9;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: m9.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C8299l implements Iterator {

    /* JADX INFO: renamed from: a */
    private Iterator f31433a;

    public C8299l(Iterator it) {
        this.f31433a = it;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        Map.Entry entry = (Map.Entry) this.f31433a.next();
        entry.getValue();
        return entry;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f31433a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f31433a.remove();
    }
}
