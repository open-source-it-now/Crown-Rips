package p243U2;

import com.facebook.imagepipeline.memory.AbstractC4372f;
import com.facebook.imagepipeline.memory.C4373g;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import p098I1.AbstractC0929p;
import p134L1.C1300l;
import p134L1.InterfaceC1297i;

/* JADX INFO: renamed from: U2.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2490t implements InterfaceC1297i {

    /* JADX INFO: renamed from: a */
    private final AbstractC4372f f8733a;

    /* JADX INFO: renamed from: b */
    private final C1300l f8734b;

    public C2490t(AbstractC4372f pool, C1300l pooledByteStreams) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        Intrinsics.checkNotNullParameter(pooledByteStreams, "pooledByteStreams");
        this.f8733a = pool;
        this.f8734b = pooledByteStreams;
    }

    /* JADX INFO: renamed from: f */
    public final C2489s m9581f(InputStream inputStream, C4373g outputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        this.f8734b.m4865a(inputStream, outputStream);
        return outputStream.mo4864c();
    }

    @Override // p134L1.InterfaceC1297i
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C2489s mo4861c(InputStream inputStream) throws Throwable {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        C4373g c4373g = new C4373g(this.f8733a, 0, 2, null);
        try {
            return m9581f(inputStream, c4373g);
        } finally {
            c4373g.close();
        }
    }

    @Override // p134L1.InterfaceC1297i
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public C2489s mo4862d(InputStream inputStream, int i10) throws Throwable {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        C4373g c4373g = new C4373g(this.f8733a, i10);
        try {
            return m9581f(inputStream, c4373g);
        } finally {
            c4373g.close();
        }
    }

    @Override // p134L1.InterfaceC1297i
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public C2489s mo4860b(byte[] bytes) throws Throwable {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        C4373g c4373g = new C4373g(this.f8733a, bytes.length);
        try {
            try {
                c4373g.write(bytes, 0, bytes.length);
                C2489s c2489sMo4864c = c4373g.mo4864c();
                c4373g.close();
                return c2489sMo4864c;
            } catch (IOException e10) {
                throw AbstractC0929p.m3514a(e10);
            }
        } catch (Throwable th) {
            c4373g.close();
            throw th;
        }
    }

    @Override // p134L1.InterfaceC1297i
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public C4373g mo4859a() {
        return new C4373g(this.f8733a, 0, 2, null);
    }

    @Override // p134L1.InterfaceC1297i
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public C4373g mo4863e(int i10) {
        return new C4373g(this.f8733a, i10);
    }
}
