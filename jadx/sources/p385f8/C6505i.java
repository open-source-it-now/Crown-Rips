package p385f8;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f8.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6505i {

    /* JADX INFO: renamed from: a */
    private final WeakReference f25150a;

    public C6505i(WeakReference ref) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        this.f25150a = ref;
    }

    /* JADX INFO: renamed from: a */
    public final WeakReference m27651a() {
        return this.f25150a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6505i) && Intrinsics.m34617b(this.f25150a, ((C6505i) obj).f25150a);
    }

    public int hashCode() {
        return this.f25150a.hashCode();
    }

    public String toString() {
        return "WeakDomWebViewRef(ref=" + this.f25150a + ")";
    }
}
