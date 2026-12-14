package p405h4;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h4.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6725p {

    /* JADX INFO: renamed from: a */
    private final C6726q f26621a;

    /* JADX INFO: renamed from: b */
    private final C6726q f26622b;

    /* JADX INFO: renamed from: c */
    private final C6726q f26623c;

    /* JADX INFO: renamed from: d */
    private final C6726q f26624d;

    public C6725p(C6726q topLeft, C6726q topRight, C6726q bottomLeft, C6726q bottomRight) {
        Intrinsics.checkNotNullParameter(topLeft, "topLeft");
        Intrinsics.checkNotNullParameter(topRight, "topRight");
        Intrinsics.checkNotNullParameter(bottomLeft, "bottomLeft");
        Intrinsics.checkNotNullParameter(bottomRight, "bottomRight");
        this.f26621a = topLeft;
        this.f26622b = topRight;
        this.f26623c = bottomLeft;
        this.f26624d = bottomRight;
    }

    /* JADX INFO: renamed from: a */
    public final C6726q m29513a() {
        return this.f26623c;
    }

    /* JADX INFO: renamed from: b */
    public final C6726q m29514b() {
        return this.f26624d;
    }

    /* JADX INFO: renamed from: c */
    public final C6726q m29515c() {
        return this.f26621a;
    }

    /* JADX INFO: renamed from: d */
    public final C6726q m29516d() {
        return this.f26622b;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m29517e() {
        return this.f26621a.m29519a() > 0.0f || this.f26621a.m29520b() > 0.0f || this.f26622b.m29519a() > 0.0f || this.f26622b.m29520b() > 0.0f || this.f26623c.m29519a() > 0.0f || this.f26623c.m29520b() > 0.0f || this.f26624d.m29519a() > 0.0f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6725p)) {
            return false;
        }
        C6725p c6725p = (C6725p) obj;
        return Intrinsics.m34617b(this.f26621a, c6725p.f26621a) && Intrinsics.m34617b(this.f26622b, c6725p.f26622b) && Intrinsics.m34617b(this.f26623c, c6725p.f26623c) && Intrinsics.m34617b(this.f26624d, c6725p.f26624d);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m29518f() {
        return Intrinsics.m34617b(this.f26621a, this.f26622b) && Intrinsics.m34617b(this.f26621a, this.f26623c) && Intrinsics.m34617b(this.f26621a, this.f26624d);
    }

    public int hashCode() {
        return (((((this.f26621a.hashCode() * 31) + this.f26622b.hashCode()) * 31) + this.f26623c.hashCode()) * 31) + this.f26624d.hashCode();
    }

    public String toString() {
        return "ComputedBorderRadius(topLeft=" + this.f26621a + ", topRight=" + this.f26622b + ", bottomLeft=" + this.f26623c + ", bottomRight=" + this.f26624d + ")";
    }
}
