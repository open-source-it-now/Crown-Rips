package p303Z2;

import java.util.Arrays;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Z2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3119b {

    /* JADX INFO: renamed from: a */
    private final int f11146a;

    public C3119b(int i10) {
        this.f11146a = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m12161a() {
        return this.f11146a;
    }

    public String toString() {
        C8014J c8014j = C8014J.f30729a;
        String str = String.format(null, "Status: %d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f11146a)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
