package p284X7;

import android.content.Context;
import android.util.Log;
import expo.modules.updates.C6360d;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;
import p573u8.AbstractC9148c;
import p573u8.AbstractC9163r;

/* JADX INFO: renamed from: X7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2845a {

    /* JADX INFO: renamed from: a */
    public static final C2845a f10201a = new C2845a();

    /* JADX INFO: renamed from: b */
    private static final String f10202b = C2845a.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    private static C2848d f10203c;

    private C2845a() {
    }

    /* JADX INFO: renamed from: a */
    private final C2848d m11127a(Context context, C6360d c6360d) {
        C2848d c2848d = f10203c;
        if (c2848d != null) {
            return c2848d;
        }
        C2848d c2848dM11128d = m11128d(context, c6360d);
        f10203c = c2848dM11128d;
        return c2848dM11128d;
    }

    /* JADX INFO: renamed from: d */
    private final C2848d m11128d(Context context, C6360d c6360d) {
        try {
            InputStream inputStreamOpen = context.getAssets().open("app.manifest");
            try {
                Intrinsics.m34619d(inputStreamOpen);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
                try {
                    String strM39357h = AbstractC9163r.m39357h(bufferedReader);
                    AbstractC9148c.m39313a(bufferedReader, null);
                    JSONObject jSONObject = new JSONObject(strM39357h);
                    jSONObject.put("isVerified", true);
                    C2848d c2848dM11176a = C2862r.f10257a.m11176a(jSONObject, c6360d);
                    AbstractC9148c.m39313a(inputStreamOpen, null);
                    return c2848dM11176a;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC9148c.m39313a(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AbstractC9148c.m39313a(inputStreamOpen, th3);
                    throw th4;
                }
            }
        } catch (Exception e10) {
            Log.e(f10202b, "Could not read embedded manifest", e10);
            throw new AssertionError("The embedded manifest is invalid or could not be read. Make sure you have configured expo-updates correctly in android/app/build.gradle.", e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C2848d m11129b(Context context, C6360d configuration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        if (configuration.m27154j()) {
            return m11127a(context, configuration);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final C2848d m11130c(Context context, C6360d configuration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        if (configuration.m27159o()) {
            return m11127a(context, configuration);
        }
        return null;
    }
}
