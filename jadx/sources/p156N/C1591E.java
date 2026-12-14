package p156N;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: N.E */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1591E {

    /* JADX INFO: renamed from: a */
    private int f5330a;

    /* JADX INFO: renamed from: b */
    private int f5331b;

    public C1591E(ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: a */
    public int m5991a() {
        return this.f5331b | this.f5330a;
    }

    /* JADX INFO: renamed from: b */
    public void m5992b(View view, View view2, int i10) {
        m5993c(view, view2, i10, 0);
    }

    /* JADX INFO: renamed from: c */
    public void m5993c(View view, View view2, int i10, int i11) {
        if (i11 == 1) {
            this.f5331b = i10;
        } else {
            this.f5330a = i10;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m5994d(View view) {
        m5995e(view, 0);
    }

    /* JADX INFO: renamed from: e */
    public void m5995e(View view, int i10) {
        if (i10 == 1) {
            this.f5331b = 0;
        } else {
            this.f5330a = 0;
        }
    }
}
