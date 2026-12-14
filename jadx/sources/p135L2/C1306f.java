package p135L2;

import java.util.Arrays;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p194Q1.AbstractC2060b;

/* JADX INFO: renamed from: L2.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1306f {

    /* JADX INFO: renamed from: e */
    public static final a f4325e = new a(null);

    /* JADX INFO: renamed from: a */
    public final int f4326a;

    /* JADX INFO: renamed from: b */
    public final int f4327b;

    /* JADX INFO: renamed from: c */
    public final float f4328c;

    /* JADX INFO: renamed from: d */
    public final float f4329d;

    /* JADX INFO: renamed from: L2.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1306f(int i10, int i11, float f10, float f11) {
        this.f4326a = i10;
        this.f4327b = i11;
        this.f4328c = f10;
        this.f4329d = f11;
        if (i10 <= 0) {
            throw new IllegalStateException("Check failed.");
        }
        if (i11 <= 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1306f)) {
            return false;
        }
        C1306f c1306f = (C1306f) obj;
        return this.f4326a == c1306f.f4326a && this.f4327b == c1306f.f4327b;
    }

    public int hashCode() {
        return AbstractC2060b.m7925a(this.f4326a, this.f4327b);
    }

    public String toString() {
        C8014J c8014j = C8014J.f30729a;
        String str = String.format(null, "%dx%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f4326a), Integer.valueOf(this.f4327b)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public /* synthetic */ C1306f(int i10, int i11, float f10, float f11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, (i12 & 4) != 0 ? 2048.0f : f10, (i12 & 8) != 0 ? 0.6666667f : f11);
    }
}
