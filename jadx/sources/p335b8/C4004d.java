package p335b8;

import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: b8.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4004d {

    /* JADX INFO: renamed from: a */
    private final String f16572a;

    public C4004d(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f16572a = message;
    }

    /* JADX INFO: renamed from: a */
    public final Map m18240a() {
        return AbstractC7944L.m34330f(AbstractC8213r.m35247a("message", this.f16572a));
    }

    /* JADX INFO: renamed from: b */
    public final String m18241b() {
        return this.f16572a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4004d) && Intrinsics.m34617b(this.f16572a, ((C4004d) obj).f16572a);
    }

    public int hashCode() {
        return this.f16572a.hashCode();
    }

    public String toString() {
        return "UpdatesStateError(message=" + this.f16572a + ")";
    }
}
