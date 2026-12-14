package p156N;

import android.os.Build;
import android.view.ScrollFeedbackProvider;
import android.view.View;

/* JADX INFO: renamed from: N.J */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1601J {

    /* JADX INFO: renamed from: a */
    private final d f5335a;

    /* JADX INFO: renamed from: N.J$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b implements d {

        /* JADX INFO: renamed from: a */
        private final ScrollFeedbackProvider f5336a;

        b(View view) {
            this.f5336a = ScrollFeedbackProvider.createProvider(view);
        }

        @Override // p156N.C1601J.d
        public void onScrollLimit(int i10, int i11, int i12, boolean z10) {
            this.f5336a.onScrollLimit(i10, i11, i12, z10);
        }

        @Override // p156N.C1601J.d
        public void onScrollProgress(int i10, int i11, int i12, int i13) {
            this.f5336a.onScrollProgress(i10, i11, i12, i13);
        }
    }

    /* JADX INFO: renamed from: N.J$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface d {
        void onScrollLimit(int i10, int i11, int i12, boolean z10);

        void onScrollProgress(int i10, int i11, int i12, int i13);
    }

    private C1601J(View view) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f5335a = new b(view);
        } else {
            this.f5335a = new c();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C1601J m6005a(View view) {
        return new C1601J(view);
    }

    /* JADX INFO: renamed from: b */
    public void m6006b(int i10, int i11, int i12, boolean z10) {
        this.f5335a.onScrollLimit(i10, i11, i12, z10);
    }

    /* JADX INFO: renamed from: c */
    public void m6007c(int i10, int i11, int i12, int i13) {
        this.f5335a.onScrollProgress(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: N.J$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c implements d {
        private c() {
        }

        @Override // p156N.C1601J.d
        public void onScrollLimit(int i10, int i11, int i12, boolean z10) {
        }

        @Override // p156N.C1601J.d
        public void onScrollProgress(int i10, int i11, int i12, int i13) {
        }
    }
}
