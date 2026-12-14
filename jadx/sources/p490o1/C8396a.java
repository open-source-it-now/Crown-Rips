package p490o1;

import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.AbstractC8048d;
import kotlin.text.StringsKt;
import p415i1.C6797P;

/* JADX INFO: renamed from: o1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8396a {

    /* JADX INFO: renamed from: b */
    public static final a f31814b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final boolean f31815c;

    /* JADX INFO: renamed from: a */
    private final C6797P f31816a;

    /* JADX INFO: renamed from: o1.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        f31815c = AbstractC8048d.f30757a.mo34676c() <= 1.0E-4d;
    }

    public C8396a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f31816a = new C6797P(context);
    }

    /* JADX INFO: renamed from: a */
    private final boolean m36269a(String str) {
        if (str != null) {
            return StringsKt.m34864Q(str, "gps", false, 2, null);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m36270b(String str, Bundle bundle) {
        if (f31815c && m36269a(str)) {
            this.f31816a.m29723g(str, bundle);
        }
    }
}
