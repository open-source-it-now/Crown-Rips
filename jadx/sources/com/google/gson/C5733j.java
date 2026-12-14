package com.google.gson;

import java.util.Set;
import p030C5.C0318g;

/* JADX INFO: renamed from: com.google.gson.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5733j extends AbstractC5674g {

    /* JADX INFO: renamed from: a */
    private final C0318g f22188a = new C0318g();

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C5733j) && ((C5733j) obj).f22188a.equals(this.f22188a);
        }
        return true;
    }

    public int hashCode() {
        return this.f22188a.hashCode();
    }

    /* JADX INFO: renamed from: k */
    public void m24471k(String str, AbstractC5674g abstractC5674g) {
        C0318g c0318g = this.f22188a;
        if (abstractC5674g == null) {
            abstractC5674g = C5676i.f22034a;
        }
        c0318g.put(str, abstractC5674g);
    }

    /* JADX INFO: renamed from: l */
    public Set m24472l() {
        return this.f22188a.entrySet();
    }
}
