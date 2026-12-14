package p523q7;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q7.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8788o extends AbstractC8790q {

    /* JADX INFO: renamed from: a */
    private final Object f32946a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8788o(Object convertedValue) {
        super(null);
        Intrinsics.checkNotNullParameter(convertedValue, "convertedValue");
        this.f32946a = convertedValue;
    }

    /* JADX INFO: renamed from: a */
    public final Object m37666a() {
        return this.f32946a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8788o) && Intrinsics.m34617b(this.f32946a, ((C8788o) obj).f32946a);
    }

    public int hashCode() {
        return this.f32946a.hashCode();
    }

    public String toString() {
        return "ConvertedValue(convertedValue=" + this.f32946a + ")";
    }
}
