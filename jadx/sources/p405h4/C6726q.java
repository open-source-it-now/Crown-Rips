package p405h4;

import com.facebook.react.uimanager.C4874v;
import com.facebook.react.uimanager.C4878z;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h4.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6726q {

    /* JADX INFO: renamed from: a */
    private final float f26625a;

    /* JADX INFO: renamed from: b */
    private final float f26626b;

    public C6726q(float f10, float f11) {
        this.f26625a = f10;
        this.f26626b = f11;
    }

    /* JADX INFO: renamed from: a */
    public final float m29519a() {
        return this.f26625a;
    }

    /* JADX INFO: renamed from: b */
    public final float m29520b() {
        return this.f26626b;
    }

    /* JADX INFO: renamed from: c */
    public final C6726q m29521c() {
        return new C6726q(C4878z.m21281i(this.f26625a), C4878z.m21281i(this.f26626b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6726q)) {
            return false;
        }
        C6726q c6726q = (C6726q) obj;
        return Float.compare(this.f26625a, c6726q.f26625a) == 0 && Float.compare(this.f26626b, c6726q.f26626b) == 0;
    }

    public int hashCode() {
        return (Float.hashCode(this.f26625a) * 31) + Float.hashCode(this.f26626b);
    }

    public String toString() {
        return "CornerRadii(horizontal=" + this.f26625a + ", vertical=" + this.f26626b + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6726q(C4874v length, float f10, float f11) {
        this(length.m21245b(f10), length.m21245b(f11));
        Intrinsics.checkNotNullParameter(length, "length");
    }
}
