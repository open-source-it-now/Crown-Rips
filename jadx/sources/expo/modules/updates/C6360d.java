package expo.modules.updates;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import expo.modules.updates.C6360d;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p152M7.AbstractC1537e;
import p152M7.EnumC1538f;
import p164N7.C1739f;
import p462l8.AbstractC8202g;
import p524q8.AbstractC8800a;
import p573u8.AbstractC9148c;
import p573u8.AbstractC9163r;

/* JADX INFO: renamed from: expo.modules.updates.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6360d {

    /* JADX INFO: renamed from: u */
    public static final b f24168u = new b(null);

    /* JADX INFO: renamed from: v */
    private static final String f24169v = C6360d.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    private final String f24170a;

    /* JADX INFO: renamed from: b */
    private final Uri f24171b;

    /* JADX INFO: renamed from: c */
    private final Uri f24172c;

    /* JADX INFO: renamed from: d */
    private final String f24173d;

    /* JADX INFO: renamed from: e */
    private final int f24174e;

    /* JADX INFO: renamed from: f */
    private final a f24175f;

    /* JADX INFO: renamed from: g */
    private final boolean f24176g;

    /* JADX INFO: renamed from: h */
    private final boolean f24177h;

    /* JADX INFO: renamed from: i */
    private final Map f24178i;

    /* JADX INFO: renamed from: j */
    private final Map f24179j;

    /* JADX INFO: renamed from: k */
    private final String f24180k;

    /* JADX INFO: renamed from: l */
    private final Map f24181l;

    /* JADX INFO: renamed from: m */
    private final boolean f24182m;

    /* JADX INFO: renamed from: n */
    private final boolean f24183n;

    /* JADX INFO: renamed from: o */
    private final boolean f24184o;

    /* JADX INFO: renamed from: p */
    private final boolean f24185p;

    /* JADX INFO: renamed from: q */
    private final boolean f24186q;

    /* JADX INFO: renamed from: r */
    private final boolean f24187r;

    /* JADX INFO: renamed from: s */
    private final Map f24188s;

    /* JADX INFO: renamed from: t */
    private final Lazy f24189t;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: expo.modules.updates.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f24190a = new c("NEVER", 0);

        /* JADX INFO: renamed from: b */
        public static final a f24191b = new b("ERROR_RECOVERY_ONLY", 1);

        /* JADX INFO: renamed from: c */
        public static final a f24192c = new d("WIFI_ONLY", 2);

        /* JADX INFO: renamed from: d */
        public static final a f24193d = new C9599a("ALWAYS", 3);

        /* JADX INFO: renamed from: e */
        private static final /* synthetic */ a[] f24194e;

        /* JADX INFO: renamed from: f */
        private static final /* synthetic */ EnumEntries f24195f;

        /* JADX INFO: renamed from: expo.modules.updates.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9599a extends a {
            C9599a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // expo.modules.updates.C6360d.a
            /* JADX INFO: renamed from: b */
            public String mo27166b() {
                return "ALWAYS";
            }
        }

        /* JADX INFO: renamed from: expo.modules.updates.d$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class b extends a {
            b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // expo.modules.updates.C6360d.a
            /* JADX INFO: renamed from: b */
            public String mo27166b() {
                return "ERROR_RECOVERY_ONLY";
            }
        }

        /* JADX INFO: renamed from: expo.modules.updates.d$a$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class c extends a {
            c(String str, int i10) {
                super(str, i10, null);
            }

            @Override // expo.modules.updates.C6360d.a
            /* JADX INFO: renamed from: b */
            public String mo27166b() {
                return "NEVER";
            }
        }

        /* JADX INFO: renamed from: expo.modules.updates.d$a$d */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class d extends a {
            d(String str, int i10) {
                super(str, i10, null);
            }

            @Override // expo.modules.updates.C6360d.a
            /* JADX INFO: renamed from: b */
            public String mo27166b() {
                return "WIFI_ONLY";
            }
        }

        static {
            a[] aVarArrM27165a = m27165a();
            f24194e = aVarArrM27165a;
            f24195f = AbstractC8800a.m37687a(aVarArrM27165a);
        }

        public /* synthetic */ a(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10);
        }

        /* JADX INFO: renamed from: a */
        private static final /* synthetic */ a[] m27165a() {
            return new a[]{f24190a, f24191b, f24192c, f24193d};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f24194e.clone();
        }

        /* JADX INFO: renamed from: b */
        public abstract String mo27166b();

        private a(String str, int i10) {
            super(str, i10);
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public final boolean m27175j(Context context, Map map) {
            Object obj;
            Boolean boolValueOf = null;
            if (map != null) {
                if (map.containsKey("disableAntiBrickingMeasures")) {
                    obj = map.get("disableAntiBrickingMeasures");
                    if (!(obj instanceof Boolean)) {
                        Intrinsics.m34619d(obj);
                        throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj.getClass().getSimpleName() + " provided for key disableAntiBrickingMeasures");
                    }
                } else {
                    obj = null;
                }
                Boolean bool = (Boolean) obj;
                if (bool != null) {
                    return bool.booleanValue();
                }
            }
            if (context != null) {
                Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle.containsKey("expo.modules.updates.DISABLE_ANTI_BRICKING_MEASURES")) {
                    InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(Boolean.class);
                    if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                        boolValueOf = (Boolean) bundle.getString("expo.modules.updates.DISABLE_ANTI_BRICKING_MEASURES");
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
                        boolValueOf = Boolean.valueOf(bundle.getBoolean("expo.modules.updates.DISABLE_ANTI_BRICKING_MEASURES"));
                    } else {
                        boolValueOf = Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE)) ? (Boolean) Integer.valueOf(bundle.getInt("expo.modules.updates.DISABLE_ANTI_BRICKING_MEASURES")) : (Boolean) bundle.get("expo.modules.updates.DISABLE_ANTI_BRICKING_MEASURES");
                    }
                }
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public final boolean m27176k(Context context, Map map, boolean z10, C6372e c6372e) {
            if (!z10 || c6372e == null) {
                return m27180o(context, map);
            }
            return false;
        }

        /* JADX INFO: renamed from: l */
        private final boolean m27177l(Context context, Map map) {
            Object obj;
            Boolean boolValueOf = null;
            if (map != null) {
                if (map.containsKey("enabled")) {
                    obj = map.get("enabled");
                    if (!(obj instanceof Boolean)) {
                        Intrinsics.m34619d(obj);
                        throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj.getClass().getSimpleName() + " provided for key enabled");
                    }
                } else {
                    obj = null;
                }
                Boolean bool = (Boolean) obj;
                if (bool != null) {
                    return bool.booleanValue();
                }
            }
            if (context != null) {
                Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle.containsKey("expo.modules.updates.ENABLED")) {
                    InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(Boolean.class);
                    if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                        boolValueOf = (Boolean) bundle.getString("expo.modules.updates.ENABLED");
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
                        boolValueOf = Boolean.valueOf(bundle.getBoolean("expo.modules.updates.ENABLED"));
                    } else {
                        boolValueOf = Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE)) ? (Boolean) Integer.valueOf(bundle.getInt("expo.modules.updates.ENABLED")) : (Boolean) bundle.get("expo.modules.updates.ENABLED");
                    }
                }
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
        /* JADX INFO: renamed from: m */
        public final Map m27178m(Context context, Map map) {
            Object obj;
            String string = null;
            if (map != null) {
                if (map.containsKey("requestHeaders")) {
                    obj = map.get("requestHeaders");
                    if (!(obj instanceof Map)) {
                        Intrinsics.m34619d(obj);
                        throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj.getClass().getSimpleName() + " provided for key requestHeaders");
                    }
                } else {
                    obj = null;
                }
                Map map2 = (Map) obj;
                if (map2 != null) {
                    return map2;
                }
            }
            if (context != null) {
                Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle.containsKey("expo.modules.updates.UPDATES_CONFIGURATION_REQUEST_HEADERS_KEY")) {
                    InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(String.class);
                    if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                        string = bundle.getString("expo.modules.updates.UPDATES_CONFIGURATION_REQUEST_HEADERS_KEY");
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
                        string = (String) Boolean.valueOf(bundle.getBoolean("expo.modules.updates.UPDATES_CONFIGURATION_REQUEST_HEADERS_KEY"));
                    } else {
                        string = Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE)) ? (String) Integer.valueOf(bundle.getInt("expo.modules.updates.UPDATES_CONFIGURATION_REQUEST_HEADERS_KEY")) : (String) bundle.get("expo.modules.updates.UPDATES_CONFIGURATION_REQUEST_HEADERS_KEY");
                    }
                }
                if (string == null) {
                    string = "{}";
                }
            } else {
                string = "{}";
            }
            return C6374g.f24218a.m27265d(string);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public final Uri m27179n(Context context, Map map) {
            String string;
            Object obj;
            if (map != null) {
                if (map.containsKey("updateUrl")) {
                    obj = map.get("updateUrl");
                    if (!(obj instanceof Uri)) {
                        Intrinsics.m34619d(obj);
                        throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj.getClass().getSimpleName() + " provided for key updateUrl");
                    }
                } else {
                    obj = null;
                }
                Uri uri = (Uri) obj;
                if (uri != null) {
                    return uri;
                }
            }
            if (context == null) {
                return null;
            }
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle.containsKey("expo.modules.updates.EXPO_UPDATE_URL")) {
                InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(String.class);
                if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                    string = bundle.getString("expo.modules.updates.EXPO_UPDATE_URL");
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
                    string = (String) Boolean.valueOf(bundle.getBoolean("expo.modules.updates.EXPO_UPDATE_URL"));
                } else {
                    string = Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE)) ? (String) Integer.valueOf(bundle.getInt("expo.modules.updates.EXPO_UPDATE_URL")) : (String) bundle.get("expo.modules.updates.EXPO_UPDATE_URL");
                }
            } else {
                string = null;
            }
            if (string != null) {
                return Uri.parse(string);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public final boolean m27180o(Context context, Map map) {
            Object obj;
            Boolean boolValueOf = null;
            if (map != null) {
                if (map.containsKey("hasEmbeddedUpdate")) {
                    obj = map.get("hasEmbeddedUpdate");
                    if (!(obj instanceof Boolean)) {
                        Intrinsics.m34619d(obj);
                        throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj.getClass().getSimpleName() + " provided for key hasEmbeddedUpdate");
                    }
                } else {
                    obj = null;
                }
                Boolean bool = (Boolean) obj;
                if (bool != null) {
                    return bool.booleanValue();
                }
            }
            if (context != null) {
                Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle.containsKey("expo.modules.updates.HAS_EMBEDDED_UPDATE")) {
                    InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(Boolean.class);
                    if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                        boolValueOf = (Boolean) bundle.getString("expo.modules.updates.HAS_EMBEDDED_UPDATE");
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
                        boolValueOf = Boolean.valueOf(bundle.getBoolean("expo.modules.updates.HAS_EMBEDDED_UPDATE"));
                    } else {
                        boolValueOf = Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE)) ? (Boolean) Integer.valueOf(bundle.getInt("expo.modules.updates.HAS_EMBEDDED_UPDATE")) : (Boolean) bundle.get("expo.modules.updates.HAS_EMBEDDED_UPDATE");
                    }
                }
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public final Map m27181p(Context context, Map map, boolean z10, C6372e c6372e) {
            Map mapM27248c;
            if (c6372e != null && (mapM27248c = c6372e.m27248c()) != null) {
                if (C6360d.f24168u.m27184t(context, map, mapM27248c) || z10) {
                    return mapM27248c;
                }
                Log.w(C6360d.f24169v, "Invalid update requestHeaders override, falling back to embedded requestHeaders - override requestHeaders: " + mapM27248c);
            }
            return m27178m(context, map);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:14:0x0044 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:15:0x0046  */
        /* JADX WARN: Code duplicated, block: B:17:0x005e  */
        /* JADX WARN: Code duplicated, block: B:18:0x0060  */
        /* JADX WARN: Code duplicated, block: B:20:0x0072  */
        /* JADX WARN: Code duplicated, block: B:21:0x0077  */
        /* JADX WARN: Code duplicated, block: B:23:0x0083  */
        /* JADX WARN: Code duplicated, block: B:24:0x008c  */
        /* JADX WARN: Code duplicated, block: B:26:0x0098  */
        /* JADX WARN: Code duplicated, block: B:27:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:32:0x00bb  */
        /* JADX INFO: renamed from: q */
        public final String m27182q(Context context, Map map) throws IOException {
            String strM34836f;
            Bundle bundle;
            InterfaceC8064d interfaceC8064dM34599b;
            Object objValueOf;
            String string;
            Object obj;
            if (map != null) {
                if (map.containsKey("runtimeVersion")) {
                    obj = map.get("runtimeVersion");
                    if (!(obj instanceof String)) {
                        Intrinsics.m34619d(obj);
                        throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj.getClass().getSimpleName() + " provided for key runtimeVersion");
                    }
                } else {
                    obj = null;
                }
                strM34836f = (String) obj;
                if (strM34836f == null) {
                    if (context != null) {
                        bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                        if (bundle.containsKey("expo.modules.updates.EXPO_RUNTIME_VERSION")) {
                            interfaceC8064dM34599b = C8010F.m34599b(Object.class);
                            if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                                objValueOf = bundle.getString("expo.modules.updates.EXPO_RUNTIME_VERSION");
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
                                objValueOf = Boolean.valueOf(bundle.getBoolean("expo.modules.updates.EXPO_RUNTIME_VERSION"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE))) {
                                objValueOf = Integer.valueOf(bundle.getInt("expo.modules.updates.EXPO_RUNTIME_VERSION"));
                            } else {
                                objValueOf = bundle.get("expo.modules.updates.EXPO_RUNTIME_VERSION");
                            }
                        } else {
                            objValueOf = null;
                        }
                        if (objValueOf != null) {
                            strM34836f = null;
                        } else {
                            strM34836f = null;
                        }
                    } else {
                        strM34836f = null;
                    }
                }
            } else if (context != null) {
                bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle.containsKey("expo.modules.updates.EXPO_RUNTIME_VERSION")) {
                    objValueOf = null;
                } else {
                    interfaceC8064dM34599b = C8010F.m34599b(Object.class);
                    if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                        objValueOf = bundle.getString("expo.modules.updates.EXPO_RUNTIME_VERSION");
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
                        objValueOf = Boolean.valueOf(bundle.getBoolean("expo.modules.updates.EXPO_RUNTIME_VERSION"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE))) {
                        objValueOf = Integer.valueOf(bundle.getInt("expo.modules.updates.EXPO_RUNTIME_VERSION"));
                    } else {
                        objValueOf = bundle.get("expo.modules.updates.EXPO_RUNTIME_VERSION");
                    }
                }
                if (objValueOf != null || (string = objValueOf.toString()) == null) {
                    strM34836f = null;
                } else {
                    strM34836f = new Regex("^string:").m34836f(string, "");
                }
            } else {
                strM34836f = null;
            }
            if (context == null || !Intrinsics.m34617b(strM34836f, "file:fingerprint")) {
                return strM34836f;
            }
            InputStream inputStreamOpen = context.getAssets().open("fingerprint");
            try {
                Intrinsics.m34619d(inputStreamOpen);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
                try {
                    String strM39357h = AbstractC9163r.m39357h(bufferedReader);
                    AbstractC9148c.m39313a(bufferedReader, null);
                    AbstractC9148c.m39313a(inputStreamOpen, null);
                    return strM39357h;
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
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public final Uri m27183r(Context context, Map map, boolean z10, C6372e c6372e) {
            return (!z10 || c6372e == null) ? m27179n(context, map) : c6372e.m27249d();
        }

        /* JADX INFO: renamed from: t */
        private final boolean m27184t(Context context, Map map, Map map2) {
            return m27187u(m27178m(context, map), map2);
        }

        /* JADX INFO: renamed from: i */
        public final C6360d m27185i(Context context, C6360d config, C6372e c6372e) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(config, "config");
            Map map = config.f24188s;
            return new C6360d(context, map, m27175j(context, map), c6372e);
        }

        /* JADX INFO: renamed from: s */
        public final EnumC1538f m27186s(Context context, Map map) throws IOException {
            if (!m27177l(context, map)) {
                return EnumC1538f.INVALID_NOT_ENABLED;
            }
            if (m27183r(context, map, m27175j(context, map), context != null ? C6372e.f24211c.m27252b(context) : null) == null) {
                return EnumC1538f.INVALID_MISSING_URL;
            }
            String strM27182q = m27182q(context, map);
            return (strM27182q == null || strM27182q.length() == 0) ? EnumC1538f.INVALID_MISSING_RUNTIME_VERSION : EnumC1538f.VALID;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:28:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:38:0x00b6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:39:? A[LOOP:3: B:26:0x00a4->B:39:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
        /* JADX INFO: renamed from: u */
        public final boolean m27187u(Map originalEmbeddedRequestHeaders, Map map) {
            Iterator it;
            Intrinsics.checkNotNullParameter(originalEmbeddedRequestHeaders, "originalEmbeddedRequestHeaders");
            if (map == null) {
                return true;
            }
            Set setKeySet = originalEmbeddedRequestHeaders.keySet();
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(setKeySet, 10));
            Iterator it2 = setKeySet.iterator();
            while (it2.hasNext()) {
                String lowerCase = ((String) it2.next()).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                arrayList.add(StringsKt.m34891d1(lowerCase).toString());
            }
            Set setY0 = CollectionsKt.m34272Y0(arrayList);
            Set setD = AbstractC7953V.m34363d("host");
            Set setKeySet2 = map.keySet();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(setKeySet2, 10));
            Iterator it3 = setKeySet2.iterator();
            while (it3.hasNext()) {
                String lowerCase2 = ((String) it3.next()).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                arrayList2.add(StringsKt.m34891d1(lowerCase2).toString());
            }
            if (arrayList2.isEmpty()) {
                if (arrayList2.isEmpty()) {
                    return true;
                }
                it = arrayList2.iterator();
                while (it.hasNext()) {
                    if (!setY0.contains((String) it.next())) {
                    }
                }
                return true;
            }
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                if (setD.contains((String) it4.next())) {
                }
            }
            if (arrayList2.isEmpty()) {
                return true;
            }
            it = arrayList2.iterator();
            while (it.hasNext()) {
                if (!setY0.contains((String) it.next())) {
                }
            }
            return true;
            return false;
        }

        private b() {
        }
    }

    public C6360d(String scopeKey, Uri updateUrl, Uri originalEmbeddedUpdateUrl, String str, int i10, a checkOnLaunch, boolean z10, boolean z11, Map requestHeaders, Map originalEmbeddedRequestHeaders, String str2, Map map, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, Map map2) {
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        Intrinsics.checkNotNullParameter(updateUrl, "updateUrl");
        Intrinsics.checkNotNullParameter(originalEmbeddedUpdateUrl, "originalEmbeddedUpdateUrl");
        Intrinsics.checkNotNullParameter(checkOnLaunch, "checkOnLaunch");
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        Intrinsics.checkNotNullParameter(originalEmbeddedRequestHeaders, "originalEmbeddedRequestHeaders");
        this.f24170a = scopeKey;
        this.f24171b = updateUrl;
        this.f24172c = originalEmbeddedUpdateUrl;
        this.f24173d = str;
        this.f24174e = i10;
        this.f24175f = checkOnLaunch;
        this.f24176g = z10;
        this.f24177h = z11;
        this.f24178i = requestHeaders;
        this.f24179j = originalEmbeddedRequestHeaders;
        this.f24180k = str2;
        this.f24181l = map;
        this.f24182m = z12;
        this.f24183n = z13;
        this.f24184o = z14;
        this.f24185p = z15;
        this.f24186q = z16;
        this.f24187r = z17;
        this.f24188s = map2;
        this.f24189t = AbstractC8202g.m35228a(new Function0() { // from class: M7.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6360d.m27148d(this.f5117a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final C1739f m27148d(C6360d c6360d) {
        String str = c6360d.f24180k;
        if (str != null) {
            return new C1739f(str, c6360d.f24181l, c6360d.f24182m, c6360d.f24183n);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final a m27149e() {
        return this.f24175f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6360d)) {
            return false;
        }
        C6360d c6360d = (C6360d) obj;
        return Intrinsics.m34617b(this.f24170a, c6360d.f24170a) && Intrinsics.m34617b(this.f24171b, c6360d.f24171b) && Intrinsics.m34617b(this.f24172c, c6360d.f24172c) && Intrinsics.m34617b(this.f24173d, c6360d.f24173d) && this.f24174e == c6360d.f24174e && this.f24175f == c6360d.f24175f && this.f24176g == c6360d.f24176g && this.f24177h == c6360d.f24177h && Intrinsics.m34617b(this.f24178i, c6360d.f24178i) && Intrinsics.m34617b(this.f24179j, c6360d.f24179j) && Intrinsics.m34617b(this.f24180k, c6360d.f24180k) && Intrinsics.m34617b(this.f24181l, c6360d.f24181l) && this.f24182m == c6360d.f24182m && this.f24183n == c6360d.f24183n && this.f24184o == c6360d.f24184o && this.f24185p == c6360d.f24185p && this.f24186q == c6360d.f24186q && this.f24187r == c6360d.f24187r && Intrinsics.m34617b(this.f24188s, c6360d.f24188s);
    }

    /* JADX INFO: renamed from: f */
    public final C1739f m27150f() {
        return (C1739f) this.f24189t.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m27151g() {
        return this.f24186q;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m27152h() {
        return this.f24185p;
    }

    public int hashCode() {
        int iHashCode = ((((this.f24170a.hashCode() * 31) + this.f24171b.hashCode()) * 31) + this.f24172c.hashCode()) * 31;
        String str = this.f24173d;
        int iHashCode2 = (((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f24174e)) * 31) + this.f24175f.hashCode()) * 31) + Boolean.hashCode(this.f24176g)) * 31) + Boolean.hashCode(this.f24177h)) * 31) + this.f24178i.hashCode()) * 31) + this.f24179j.hashCode()) * 31;
        String str2 = this.f24180k;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map map = this.f24181l;
        int iHashCode4 = (((((((((((((iHashCode3 + (map == null ? 0 : map.hashCode())) * 31) + Boolean.hashCode(this.f24182m)) * 31) + Boolean.hashCode(this.f24183n)) * 31) + Boolean.hashCode(this.f24184o)) * 31) + Boolean.hashCode(this.f24185p)) * 31) + Boolean.hashCode(this.f24186q)) * 31) + Boolean.hashCode(this.f24187r)) * 31;
        Map map2 = this.f24188s;
        return iHashCode4 + (map2 != null ? map2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m27153i() {
        return this.f24184o;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m27154j() {
        return this.f24176g;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m27155k() {
        return this.f24187r;
    }

    /* JADX INFO: renamed from: l */
    public final int m27156l() {
        return this.f24174e;
    }

    /* JADX INFO: renamed from: m */
    public final Map m27157m() {
        return this.f24179j;
    }

    /* JADX INFO: renamed from: n */
    public final Uri m27158n() {
        return this.f24172c;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m27159o() {
        return this.f24177h;
    }

    /* JADX INFO: renamed from: p */
    public final Map m27160p() {
        return this.f24178i;
    }

    /* JADX INFO: renamed from: q */
    public final String m27161q() throws Exception {
        String str = this.f24173d;
        if (str == null || str.length() == 0) {
            throw new Exception("No runtime version provided in configuration");
        }
        return this.f24173d;
    }

    /* JADX INFO: renamed from: r */
    public final String m27162r() {
        return this.f24173d;
    }

    /* JADX INFO: renamed from: s */
    public final String m27163s() {
        return this.f24170a;
    }

    /* JADX INFO: renamed from: t */
    public final Uri m27164t() {
        return this.f24171b;
    }

    public String toString() {
        return "UpdatesConfiguration(scopeKey=" + this.f24170a + ", updateUrl=" + this.f24171b + ", originalEmbeddedUpdateUrl=" + this.f24172c + ", runtimeVersionRaw=" + this.f24173d + ", launchWaitMs=" + this.f24174e + ", checkOnLaunch=" + this.f24175f + ", hasEmbeddedUpdate=" + this.f24176g + ", originalHasEmbeddedUpdate=" + this.f24177h + ", requestHeaders=" + this.f24178i + ", originalEmbeddedRequestHeaders=" + this.f24179j + ", codeSigningCertificate=" + this.f24180k + ", codeSigningMetadata=" + this.f24181l + ", codeSigningIncludeManifestResponseCertificateChain=" + this.f24182m + ", codeSigningAllowUnsignedManifests=" + this.f24183n + ", enableExpoUpdatesProtocolV0CompatibilityMode=" + this.f24184o + ", enableBsdiffPatchSupport=" + this.f24185p + ", disableAntiBrickingMeasures=" + this.f24186q + ", hasUpdatesOverride=" + this.f24187r + ", cachedOverrideMap=" + this.f24188s + ")";
    }

    public C6360d(Context context, Map map) {
        this(context, map, f24168u.m27175j(context, map), context != null ? C6372e.f24211c.m27252b(context) : null);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:126:0x033c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0344  */
    /* JADX WARN: Code duplicated, block: B:129:0x0346  */
    /* JADX WARN: Code duplicated, block: B:134:0x0353  */
    /* JADX WARN: Code duplicated, block: B:135:0x0357  */
    /* JADX WARN: Code duplicated, block: B:137:0x037d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x037f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0397  */
    /* JADX WARN: Code duplicated, block: B:141:0x039b  */
    /* JADX WARN: Code duplicated, block: B:143:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:144:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:146:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:147:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:149:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:14:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x03da  */
    /* JADX WARN: Code duplicated, block: B:153:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:158:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:15:0x0055  */
    /* JADX WARN: Code duplicated, block: B:160:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:161:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:165:0x040b  */
    /* JADX WARN: Code duplicated, block: B:166:0x0413  */
    /* JADX WARN: Code duplicated, block: B:168:0x0439  */
    /* JADX WARN: Code duplicated, block: B:170:0x043d  */
    /* JADX WARN: Code duplicated, block: B:173:0x0456  */
    /* JADX WARN: Code duplicated, block: B:175:0x0466  */
    /* JADX WARN: Code duplicated, block: B:176:0x046d  */
    /* JADX WARN: Code duplicated, block: B:178:0x0477  */
    /* JADX WARN: Code duplicated, block: B:179:0x0480  */
    /* JADX WARN: Code duplicated, block: B:17:0x006b  */
    /* JADX WARN: Code duplicated, block: B:181:0x048a  */
    /* JADX WARN: Code duplicated, block: B:182:0x0495  */
    /* JADX WARN: Code duplicated, block: B:183:0x049c  */
    /* JADX WARN: Code duplicated, block: B:185:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:186:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:188:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:18:0x006d  */
    /* JADX WARN: Code duplicated, block: B:190:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:191:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:195:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:196:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:198:0x04ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:199:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:202:0x0508  */
    /* JADX WARN: Code duplicated, block: B:204:0x0518  */
    /* JADX WARN: Code duplicated, block: B:205:0x051f  */
    /* JADX WARN: Code duplicated, block: B:207:0x0529  */
    /* JADX WARN: Code duplicated, block: B:208:0x0532  */
    /* JADX WARN: Code duplicated, block: B:20:0x007b  */
    /* JADX WARN: Code duplicated, block: B:210:0x053c  */
    /* JADX WARN: Code duplicated, block: B:211:0x0547  */
    /* JADX WARN: Code duplicated, block: B:212:0x054e  */
    /* JADX WARN: Code duplicated, block: B:214:0x0553  */
    /* JADX WARN: Code duplicated, block: B:215:0x0558  */
    /* JADX WARN: Code duplicated, block: B:217:0x055b  */
    /* JADX WARN: Code duplicated, block: B:219:0x0563  */
    /* JADX WARN: Code duplicated, block: B:220:0x0565  */
    /* JADX WARN: Code duplicated, block: B:224:0x0571  */
    /* JADX WARN: Code duplicated, block: B:225:0x0579  */
    /* JADX WARN: Code duplicated, block: B:227:0x059f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:228:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:22:0x0081  */
    /* JADX WARN: Code duplicated, block: B:231:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:233:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:234:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:236:0x05db  */
    /* JADX WARN: Code duplicated, block: B:237:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:239:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:240:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:241:0x0600  */
    /* JADX WARN: Code duplicated, block: B:243:0x0605  */
    /* JADX WARN: Code duplicated, block: B:244:0x060a  */
    /* JADX WARN: Code duplicated, block: B:246:0x060d  */
    /* JADX WARN: Code duplicated, block: B:248:0x0615  */
    /* JADX WARN: Code duplicated, block: B:249:0x0617  */
    /* JADX WARN: Code duplicated, block: B:24:0x008b  */
    /* JADX WARN: Code duplicated, block: B:253:0x0623  */
    /* JADX WARN: Code duplicated, block: B:255:0x062b  */
    /* JADX WARN: Code duplicated, block: B:257:0x0651 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:258:0x0653  */
    /* JADX WARN: Code duplicated, block: B:25:0x0096  */
    /* JADX WARN: Code duplicated, block: B:261:0x066c  */
    /* JADX WARN: Code duplicated, block: B:263:0x067a  */
    /* JADX WARN: Code duplicated, block: B:264:0x0681  */
    /* JADX WARN: Code duplicated, block: B:266:0x068b  */
    /* JADX WARN: Code duplicated, block: B:267:0x0694  */
    /* JADX WARN: Code duplicated, block: B:269:0x069e  */
    /* JADX WARN: Code duplicated, block: B:270:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:272:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:274:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:275:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:278:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:280:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:41:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0119  */
    /* JADX WARN: Code duplicated, block: B:45:0x0132  */
    /* JADX WARN: Code duplicated, block: B:47:0x0144  */
    /* JADX WARN: Code duplicated, block: B:48:0x014b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0155  */
    /* JADX WARN: Code duplicated, block: B:51:0x0160  */
    /* JADX WARN: Code duplicated, block: B:53:0x016a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0173  */
    /* JADX WARN: Code duplicated, block: B:55:0x017a  */
    /* JADX WARN: Code duplicated, block: B:57:0x017f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0184  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:78:0x0204  */
    /* JADX WARN: Code duplicated, block: B:79:0x0208  */
    /* JADX WARN: Code duplicated, block: B:81:0x0218  */
    /* JADX WARN: Code duplicated, block: B:82:0x021d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0227  */
    /* JADX WARN: Code duplicated, block: B:85:0x0232  */
    /* JADX WARN: Code duplicated, block: B:87:0x023c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0247  */
    /* JADX WARN: Code duplicated, block: B:91:0x0250  */
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Instruction removed from duplicated block: B:135:0x0357, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:166:0x0413, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:196:0x04c7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:225:0x0579, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:255:0x062b, please report this as an issue */
    public C6360d(Context context, Map map, boolean z10, C6372e c6372e) throws Exception {
        String str;
        Bundle bundle;
        InterfaceC8064d interfaceC8064dM34599b;
        String string;
        Class cls;
        Integer numValueOf;
        int iIntValue;
        Bundle bundle2;
        InterfaceC8064d interfaceC8064dM34599b2;
        Class cls2;
        String string2;
        a aVarValueOf;
        Bundle bundle3;
        InterfaceC8064d interfaceC8064dM34599b3;
        String str2;
        String string3;
        String str3;
        String string4;
        Map mapM27265d;
        Bundle bundle4;
        InterfaceC8064d interfaceC8064dM34599b4;
        Class<Boolean> cls3;
        Map map2;
        Boolean boolValueOf;
        boolean zBooleanValue;
        Bundle bundle5;
        InterfaceC8064d interfaceC8064dM34599b5;
        boolean z11;
        Boolean boolValueOf2;
        boolean zBooleanValue2;
        Bundle bundle6;
        InterfaceC8064d interfaceC8064dM34599b6;
        boolean z12;
        Boolean boolValueOf3;
        boolean zBooleanValue3;
        Bundle bundle7;
        InterfaceC8064d interfaceC8064dM34599b7;
        Boolean bool;
        boolean z13;
        boolean zBooleanValue4;
        Bundle bundle8;
        InterfaceC8064d interfaceC8064dM34599b8;
        Boolean boolValueOf4;
        boolean z14;
        Object obj;
        Boolean bool2;
        Object obj2;
        Boolean bool3;
        Object obj3;
        Boolean bool4;
        Object obj4;
        Boolean bool5;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Class cls4 = Integer.TYPE;
        Class cls5 = Boolean.TYPE;
        if (map != null) {
            if (map.containsKey("scopeKey")) {
                obj9 = map.get("scopeKey");
                if (!(obj9 instanceof String)) {
                    Intrinsics.m34619d(obj9);
                    throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj9.getClass().getSimpleName() + " provided for key scopeKey");
                }
            } else {
                obj9 = null;
            }
            str = (String) obj9;
            if (str == null) {
                if (context != null) {
                    bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                    if (bundle.containsKey("expo.modules.updates.EXPO_SCOPE_KEY")) {
                        interfaceC8064dM34599b = C8010F.m34599b(String.class);
                        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                            string = bundle.getString("expo.modules.updates.EXPO_SCOPE_KEY");
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls5))) {
                            string = (String) Boolean.valueOf(bundle.getBoolean("expo.modules.updates.EXPO_SCOPE_KEY"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls4))) {
                            string = (String) Integer.valueOf(bundle.getInt("expo.modules.updates.EXPO_SCOPE_KEY"));
                        } else {
                            string = (String) bundle.get("expo.modules.updates.EXPO_SCOPE_KEY");
                        }
                        str = string;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
            }
        } else if (context != null) {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle.containsKey("expo.modules.updates.EXPO_SCOPE_KEY")) {
                str = null;
            } else {
                interfaceC8064dM34599b = C8010F.m34599b(String.class);
                if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                    string = bundle.getString("expo.modules.updates.EXPO_SCOPE_KEY");
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls5))) {
                    string = (String) Boolean.valueOf(bundle.getBoolean("expo.modules.updates.EXPO_SCOPE_KEY"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls4))) {
                    string = (String) Integer.valueOf(bundle.getInt("expo.modules.updates.EXPO_SCOPE_KEY"));
                } else {
                    string = (String) bundle.get("expo.modules.updates.EXPO_SCOPE_KEY");
                }
                str = string;
            }
        } else {
            str = null;
        }
        b bVar = f24168u;
        Uri uriM27183r = bVar.m27183r(context, map, z10, c6372e);
        Intrinsics.m34619d(uriM27183r);
        String strM5821d = AbstractC1537e.m5821d(str, uriM27183r);
        Uri uriM27183r2 = bVar.m27183r(context, map, z10, c6372e);
        Intrinsics.m34619d(uriM27183r2);
        Uri uriM27179n = bVar.m27179n(context, map);
        Intrinsics.m34619d(uriM27179n);
        String strM27182q = bVar.m27182q(context, map);
        if (map == null) {
            if (context != null) {
                bundle2 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle2.containsKey("expo.modules.updates.EXPO_UPDATES_LAUNCH_WAIT_MS")) {
                    interfaceC8064dM34599b2 = C8010F.m34599b(Integer.class);
                    cls = cls4;
                    if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(String.class))) {
                        numValueOf = (Integer) bundle2.getString("expo.modules.updates.EXPO_UPDATES_LAUNCH_WAIT_MS");
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls5))) {
                        numValueOf = (Integer) Boolean.valueOf(bundle2.getBoolean("expo.modules.updates.EXPO_UPDATES_LAUNCH_WAIT_MS"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls))) {
                        numValueOf = Integer.valueOf(bundle2.getInt("expo.modules.updates.EXPO_UPDATES_LAUNCH_WAIT_MS"));
                    } else {
                        numValueOf = (Integer) bundle2.get("expo.modules.updates.EXPO_UPDATES_LAUNCH_WAIT_MS");
                    }
                } else {
                    cls = cls4;
                    numValueOf = null;
                }
            } else {
                cls = cls4;
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
        } else {
            if (map.containsKey("launchWaitMs")) {
                obj8 = map.get("launchWaitMs");
                if (!(obj8 instanceof Integer)) {
                    Intrinsics.m34619d(obj8);
                    throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj8.getClass().getSimpleName() + " provided for key launchWaitMs");
                }
            } else {
                obj8 = null;
            }
            Integer num = (Integer) obj8;
            if (num != null) {
                iIntValue = num.intValue();
                cls = cls4;
            } else {
                if (context != null) {
                    bundle2 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                    if (bundle2.containsKey("expo.modules.updates.EXPO_UPDATES_LAUNCH_WAIT_MS")) {
                        cls = cls4;
                        numValueOf = null;
                    } else {
                        interfaceC8064dM34599b2 = C8010F.m34599b(Integer.class);
                        cls = cls4;
                        if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(String.class))) {
                            numValueOf = (Integer) bundle2.getString("expo.modules.updates.EXPO_UPDATES_LAUNCH_WAIT_MS");
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls5))) {
                            numValueOf = (Integer) Boolean.valueOf(bundle2.getBoolean("expo.modules.updates.EXPO_UPDATES_LAUNCH_WAIT_MS"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls))) {
                            numValueOf = Integer.valueOf(bundle2.getInt("expo.modules.updates.EXPO_UPDATES_LAUNCH_WAIT_MS"));
                        } else {
                            numValueOf = (Integer) bundle2.get("expo.modules.updates.EXPO_UPDATES_LAUNCH_WAIT_MS");
                        }
                    }
                } else {
                    cls = cls4;
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
            }
        }
        if (map != null) {
            if (map.containsKey("checkOnLaunch")) {
                obj7 = map.get("checkOnLaunch");
                if (!(obj7 instanceof String)) {
                    Intrinsics.m34619d(obj7);
                    throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj7.getClass().getSimpleName() + " provided for key checkOnLaunch");
                }
            } else {
                obj7 = null;
            }
            String str4 = (String) obj7;
            if (str4 != null) {
                try {
                    aVarValueOf = a.valueOf(str4);
                    if (aVarValueOf == null) {
                        if (context != null) {
                            bundle3 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                            if (bundle3.containsKey("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH")) {
                                interfaceC8064dM34599b3 = C8010F.m34599b(String.class);
                                cls2 = cls5;
                                if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(String.class))) {
                                    string2 = bundle3.getString("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH");
                                } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls2))) {
                                    string2 = (String) Boolean.valueOf(bundle3.getBoolean("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH"));
                                } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls))) {
                                    string2 = (String) Integer.valueOf(bundle3.getInt("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH"));
                                } else {
                                    string2 = (String) bundle3.get("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH");
                                }
                            } else {
                                cls2 = cls5;
                                string2 = null;
                            }
                            if (string2 == null) {
                            }
                            aVarValueOf = a.valueOf(string2);
                        } else {
                            cls2 = cls5;
                        }
                        string2 = "ALWAYS";
                        aVarValueOf = a.valueOf(string2);
                    } else {
                        cls2 = cls5;
                    }
                } catch (IllegalArgumentException unused) {
                    throw new AssertionError("UpdatesConfiguration failed to initialize: invalid value " + str4 + " provided for checkOnLaunch");
                }
            } else {
                if (context != null) {
                    bundle3 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                    if (bundle3.containsKey("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH")) {
                        cls2 = cls5;
                        string2 = null;
                    } else {
                        interfaceC8064dM34599b3 = C8010F.m34599b(String.class);
                        cls2 = cls5;
                        if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(String.class))) {
                            string2 = bundle3.getString("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH");
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls2))) {
                            string2 = (String) Boolean.valueOf(bundle3.getBoolean("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls))) {
                            string2 = (String) Integer.valueOf(bundle3.getInt("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH"));
                        } else {
                            string2 = (String) bundle3.get("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH");
                        }
                    }
                    if (string2 == null) {
                    }
                    aVarValueOf = a.valueOf(string2);
                } else {
                    cls2 = cls5;
                }
                string2 = "ALWAYS";
                aVarValueOf = a.valueOf(string2);
            }
        } else {
            try {
                if (context != null) {
                    bundle3 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                    if (bundle3.containsKey("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH")) {
                        cls2 = cls5;
                        string2 = null;
                    } else {
                        interfaceC8064dM34599b3 = C8010F.m34599b(String.class);
                        cls2 = cls5;
                        if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(String.class))) {
                            string2 = bundle3.getString("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH");
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls2))) {
                            string2 = (String) Boolean.valueOf(bundle3.getBoolean("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls))) {
                            string2 = (String) Integer.valueOf(bundle3.getInt("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH"));
                        } else {
                            string2 = (String) bundle3.get("expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH");
                        }
                    }
                    if (string2 == null) {
                    }
                    aVarValueOf = a.valueOf(string2);
                } else {
                    cls2 = cls5;
                }
                aVarValueOf = a.valueOf(string2);
            } catch (IllegalArgumentException unused2) {
                Log.e(f24169v, "Invalid value " + string2 + " for expo.modules.updates.EXPO_UPDATES_CHECK_ON_LAUNCH in AndroidManifest; defaulting to ALWAYS");
                aVarValueOf = a.f24193d;
            }
            string2 = "ALWAYS";
        }
        b bVar2 = f24168u;
        boolean zM27176k = bVar2.m27176k(context, map, z10, c6372e);
        boolean zM27180o = bVar2.m27180o(context, map);
        Map mapM27181p = bVar2.m27181p(context, map, z10, c6372e);
        Map mapM27178m = bVar2.m27178m(context, map);
        if (map != null) {
            if (map.containsKey("codeSigningCertificate")) {
                obj6 = map.get("codeSigningCertificate");
                if (!(obj6 instanceof String)) {
                    Intrinsics.m34619d(obj6);
                    throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj6.getClass().getSimpleName() + " provided for key codeSigningCertificate");
                }
            } else {
                obj6 = null;
            }
            str2 = (String) obj6;
            if (str2 == null) {
            }
            if (map == null) {
                if (map.containsKey("codeSigningMetadata")) {
                    obj5 = map.get("codeSigningMetadata");
                    if (!(obj5 instanceof Map)) {
                        Intrinsics.m34619d(obj5);
                        throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj5.getClass().getSimpleName() + " provided for key codeSigningMetadata");
                    }
                } else {
                    obj5 = null;
                }
                mapM27265d = (Map) obj5;
                if (mapM27265d == null) {
                    if (context != null) {
                        bundle4 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                        if (bundle4.containsKey("expo.modules.updates.CODE_SIGNING_METADATA")) {
                            interfaceC8064dM34599b4 = C8010F.m34599b(String.class);
                            str3 = str2;
                            if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(String.class))) {
                                string4 = bundle4.getString("expo.modules.updates.CODE_SIGNING_METADATA");
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls2))) {
                                string4 = (String) Boolean.valueOf(bundle4.getBoolean("expo.modules.updates.CODE_SIGNING_METADATA"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls))) {
                                string4 = (String) Integer.valueOf(bundle4.getInt("expo.modules.updates.CODE_SIGNING_METADATA"));
                            } else {
                                string4 = (String) bundle4.get("expo.modules.updates.CODE_SIGNING_METADATA");
                            }
                        } else {
                            str3 = str2;
                            string4 = null;
                        }
                        if (string4 == null) {
                        }
                        mapM27265d = C6374g.f24218a.m27265d(string4);
                    } else {
                        str3 = str2;
                    }
                    string4 = "{}";
                    mapM27265d = C6374g.f24218a.m27265d(string4);
                } else {
                    str3 = str2;
                }
            } else {
                if (context != null) {
                    bundle4 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                    if (bundle4.containsKey("expo.modules.updates.CODE_SIGNING_METADATA")) {
                        str3 = str2;
                        string4 = null;
                    } else {
                        interfaceC8064dM34599b4 = C8010F.m34599b(String.class);
                        str3 = str2;
                        if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(String.class))) {
                            string4 = bundle4.getString("expo.modules.updates.CODE_SIGNING_METADATA");
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls2))) {
                            string4 = (String) Boolean.valueOf(bundle4.getBoolean("expo.modules.updates.CODE_SIGNING_METADATA"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls))) {
                            string4 = (String) Integer.valueOf(bundle4.getInt("expo.modules.updates.CODE_SIGNING_METADATA"));
                        } else {
                            string4 = (String) bundle4.get("expo.modules.updates.CODE_SIGNING_METADATA");
                        }
                    }
                    if (string4 == null) {
                    }
                    mapM27265d = C6374g.f24218a.m27265d(string4);
                } else {
                    str3 = str2;
                }
                string4 = "{}";
                mapM27265d = C6374g.f24218a.m27265d(string4);
            }
            cls3 = Boolean.class;
            if (map != null) {
                if (map.containsKey("codeSigningIncludeManifestResponseCertificateChain")) {
                    obj4 = map.get("codeSigningIncludeManifestResponseCertificateChain");
                    if (!(obj4 instanceof Boolean)) {
                        Intrinsics.m34619d(obj4);
                        throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj4.getClass().getSimpleName() + " provided for key codeSigningIncludeManifestResponseCertificateChain");
                    }
                } else {
                    obj4 = null;
                }
                bool5 = (Boolean) obj4;
                if (bool5 != null) {
                    zBooleanValue = bool5.booleanValue();
                    map2 = mapM27265d;
                }
                if (map == null) {
                    if (context != null) {
                        bundle6 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                        if (bundle6.containsKey("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS")) {
                            interfaceC8064dM34599b6 = C8010F.m34599b(cls3);
                            z11 = zBooleanValue;
                            if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(String.class))) {
                                boolValueOf2 = (Boolean) bundle6.getString("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS");
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls2))) {
                                boolValueOf2 = Boolean.valueOf(bundle6.getBoolean("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls))) {
                                boolValueOf2 = (Boolean) Integer.valueOf(bundle6.getInt("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS"));
                            } else {
                                boolValueOf2 = (Boolean) bundle6.get("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS");
                            }
                        } else {
                            z11 = zBooleanValue;
                            boolValueOf2 = null;
                        }
                    } else {
                        z11 = zBooleanValue;
                        boolValueOf2 = null;
                    }
                    if (boolValueOf2 != null) {
                        zBooleanValue2 = boolValueOf2.booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                } else {
                    if (map.containsKey("codeSigningAllowUnsignedManifests")) {
                        obj3 = map.get("codeSigningAllowUnsignedManifests");
                        if (!(obj3 instanceof Boolean)) {
                            Intrinsics.m34619d(obj3);
                            throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj3.getClass().getSimpleName() + " provided for key codeSigningAllowUnsignedManifests");
                        }
                    } else {
                        obj3 = null;
                    }
                    bool4 = (Boolean) obj3;
                    if (bool4 != null) {
                        zBooleanValue2 = bool4.booleanValue();
                        z11 = zBooleanValue;
                    } else {
                        if (context != null) {
                            bundle6 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                            if (bundle6.containsKey("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS")) {
                                z11 = zBooleanValue;
                                boolValueOf2 = null;
                            } else {
                                interfaceC8064dM34599b6 = C8010F.m34599b(cls3);
                                z11 = zBooleanValue;
                                if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(String.class))) {
                                    boolValueOf2 = (Boolean) bundle6.getString("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS");
                                } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls2))) {
                                    boolValueOf2 = Boolean.valueOf(bundle6.getBoolean("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS"));
                                } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls))) {
                                    boolValueOf2 = (Boolean) Integer.valueOf(bundle6.getInt("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS"));
                                } else {
                                    boolValueOf2 = (Boolean) bundle6.get("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS");
                                }
                            }
                        } else {
                            z11 = zBooleanValue;
                            boolValueOf2 = null;
                        }
                        if (boolValueOf2 != null) {
                            zBooleanValue2 = boolValueOf2.booleanValue();
                        } else {
                            zBooleanValue2 = false;
                        }
                    }
                }
                if (map == null) {
                    if (context != null) {
                        bundle7 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                        if (bundle7.containsKey("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE")) {
                            interfaceC8064dM34599b7 = C8010F.m34599b(cls3);
                            z12 = zBooleanValue2;
                            if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(String.class))) {
                                boolValueOf3 = (Boolean) bundle7.getString("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE");
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls2))) {
                                boolValueOf3 = Boolean.valueOf(bundle7.getBoolean("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls))) {
                                boolValueOf3 = (Boolean) Integer.valueOf(bundle7.getInt("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE"));
                            } else {
                                boolValueOf3 = (Boolean) bundle7.get("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE");
                            }
                        } else {
                            z12 = zBooleanValue2;
                            boolValueOf3 = null;
                        }
                    } else {
                        z12 = zBooleanValue2;
                        boolValueOf3 = null;
                    }
                    if (boolValueOf3 != null) {
                        zBooleanValue3 = boolValueOf3.booleanValue();
                    } else {
                        zBooleanValue3 = false;
                    }
                } else {
                    if (map.containsKey("enableExpoUpdatesProtocolCompatibilityMode")) {
                        obj2 = map.get("enableExpoUpdatesProtocolCompatibilityMode");
                        if (!(obj2 instanceof Boolean)) {
                            Intrinsics.m34619d(obj2);
                            throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj2.getClass().getSimpleName() + " provided for key enableExpoUpdatesProtocolCompatibilityMode");
                        }
                    } else {
                        obj2 = null;
                    }
                    bool3 = (Boolean) obj2;
                    if (bool3 != null) {
                        zBooleanValue3 = bool3.booleanValue();
                        z12 = zBooleanValue2;
                    } else {
                        if (context != null) {
                            bundle7 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                            if (bundle7.containsKey("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE")) {
                                z12 = zBooleanValue2;
                                boolValueOf3 = null;
                            } else {
                                interfaceC8064dM34599b7 = C8010F.m34599b(cls3);
                                z12 = zBooleanValue2;
                                if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(String.class))) {
                                    boolValueOf3 = (Boolean) bundle7.getString("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE");
                                } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls2))) {
                                    boolValueOf3 = Boolean.valueOf(bundle7.getBoolean("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE"));
                                } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls))) {
                                    boolValueOf3 = (Boolean) Integer.valueOf(bundle7.getInt("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE"));
                                } else {
                                    boolValueOf3 = (Boolean) bundle7.get("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE");
                                }
                            }
                        } else {
                            z12 = zBooleanValue2;
                            boolValueOf3 = null;
                        }
                        if (boolValueOf3 != null) {
                            zBooleanValue3 = boolValueOf3.booleanValue();
                        } else {
                            zBooleanValue3 = false;
                        }
                    }
                }
                if (map == null) {
                    if (context != null) {
                        bundle8 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                        if (bundle8.containsKey("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT")) {
                            interfaceC8064dM34599b8 = C8010F.m34599b(cls3);
                            if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(String.class))) {
                                boolValueOf4 = (Boolean) bundle8.getString("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT");
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls2))) {
                                boolValueOf4 = Boolean.valueOf(bundle8.getBoolean("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls))) {
                                boolValueOf4 = (Boolean) Integer.valueOf(bundle8.getInt("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT"));
                            } else {
                                boolValueOf4 = (Boolean) bundle8.get("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT");
                            }
                            bool = boolValueOf4;
                        } else {
                            bool = null;
                        }
                    } else {
                        bool = null;
                    }
                    if (bool != null) {
                        zBooleanValue4 = bool.booleanValue();
                        z13 = zBooleanValue4;
                    } else {
                        z13 = true;
                    }
                } else {
                    if (map.containsKey("enableBsdiffPatchSupport")) {
                        obj = map.get("enableBsdiffPatchSupport");
                        if (!(obj instanceof Boolean)) {
                            Intrinsics.m34619d(obj);
                            throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj.getClass().getSimpleName() + " provided for key enableBsdiffPatchSupport");
                        }
                    } else {
                        obj = null;
                    }
                    bool2 = (Boolean) obj;
                    if (bool2 != null) {
                        zBooleanValue4 = bool2.booleanValue();
                    } else {
                        if (context != null) {
                            bundle8 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                            if (bundle8.containsKey("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT")) {
                                bool = null;
                            } else {
                                interfaceC8064dM34599b8 = C8010F.m34599b(cls3);
                                if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(String.class))) {
                                    boolValueOf4 = (Boolean) bundle8.getString("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT");
                                } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls2))) {
                                    boolValueOf4 = Boolean.valueOf(bundle8.getBoolean("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT"));
                                } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls))) {
                                    boolValueOf4 = (Boolean) Integer.valueOf(bundle8.getInt("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT"));
                                } else {
                                    boolValueOf4 = (Boolean) bundle8.get("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT");
                                }
                                bool = boolValueOf4;
                            }
                        } else {
                            bool = null;
                        }
                        if (bool != null) {
                            zBooleanValue4 = bool.booleanValue();
                        } else {
                            z13 = true;
                        }
                    }
                    z13 = zBooleanValue4;
                }
                boolean zM27175j = bVar2.m27175j(context, map);
                if (c6372e != null) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                this(strM5821d, uriM27183r2, uriM27179n, strM27182q, iIntValue, aVarValueOf, zM27176k, zM27180o, mapM27181p, mapM27178m, str3, map2, z11, z12, zBooleanValue3, z13, zM27175j, z14, map);
            }
            cls3 = cls3;
            if (context != null) {
                bundle5 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle5.containsKey("expo.modules.updates.CODE_SIGNING_INCLUDE_MANIFEST_RESPONSE_CERTIFICATE_CHAIN")) {
                    interfaceC8064dM34599b5 = C8010F.m34599b(cls3);
                    map2 = mapM27265d;
                    if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(String.class))) {
                        boolValueOf = (Boolean) bundle5.getString("expo.modules.updates.CODE_SIGNING_INCLUDE_MANIFEST_RESPONSE_CERTIFICATE_CHAIN");
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(cls2))) {
                        boolValueOf = Boolean.valueOf(bundle5.getBoolean("expo.modules.updates.CODE_SIGNING_INCLUDE_MANIFEST_RESPONSE_CERTIFICATE_CHAIN"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(cls))) {
                        boolValueOf = (Boolean) Integer.valueOf(bundle5.getInt("expo.modules.updates.CODE_SIGNING_INCLUDE_MANIFEST_RESPONSE_CERTIFICATE_CHAIN"));
                    } else {
                        boolValueOf = (Boolean) bundle5.get("expo.modules.updates.CODE_SIGNING_INCLUDE_MANIFEST_RESPONSE_CERTIFICATE_CHAIN");
                    }
                } else {
                    map2 = mapM27265d;
                    boolValueOf = null;
                }
            } else {
                map2 = mapM27265d;
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (map == null) {
                if (context != null) {
                    bundle6 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                    if (bundle6.containsKey("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS")) {
                        z11 = zBooleanValue;
                        boolValueOf2 = null;
                    } else {
                        interfaceC8064dM34599b6 = C8010F.m34599b(cls3);
                        z11 = zBooleanValue;
                        if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(String.class))) {
                            boolValueOf2 = (Boolean) bundle6.getString("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS");
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls2))) {
                            boolValueOf2 = Boolean.valueOf(bundle6.getBoolean("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls))) {
                            boolValueOf2 = (Boolean) Integer.valueOf(bundle6.getInt("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS"));
                        } else {
                            boolValueOf2 = (Boolean) bundle6.get("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS");
                        }
                    }
                } else {
                    z11 = zBooleanValue;
                    boolValueOf2 = null;
                }
                if (boolValueOf2 != null) {
                    zBooleanValue2 = boolValueOf2.booleanValue();
                } else {
                    zBooleanValue2 = false;
                }
            } else {
                if (map.containsKey("codeSigningAllowUnsignedManifests")) {
                    obj3 = null;
                } else {
                    obj3 = map.get("codeSigningAllowUnsignedManifests");
                    if (!(obj3 instanceof Boolean)) {
                        Intrinsics.m34619d(obj3);
                        throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj3.getClass().getSimpleName() + " provided for key codeSigningAllowUnsignedManifests");
                    }
                }
                bool4 = (Boolean) obj3;
                if (bool4 != null) {
                    zBooleanValue2 = bool4.booleanValue();
                    z11 = zBooleanValue;
                } else {
                    if (context != null) {
                        bundle6 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                        if (bundle6.containsKey("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS")) {
                            z11 = zBooleanValue;
                            boolValueOf2 = null;
                        } else {
                            interfaceC8064dM34599b6 = C8010F.m34599b(cls3);
                            z11 = zBooleanValue;
                            if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(String.class))) {
                                boolValueOf2 = (Boolean) bundle6.getString("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS");
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls2))) {
                                boolValueOf2 = Boolean.valueOf(bundle6.getBoolean("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls))) {
                                boolValueOf2 = (Boolean) Integer.valueOf(bundle6.getInt("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS"));
                            } else {
                                boolValueOf2 = (Boolean) bundle6.get("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS");
                            }
                        }
                    } else {
                        z11 = zBooleanValue;
                        boolValueOf2 = null;
                    }
                    if (boolValueOf2 != null) {
                        zBooleanValue2 = boolValueOf2.booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                }
            }
            if (map == null) {
                if (context != null) {
                    bundle7 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                    if (bundle7.containsKey("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE")) {
                        z12 = zBooleanValue2;
                        boolValueOf3 = null;
                    } else {
                        interfaceC8064dM34599b7 = C8010F.m34599b(cls3);
                        z12 = zBooleanValue2;
                        if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(String.class))) {
                            boolValueOf3 = (Boolean) bundle7.getString("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE");
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls2))) {
                            boolValueOf3 = Boolean.valueOf(bundle7.getBoolean("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls))) {
                            boolValueOf3 = (Boolean) Integer.valueOf(bundle7.getInt("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE"));
                        } else {
                            boolValueOf3 = (Boolean) bundle7.get("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE");
                        }
                    }
                } else {
                    z12 = zBooleanValue2;
                    boolValueOf3 = null;
                }
                if (boolValueOf3 != null) {
                    zBooleanValue3 = boolValueOf3.booleanValue();
                } else {
                    zBooleanValue3 = false;
                }
            } else {
                if (map.containsKey("enableExpoUpdatesProtocolCompatibilityMode")) {
                    obj2 = null;
                } else {
                    obj2 = map.get("enableExpoUpdatesProtocolCompatibilityMode");
                    if (!(obj2 instanceof Boolean)) {
                        Intrinsics.m34619d(obj2);
                        throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj2.getClass().getSimpleName() + " provided for key enableExpoUpdatesProtocolCompatibilityMode");
                    }
                }
                bool3 = (Boolean) obj2;
                if (bool3 != null) {
                    zBooleanValue3 = bool3.booleanValue();
                    z12 = zBooleanValue2;
                } else {
                    if (context != null) {
                        bundle7 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                        if (bundle7.containsKey("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE")) {
                            z12 = zBooleanValue2;
                            boolValueOf3 = null;
                        } else {
                            interfaceC8064dM34599b7 = C8010F.m34599b(cls3);
                            z12 = zBooleanValue2;
                            if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(String.class))) {
                                boolValueOf3 = (Boolean) bundle7.getString("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE");
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls2))) {
                                boolValueOf3 = Boolean.valueOf(bundle7.getBoolean("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls))) {
                                boolValueOf3 = (Boolean) Integer.valueOf(bundle7.getInt("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE"));
                            } else {
                                boolValueOf3 = (Boolean) bundle7.get("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE");
                            }
                        }
                    } else {
                        z12 = zBooleanValue2;
                        boolValueOf3 = null;
                    }
                    if (boolValueOf3 != null) {
                        zBooleanValue3 = boolValueOf3.booleanValue();
                    } else {
                        zBooleanValue3 = false;
                    }
                }
            }
            if (map == null) {
                if (context != null) {
                    bundle8 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                    if (bundle8.containsKey("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT")) {
                        bool = null;
                    } else {
                        interfaceC8064dM34599b8 = C8010F.m34599b(cls3);
                        if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(String.class))) {
                            boolValueOf4 = (Boolean) bundle8.getString("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT");
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls2))) {
                            boolValueOf4 = Boolean.valueOf(bundle8.getBoolean("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls))) {
                            boolValueOf4 = (Boolean) Integer.valueOf(bundle8.getInt("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT"));
                        } else {
                            boolValueOf4 = (Boolean) bundle8.get("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT");
                        }
                        bool = boolValueOf4;
                    }
                } else {
                    bool = null;
                }
                if (bool != null) {
                    zBooleanValue4 = bool.booleanValue();
                    z13 = zBooleanValue4;
                } else {
                    z13 = true;
                }
            } else {
                if (map.containsKey("enableBsdiffPatchSupport")) {
                    obj = null;
                } else {
                    obj = map.get("enableBsdiffPatchSupport");
                    if (!(obj instanceof Boolean)) {
                        Intrinsics.m34619d(obj);
                        throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj.getClass().getSimpleName() + " provided for key enableBsdiffPatchSupport");
                    }
                }
                bool2 = (Boolean) obj;
                if (bool2 != null) {
                    zBooleanValue4 = bool2.booleanValue();
                } else {
                    if (context != null) {
                        bundle8 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                        if (bundle8.containsKey("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT")) {
                            bool = null;
                        } else {
                            interfaceC8064dM34599b8 = C8010F.m34599b(cls3);
                            if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(String.class))) {
                                boolValueOf4 = (Boolean) bundle8.getString("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT");
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls2))) {
                                boolValueOf4 = Boolean.valueOf(bundle8.getBoolean("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls))) {
                                boolValueOf4 = (Boolean) Integer.valueOf(bundle8.getInt("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT"));
                            } else {
                                boolValueOf4 = (Boolean) bundle8.get("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT");
                            }
                            bool = boolValueOf4;
                        }
                    } else {
                        bool = null;
                    }
                    if (bool != null) {
                        zBooleanValue4 = bool.booleanValue();
                    } else {
                        z13 = true;
                    }
                }
                z13 = zBooleanValue4;
            }
            boolean zM27175j2 = bVar2.m27175j(context, map);
            if (c6372e != null) {
                z14 = true;
            } else {
                z14 = false;
            }
            this(strM5821d, uriM27183r2, uriM27179n, strM27182q, iIntValue, aVarValueOf, zM27176k, zM27180o, mapM27181p, mapM27178m, str3, map2, z11, z12, zBooleanValue3, z13, zM27175j2, z14, map);
        }
        aVarValueOf = aVarValueOf;
        if (context != null) {
            Bundle bundle9 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle9.containsKey("expo.modules.updates.CODE_SIGNING_CERTIFICATE")) {
                InterfaceC8064d interfaceC8064dM34599b9 = C8010F.m34599b(String.class);
                if (Intrinsics.m34617b(interfaceC8064dM34599b9, C8010F.m34599b(String.class))) {
                    string3 = bundle9.getString("expo.modules.updates.CODE_SIGNING_CERTIFICATE");
                } else {
                    string3 = Intrinsics.m34617b(interfaceC8064dM34599b9, C8010F.m34599b(cls2)) ? (String) Boolean.valueOf(bundle9.getBoolean("expo.modules.updates.CODE_SIGNING_CERTIFICATE")) : Intrinsics.m34617b(interfaceC8064dM34599b9, C8010F.m34599b(cls)) ? (String) Integer.valueOf(bundle9.getInt("expo.modules.updates.CODE_SIGNING_CERTIFICATE")) : (String) bundle9.get("expo.modules.updates.CODE_SIGNING_CERTIFICATE");
                }
                str2 = string3;
            } else {
                str2 = null;
            }
        } else {
            str2 = null;
        }
        if (map == null) {
            if (map.containsKey("codeSigningMetadata")) {
                obj5 = null;
            } else {
                obj5 = map.get("codeSigningMetadata");
                if (!(obj5 instanceof Map)) {
                    Intrinsics.m34619d(obj5);
                    throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj5.getClass().getSimpleName() + " provided for key codeSigningMetadata");
                }
            }
            mapM27265d = (Map) obj5;
            if (mapM27265d == null) {
                if (context != null) {
                    bundle4 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                    if (bundle4.containsKey("expo.modules.updates.CODE_SIGNING_METADATA")) {
                        str3 = str2;
                        string4 = null;
                    } else {
                        interfaceC8064dM34599b4 = C8010F.m34599b(String.class);
                        str3 = str2;
                        if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(String.class))) {
                            string4 = bundle4.getString("expo.modules.updates.CODE_SIGNING_METADATA");
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls2))) {
                            string4 = (String) Boolean.valueOf(bundle4.getBoolean("expo.modules.updates.CODE_SIGNING_METADATA"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls))) {
                            string4 = (String) Integer.valueOf(bundle4.getInt("expo.modules.updates.CODE_SIGNING_METADATA"));
                        } else {
                            string4 = (String) bundle4.get("expo.modules.updates.CODE_SIGNING_METADATA");
                        }
                    }
                    if (string4 == null) {
                    }
                    mapM27265d = C6374g.f24218a.m27265d(string4);
                } else {
                    str3 = str2;
                }
                string4 = "{}";
                mapM27265d = C6374g.f24218a.m27265d(string4);
            } else {
                str3 = str2;
            }
        } else {
            if (context != null) {
                bundle4 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle4.containsKey("expo.modules.updates.CODE_SIGNING_METADATA")) {
                    str3 = str2;
                    string4 = null;
                } else {
                    interfaceC8064dM34599b4 = C8010F.m34599b(String.class);
                    str3 = str2;
                    if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(String.class))) {
                        string4 = bundle4.getString("expo.modules.updates.CODE_SIGNING_METADATA");
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls2))) {
                        string4 = (String) Boolean.valueOf(bundle4.getBoolean("expo.modules.updates.CODE_SIGNING_METADATA"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls))) {
                        string4 = (String) Integer.valueOf(bundle4.getInt("expo.modules.updates.CODE_SIGNING_METADATA"));
                    } else {
                        string4 = (String) bundle4.get("expo.modules.updates.CODE_SIGNING_METADATA");
                    }
                }
                if (string4 == null) {
                }
                mapM27265d = C6374g.f24218a.m27265d(string4);
            } else {
                str3 = str2;
            }
            string4 = "{}";
            mapM27265d = C6374g.f24218a.m27265d(string4);
        }
        cls3 = Boolean.class;
        if (map != null) {
            if (map.containsKey("codeSigningIncludeManifestResponseCertificateChain")) {
                obj4 = null;
            } else {
                obj4 = map.get("codeSigningIncludeManifestResponseCertificateChain");
                if (!(obj4 instanceof Boolean)) {
                    Intrinsics.m34619d(obj4);
                    throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj4.getClass().getSimpleName() + " provided for key codeSigningIncludeManifestResponseCertificateChain");
                }
            }
            bool5 = (Boolean) obj4;
            if (bool5 != null) {
                zBooleanValue = bool5.booleanValue();
                map2 = mapM27265d;
            }
            if (map == null) {
                if (context != null) {
                    bundle6 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                    if (bundle6.containsKey("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS")) {
                        z11 = zBooleanValue;
                        boolValueOf2 = null;
                    } else {
                        interfaceC8064dM34599b6 = C8010F.m34599b(cls3);
                        z11 = zBooleanValue;
                        if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(String.class))) {
                            boolValueOf2 = (Boolean) bundle6.getString("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS");
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls2))) {
                            boolValueOf2 = Boolean.valueOf(bundle6.getBoolean("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls))) {
                            boolValueOf2 = (Boolean) Integer.valueOf(bundle6.getInt("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS"));
                        } else {
                            boolValueOf2 = (Boolean) bundle6.get("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS");
                        }
                    }
                } else {
                    z11 = zBooleanValue;
                    boolValueOf2 = null;
                }
                if (boolValueOf2 != null) {
                    zBooleanValue2 = boolValueOf2.booleanValue();
                } else {
                    zBooleanValue2 = false;
                }
            } else {
                if (map.containsKey("codeSigningAllowUnsignedManifests")) {
                    obj3 = null;
                } else {
                    obj3 = map.get("codeSigningAllowUnsignedManifests");
                    if (!(obj3 instanceof Boolean)) {
                        Intrinsics.m34619d(obj3);
                        throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj3.getClass().getSimpleName() + " provided for key codeSigningAllowUnsignedManifests");
                    }
                }
                bool4 = (Boolean) obj3;
                if (bool4 != null) {
                    zBooleanValue2 = bool4.booleanValue();
                    z11 = zBooleanValue;
                } else {
                    if (context != null) {
                        bundle6 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                        if (bundle6.containsKey("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS")) {
                            z11 = zBooleanValue;
                            boolValueOf2 = null;
                        } else {
                            interfaceC8064dM34599b6 = C8010F.m34599b(cls3);
                            z11 = zBooleanValue;
                            if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(String.class))) {
                                boolValueOf2 = (Boolean) bundle6.getString("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS");
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls2))) {
                                boolValueOf2 = Boolean.valueOf(bundle6.getBoolean("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls))) {
                                boolValueOf2 = (Boolean) Integer.valueOf(bundle6.getInt("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS"));
                            } else {
                                boolValueOf2 = (Boolean) bundle6.get("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS");
                            }
                        }
                    } else {
                        z11 = zBooleanValue;
                        boolValueOf2 = null;
                    }
                    if (boolValueOf2 != null) {
                        zBooleanValue2 = boolValueOf2.booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                }
            }
            if (map == null) {
                if (context != null) {
                    bundle7 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                    if (bundle7.containsKey("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE")) {
                        z12 = zBooleanValue2;
                        boolValueOf3 = null;
                    } else {
                        interfaceC8064dM34599b7 = C8010F.m34599b(cls3);
                        z12 = zBooleanValue2;
                        if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(String.class))) {
                            boolValueOf3 = (Boolean) bundle7.getString("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE");
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls2))) {
                            boolValueOf3 = Boolean.valueOf(bundle7.getBoolean("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls))) {
                            boolValueOf3 = (Boolean) Integer.valueOf(bundle7.getInt("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE"));
                        } else {
                            boolValueOf3 = (Boolean) bundle7.get("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE");
                        }
                    }
                } else {
                    z12 = zBooleanValue2;
                    boolValueOf3 = null;
                }
                if (boolValueOf3 != null) {
                    zBooleanValue3 = boolValueOf3.booleanValue();
                } else {
                    zBooleanValue3 = false;
                }
            } else {
                if (map.containsKey("enableExpoUpdatesProtocolCompatibilityMode")) {
                    obj2 = null;
                } else {
                    obj2 = map.get("enableExpoUpdatesProtocolCompatibilityMode");
                    if (!(obj2 instanceof Boolean)) {
                        Intrinsics.m34619d(obj2);
                        throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj2.getClass().getSimpleName() + " provided for key enableExpoUpdatesProtocolCompatibilityMode");
                    }
                }
                bool3 = (Boolean) obj2;
                if (bool3 != null) {
                    zBooleanValue3 = bool3.booleanValue();
                    z12 = zBooleanValue2;
                } else {
                    if (context != null) {
                        bundle7 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                        if (bundle7.containsKey("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE")) {
                            z12 = zBooleanValue2;
                            boolValueOf3 = null;
                        } else {
                            interfaceC8064dM34599b7 = C8010F.m34599b(cls3);
                            z12 = zBooleanValue2;
                            if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(String.class))) {
                                boolValueOf3 = (Boolean) bundle7.getString("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE");
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls2))) {
                                boolValueOf3 = Boolean.valueOf(bundle7.getBoolean("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls))) {
                                boolValueOf3 = (Boolean) Integer.valueOf(bundle7.getInt("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE"));
                            } else {
                                boolValueOf3 = (Boolean) bundle7.get("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE");
                            }
                        }
                    } else {
                        z12 = zBooleanValue2;
                        boolValueOf3 = null;
                    }
                    if (boolValueOf3 != null) {
                        zBooleanValue3 = boolValueOf3.booleanValue();
                    } else {
                        zBooleanValue3 = false;
                    }
                }
            }
            if (map == null) {
                if (context != null) {
                    bundle8 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                    if (bundle8.containsKey("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT")) {
                        bool = null;
                    } else {
                        interfaceC8064dM34599b8 = C8010F.m34599b(cls3);
                        if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(String.class))) {
                            boolValueOf4 = (Boolean) bundle8.getString("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT");
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls2))) {
                            boolValueOf4 = Boolean.valueOf(bundle8.getBoolean("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls))) {
                            boolValueOf4 = (Boolean) Integer.valueOf(bundle8.getInt("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT"));
                        } else {
                            boolValueOf4 = (Boolean) bundle8.get("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT");
                        }
                        bool = boolValueOf4;
                    }
                } else {
                    bool = null;
                }
                if (bool != null) {
                    zBooleanValue4 = bool.booleanValue();
                    z13 = zBooleanValue4;
                } else {
                    z13 = true;
                }
            } else {
                if (map.containsKey("enableBsdiffPatchSupport")) {
                    obj = null;
                } else {
                    obj = map.get("enableBsdiffPatchSupport");
                    if (!(obj instanceof Boolean)) {
                        Intrinsics.m34619d(obj);
                        throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj.getClass().getSimpleName() + " provided for key enableBsdiffPatchSupport");
                    }
                }
                bool2 = (Boolean) obj;
                if (bool2 != null) {
                    zBooleanValue4 = bool2.booleanValue();
                } else {
                    if (context != null) {
                        bundle8 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                        if (bundle8.containsKey("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT")) {
                            bool = null;
                        } else {
                            interfaceC8064dM34599b8 = C8010F.m34599b(cls3);
                            if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(String.class))) {
                                boolValueOf4 = (Boolean) bundle8.getString("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT");
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls2))) {
                                boolValueOf4 = Boolean.valueOf(bundle8.getBoolean("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT"));
                            } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls))) {
                                boolValueOf4 = (Boolean) Integer.valueOf(bundle8.getInt("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT"));
                            } else {
                                boolValueOf4 = (Boolean) bundle8.get("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT");
                            }
                            bool = boolValueOf4;
                        }
                    } else {
                        bool = null;
                    }
                    if (bool != null) {
                        zBooleanValue4 = bool.booleanValue();
                    } else {
                        z13 = true;
                    }
                }
                z13 = zBooleanValue4;
            }
            boolean zM27175j3 = bVar2.m27175j(context, map);
            if (c6372e != null) {
                z14 = true;
            } else {
                z14 = false;
            }
            this(strM5821d, uriM27183r2, uriM27179n, strM27182q, iIntValue, aVarValueOf, zM27176k, zM27180o, mapM27181p, mapM27178m, str3, map2, z11, z12, zBooleanValue3, z13, zM27175j3, z14, map);
        }
        cls3 = cls3;
        if (context != null) {
            bundle5 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle5.containsKey("expo.modules.updates.CODE_SIGNING_INCLUDE_MANIFEST_RESPONSE_CERTIFICATE_CHAIN")) {
                map2 = mapM27265d;
                boolValueOf = null;
            } else {
                interfaceC8064dM34599b5 = C8010F.m34599b(cls3);
                map2 = mapM27265d;
                if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(String.class))) {
                    boolValueOf = (Boolean) bundle5.getString("expo.modules.updates.CODE_SIGNING_INCLUDE_MANIFEST_RESPONSE_CERTIFICATE_CHAIN");
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(cls2))) {
                    boolValueOf = Boolean.valueOf(bundle5.getBoolean("expo.modules.updates.CODE_SIGNING_INCLUDE_MANIFEST_RESPONSE_CERTIFICATE_CHAIN"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(cls))) {
                    boolValueOf = (Boolean) Integer.valueOf(bundle5.getInt("expo.modules.updates.CODE_SIGNING_INCLUDE_MANIFEST_RESPONSE_CERTIFICATE_CHAIN"));
                } else {
                    boolValueOf = (Boolean) bundle5.get("expo.modules.updates.CODE_SIGNING_INCLUDE_MANIFEST_RESPONSE_CERTIFICATE_CHAIN");
                }
            }
        } else {
            map2 = mapM27265d;
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (map == null) {
            if (context != null) {
                bundle6 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle6.containsKey("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS")) {
                    z11 = zBooleanValue;
                    boolValueOf2 = null;
                } else {
                    interfaceC8064dM34599b6 = C8010F.m34599b(cls3);
                    z11 = zBooleanValue;
                    if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(String.class))) {
                        boolValueOf2 = (Boolean) bundle6.getString("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS");
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls2))) {
                        boolValueOf2 = Boolean.valueOf(bundle6.getBoolean("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls))) {
                        boolValueOf2 = (Boolean) Integer.valueOf(bundle6.getInt("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS"));
                    } else {
                        boolValueOf2 = (Boolean) bundle6.get("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS");
                    }
                }
            } else {
                z11 = zBooleanValue;
                boolValueOf2 = null;
            }
            if (boolValueOf2 != null) {
                zBooleanValue2 = boolValueOf2.booleanValue();
            } else {
                zBooleanValue2 = false;
            }
        } else {
            if (map.containsKey("codeSigningAllowUnsignedManifests")) {
                obj3 = null;
            } else {
                obj3 = map.get("codeSigningAllowUnsignedManifests");
                if (!(obj3 instanceof Boolean)) {
                    Intrinsics.m34619d(obj3);
                    throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj3.getClass().getSimpleName() + " provided for key codeSigningAllowUnsignedManifests");
                }
            }
            bool4 = (Boolean) obj3;
            if (bool4 != null) {
                zBooleanValue2 = bool4.booleanValue();
                z11 = zBooleanValue;
            } else {
                if (context != null) {
                    bundle6 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                    if (bundle6.containsKey("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS")) {
                        z11 = zBooleanValue;
                        boolValueOf2 = null;
                    } else {
                        interfaceC8064dM34599b6 = C8010F.m34599b(cls3);
                        z11 = zBooleanValue;
                        if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(String.class))) {
                            boolValueOf2 = (Boolean) bundle6.getString("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS");
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls2))) {
                            boolValueOf2 = Boolean.valueOf(bundle6.getBoolean("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls))) {
                            boolValueOf2 = (Boolean) Integer.valueOf(bundle6.getInt("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS"));
                        } else {
                            boolValueOf2 = (Boolean) bundle6.get("expo.modules.updates.CODE_SIGNING_ALLOW_UNSIGNED_MANIFESTS");
                        }
                    }
                } else {
                    z11 = zBooleanValue;
                    boolValueOf2 = null;
                }
                if (boolValueOf2 != null) {
                    zBooleanValue2 = boolValueOf2.booleanValue();
                } else {
                    zBooleanValue2 = false;
                }
            }
        }
        if (map == null) {
            if (context != null) {
                bundle7 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle7.containsKey("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE")) {
                    z12 = zBooleanValue2;
                    boolValueOf3 = null;
                } else {
                    interfaceC8064dM34599b7 = C8010F.m34599b(cls3);
                    z12 = zBooleanValue2;
                    if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(String.class))) {
                        boolValueOf3 = (Boolean) bundle7.getString("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE");
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls2))) {
                        boolValueOf3 = Boolean.valueOf(bundle7.getBoolean("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls))) {
                        boolValueOf3 = (Boolean) Integer.valueOf(bundle7.getInt("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE"));
                    } else {
                        boolValueOf3 = (Boolean) bundle7.get("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE");
                    }
                }
            } else {
                z12 = zBooleanValue2;
                boolValueOf3 = null;
            }
            if (boolValueOf3 != null) {
                zBooleanValue3 = boolValueOf3.booleanValue();
            } else {
                zBooleanValue3 = false;
            }
        } else {
            if (map.containsKey("enableExpoUpdatesProtocolCompatibilityMode")) {
                obj2 = null;
            } else {
                obj2 = map.get("enableExpoUpdatesProtocolCompatibilityMode");
                if (!(obj2 instanceof Boolean)) {
                    Intrinsics.m34619d(obj2);
                    throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj2.getClass().getSimpleName() + " provided for key enableExpoUpdatesProtocolCompatibilityMode");
                }
            }
            bool3 = (Boolean) obj2;
            if (bool3 != null) {
                zBooleanValue3 = bool3.booleanValue();
                z12 = zBooleanValue2;
            } else {
                if (context != null) {
                    bundle7 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                    if (bundle7.containsKey("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE")) {
                        z12 = zBooleanValue2;
                        boolValueOf3 = null;
                    } else {
                        interfaceC8064dM34599b7 = C8010F.m34599b(cls3);
                        z12 = zBooleanValue2;
                        if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(String.class))) {
                            boolValueOf3 = (Boolean) bundle7.getString("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE");
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls2))) {
                            boolValueOf3 = Boolean.valueOf(bundle7.getBoolean("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls))) {
                            boolValueOf3 = (Boolean) Integer.valueOf(bundle7.getInt("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE"));
                        } else {
                            boolValueOf3 = (Boolean) bundle7.get("expo.modules.updates.ENABLE_EXPO_UPDATES_PROTOCOL_V0_COMPATIBILITY_MODE");
                        }
                    }
                } else {
                    z12 = zBooleanValue2;
                    boolValueOf3 = null;
                }
                if (boolValueOf3 != null) {
                    zBooleanValue3 = boolValueOf3.booleanValue();
                } else {
                    zBooleanValue3 = false;
                }
            }
        }
        if (map == null) {
            if (context != null) {
                bundle8 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle8.containsKey("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT")) {
                    bool = null;
                } else {
                    interfaceC8064dM34599b8 = C8010F.m34599b(cls3);
                    if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(String.class))) {
                        boolValueOf4 = (Boolean) bundle8.getString("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT");
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls2))) {
                        boolValueOf4 = Boolean.valueOf(bundle8.getBoolean("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls))) {
                        boolValueOf4 = (Boolean) Integer.valueOf(bundle8.getInt("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT"));
                    } else {
                        boolValueOf4 = (Boolean) bundle8.get("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT");
                    }
                    bool = boolValueOf4;
                }
            } else {
                bool = null;
            }
            if (bool != null) {
                zBooleanValue4 = bool.booleanValue();
                z13 = zBooleanValue4;
            } else {
                z13 = true;
            }
        } else {
            if (map.containsKey("enableBsdiffPatchSupport")) {
                obj = null;
            } else {
                obj = map.get("enableBsdiffPatchSupport");
                if (!(obj instanceof Boolean)) {
                    Intrinsics.m34619d(obj);
                    throw new AssertionError("UpdatesConfiguration failed to initialize: bad value of type " + obj.getClass().getSimpleName() + " provided for key enableBsdiffPatchSupport");
                }
            }
            bool2 = (Boolean) obj;
            if (bool2 != null) {
                zBooleanValue4 = bool2.booleanValue();
            } else {
                if (context != null) {
                    bundle8 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                    if (bundle8.containsKey("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT")) {
                        bool = null;
                    } else {
                        interfaceC8064dM34599b8 = C8010F.m34599b(cls3);
                        if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(String.class))) {
                            boolValueOf4 = (Boolean) bundle8.getString("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT");
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls2))) {
                            boolValueOf4 = Boolean.valueOf(bundle8.getBoolean("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls))) {
                            boolValueOf4 = (Boolean) Integer.valueOf(bundle8.getInt("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT"));
                        } else {
                            boolValueOf4 = (Boolean) bundle8.get("expo.modules.updates.ENABLE_BSDIFF_PATCH_SUPPORT");
                        }
                        bool = boolValueOf4;
                    }
                } else {
                    bool = null;
                }
                if (bool != null) {
                    zBooleanValue4 = bool.booleanValue();
                } else {
                    z13 = true;
                }
            }
            z13 = zBooleanValue4;
        }
        boolean zM27175j4 = bVar2.m27175j(context, map);
        if (c6372e != null) {
            z14 = true;
        } else {
            z14 = false;
        }
        this(strM5821d, uriM27183r2, uriM27179n, strM27182q, iIntValue, aVarValueOf, zM27176k, zM27180o, mapM27181p, mapM27178m, str3, map2, z11, z12, zBooleanValue3, z13, zM27175j4, z14, map);
    }
}
