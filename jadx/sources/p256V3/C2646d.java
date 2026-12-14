package p256V3;

import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactContext;
import java.net.CookieHandler;
import java.net.URI;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: V3.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2646d extends CookieHandler {

    /* JADX INFO: renamed from: b */
    private static final a f9362b = new a(null);

    /* JADX INFO: renamed from: a */
    private CookieManager f9363a;

    /* JADX INFO: renamed from: V3.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final boolean m10237b(String str) {
            return StringsKt.m35022w(str, "Set-cookie", true) || StringsKt.m35022w(str, "Set-cookie2", true);
        }

        private a() {
        }
    }

    public C2646d() {
    }

    /* JADX INFO: renamed from: b */
    private final void m10230b(String str, String str2) {
        CookieManager cookieManagerM10232g = m10232g();
        if (cookieManagerM10232g != null) {
            cookieManagerM10232g.setCookie(str, str2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m10231e(Callback callback, Boolean bool) {
        callback.invoke(bool);
    }

    /* JADX INFO: renamed from: g */
    private final CookieManager m10232g() {
        if (this.f9363a == null) {
            try {
                this.f9363a = CookieManager.getInstance();
            } catch (IllegalArgumentException | Exception unused) {
                return null;
            }
        }
        return this.f9363a;
    }

    /* JADX INFO: renamed from: c */
    public final void m10233c(String url, List cookies) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        Iterator it = cookies.iterator();
        while (it.hasNext()) {
            m10230b(url, (String) it.next());
        }
        CookieManager cookieManagerM10232g = m10232g();
        if (cookieManagerM10232g != null) {
            cookieManagerM10232g.flush();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m10234d(final Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        CookieManager cookieManagerM10232g = m10232g();
        if (cookieManagerM10232g != null) {
            cookieManagerM10232g.removeAllCookies(new ValueCallback() { // from class: V3.c
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    C2646d.m10231e(callback, (Boolean) obj);
                }
            });
        }
    }

    @Override // java.net.CookieHandler
    public Map get(URI uri, Map headers) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(headers, "headers");
        CookieManager cookieManagerM10232g = m10232g();
        String cookie = cookieManagerM10232g != null ? cookieManagerM10232g.getCookie(uri.toString()) : null;
        return (cookie == null || cookie.length() == 0) ? AbstractC7944L.m34333i() : AbstractC7944L.m34330f(AbstractC8213r.m35247a("Cookie", CollectionsKt.m34519e(cookie)));
    }

    @Override // java.net.CookieHandler
    public void put(URI uri, Map headers) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(headers, "headers");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        for (Map.Entry entry : headers.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (f9362b.m10237b(str)) {
                m10233c(string, list);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2646d(ReactContext reactContext) {
        this();
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
    }

    /* JADX INFO: renamed from: f */
    public final void m10235f() {
    }
}
