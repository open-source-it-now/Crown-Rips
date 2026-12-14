package p127K6;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: K6.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1241p {

    /* JADX INFO: renamed from: a */
    private final List f4079a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private boolean f4080b;

    /* JADX INFO: renamed from: c */
    private boolean f4081c;

    /* JADX INFO: renamed from: a */
    public final void m4659a(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f4081c = true;
        this.f4079a.add(data);
    }

    /* JADX INFO: renamed from: b */
    public final ByteBuffer m4660b(boolean z10) {
        Iterator it = this.f4079a.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((byte[]) it.next()).length;
        }
        ByteBuffer byteBufferAllocateDirect = z10 ? ByteBuffer.allocateDirect(length) : ByteBuffer.allocate(length);
        Iterator it2 = this.f4079a.iterator();
        while (it2.hasNext()) {
            byteBufferAllocateDirect.put((byte[]) it2.next());
        }
        this.f4079a.clear();
        this.f4081c = true;
        this.f4080b = true;
        Intrinsics.m34619d(byteBufferAllocateDirect);
        return byteBufferAllocateDirect;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4661c() {
        return this.f4081c;
    }
}
