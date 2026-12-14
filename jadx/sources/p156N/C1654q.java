package p156N;

import android.view.DisplayCutout;
import p144M.AbstractC1451b;

/* JADX INFO: renamed from: N.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1654q {

    /* JADX INFO: renamed from: a */
    private final DisplayCutout f5450a;

    /* JADX INFO: renamed from: N.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static int m6364a(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetBottom();
        }

        /* JADX INFO: renamed from: b */
        static int m6365b(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetLeft();
        }

        /* JADX INFO: renamed from: c */
        static int m6366c(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetRight();
        }

        /* JADX INFO: renamed from: d */
        static int m6367d(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetTop();
        }
    }

    private C1654q(DisplayCutout displayCutout) {
        this.f5450a = displayCutout;
    }

    /* JADX INFO: renamed from: e */
    static C1654q m6359e(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new C1654q(displayCutout);
    }

    /* JADX INFO: renamed from: a */
    public int m6360a() {
        return a.m6364a(this.f5450a);
    }

    /* JADX INFO: renamed from: b */
    public int m6361b() {
        return a.m6365b(this.f5450a);
    }

    /* JADX INFO: renamed from: c */
    public int m6362c() {
        return a.m6366c(this.f5450a);
    }

    /* JADX INFO: renamed from: d */
    public int m6363d() {
        return a.m6367d(this.f5450a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1654q.class != obj.getClass()) {
            return false;
        }
        return AbstractC1451b.m5365a(this.f5450a, ((C1654q) obj).f5450a);
    }

    public int hashCode() {
        DisplayCutout displayCutout = this.f5450a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f5450a + "}";
    }
}
