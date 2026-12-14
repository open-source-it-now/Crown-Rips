package p481n4;

import android.content.Context;
import android.net.Uri;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p244U3.EnumC2497a;

/* JADX INFO: renamed from: n4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8330a {

    /* JADX INFO: renamed from: f */
    public static final a f31567f = new a(null);

    /* JADX INFO: renamed from: a */
    private final String f31568a;

    /* JADX INFO: renamed from: b */
    private final EnumC2497a f31569b;

    /* JADX INFO: renamed from: c */
    private final Uri f31570c;

    /* JADX INFO: renamed from: d */
    private final double f31571d;

    /* JADX INFO: renamed from: e */
    private boolean f31572e;

    /* JADX INFO: renamed from: n4.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C8330a m35874a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new C8330a(context, "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNkYAAAAAYAAjCB0C8AAAAASUVORK5CYII=", 0.0d, 0.0d, EnumC2497a.DEFAULT, 12, null);
        }

        private a() {
        }
    }

    public C8330a(Context context, String str, double d10, double d11, EnumC2497a cacheControl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cacheControl, "cacheControl");
        this.f31568a = str;
        this.f31569b = cacheControl;
        this.f31570c = m35868b(context);
        this.f31571d = d10 * d11;
    }

    /* JADX INFO: renamed from: a */
    private final Uri m35867a(Context context) {
        this.f31572e = true;
        return C8332c.m35881e(context, this.f31568a);
    }

    /* JADX INFO: renamed from: b */
    private final Uri m35868b(Context context) {
        try {
            Uri uriM35867a = Uri.parse(this.f31568a);
            if (uriM35867a.getScheme() == null) {
                uriM35867a = m35867a(context);
            }
            Intrinsics.m34619d(uriM35867a);
            return uriM35867a;
        } catch (NullPointerException unused) {
            return m35867a(context);
        }
    }

    /* JADX INFO: renamed from: c */
    public final EnumC2497a m35869c() {
        return this.f31569b;
    }

    /* JADX INFO: renamed from: d */
    public final double m35870d() {
        return this.f31571d;
    }

    /* JADX INFO: renamed from: e */
    public final String m35871e() {
        return this.f31568a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Intrinsics.m34617b(getClass(), obj.getClass())) {
            C8330a c8330a = (C8330a) obj;
            if (Double.compare(c8330a.f31571d, this.f31571d) == 0 && m35873g() == c8330a.m35873g() && Intrinsics.m34617b(m35872f(), c8330a.m35872f()) && Intrinsics.m34617b(this.f31568a, c8330a.f31568a) && this.f31569b == c8330a.f31569b) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public Uri m35872f() {
        return this.f31570c;
    }

    /* JADX INFO: renamed from: g */
    public boolean m35873g() {
        return this.f31572e;
    }

    public int hashCode() {
        return Objects.hash(m35872f(), this.f31568a, Double.valueOf(this.f31571d), Boolean.valueOf(m35873g()), this.f31569b);
    }

    public /* synthetic */ C8330a(Context context, String str, double d10, double d11, EnumC2497a enumC2497a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i10 & 4) != 0 ? 0.0d : d10, (i10 & 8) != 0 ? 0.0d : d11, (i10 & 16) != 0 ? EnumC2497a.DEFAULT : enumC2497a);
    }
}
