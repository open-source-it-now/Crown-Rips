package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.gson.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5672e extends AbstractC5674g implements Iterable {

    /* JADX INFO: renamed from: a */
    private final List f22033a = new ArrayList();

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C5672e) && ((C5672e) obj).f22033a.equals(this.f22033a);
        }
        return true;
    }

    public int hashCode() {
        return this.f22033a.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f22033a.iterator();
    }

    /* JADX INFO: renamed from: k */
    public void m24354k(AbstractC5674g abstractC5674g) {
        if (abstractC5674g == null) {
            abstractC5674g = C5676i.f22034a;
        }
        this.f22033a.add(abstractC5674g);
    }
}
