package p541s0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s0.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8904d {

    /* JADX INFO: renamed from: a */
    public static final String[] f33285a = new String[0];

    /* JADX INFO: renamed from: a */
    public static final void m38044a(StringBuilder builder, int i10) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        for (int i11 = 0; i11 < i10; i11++) {
            builder.append("?");
            if (i11 < i10 - 1) {
                builder.append(",");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final StringBuilder m38045b() {
        return new StringBuilder();
    }
}
