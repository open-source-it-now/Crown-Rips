package p024C;

import android.graphics.Insets;
import android.graphics.Rect;

/* JADX INFO: renamed from: C.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0226e {

    /* JADX INFO: renamed from: e */
    public static final C0226e f885e = new C0226e(0, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final int f886a;

    /* JADX INFO: renamed from: b */
    public final int f887b;

    /* JADX INFO: renamed from: c */
    public final int f888c;

    /* JADX INFO: renamed from: d */
    public final int f889d;

    /* JADX INFO: renamed from: C.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static Insets m893a(int i10, int i11, int i12, int i13) {
            return Insets.of(i10, i11, i12, i13);
        }
    }

    private C0226e(int i10, int i11, int i12, int i13) {
        this.f886a = i10;
        this.f887b = i11;
        this.f888c = i12;
        this.f889d = i13;
    }

    /* JADX INFO: renamed from: a */
    public static C0226e m888a(C0226e c0226e, C0226e c0226e2) {
        return m889b(Math.max(c0226e.f886a, c0226e2.f886a), Math.max(c0226e.f887b, c0226e2.f887b), Math.max(c0226e.f888c, c0226e2.f888c), Math.max(c0226e.f889d, c0226e2.f889d));
    }

    /* JADX INFO: renamed from: b */
    public static C0226e m889b(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? f885e : new C0226e(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: c */
    public static C0226e m890c(Rect rect) {
        return m889b(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: d */
    public static C0226e m891d(Insets insets) {
        return m889b(insets.left, insets.top, insets.right, insets.bottom);
    }

    /* JADX INFO: renamed from: e */
    public Insets m892e() {
        return a.m893a(this.f886a, this.f887b, this.f888c, this.f889d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0226e.class != obj.getClass()) {
            return false;
        }
        C0226e c0226e = (C0226e) obj;
        return this.f889d == c0226e.f889d && this.f886a == c0226e.f886a && this.f888c == c0226e.f888c && this.f887b == c0226e.f887b;
    }

    public int hashCode() {
        return (((((this.f886a * 31) + this.f887b) * 31) + this.f888c) * 31) + this.f889d;
    }

    public String toString() {
        return "Insets{left=" + this.f886a + ", top=" + this.f887b + ", right=" + this.f888c + ", bottom=" + this.f889d + '}';
    }
}
