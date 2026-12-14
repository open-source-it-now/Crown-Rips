package com.google.android.play.integrity.internal;

import java.util.Set;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5420t extends AbstractC5416p implements Set {

    /* JADX INFO: renamed from: b */
    private transient AbstractC5419s f21622b;

    AbstractC5420t() {
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC5420t m23884i() {
        return C5422v.f21626f;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5420t) {
            ((AbstractC5420t) obj).mo23887k();
            if (obj.hashCode() != 0) {
                return false;
            }
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC5419s m23885f() {
        AbstractC5419s abstractC5419s = this.f21622b;
        if (abstractC5419s != null) {
            return abstractC5419s;
        }
        AbstractC5419s abstractC5419sMo23886g = mo23886g();
        this.f21622b = abstractC5419sMo23886g;
        return abstractC5419sMo23886g;
    }

    /* JADX INFO: renamed from: g */
    abstract AbstractC5419s mo23886g();

    /* JADX INFO: renamed from: k */
    abstract boolean mo23887k();
}
