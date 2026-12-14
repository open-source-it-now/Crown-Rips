package p033C8;

import java.util.NoSuchElementException;
import kotlin.collections.AbstractC7942J;

/* JADX INFO: renamed from: C8.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0334c extends AbstractC7942J {

    /* JADX INFO: renamed from: a */
    private final long f1286a;

    /* JADX INFO: renamed from: b */
    private final long f1287b;

    /* JADX INFO: renamed from: c */
    private boolean f1288c;

    /* JADX INFO: renamed from: d */
    private long f1289d;

    public C0334c(long j10, long j11, long j12) {
        this.f1286a = j12;
        this.f1287b = j11;
        boolean z10 = false;
        if (j12 <= 0 ? j10 >= j11 : j10 <= j11) {
            z10 = true;
        }
        this.f1288c = z10;
        this.f1289d = z10 ? j10 : j11;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f1288c;
    }

    @Override // kotlin.collections.AbstractC7942J
    public long nextLong() {
        long j10 = this.f1289d;
        if (j10 != this.f1287b) {
            this.f1289d = this.f1286a + j10;
            return j10;
        }
        if (!this.f1288c) {
            throw new NoSuchElementException();
        }
        this.f1288c = false;
        return j10;
    }
}
