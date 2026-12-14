package p577v0;

import android.database.sqlite.SQLiteProgram;
import kotlin.jvm.internal.Intrinsics;
import p565u0.InterfaceC9095i;

/* JADX INFO: renamed from: v0.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9201g implements InterfaceC9095i {

    /* JADX INFO: renamed from: a */
    private final SQLiteProgram f34558a;

    public C9201g(SQLiteProgram delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f34558a = delegate;
    }

    @Override // p565u0.InterfaceC9095i
    /* JADX INFO: renamed from: M */
    public void mo37275M(int i10, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f34558a.bindString(i10, value);
    }

    @Override // p565u0.InterfaceC9095i
    /* JADX INFO: renamed from: X */
    public void mo37277X(int i10, double d10) {
        this.f34558a.bindDouble(i10, d10);
    }

    @Override // p565u0.InterfaceC9095i
    /* JADX INFO: renamed from: c1 */
    public void mo37278c1(int i10) {
        this.f34558a.bindNull(i10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f34558a.close();
    }

    @Override // p565u0.InterfaceC9095i
    /* JADX INFO: renamed from: q0 */
    public void mo37279q0(int i10, long j10) {
        this.f34558a.bindLong(i10, j10);
    }

    @Override // p565u0.InterfaceC9095i
    /* JADX INFO: renamed from: w0 */
    public void mo37280w0(int i10, byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f34558a.bindBlob(i10, value);
    }
}
