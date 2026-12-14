package p335b8;

import java.util.Date;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: b8.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4005e {

    /* JADX INFO: renamed from: a */
    private final EnumC4006f f16573a;

    /* JADX INFO: renamed from: b8.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC4005e {
        public a() {
            super(EnumC4006f.Check, null);
        }
    }

    /* JADX INFO: renamed from: b8.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC4005e {
        public b() {
            super(EnumC4006f.CheckCompleteUnavailable, null);
        }
    }

    /* JADX INFO: renamed from: b8.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC4005e {

        /* JADX INFO: renamed from: b */
        private final Date f16574b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Date commitTime) {
            super(EnumC4006f.CheckCompleteAvailable, null);
            Intrinsics.checkNotNullParameter(commitTime, "commitTime");
            this.f16574b = commitTime;
        }

        /* JADX INFO: renamed from: b */
        public final Date m18243b() {
            return this.f16574b;
        }
    }

    /* JADX INFO: renamed from: b8.e$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC4005e {

        /* JADX INFO: renamed from: b */
        private final JSONObject f16575b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(JSONObject manifest) {
            super(EnumC4006f.CheckCompleteAvailable, null);
            Intrinsics.checkNotNullParameter(manifest, "manifest");
            this.f16575b = manifest;
        }

        /* JADX INFO: renamed from: b */
        public final JSONObject m18244b() {
            return this.f16575b;
        }
    }

    /* JADX INFO: renamed from: b8.e$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e extends AbstractC4005e {

        /* JADX INFO: renamed from: b */
        private final String f16576b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String errorMessage) {
            super(EnumC4006f.CheckError, null);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.f16576b = errorMessage;
        }

        /* JADX INFO: renamed from: b */
        public final C4004d m18245b() {
            return new C4004d(this.f16576b);
        }
    }

    /* JADX INFO: renamed from: b8.e$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f extends AbstractC4005e {
        public f() {
            super(EnumC4006f.Download, null);
        }
    }

    /* JADX INFO: renamed from: b8.e$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g extends AbstractC4005e {
        public g() {
            super(EnumC4006f.DownloadComplete, null);
        }
    }

    /* JADX INFO: renamed from: b8.e$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h extends AbstractC4005e {
        public h() {
            super(EnumC4006f.DownloadComplete, null);
        }
    }

    /* JADX INFO: renamed from: b8.e$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i extends AbstractC4005e {

        /* JADX INFO: renamed from: b */
        private final JSONObject f16577b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(JSONObject manifest) {
            super(EnumC4006f.DownloadComplete, null);
            Intrinsics.checkNotNullParameter(manifest, "manifest");
            this.f16577b = manifest;
        }

        /* JADX INFO: renamed from: b */
        public final JSONObject m18246b() {
            return this.f16577b;
        }
    }

    /* JADX INFO: renamed from: b8.e$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class j extends AbstractC4005e {

        /* JADX INFO: renamed from: b */
        private final String f16578b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String errorMessage) {
            super(EnumC4006f.DownloadError, null);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.f16578b = errorMessage;
        }

        /* JADX INFO: renamed from: b */
        public final C4004d m18247b() {
            return new C4004d(this.f16578b);
        }
    }

    /* JADX INFO: renamed from: b8.e$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class k extends AbstractC4005e {

        /* JADX INFO: renamed from: b */
        private final double f16579b;

        public k(double d10) {
            super(EnumC4006f.DownloadProgress, null);
            this.f16579b = d10;
        }

        /* JADX INFO: renamed from: b */
        public final double m18248b() {
            return this.f16579b;
        }
    }

    /* JADX INFO: renamed from: b8.e$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class l extends AbstractC4005e {
        public l() {
            super(EnumC4006f.EndStartup, null);
        }
    }

    /* JADX INFO: renamed from: b8.e$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class m extends AbstractC4005e {
        public m() {
            super(EnumC4006f.Restart, null);
        }
    }

    /* JADX INFO: renamed from: b8.e$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class n extends AbstractC4005e {
        public n() {
            super(EnumC4006f.StartStartup, null);
        }
    }

    public /* synthetic */ AbstractC4005e(EnumC4006f enumC4006f, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC4006f);
    }

    /* JADX INFO: renamed from: a */
    public final EnumC4006f m18242a() {
        return this.f16573a;
    }

    private AbstractC4005e(EnumC4006f enumC4006f) {
        this.f16573a = enumC4006f;
    }
}
