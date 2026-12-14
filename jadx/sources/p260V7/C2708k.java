package p260V7;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import expo.modules.updates.C6360d;
import expo.modules.updates.C6374g;
import java.io.File;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p200Q7.C2076a;
import p284X7.C2845a;
import p284X7.InterfaceC2861q;
import p346c8.C4088a;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: V7.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2708k {

    /* JADX INFO: renamed from: a */
    public static final a f9627a = new a(null);

    /* JADX INFO: renamed from: b */
    private static final String f9628b = C2708k.class.getSimpleName();

    /* JADX INFO: renamed from: V7.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m10537a(C2076a asset, File destination, Context context) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(context, "context");
        if (asset.m8008b() != null) {
            return m10538b(asset, destination, context);
        }
        if (asset.m8020n() != null && asset.m8021o() != null) {
            return m10539c(asset, destination, context);
        }
        throw new AssertionError("Failed to copy embedded asset " + asset.m8016j() + " from APK assets or resources because not enough information was provided.");
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m10538b(C2076a asset, File destination, Context context) throws Exception {
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            AssetManager assets = context.getAssets();
            String strM8008b = asset.m8008b();
            Intrinsics.m34619d(strM8008b);
            InputStream inputStreamOpen = assets.open(strM8008b);
            try {
                C6374g c6374g = C6374g.f24218a;
                Intrinsics.m34619d(inputStreamOpen);
                byte[] bArrM27274n = c6374g.m27274n(inputStreamOpen, destination, null);
                AbstractC9148c.m39313a(inputStreamOpen, null);
                return bArrM27274n;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(inputStreamOpen, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            Log.e(f9628b, "Failed to copy asset " + asset.m8008b(), e10);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m10539c(C2076a asset, File destination, Context context) throws Exception {
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(context.getResources().getIdentifier(asset.m8020n(), asset.m8021o(), context.getPackageName()));
            try {
                C6374g c6374g = C6374g.f24218a;
                Intrinsics.m34619d(inputStreamOpenRawResource);
                byte[] bArrM27274n = c6374g.m27274n(inputStreamOpenRawResource, destination, null);
                AbstractC9148c.m39313a(inputStreamOpenRawResource, null);
                return bArrM27274n;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(inputStreamOpenRawResource, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            Log.e(f9628b, "Failed to copy resource asset " + asset.m8021o() + "/" + asset.m8008b(), e10);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m10540d(Context context, File file, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return false;
        }
        if (C4088a.f16794a.m18489d(context, str)) {
            return true;
        }
        return new File(file, str).exists();
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC2861q m10541e(Context context, C6360d configuration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return C2845a.f10201a.m11129b(context, configuration);
    }
}
