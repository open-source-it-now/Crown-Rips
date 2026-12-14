package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.collect.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5442e extends AbstractC5458u implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a */
    final Comparator f21637a;

    C5442e(Comparator comparator) {
        this.f21637a = (Comparator) AbstractC8985n.m38504j(comparator);
    }

    @Override // com.google.common.collect.AbstractC5458u, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f21637a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5442e) {
            return this.f21637a.equals(((C5442e) obj).f21637a);
        }
        return false;
    }

    public int hashCode() {
        return this.f21637a.hashCode();
    }

    public String toString() {
        return this.f21637a.toString();
    }
}
