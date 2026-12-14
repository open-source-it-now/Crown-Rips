package p506p2;

import java.io.Closeable;
import kotlin.jvm.internal.Intrinsics;
import p146M1.AbstractC1460a;

/* JADX INFO: renamed from: p2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8577a implements Closeable {

    /* JADX INFO: renamed from: a */
    private int f32376a;

    /* JADX INFO: renamed from: b */
    private final AbstractC1460a f32377b;

    public C8577a(int i10, AbstractC1460a bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.f32376a = i10;
        this.f32377b = bitmap;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC1460a m37087c() {
        return this.f32377b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f32377b.close();
    }

    /* JADX INFO: renamed from: g */
    public final int m37088g() {
        return this.f32376a;
    }
}
