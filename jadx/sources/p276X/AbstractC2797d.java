package p276X;

import androidx.datastore.preferences.protobuf.C3637v;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p240U.C2423d;

/* JADX INFO: renamed from: X.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2797d {

    /* JADX INFO: renamed from: a */
    public static final a f9985a = new a(null);

    /* JADX INFO: renamed from: X.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2799f m10837a(InputStream input) throws C2423d {
            Intrinsics.checkNotNullParameter(input, "input");
            try {
                C2799f c2799fM10844V = C2799f.m10844V(input);
                Intrinsics.checkNotNullExpressionValue(c2799fM10844V, "{\n                Prefer…From(input)\n            }");
                return c2799fM10844V;
            } catch (C3637v e10) {
                throw new C2423d("Unable to parse preferences proto.", e10);
            }
        }

        private a() {
        }
    }
}
