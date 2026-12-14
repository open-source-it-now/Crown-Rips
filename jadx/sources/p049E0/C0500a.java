package p049E0;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;
import p037D0.C0430a;

/* JADX INFO: renamed from: E0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0500a {

    /* JADX INFO: renamed from: a */
    private final C0430a f1634a;

    /* JADX INFO: renamed from: b */
    private final float f1635b;

    public C0500a(C0430a _bounds, float f10) {
        Intrinsics.checkNotNullParameter(_bounds, "_bounds");
        this.f1634a = _bounds;
        this.f1635b = f10;
    }

    /* JADX INFO: renamed from: a */
    public final Rect m2029a() {
        return this.f1634a.m1642a();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.m34617b(C0500a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.m34620e(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        C0500a c0500a = (C0500a) obj;
        return Intrinsics.m34617b(this.f1634a, c0500a.f1634a) && this.f1635b == c0500a.f1635b;
    }

    public int hashCode() {
        return (this.f1634a.hashCode() * 31) + Float.hashCode(this.f1635b);
    }

    public String toString() {
        return "WindowMetrics(_bounds=" + this.f1634a + ", density=" + this.f1635b + ')';
    }
}
