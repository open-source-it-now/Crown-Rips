package p099I2;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import p147M2.C1511u;

/* JADX INFO: renamed from: I2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0930a {

    /* JADX INFO: renamed from: a */
    public static final C0930a f2929a = new C0930a();

    private C0930a() {
    }

    /* JADX INFO: renamed from: a */
    public static final C1511u.a m3517a(Context context, OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        return C1511u.f4870M.m5688i(context).m5651S(new C0931b(okHttpClient));
    }
}
