package io.sentry.android.replay;

import androidx.compose.ui.semantics.SemanticsPropertyKey;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7318t {

    /* JADX INFO: renamed from: a */
    public static final C7318t f28826a = new C7318t();

    /* JADX INFO: renamed from: b */
    private static final SemanticsPropertyKey f28827b = new SemanticsPropertyKey("SentryPrivacy", a.f28829a);

    /* JADX INFO: renamed from: c */
    public static final int f28828c = SemanticsPropertyKey.$stable;

    /* JADX INFO: renamed from: io.sentry.android.replay.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8033o implements Function2 {

        /* JADX INFO: renamed from: a */
        public static final a f28829a = new a();

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, String str2) {
            Intrinsics.checkNotNullParameter(str2, "<anonymous parameter 1>");
            return str;
        }
    }

    private C7318t() {
    }

    /* JADX INFO: renamed from: a */
    public final SemanticsPropertyKey m31771a() {
        return f28827b;
    }
}
