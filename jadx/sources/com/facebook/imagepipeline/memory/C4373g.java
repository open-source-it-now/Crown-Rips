package com.facebook.imagepipeline.memory;

import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p134L1.AbstractC1299k;
import p146M1.AbstractC1460a;
import p243U2.C2489s;
import p243U2.InterfaceC2487q;

/* JADX INFO: renamed from: com.facebook.imagepipeline.memory.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4373g extends AbstractC1299k {

    /* JADX INFO: renamed from: a */
    private final AbstractC4372f f17674a;

    /* JADX INFO: renamed from: b */
    private AbstractC1460a f17675b;

    /* JADX INFO: renamed from: c */
    private int f17676c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.memory.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends RuntimeException {
        public a() {
            super("OutputStream no longer valid");
        }
    }

    public /* synthetic */ C4373g(AbstractC4372f abstractC4372f, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC4372f, (i11 & 2) != 0 ? abstractC4372f.m19443D() : i10);
    }

    /* JADX INFO: renamed from: g */
    private final void m19445g() {
        if (!AbstractC1460a.m5391x0(this.f17675b)) {
            throw new a();
        }
    }

    @Override // p134L1.AbstractC1299k, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        AbstractC1460a.m5390v(this.f17675b);
        this.f17675b = null;
        this.f17676c = -1;
        super.close();
    }

    /* JADX INFO: renamed from: h */
    public final void m19446h(int i10) throws Throwable {
        m19445g();
        AbstractC1460a abstractC1460a = this.f17675b;
        if (abstractC1460a == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Intrinsics.m34619d(abstractC1460a);
        if (i10 <= ((InterfaceC2487q) abstractC1460a.m5392B()).mo9531c()) {
            return;
        }
        Object obj = this.f17674a.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        InterfaceC2487q interfaceC2487q = (InterfaceC2487q) obj;
        AbstractC1460a abstractC1460a2 = this.f17675b;
        if (abstractC1460a2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Intrinsics.m34619d(abstractC1460a2);
        ((InterfaceC2487q) abstractC1460a2.m5392B()).mo9534i(0, interfaceC2487q, 0, this.f17676c);
        AbstractC1460a abstractC1460a3 = this.f17675b;
        Intrinsics.m34619d(abstractC1460a3);
        abstractC1460a3.close();
        this.f17675b = AbstractC1460a.m5385f1(interfaceC2487q, this.f17674a);
    }

    @Override // p134L1.AbstractC1299k
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public C2489s mo4864c() {
        m19445g();
        AbstractC1460a abstractC1460a = this.f17675b;
        if (abstractC1460a != null) {
            return new C2489s(abstractC1460a, this.f17676c);
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // p134L1.AbstractC1299k
    public int size() {
        return this.f17676c;
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        write(new byte[]{(byte) i10});
    }

    public C4373g(AbstractC4372f pool, int i10) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        if (i10 > 0) {
            this.f17674a = pool;
            this.f17676c = 0;
            this.f17675b = AbstractC1460a.m5385f1(pool.get(i10), pool);
            return;
        }
        throw new IllegalStateException("Check failed.");
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer, int i10, int i11) throws Throwable {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (i10 >= 0 && i11 >= 0 && i10 + i11 <= buffer.length) {
            m19445g();
            m19446h(this.f17676c + i11);
            AbstractC1460a abstractC1460a = this.f17675b;
            if (abstractC1460a != null) {
                ((InterfaceC2487q) abstractC1460a.m5392B()).mo9533h(this.f17676c, buffer, i10, i11);
                this.f17676c += i11;
                return;
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new ArrayIndexOutOfBoundsException("length=" + buffer.length + "; regionStart=" + i10 + "; regionLength=" + i11);
    }
}
