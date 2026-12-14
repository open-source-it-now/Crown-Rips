package p381f4;

import android.util.SparseIntArray;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: f4.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6476x {

    /* JADX INFO: renamed from: a */
    private final SparseIntArray f24990a = new SparseIntArray();

    /* JADX INFO: renamed from: a */
    public final void m27563a(long j10) {
        this.f24990a.put((int) j10, 0);
    }

    /* JADX INFO: renamed from: b */
    public final short m27564b(long j10) {
        int i10 = this.f24990a.get((int) j10, -1);
        if (i10 != -1) {
            return (short) (i10 & Settings.DEFAULT_INITIAL_WINDOW_SIZE);
        }
        throw new RuntimeException("Tried to get non-existent cookie");
    }

    /* JADX INFO: renamed from: c */
    public final boolean m27565c(long j10) {
        return this.f24990a.get((int) j10, -1) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m27566d(long j10) {
        int i10 = (int) j10;
        int i11 = this.f24990a.get(i10, -1);
        if (i11 == -1) {
            throw new RuntimeException("Tried to increment non-existent cookie");
        }
        this.f24990a.put(i10, i11 + 1);
    }

    /* JADX INFO: renamed from: e */
    public final void m27567e(long j10) {
        this.f24990a.delete((int) j10);
    }
}
