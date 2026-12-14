package p288Y;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2896g {
    /* JADX INFO: renamed from: a */
    public static final AbstractC2895f m11329a() {
        return new C2892c(null, true, 1, null);
    }

    /* JADX INFO: renamed from: b */
    public static final C2892c m11330b(AbstractC2895f.b... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        C2892c c2892c = new C2892c(null, false, 1, null);
        c2892c.m11317h((AbstractC2895f.b[]) Arrays.copyOf(pairs, pairs.length));
        return c2892c;
    }
}
