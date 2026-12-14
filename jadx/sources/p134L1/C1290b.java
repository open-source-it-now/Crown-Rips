package p134L1;

import java.nio.ByteBuffer;
import okhttp3.internal.http2.Http2;
import p144M.InterfaceC1453d;

/* JADX INFO: renamed from: L1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1290b implements InterfaceC1453d {

    /* JADX INFO: renamed from: a */
    public static final C1290b f4275a = new C1290b();

    /* JADX INFO: renamed from: b */
    private static int f4276b = Http2.INITIAL_MAX_FRAME_SIZE;

    /* JADX INFO: renamed from: c */
    private static final ThreadLocal f4277c = new a();

    /* JADX INFO: renamed from: L1.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ByteBuffer initialValue() {
            return ByteBuffer.allocate(C1290b.f4276b);
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m4845e() {
        return f4276b;
    }

    @Override // p144M.InterfaceC1453d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public ByteBuffer mo4847b() {
        return (ByteBuffer) f4277c.get();
    }

    @Override // p144M.InterfaceC1453d
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean mo4846a(ByteBuffer byteBuffer) {
        return true;
    }
}
