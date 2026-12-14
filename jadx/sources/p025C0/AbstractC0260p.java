package p025C0;

import android.content.pm.PackageInfo;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;
import p000A.AbstractC0000a;
import p013B0.AbstractC0113i;
import p013B0.AbstractC0115k;

/* JADX INFO: renamed from: C0.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0260p {

    /* JADX INFO: renamed from: a */
    public static final AbstractC0245a.b f981a = new AbstractC0245a.b("VISUAL_STATE_CALLBACK", "VISUAL_STATE_CALLBACK");

    /* JADX INFO: renamed from: b */
    public static final AbstractC0245a.b f983b = new AbstractC0245a.b("OFF_SCREEN_PRERASTER", "OFF_SCREEN_PRERASTER");

    /* JADX INFO: renamed from: c */
    public static final AbstractC0245a.f f985c = new AbstractC0245a.f("SAFE_BROWSING_ENABLE", "SAFE_BROWSING_ENABLE");

    /* JADX INFO: renamed from: d */
    public static final AbstractC0245a.c f987d = new AbstractC0245a.c("DISABLED_ACTION_MODE_MENU_ITEMS", "DISABLED_ACTION_MODE_MENU_ITEMS");

    /* JADX INFO: renamed from: e */
    public static final AbstractC0245a.g f989e = new AbstractC0245a.g("START_SAFE_BROWSING", "START_SAFE_BROWSING");

    /* JADX INFO: renamed from: f */
    public static final AbstractC0245a.g f991f = new AbstractC0245a.g("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_WHITELIST");

    /* JADX INFO: renamed from: g */
    public static final AbstractC0245a.g f993g = new AbstractC0245a.g("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_ALLOWLIST");

    /* JADX INFO: renamed from: h */
    public static final AbstractC0245a.g f995h = new AbstractC0245a.g("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_WHITELIST");

    /* JADX INFO: renamed from: i */
    public static final AbstractC0245a.g f997i = new AbstractC0245a.g("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_ALLOWLIST");

    /* JADX INFO: renamed from: j */
    public static final AbstractC0245a.g f999j = new AbstractC0245a.g("SAFE_BROWSING_PRIVACY_POLICY_URL", "SAFE_BROWSING_PRIVACY_POLICY_URL");

    /* JADX INFO: renamed from: k */
    public static final AbstractC0245a.c f1001k = new AbstractC0245a.c("SERVICE_WORKER_BASIC_USAGE", "SERVICE_WORKER_BASIC_USAGE");

    /* JADX INFO: renamed from: l */
    public static final AbstractC0245a.c f1003l = new AbstractC0245a.c("SERVICE_WORKER_CACHE_MODE", "SERVICE_WORKER_CACHE_MODE");

    /* JADX INFO: renamed from: m */
    public static final AbstractC0245a.c f1005m = new AbstractC0245a.c("SERVICE_WORKER_CONTENT_ACCESS", "SERVICE_WORKER_CONTENT_ACCESS");

    /* JADX INFO: renamed from: n */
    public static final AbstractC0245a.c f1007n = new AbstractC0245a.c("SERVICE_WORKER_FILE_ACCESS", "SERVICE_WORKER_FILE_ACCESS");

    /* JADX INFO: renamed from: o */
    public static final AbstractC0245a.c f1009o = new AbstractC0245a.c("SERVICE_WORKER_BLOCK_NETWORK_LOADS", "SERVICE_WORKER_BLOCK_NETWORK_LOADS");

    /* JADX INFO: renamed from: p */
    public static final AbstractC0245a.c f1011p = new AbstractC0245a.c("SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST", "SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST");

    /* JADX INFO: renamed from: q */
    public static final AbstractC0245a.b f1013q = new AbstractC0245a.b("RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_WEB_RESOURCE_ERROR");

    /* JADX INFO: renamed from: r */
    public static final AbstractC0245a.b f1015r = new AbstractC0245a.b("RECEIVE_HTTP_ERROR", "RECEIVE_HTTP_ERROR");

    /* JADX INFO: renamed from: s */
    public static final AbstractC0245a.c f1017s = new AbstractC0245a.c("SHOULD_OVERRIDE_WITH_REDIRECTS", "SHOULD_OVERRIDE_WITH_REDIRECTS");

    /* JADX INFO: renamed from: t */
    public static final AbstractC0245a.g f1019t = new AbstractC0245a.g("SAFE_BROWSING_HIT", "SAFE_BROWSING_HIT");

    /* JADX INFO: renamed from: u */
    public static final AbstractC0245a.c f1021u = new AbstractC0245a.c("WEB_RESOURCE_REQUEST_IS_REDIRECT", "WEB_RESOURCE_REQUEST_IS_REDIRECT");

    /* JADX INFO: renamed from: v */
    public static final AbstractC0245a.b f1023v = new AbstractC0245a.b("WEB_RESOURCE_ERROR_GET_DESCRIPTION", "WEB_RESOURCE_ERROR_GET_DESCRIPTION");

    /* JADX INFO: renamed from: w */
    public static final AbstractC0245a.b f1025w = new AbstractC0245a.b("WEB_RESOURCE_ERROR_GET_CODE", "WEB_RESOURCE_ERROR_GET_CODE");

    /* JADX INFO: renamed from: x */
    public static final AbstractC0245a.g f1027x = new AbstractC0245a.g("SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY", "SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY");

    /* JADX INFO: renamed from: y */
    public static final AbstractC0245a.g f1029y = new AbstractC0245a.g("SAFE_BROWSING_RESPONSE_PROCEED", "SAFE_BROWSING_RESPONSE_PROCEED");

    /* JADX INFO: renamed from: z */
    public static final AbstractC0245a.g f1031z = new AbstractC0245a.g("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL", "SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL");

    /* JADX INFO: renamed from: A */
    public static final AbstractC0245a.b f933A = new AbstractC0245a.b("WEB_MESSAGE_PORT_POST_MESSAGE", "WEB_MESSAGE_PORT_POST_MESSAGE");

    /* JADX INFO: renamed from: B */
    public static final AbstractC0245a.b f935B = new AbstractC0245a.b("WEB_MESSAGE_PORT_CLOSE", "WEB_MESSAGE_PORT_CLOSE");

    /* JADX INFO: renamed from: C */
    public static final AbstractC0245a.d f937C = new AbstractC0245a.d("WEB_MESSAGE_ARRAY_BUFFER", "WEB_MESSAGE_ARRAY_BUFFER");

    /* JADX INFO: renamed from: D */
    public static final AbstractC0245a.b f939D = new AbstractC0245a.b("WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK", "WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK");

    /* JADX INFO: renamed from: E */
    public static final AbstractC0245a.b f941E = new AbstractC0245a.b("CREATE_WEB_MESSAGE_CHANNEL", "CREATE_WEB_MESSAGE_CHANNEL");

    /* JADX INFO: renamed from: F */
    public static final AbstractC0245a.b f943F = new AbstractC0245a.b("POST_WEB_MESSAGE", "POST_WEB_MESSAGE");

    /* JADX INFO: renamed from: G */
    public static final AbstractC0245a.b f945G = new AbstractC0245a.b("WEB_MESSAGE_CALLBACK_ON_MESSAGE", "WEB_MESSAGE_CALLBACK_ON_MESSAGE");

    /* JADX INFO: renamed from: H */
    public static final AbstractC0245a.f f947H = new AbstractC0245a.f("GET_WEB_VIEW_CLIENT", "GET_WEB_VIEW_CLIENT");

    /* JADX INFO: renamed from: I */
    public static final AbstractC0245a.f f949I = new AbstractC0245a.f("GET_WEB_CHROME_CLIENT", "GET_WEB_CHROME_CLIENT");

    /* JADX INFO: renamed from: J */
    public static final AbstractC0245a.i f951J = new AbstractC0245a.i("GET_WEB_VIEW_RENDERER", "GET_WEB_VIEW_RENDERER");

    /* JADX INFO: renamed from: K */
    public static final AbstractC0245a.i f953K = new AbstractC0245a.i("WEB_VIEW_RENDERER_TERMINATE", "WEB_VIEW_RENDERER_TERMINATE");

    /* JADX INFO: renamed from: L */
    public static final AbstractC0245a.h f955L = new AbstractC0245a.h("TRACING_CONTROLLER_BASIC_USAGE", "TRACING_CONTROLLER_BASIC_USAGE");

    /* JADX INFO: renamed from: M */
    public static final AbstractC0254j.b f957M = new AbstractC0254j.b("STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX", "STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX");

    /* JADX INFO: renamed from: N */
    public static final AbstractC0254j.a f959N = new AbstractC0254j.a("STARTUP_FEATURE_SET_DIRECTORY_BASE_PATHS", "STARTUP_FEATURE_SET_DIRECTORY_BASE_PATH");

    /* JADX INFO: renamed from: O */
    public static final AbstractC0254j.a f961O = new AbstractC0254j.a("STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES", "STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES");

    /* JADX INFO: renamed from: P */
    public static final AbstractC0245a.i f963P = new AbstractC0245a.i("WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", "WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE");

    /* JADX INFO: renamed from: Q */
    public static final AbstractC0245a.j f965Q = new a("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");

    /* JADX INFO: renamed from: R */
    public static final AbstractC0245a.d f967R = new AbstractC0245a.d("PROXY_OVERRIDE", "PROXY_OVERRIDE:3");

    /* JADX INFO: renamed from: S */
    public static final AbstractC0245a.d f969S = new AbstractC0245a.d("MULTI_PROCESS", "MULTI_PROCESS_QUERY");

    /* JADX INFO: renamed from: T */
    public static final AbstractC0245a.i f971T = new AbstractC0245a.i("FORCE_DARK", "FORCE_DARK");

    /* JADX INFO: renamed from: U */
    public static final AbstractC0245a.d f973U = new AbstractC0245a.d("FORCE_DARK_STRATEGY", "FORCE_DARK_BEHAVIOR");

    /* JADX INFO: renamed from: V */
    public static final AbstractC0245a.d f975V = new AbstractC0245a.d("WEB_MESSAGE_LISTENER", "WEB_MESSAGE_LISTENER");

    /* JADX INFO: renamed from: W */
    public static final AbstractC0245a.d f977W = new AbstractC0245a.d("DOCUMENT_START_SCRIPT", "DOCUMENT_START_SCRIPT:1");

    /* JADX INFO: renamed from: X */
    public static final AbstractC0245a.d f978X = new AbstractC0245a.d("PROXY_OVERRIDE_REVERSE_BYPASS", "PROXY_OVERRIDE_REVERSE_BYPASS");

    /* JADX INFO: renamed from: Y */
    public static final AbstractC0245a.d f979Y = new AbstractC0245a.d("GET_VARIATIONS_HEADER", "GET_VARIATIONS_HEADER");

    /* JADX INFO: renamed from: Z */
    public static final AbstractC0245a.d f980Z = new AbstractC0245a.d("ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY", "ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY");

    /* JADX INFO: renamed from: a0 */
    public static final AbstractC0245a.d f982a0 = new AbstractC0245a.d("GET_COOKIE_INFO", "GET_COOKIE_INFO");

    /* JADX INFO: renamed from: b0 */
    public static final AbstractC0245a.d f984b0 = new AbstractC0245a.d("REQUESTED_WITH_HEADER_ALLOW_LIST", "REQUESTED_WITH_HEADER_ALLOW_LIST");

    /* JADX INFO: renamed from: c0 */
    public static final AbstractC0245a.d f986c0 = new AbstractC0245a.d("USER_AGENT_METADATA", "USER_AGENT_METADATA");

    /* JADX INFO: renamed from: d0 */
    public static final AbstractC0245a.d f988d0 = new b("USER_AGENT_METADATA_FORM_FACTORS", "USER_AGENT_METADATA");

    /* JADX INFO: renamed from: e0 */
    public static final AbstractC0245a.d f990e0 = new c("MULTI_PROFILE", "MULTI_PROFILE");

    /* JADX INFO: renamed from: f0 */
    public static final AbstractC0245a.d f992f0 = new AbstractC0245a.d("ATTRIBUTION_REGISTRATION_BEHAVIOR", "ATTRIBUTION_BEHAVIOR");

    /* JADX INFO: renamed from: g0 */
    public static final AbstractC0245a.d f994g0 = new AbstractC0245a.d("WEBVIEW_MEDIA_INTEGRITY_API_STATUS", "WEBVIEW_INTEGRITY_API_STATUS");

    /* JADX INFO: renamed from: h0 */
    public static final AbstractC0245a.d f996h0 = new AbstractC0245a.d("MUTE_AUDIO", "MUTE_AUDIO");

    /* JADX INFO: renamed from: i0 */
    public static final AbstractC0245a.d f998i0 = new AbstractC0245a.d("WEB_AUTHENTICATION", "WEB_AUTHENTICATION");

    /* JADX INFO: renamed from: j0 */
    public static final AbstractC0245a.d f1000j0 = new AbstractC0245a.d("SPECULATIVE_LOADING_STATUS", "SPECULATIVE_LOADING");

    /* JADX INFO: renamed from: k0 */
    public static final AbstractC0245a.d f1002k0 = new AbstractC0245a.d("BACK_FORWARD_CACHE", "BACK_FORWARD_CACHE");

    /* JADX INFO: renamed from: l0 */
    public static final AbstractC0245a.d f1004l0 = new AbstractC0245a.d("BACK_FORWARD_CACHE_SETTINGS", "BACK_FORWARD_CACHE_SETTINGS");

    /* JADX INFO: renamed from: m0 */
    public static final AbstractC0245a.d f1006m0 = new AbstractC0245a.d("BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V3", "BACK_FORWARD_CACHE_SETTINGS_V3");

    /* JADX INFO: renamed from: n0 */
    public static final AbstractC0245a.d f1008n0 = new AbstractC0245a.d("BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V4", "BACK_FORWARD_CACHE_SETTINGS_V4");

    /* JADX INFO: renamed from: o0 */
    public static final AbstractC0245a.d f1010o0 = new AbstractC0245a.d("DELETE_BROWSING_DATA", "WEB_STORAGE_DELETE_BROWSING_DATA");

    /* JADX INFO: renamed from: p0 */
    public static final AbstractC0245a.d f1012p0 = new d("PREFETCH_URL_V5", "PREFETCH_URL_V5");

    /* JADX INFO: renamed from: q0 */
    public static final AbstractC0245a.e f1014q0 = new AbstractC0245a.e("ASYNC_WEBVIEW_STARTUP_V2");

    /* JADX INFO: renamed from: r0 */
    public static final AbstractC0245a.e f1016r0 = new AbstractC0245a.e("ASYNC_WEBVIEW_STARTUP");

    /* JADX INFO: renamed from: s0 */
    public static final AbstractC0245a.e f1018s0 = new AbstractC0245a.e("ASYNC_WEBVIEW_STARTUP_ASYNC_STARTUP_LOCATIONS");

    /* JADX INFO: renamed from: t0 */
    public static final AbstractC0245a.d f1020t0 = new AbstractC0245a.d("DEFAULT_TRAFFICSTATS_TAGGING", "DEFAULT_TRAFFICSTATS_TAGGING");

    /* JADX INFO: renamed from: u0 */
    public static final AbstractC0245a.d f1022u0 = new AbstractC0245a.d("PRERENDER_URL_V2", "PRERENDER_URL_V3");

    /* JADX INFO: renamed from: v0 */
    public static final AbstractC0245a.d f1024v0 = new AbstractC0245a.d("SPECULATIVE_LOADING_CONFIG_V2", "SPECULATIVE_LOADING_CONFIG_V2");

    /* JADX INFO: renamed from: w0 */
    public static final AbstractC0245a.d f1026w0 = new AbstractC0245a.d("PREFETCH_CACHE_V1", "PREFETCH_CACHE_V1");

    /* JADX INFO: renamed from: x0 */
    public static final AbstractC0245a.e f1028x0 = new AbstractC0245a.e("PREFETCH_WITH_CALLBACK_RESULT_V1");

    /* JADX INFO: renamed from: y0 */
    public static final AbstractC0245a.d f1030y0 = new AbstractC0245a.d("SET_MAX_PRERENDERS_V1", "SET_MAX_PRERENDERS_V1");

    /* JADX INFO: renamed from: z0 */
    public static final AbstractC0245a.d f1032z0 = new AbstractC0245a.d("SAVE_STATE", "SAVE_STATE");

    /* JADX INFO: renamed from: A0 */
    public static final AbstractC0245a.d f934A0 = new AbstractC0245a.d("NAVIGATION_GET_WEB_RESOURCE_ERROR", "NAVIGATION_GET_WEB_RESOURCE_ERROR");

    /* JADX INFO: renamed from: B0 */
    public static final AbstractC0245a.d f936B0 = new AbstractC0245a.d("NAVIGATION_LISTENER", "PAGE_GET_URL");

    /* JADX INFO: renamed from: C0 */
    public static final AbstractC0245a.d f938C0 = new AbstractC0245a.d("PROVIDER_WEAKLY_REF_WEBVIEW", "PROVIDER_WEAKLY_REF_WEBVIEW");

    /* JADX INFO: renamed from: D0 */
    public static final AbstractC0245a.d f940D0 = new AbstractC0245a.d("PAYMENT_REQUEST", "PAYMENT_REQUEST");

    /* JADX INFO: renamed from: E0 */
    public static final AbstractC0245a.d f942E0 = new AbstractC0245a.d("WEBVIEW_BUILDER_EXPERIMENTAL_V1", "WEBVIEW_BUILDER_V1");

    /* JADX INFO: renamed from: F0 */
    public static final AbstractC0245a.d f944F0 = new AbstractC0245a.d("WEBVIEW_BUILDER_EXPERIMENTAL_V2", "WEBVIEW_BUILDER_V2");

    /* JADX INFO: renamed from: G0 */
    public static final AbstractC0245a.d f946G0 = new AbstractC0245a.d("COOKIE_INTERCEPT", "COOKIE_INTERCEPT");

    /* JADX INFO: renamed from: H0 */
    public static final AbstractC0245a.d f948H0 = new AbstractC0245a.d("WARM_UP_RENDERER_PROCESS", "WARM_UP_RENDERER_PROCESS");

    /* JADX INFO: renamed from: I0 */
    public static final AbstractC0245a.d f950I0 = new AbstractC0245a.d("CUSTOM_REQUEST_HEADERS", "CUSTOM_REQUEST_HEADERS");

    /* JADX INFO: renamed from: J0 */
    public static final AbstractC0254j.a f952J0 = new AbstractC0254j.a("STARTUP_FEATURE_SET_PROFILES_TO_LOAD", "STARTUP_FEATURE_SET_PROFILES_TO_LOAD");

    /* JADX INFO: renamed from: K0 */
    public static final AbstractC0254j.a f954K0 = new AbstractC0254j.a("STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE", "STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE");

    /* JADX INFO: renamed from: L0 */
    public static final AbstractC0254j.a f956L0 = new AbstractC0254j.a("STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2", "STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2");

    /* JADX INFO: renamed from: M0 */
    public static final AbstractC0245a.d f958M0 = new AbstractC0245a.d("PRECONNECT", "PRECONNECT");

    /* JADX INFO: renamed from: N0 */
    public static final AbstractC0245a.d f960N0 = new AbstractC0245a.d("ENQUEUE_PRECONNECT", "ENQUEUE_PRECONNECT");

    /* JADX INFO: renamed from: O0 */
    public static final AbstractC0245a.d f962O0 = new AbstractC0245a.d("ADD_QUIC_HINTS", "ADD_QUIC_HINTS_V1");

    /* JADX INFO: renamed from: P0 */
    public static final AbstractC0245a.d f964P0 = new AbstractC0245a.d("HYPERLINK_CONTEXT_MENU_ITEMS", "HYPERLINK_CONTEXT_MENU_ITEMS");

    /* JADX INFO: renamed from: Q0 */
    public static final AbstractC0245a.d f966Q0 = new AbstractC0245a.d("JS_INJECTION_IN_FRAME_AND_WORLD", "JS_INJECTION_IN_FRAME_AND_WORLD");

    /* JADX INFO: renamed from: R0 */
    public static final AbstractC0245a.d f968R0 = new AbstractC0245a.d("WEBVIEW_NAVIGATE_EXPERIMENTAL_V1", "WEBVIEW_NAVIGATE_V1");

    /* JADX INFO: renamed from: S0 */
    public static final AbstractC0245a.d f970S0 = new AbstractC0245a.d("WEBVIEW_NAVIGATE_DRAIN_PREFETCH", "WEBVIEW_NAVIGATE_DRAIN_PREFETCH");

    /* JADX INFO: renamed from: T0 */
    public static final AbstractC0245a.d f972T0 = new AbstractC0245a.d("DOWNLOAD_FAVICONS_ENABLED", "DOWNLOAD_FAVICONS_ENABLED");

    /* JADX INFO: renamed from: U0 */
    public static final AbstractC0245a.d f974U0 = new AbstractC0245a.d("HTTP_CACHE_MANAGER", "HTTP_CACHE_MANAGER");

    /* JADX INFO: renamed from: V0 */
    public static final AbstractC0245a.d f976V0 = new AbstractC0245a.d("CROSS_ORIGIN_ISOLATED_ALLOWLIST", "CROSS_ORIGIN_ISOLATED_ALLOW_LIST");

    /* JADX INFO: renamed from: C0.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC0245a.j {

        /* JADX INFO: renamed from: d */
        private final Pattern f1033d;

        a(String str, String str2) {
            super(str, str2);
            this.f1033d = Pattern.compile("\\A\\d+");
        }

        @Override // p025C0.AbstractC0245a
        /* JADX INFO: renamed from: c */
        public boolean mo964c() {
            return super.mo964c();
        }
    }

    /* JADX INFO: renamed from: C0.p$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC0245a.d {
        b(String str, String str2) {
            super(str, str2);
        }

        @Override // p025C0.AbstractC0245a
        /* JADX INFO: renamed from: c */
        public boolean mo964c() {
            PackageInfo packageInfoM492f;
            return super.mo964c() && (packageInfoM492f = AbstractC0113i.m492f()) != null && AbstractC0000a.m0a(packageInfoM492f) >= 636700000;
        }
    }

    /* JADX INFO: renamed from: C0.p$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c extends AbstractC0245a.d {
        c(String str, String str2) {
            super(str, str2);
        }

        @Override // p025C0.AbstractC0245a
        /* JADX INFO: renamed from: c */
        public boolean mo964c() {
            if (super.mo964c() && AbstractC0115k.m499a("MULTI_PROCESS")) {
                return AbstractC0113i.m495i();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: C0.p$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d extends AbstractC0245a.d {
        d(String str, String str2) {
            super(str, str2);
        }

        @Override // p025C0.AbstractC0245a
        /* JADX INFO: renamed from: c */
        public boolean mo964c() {
            if (AbstractC0115k.m499a("MULTI_PROFILE")) {
                return super.mo964c();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static UnsupportedOperationException m976a() {
        return new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m977b(String str) {
        return m978c(str, AbstractC0245a.m961d());
    }

    /* JADX INFO: renamed from: c */
    public static boolean m978c(String str, Collection collection) {
        HashSet hashSet = new HashSet();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            InterfaceC0249e interfaceC0249e = (InterfaceC0249e) it.next();
            if (interfaceC0249e.mo962a().equals(str)) {
                hashSet.add(interfaceC0249e);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature " + str);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            if (((InterfaceC0249e) it2.next()).isSupported()) {
                return true;
            }
        }
        return false;
    }
}
