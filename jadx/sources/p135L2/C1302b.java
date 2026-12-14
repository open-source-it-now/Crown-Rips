package p135L2;

import com.google.android.gms.common.api.Api;
import java.util.Arrays;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p098I1.AbstractC0924k;
import p462l8.AbstractC8202g;

/* JADX INFO: renamed from: L2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1302b {

    /* JADX INFO: renamed from: c */
    public static final a f4290c = new a(null);

    /* JADX INFO: renamed from: d */
    private static final Lazy f4291d = AbstractC8202g.m35228a(new Function0() { // from class: L2.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C1302b.m4869e();
        }
    });

    /* JADX INFO: renamed from: a */
    public final int f4292a;

    /* JADX INFO: renamed from: b */
    public final int f4293b;

    /* JADX INFO: renamed from: L2.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: d */
        private final Pattern m4874d() {
            Object value = C1302b.f4291d.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Pattern) value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public final String m4875f(int i10) {
            return i10 == Integer.MAX_VALUE ? "" : String.valueOf(i10);
        }

        /* JADX INFO: renamed from: b */
        public final C1302b m4876b(int i10) {
            AbstractC0924k.m3497b(Boolean.valueOf(i10 >= 0));
            return new C1302b(i10, Api.BaseClientBuilder.API_PRIORITY_OTHER);
        }

        /* JADX INFO: renamed from: c */
        public final C1302b m4877c(String str) {
            if (str == null) {
                return null;
            }
            try {
                String[] strArrSplit = m4874d().split(str);
                AbstractC0924k.m3497b(Boolean.valueOf(strArrSplit.length == 4));
                AbstractC0924k.m3497b(Boolean.valueOf(Intrinsics.m34617b(strArrSplit[0], "bytes")));
                String str2 = strArrSplit[1];
                Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                int i10 = Integer.parseInt(str2);
                String str3 = strArrSplit[2];
                Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
                int i11 = Integer.parseInt(str3);
                String str4 = strArrSplit[3];
                Intrinsics.checkNotNullExpressionValue(str4, "get(...)");
                int i12 = Integer.parseInt(str4);
                AbstractC0924k.m3497b(Boolean.valueOf(i11 > i10));
                AbstractC0924k.m3497b(Boolean.valueOf(i12 > i11));
                return i11 < i12 - 1 ? new C1302b(i10, i11) : new C1302b(i10, Api.BaseClientBuilder.API_PRIORITY_OTHER);
            } catch (IllegalArgumentException e10) {
                C8014J c8014j = C8014J.f30729a;
                String str5 = String.format(null, "Invalid Content-Range header value: \"%s\"", Arrays.copyOf(new Object[]{str}, 1));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                throw new IllegalArgumentException(str5, e10);
            }
        }

        /* JADX INFO: renamed from: e */
        public final C1302b m4878e(int i10) {
            AbstractC0924k.m3497b(Boolean.valueOf(i10 > 0));
            return new C1302b(0, i10);
        }

        private a() {
        }
    }

    public C1302b(int i10, int i11) {
        this.f4292a = i10;
        this.f4293b = i11;
    }

    /* JADX INFO: renamed from: d */
    public static final C1302b m4868d(int i10) {
        return f4290c.m4876b(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Pattern m4869e() {
        return Pattern.compile("[-/ ]");
    }

    /* JADX INFO: renamed from: g */
    public static final C1302b m4870g(int i10) {
        return f4290c.m4878e(i10);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4871c(C1302b c1302b) {
        return c1302b != null && this.f4292a <= c1302b.f4292a && c1302b.f4293b <= this.f4293b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.m34617b(C1302b.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.m34620e(obj, "null cannot be cast to non-null type com.facebook.imagepipeline.common.BytesRange");
        C1302b c1302b = (C1302b) obj;
        return this.f4292a == c1302b.f4292a && this.f4293b == c1302b.f4293b;
    }

    /* JADX INFO: renamed from: f */
    public final String m4872f() {
        C8014J c8014j = C8014J.f30729a;
        a aVar = f4290c;
        String str = String.format(null, "bytes=%s-%s", Arrays.copyOf(new Object[]{aVar.m4875f(this.f4292a), aVar.m4875f(this.f4293b)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public int hashCode() {
        return (this.f4292a * 31) + this.f4293b;
    }

    public String toString() {
        C8014J c8014j = C8014J.f30729a;
        a aVar = f4290c;
        String str = String.format(null, "%s-%s", Arrays.copyOf(new Object[]{aVar.m4875f(this.f4292a), aVar.m4875f(this.f4293b)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
