package expo.modules.updates;

import com.appsflyer.AppsFlyerProperties;
import com.facebook.react.bridge.ReactContext;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.C8135a;
import p016B3.InterfaceC0145f;
import p178O9.EnumC1888b;
import p200Q7.C2076a;
import p200Q7.C2079d;
import p236T7.InterfaceC2374a;
import p260V7.C2713p;
import p284X7.InterfaceC2861q;
import p308Z7.C3156d;
import p335b8.C4002b;
import p497o8.InterfaceC8486c;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: expo.modules.updates.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6359c {

    /* JADX INFO: renamed from: expo.modules.updates.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a {

        /* JADX INFO: renamed from: a */
        private final d f24136a;

        /* JADX INFO: renamed from: expo.modules.updates.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9597a extends a {

            /* JADX INFO: renamed from: b */
            private final Exception f24137b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C9597a(Exception error) {
                super(d.ERROR, null);
                Intrinsics.checkNotNullParameter(error, "error");
                this.f24137b = error;
            }

            /* JADX INFO: renamed from: a */
            public final Exception m27137a() {
                return this.f24137b;
            }
        }

        /* JADX INFO: renamed from: expo.modules.updates.c$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b extends a {

            /* JADX INFO: renamed from: b */
            private final C2713p.d f24138b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C2713p.d reason) {
                super(d.NO_UPDATE_AVAILABLE, null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.f24138b = reason;
            }

            /* JADX INFO: renamed from: a */
            public final C2713p.d m27138a() {
                return this.f24138b;
            }
        }

        /* JADX INFO: renamed from: expo.modules.updates.c$a$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class c extends a {

            /* JADX INFO: renamed from: b */
            private final Date f24139b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Date commitTime) {
                super(d.ROLL_BACK_TO_EMBEDDED, null);
                Intrinsics.checkNotNullParameter(commitTime, "commitTime");
                this.f24139b = commitTime;
            }
        }

        /* JADX INFO: renamed from: expo.modules.updates.c$a$d */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private enum d {
            NO_UPDATE_AVAILABLE,
            UPDATE_AVAILABLE,
            ROLL_BACK_TO_EMBEDDED,
            ERROR;


            /* JADX INFO: renamed from: f */
            private static final /* synthetic */ EnumEntries f24145f = AbstractC8800a.m37687a(m27139a());
        }

        /* JADX INFO: renamed from: expo.modules.updates.c$a$e */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class e extends a {

            /* JADX INFO: renamed from: b */
            private final InterfaceC2861q f24146b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(InterfaceC2861q update) {
                super(d.UPDATE_AVAILABLE, null);
                Intrinsics.checkNotNullParameter(update, "update");
                this.f24146b = update;
            }

            /* JADX INFO: renamed from: a */
            public final InterfaceC2861q m27140a() {
                return this.f24146b;
            }
        }

        public /* synthetic */ a(d dVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(dVar);
        }

        private a(d dVar) {
            this.f24136a = dVar;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        private final d f24147a;

        /* JADX INFO: renamed from: expo.modules.updates.c$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a extends b {

            /* JADX INFO: renamed from: b */
            private final Exception f24148b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Exception error) {
                super(d.ERROR, null);
                Intrinsics.checkNotNullParameter(error, "error");
                this.f24148b = error;
            }

            /* JADX INFO: renamed from: a */
            public final Exception m27141a() {
                return this.f24148b;
            }
        }

        /* JADX INFO: renamed from: expo.modules.updates.c$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9598b extends b {
            public C9598b() {
                super(d.FAILURE, null);
            }
        }

        /* JADX INFO: renamed from: expo.modules.updates.c$b$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class c extends b {
            public c() {
                super(d.ROLL_BACK_TO_EMBEDDED, null);
            }
        }

        /* JADX INFO: renamed from: expo.modules.updates.c$b$d */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private enum d {
            SUCCESS,
            FAILURE,
            ROLL_BACK_TO_EMBEDDED,
            ERROR;


            /* JADX INFO: renamed from: f */
            private static final /* synthetic */ EnumEntries f24154f = AbstractC8800a.m37687a(m27142a());
        }

        /* JADX INFO: renamed from: expo.modules.updates.c$b$e */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class e extends b {

            /* JADX INFO: renamed from: b */
            private final C2079d f24155b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(C2079d update) {
                super(d.SUCCESS, null);
                Intrinsics.checkNotNullParameter(update, "update");
                this.f24155b = update;
            }

            /* JADX INFO: renamed from: a */
            public final C2079d m27143a() {
                return this.f24155b;
            }
        }

        public /* synthetic */ b(d dVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(dVar);
        }

        private b(d dVar) {
            this.f24147a = dVar;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private final C2079d f24156a;

        /* JADX INFO: renamed from: b */
        private final C8135a f24157b;

        /* JADX INFO: renamed from: c */
        private final C2079d f24158c;

        /* JADX INFO: renamed from: d */
        private final Exception f24159d;

        /* JADX INFO: renamed from: e */
        private final boolean f24160e;

        /* JADX INFO: renamed from: f */
        private final boolean f24161f;

        /* JADX INFO: renamed from: g */
        private final String f24162g;

        /* JADX INFO: renamed from: h */
        private final C6360d.a f24163h;

        /* JADX INFO: renamed from: i */
        private final Map f24164i;

        /* JADX INFO: renamed from: j */
        private final Map f24165j;

        /* JADX INFO: renamed from: k */
        private final boolean f24166k;

        /* JADX INFO: renamed from: l */
        private final C4002b f24167l;

        public /* synthetic */ c(C2079d c2079d, C8135a c8135a, C2079d c2079d2, Exception exc, boolean z10, boolean z11, String str, C6360d.a aVar, Map map, Map map2, boolean z12, C4002b c4002b, DefaultConstructorMarker defaultConstructorMarker) {
            this(c2079d, c8135a, c2079d2, exc, z10, z11, str, aVar, map, map2, z12, c4002b);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0045  */
        /* JADX INFO: renamed from: a */
        public final Map m27144a() {
            boolean z10;
            UUID uuidM8044d;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            boolean z11 = true;
            linkedHashMap.put("isEmergencyLaunch", Boolean.valueOf(this.f24159d != null));
            Exception exc = this.f24159d;
            linkedHashMap.put("emergencyLaunchReason", exc != null ? exc.getMessage() : null);
            if (this.f24158c == null) {
                z10 = false;
            } else {
                C2079d c2079d = this.f24156a;
                if ((c2079d == null || (uuidM8044d = c2079d.m8044d()) == null) ? false : uuidM8044d.equals(this.f24158c.m8044d())) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            linkedHashMap.put("isEmbeddedLaunch", Boolean.valueOf(z10));
            linkedHashMap.put("isEnabled", Boolean.valueOf(this.f24160e));
            C8135a c8135a = this.f24157b;
            linkedHashMap.put("launchDuration", c8135a != null ? Long.valueOf(C8135a.m35032C(c8135a.m35058F(), EnumC1888b.MILLISECONDS)) : null);
            linkedHashMap.put("isUsingEmbeddedAssets", Boolean.valueOf(this.f24161f));
            String str = this.f24162g;
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("runtimeVersion", str);
            linkedHashMap.put("checkAutomatically", this.f24163h.mo27166b());
            String str2 = (String) this.f24164i.get("expo-channel-name");
            linkedHashMap.put(AppsFlyerProperties.CHANNEL, str2 != null ? str2 : "");
            if (!this.f24166k && !UpdatesPackage.INSTANCE.m27067b()) {
                z11 = false;
            }
            linkedHashMap.put("shouldDeferToNativeForAPIMethodAvailabilityInDevelopment", Boolean.valueOf(z11));
            linkedHashMap.put("initialContext", this.f24167l.m18233f());
            C2079d c2079d2 = this.f24156a;
            if (c2079d2 != null) {
                linkedHashMap.put("updateId", c2079d2.m8044d().toString());
                linkedHashMap.put("commitTime", Long.valueOf(this.f24156a.m8042b().getTime()));
                linkedHashMap.put("manifestString", this.f24156a.m8049i().toString());
            }
            Map map = this.f24165j;
            if (map != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (C2076a c2076a : map.keySet()) {
                    if (c2076a.m8016j() != null) {
                        String strM8016j = c2076a.m8016j();
                        Intrinsics.m34619d(strM8016j);
                        Object obj = map.get(c2076a);
                        Intrinsics.m34619d(obj);
                        linkedHashMap2.put(strM8016j, obj);
                    }
                }
                linkedHashMap.put("localAssets", linkedHashMap2);
            }
            return linkedHashMap;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.m34617b(this.f24156a, cVar.f24156a) && Intrinsics.m34617b(this.f24157b, cVar.f24157b) && Intrinsics.m34617b(this.f24158c, cVar.f24158c) && Intrinsics.m34617b(this.f24159d, cVar.f24159d) && this.f24160e == cVar.f24160e && this.f24161f == cVar.f24161f && Intrinsics.m34617b(this.f24162g, cVar.f24162g) && this.f24163h == cVar.f24163h && Intrinsics.m34617b(this.f24164i, cVar.f24164i) && Intrinsics.m34617b(this.f24165j, cVar.f24165j) && this.f24166k == cVar.f24166k && Intrinsics.m34617b(this.f24167l, cVar.f24167l);
        }

        public int hashCode() {
            C2079d c2079d = this.f24156a;
            int iHashCode = (c2079d == null ? 0 : c2079d.hashCode()) * 31;
            C8135a c8135a = this.f24157b;
            int iM35052u = (iHashCode + (c8135a == null ? 0 : C8135a.m35052u(c8135a.m35058F()))) * 31;
            C2079d c2079d2 = this.f24158c;
            int iHashCode2 = (iM35052u + (c2079d2 == null ? 0 : c2079d2.hashCode())) * 31;
            Exception exc = this.f24159d;
            int iHashCode3 = (((((iHashCode2 + (exc == null ? 0 : exc.hashCode())) * 31) + Boolean.hashCode(this.f24160e)) * 31) + Boolean.hashCode(this.f24161f)) * 31;
            String str = this.f24162g;
            int iHashCode4 = (((((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.f24163h.hashCode()) * 31) + this.f24164i.hashCode()) * 31;
            Map map = this.f24165j;
            return ((((iHashCode4 + (map != null ? map.hashCode() : 0)) * 31) + Boolean.hashCode(this.f24166k)) * 31) + this.f24167l.hashCode();
        }

        public String toString() {
            return "UpdatesModuleConstants(launchedUpdate=" + this.f24156a + ", launchDuration=" + this.f24157b + ", embeddedUpdate=" + this.f24158c + ", emergencyLaunchException=" + this.f24159d + ", isEnabled=" + this.f24160e + ", isUsingEmbeddedAssets=" + this.f24161f + ", runtimeVersion=" + this.f24162g + ", checkOnLaunch=" + this.f24163h + ", requestHeaders=" + this.f24164i + ", localAssetFiles=" + this.f24165j + ", shouldDeferToNativeForAPIMethodAvailabilityInDevelopment=" + this.f24166k + ", initialContext=" + this.f24167l + ")";
        }

        private c(C2079d c2079d, C8135a c8135a, C2079d c2079d2, Exception exc, boolean z10, boolean z11, String str, C6360d.a checkOnLaunch, Map requestHeaders, Map map, boolean z12, C4002b initialContext) {
            Intrinsics.checkNotNullParameter(checkOnLaunch, "checkOnLaunch");
            Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
            Intrinsics.checkNotNullParameter(initialContext, "initialContext");
            this.f24156a = c2079d;
            this.f24157b = c8135a;
            this.f24158c = c2079d2;
            this.f24159d = exc;
            this.f24160e = z10;
            this.f24161f = z11;
            this.f24162g = str;
            this.f24163h = checkOnLaunch;
            this.f24164i = requestHeaders;
            this.f24165j = map;
            this.f24166k = z12;
            this.f24167l = initialContext;
        }
    }

    /* JADX INFO: renamed from: a */
    WeakReference mo27083a();

    /* JADX INFO: renamed from: b */
    String mo27084b();

    /* JADX INFO: renamed from: c */
    String mo27085c();

    /* JADX INFO: renamed from: d */
    void mo27086d(InterfaceC0145f interfaceC0145f);

    /* JADX INFO: renamed from: e */
    InterfaceC2374a mo27087e();

    /* JADX INFO: renamed from: f */
    boolean mo27088f();

    /* JADX INFO: renamed from: g */
    void mo27089g(Map map);

    /* JADX INFO: renamed from: h */
    void mo27090h();

    /* JADX INFO: renamed from: i */
    Object mo27091i(InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: j */
    void mo27092j(Exception exc);

    /* JADX INFO: renamed from: k */
    Object mo27093k(String str, String str2, InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: l */
    c mo27094l();

    /* JADX INFO: renamed from: m */
    C3156d mo27095m();

    /* JADX INFO: renamed from: n */
    void mo27096n(WeakReference weakReference);

    /* JADX INFO: renamed from: o */
    void mo27097o(ReactContext reactContext);

    /* JADX INFO: renamed from: p */
    Object mo27098p(InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: q */
    void mo27099q(C6372e c6372e);

    /* JADX INFO: renamed from: r */
    Object mo27100r(InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: s */
    Object mo27101s(InterfaceC8486c interfaceC8486c);

    void start();
}
