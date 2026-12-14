package p493o4;

import android.text.SpannableStringBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: o4.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8463q {

    /* JADX INFO: renamed from: d */
    public static final a f32147d = new a(null);

    /* JADX INFO: renamed from: a */
    private final int f32148a;

    /* JADX INFO: renamed from: b */
    private final int f32149b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8458l f32150c;

    /* JADX INFO: renamed from: o4.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C8463q(int i10, int i11, InterfaceC8458l what) {
        Intrinsics.checkNotNullParameter(what, "what");
        this.f32148a = i10;
        this.f32149b = i11;
        this.f32150c = what;
    }

    /* JADX INFO: renamed from: a */
    public final void m36618a(SpannableStringBuilder builder, int i10) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (i10 < 0) {
            throw new IllegalStateException("Check failed.");
        }
        int i11 = this.f32148a == 0 ? 18 : 34;
        int i12 = 255 - i10;
        if (i12 < 0) {
            AbstractC1026a.m3944F("SetSpanOperation", "Text tree size exceeded the limit, styling may become unpredictable");
        }
        builder.setSpan(this.f32150c, this.f32148a, this.f32149b, ((Math.max(i12, 0) << 16) & 16711680) | (i11 & (-16711681)));
    }
}
