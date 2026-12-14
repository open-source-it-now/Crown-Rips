package p366e3;

import android.net.Uri;
import android.util.Log;
import com.facebook.C4322M;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e3.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6108D {

    /* JADX INFO: renamed from: a */
    public static final a f23119a = new a(null);

    /* JADX INFO: renamed from: e3.D$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Uri m25925a(String str, int i10, int i11, String str2) {
            C6125V.m26150n(str, "userId");
            int iMax = Math.max(i10, 0);
            int iMax2 = Math.max(i11, 0);
            if (iMax == 0 && iMax2 == 0) {
                throw new IllegalArgumentException("Either width or height must be greater than 0");
            }
            Uri.Builder builderBuildUpon = Uri.parse(C6120P.m26038h()).buildUpon();
            C8014J c8014j = C8014J.f30729a;
            String str3 = String.format(Locale.US, "%s/%s/picture", Arrays.copyOf(new Object[]{C4322M.m19025x(), str}, 2));
            Intrinsics.checkNotNullExpressionValue(str3, "format(locale, format, *args)");
            Uri.Builder builderPath = builderBuildUpon.path(str3);
            if (iMax2 != 0) {
                builderPath.appendQueryParameter("height", String.valueOf(iMax2));
            }
            if (iMax != 0) {
                builderPath.appendQueryParameter("width", String.valueOf(iMax));
            }
            builderPath.appendQueryParameter("migration_overrides", "{october_2012:true}");
            if (!C6124U.m26091e0(str2)) {
                builderPath.appendQueryParameter("access_token", str2);
            } else if (C6124U.m26091e0(C4322M.m19020s()) || C6124U.m26091e0(C4322M.m19015n())) {
                Log.d("ImageRequest", "Needs access token to fetch profile picture. Without an access token a default silhoutte picture is returned");
            } else {
                builderPath.appendQueryParameter("access_token", C4322M.m19015n() + '|' + C4322M.m19020s());
            }
            Uri uriBuild = builderPath.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "builder.build()");
            return uriBuild;
        }

        private a() {
        }
    }
}
