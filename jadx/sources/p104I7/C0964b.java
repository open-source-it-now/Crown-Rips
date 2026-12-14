package p104I7;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: renamed from: I7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0964b implements InterfaceC0969g {

    /* JADX INFO: renamed from: a */
    private final byte[] f3024a;

    /* JADX INFO: renamed from: b */
    private final C0973k f3025b;

    private C0964b(byte[] bArr, C0973k c0973k) {
        Objects.requireNonNull(bArr, "value must not be null");
        this.f3024a = bArr;
        Objects.requireNonNull(c0973k, "params must not be null");
        this.f3025b = c0973k;
    }

    /* JADX INFO: renamed from: e */
    public static C0964b m3601e(byte[] bArr) {
        return new C0964b(bArr, C0973k.f3035b);
    }

    @Override // p104I7.InterfaceC0974l
    /* JADX INFO: renamed from: a */
    public C0973k mo3596a() {
        return this.f3025b;
    }

    @Override // p104I7.InterfaceC0979q
    /* JADX INFO: renamed from: c */
    public StringBuilder mo3598c(StringBuilder sb2) {
        sb2.append(':');
        sb2.append(Base64.encodeToString(this.f3024a, 0));
        sb2.append(':');
        this.f3025b.m3634o(sb2);
        return sb2;
    }

    @Override // p144M.InterfaceC1457h
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public ByteBuffer get() {
        return ByteBuffer.wrap(this.f3024a);
    }

    @Override // p104I7.InterfaceC0969g
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C0964b mo3597b(C0973k c0973k) {
        Objects.requireNonNull(c0973k, "params must not be null");
        return c0973k.isEmpty() ? this : new C0964b(this.f3024a, c0973k);
    }
}
