package p037D0;

import android.graphics.Rect;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: D0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0430a {

    /* JADX INFO: renamed from: e */
    public static final a f1468e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final C0430a f1469f = new C0430a(0, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    private final int f1470a;

    /* JADX INFO: renamed from: b */
    private final int f1471b;

    /* JADX INFO: renamed from: c */
    private final int f1472c;

    /* JADX INFO: renamed from: d */
    private final int f1473d;

    /* JADX INFO: renamed from: D0.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C0430a(int i10, int i11, int i12, int i13) {
        this.f1470a = i10;
        this.f1471b = i11;
        this.f1472c = i12;
        this.f1473d = i13;
        if (i10 > i12) {
            throw new IllegalArgumentException(("Left must be less than or equal to right, left: " + i10 + ", right: " + i12).toString());
        }
        if (i11 <= i13) {
            return;
        }
        throw new IllegalArgumentException(("top must be less than or equal to bottom, top: " + i11 + ", bottom: " + i13).toString());
    }

    /* JADX INFO: renamed from: a */
    public final Rect m1642a() {
        return new Rect(this.f1470a, this.f1471b, this.f1472c, this.f1473d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.m34617b(C0430a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.m34620e(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        C0430a c0430a = (C0430a) obj;
        return this.f1470a == c0430a.f1470a && this.f1471b == c0430a.f1471b && this.f1472c == c0430a.f1472c && this.f1473d == c0430a.f1473d;
    }

    public int hashCode() {
        return (((((this.f1470a * 31) + this.f1471b) * 31) + this.f1472c) * 31) + this.f1473d;
    }

    public String toString() {
        return C0430a.class.getSimpleName() + " { [" + this.f1470a + ',' + this.f1471b + ',' + this.f1472c + ',' + this.f1473d + "] }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0430a(Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        Intrinsics.checkNotNullParameter(rect, "rect");
    }
}
