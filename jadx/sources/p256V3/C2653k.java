package p256V3;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;

/* JADX INFO: renamed from: V3.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2653k implements InterfaceC2643a {

    /* JADX INFO: renamed from: a */
    private CookieJar f9380a;

    @Override // p256V3.InterfaceC2643a
    /* JADX INFO: renamed from: a */
    public void mo10227a() {
        this.f9380a = null;
    }

    @Override // p256V3.InterfaceC2643a
    /* JADX INFO: renamed from: b */
    public void mo10228b(CookieJar cookieJar) {
        Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
        this.f9380a = cookieJar;
    }

    @Override // okhttp3.CookieJar
    public List loadForRequest(HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        CookieJar cookieJar = this.f9380a;
        if (cookieJar == null) {
            return CollectionsKt.m34527m();
        }
        List<Cookie> listLoadForRequest = cookieJar.loadForRequest(url);
        ArrayList arrayList = new ArrayList();
        for (Cookie cookie : listLoadForRequest) {
            try {
                new Headers.Builder().add(cookie.getName(), cookie.getValue());
                arrayList.add(cookie);
            } catch (IllegalArgumentException unused) {
            }
        }
        return arrayList;
    }

    @Override // okhttp3.CookieJar
    public void saveFromResponse(HttpUrl url, List cookies) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        CookieJar cookieJar = this.f9380a;
        if (cookieJar != null) {
            cookieJar.saveFromResponse(url, cookies);
        }
    }
}
