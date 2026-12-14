package p366e3;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.C4322M;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e3.E */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6109E extends C6136f {

    /* JADX INFO: renamed from: c */
    public static final a f23120c = new a(null);

    /* JADX INFO: renamed from: e3.E$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Uri m25926a(String action, Bundle bundle) {
            Intrinsics.checkNotNullParameter(action, "action");
            if (Intrinsics.m34617b(action, "oauth")) {
                return C6124U.m26094g(C6120P.m26041k(), "oauth/authorize", bundle);
            }
            return C6124U.m26094g(C6120P.m26041k(), C4322M.m19025x() + "/dialog/" + action, bundle);
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6109E(String action, Bundle bundle) {
        super(action, bundle);
        Intrinsics.checkNotNullParameter(action, "action");
        m26252b(f23120c.m25926a(action, bundle == null ? new Bundle() : bundle));
    }
}
