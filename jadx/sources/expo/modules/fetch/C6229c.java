package expo.modules.fetch;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;

/* JADX INFO: renamed from: expo.modules.fetch.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C6229c {

    /* JADX INFO: renamed from: a */
    private Request f23738a;

    public C6229c(Request request) {
        this.f23738a = request;
    }

    /* JADX INFO: renamed from: a */
    public final void m26707a(Request request) {
        this.f23738a = request;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6229c) && Intrinsics.m34617b(this.f23738a, ((C6229c) obj).f23738a);
    }

    public int hashCode() {
        Request request = this.f23738a;
        if (request == null) {
            return 0;
        }
        return request.hashCode();
    }

    public String toString() {
        return "RequestHolder(request=" + this.f23738a + ")";
    }
}
