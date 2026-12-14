package p244U3;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.imagepipeline.producers.InterfaceC4401U;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.google.android.gms.common.api.Api;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import p099I2.C0931b;
import p279X2.C2807b;
import p462l8.C8206k;

/* JADX INFO: renamed from: U3.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2499c extends C0931b {

    /* JADX INFO: renamed from: U3.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f8787a;

        static {
            int[] iArr = new int[EnumC2497a.values().length];
            try {
                iArr[EnumC2497a.RELOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2497a.FORCE_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2497a.ONLY_IF_CACHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC2497a.DEFAULT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f8787a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2499c(OkHttpClient okHttpClient) {
        super(okHttpClient);
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
    }

    /* JADX INFO: renamed from: p */
    private final Map m9631p(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        HashMap map = new HashMap();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            String string = readableMap.getString(strNextKey);
            if (string != null) {
                map.put(strNextKey, string);
            }
        }
        return map;
    }

    @Override // p099I2.C0931b, com.facebook.imagepipeline.producers.InterfaceC4401U
    /* JADX INFO: renamed from: j */
    public void mo3525d(C0931b.b fetchState, InterfaceC4401U.a callback) {
        Map<String, String> mapI;
        Intrinsics.checkNotNullParameter(fetchState, "fetchState");
        Intrinsics.checkNotNullParameter(callback, "callback");
        fetchState.f2934f = SystemClock.elapsedRealtime();
        Uri uriM19478g = fetchState.m19478g();
        Intrinsics.checkNotNullExpressionValue(uriM19478g, "getUri(...)");
        CacheControl.Builder builder = new CacheControl.Builder();
        if (fetchState.m19473b().mo19653h() instanceof C2498b) {
            C2807b c2807bMo19653h = fetchState.m19473b().mo19653h();
            Intrinsics.m34620e(c2807bMo19653h, "null cannot be cast to non-null type com.facebook.react.modules.fresco.ReactNetworkImageRequest");
            C2498b c2498b = (C2498b) c2807bMo19653h;
            mapI = m9631p(c2498b.m9628B());
            int i10 = a.f8787a[c2498b.m9627A().ordinal()];
            if (i10 == 1) {
                builder.noStore().noCache();
            } else if (i10 == 2) {
                builder.maxStale(Api.BaseClientBuilder.API_PRIORITY_OTHER, TimeUnit.SECONDS);
            } else if (i10 == 3) {
                builder.onlyIfCached().maxStale(Api.BaseClientBuilder.API_PRIORITY_OTHER, TimeUnit.SECONDS);
            } else {
                if (i10 != 4) {
                    throw new C8206k();
                }
                builder.noStore();
            }
        } else {
            builder.noStore();
            mapI = null;
        }
        Headers.Companion companion = Headers.INSTANCE;
        if (mapI == null) {
            mapI = AbstractC7944L.m34333i();
        }
        Request.Builder builderCacheControl = new Request.Builder().headers(companion.m40468deprecated_of(mapI)).cacheControl(builder.build());
        String string = uriM19478g.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        m3529k(fetchState, callback, builderCacheControl.url(string).get().build());
    }
}
