package p415i1;

import com.facebook.C4322M;
import com.facebook.C4335a;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6124U;

/* JADX INFO: renamed from: i1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6806a implements Serializable {

    /* JADX INFO: renamed from: c */
    public static final a f27016c = new a(null);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private final String f27017a;

    /* JADX INFO: renamed from: b */
    private final String f27018b;

    /* JADX INFO: renamed from: i1.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: i1.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Serializable {

        /* JADX INFO: renamed from: c */
        public static final a f27019c = new a(null);
        private static final long serialVersionUID = -2488473066578201069L;

        /* JADX INFO: renamed from: a */
        private final String f27020a;

        /* JADX INFO: renamed from: b */
        private final String f27021b;

        /* JADX INFO: renamed from: i1.a$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public b(String str, String appId) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            this.f27020a = str;
            this.f27021b = appId;
        }

        private final Object readResolve() {
            return new C6806a(this.f27020a, this.f27021b);
        }
    }

    public C6806a(String str, String applicationId) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        this.f27017a = applicationId;
        this.f27018b = C6124U.m26091e0(str) ? null : str;
    }

    private final Object writeReplace() {
        return new b(null, this.f27017a);
    }

    /* JADX INFO: renamed from: a */
    public final String m29769a() {
        return this.f27018b;
    }

    /* JADX INFO: renamed from: b */
    public final String m29770b() {
        return this.f27017a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C6806a)) {
            return false;
        }
        C6806a c6806a = (C6806a) obj;
        return C6124U.m26090e(c6806a.f27018b, this.f27018b) && C6124U.m26090e(c6806a.f27017a, this.f27017a);
    }

    public int hashCode() {
        String str = this.f27018b;
        return this.f27017a.hashCode() ^ (str != null ? str.hashCode() : 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6806a(C4335a accessToken) {
        this(accessToken.m19194m(), C4322M.m19015n());
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
    }
}
