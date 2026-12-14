package io.sentry.react;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.util.Base64;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import androidx.fragment.app.AbstractActivityC3701j;
import androidx.fragment.app.AbstractC3714w;
import com.facebook.hermes.instrumentation.HermesSamplingProfiler;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.common.JavascriptException;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.messaging.Constants;
import io.sentry.AbstractC7431g2;
import io.sentry.C6950H;
import io.sentry.C6997Q1;
import io.sentry.C7023V2;
import io.sentry.C7043Z2;
import io.sentry.C7410e;
import io.sentry.C7725w3;
import io.sentry.C7735y3;
import io.sentry.EnumC7006S1;
import io.sentry.EnumC7422f3;
import io.sentry.EnumC7632t1;
import io.sentry.ILogger;
import io.sentry.InterfaceC6947G1;
import io.sentry.InterfaceC7035Y;
import io.sentry.InterfaceC7405d0;
import io.sentry.InterfaceC7527p0;
import io.sentry.InterfaceC7529p2;
import io.sentry.UncaughtExceptionHandlerIntegration;
import io.sentry.android.core.AbstractC7066E0;
import io.sentry.android.core.AbstractC7096S0;
import io.sentry.android.core.AnrIntegration;
import io.sentry.android.core.C7082M;
import io.sentry.android.core.C7102T0;
import io.sentry.android.core.C7133e0;
import io.sentry.android.core.C7207l0;
import io.sentry.android.core.C7245z;
import io.sentry.android.core.NdkIntegration;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.ViewHierarchyEventProcessor;
import io.sentry.android.core.internal.debugmeta.C7142a;
import io.sentry.android.core.internal.util.AbstractC7199x;
import io.sentry.android.core.internal.util.C7175E;
import io.sentry.android.core.performance.C7223h;
import io.sentry.protocol.C7545I;
import io.sentry.protocol.C7546J;
import io.sentry.protocol.C7556i;
import io.sentry.protocol.C7568r;
import io.sentry.protocol.C7574x;
import io.sentry.protocol.C7575y;
import io.sentry.react.replay.C7606a;
import io.sentry.react.replay.C7607b;
import io.sentry.react.replay.C7608c;
import io.sentry.util.AbstractC7681d;
import io.sentry.util.AbstractC7686i;
import io.sentry.util.AbstractC7693o;
import io.sentry.util.C7699s;
import io.sentry.vendor.AbstractC7715a;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: io.sentry.react.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7601n {

    /* JADX INFO: renamed from: o */
    private static final ILogger f29641o;

    /* JADX INFO: renamed from: p */
    private static final C7133e0 f29642p;

    /* JADX INFO: renamed from: q */
    private static final Charset f29643q;

    /* JADX INFO: renamed from: r */
    static long f29644r;

    /* JADX INFO: renamed from: a */
    private final ReactApplicationContext f29645a;

    /* JADX INFO: renamed from: b */
    private final PackageInfo f29646b;

    /* JADX INFO: renamed from: d */
    private boolean f29648d;

    /* JADX INFO: renamed from: c */
    private FrameMetricsAggregator f29647c = null;

    /* JADX INFO: renamed from: e */
    private int f29649e = 101;

    /* JADX INFO: renamed from: f */
    private C7082M f29650f = null;

    /* JADX INFO: renamed from: g */
    private boolean f29651g = false;

    /* JADX INFO: renamed from: h */
    private String f29652h = null;

    /* JADX INFO: renamed from: i */
    private String f29653i = null;

    /* JADX INFO: renamed from: j */
    private InterfaceC7405d0 f29654j = null;

    /* JADX INFO: renamed from: l */
    private long f29656l = 5242880;

    /* JADX INFO: renamed from: k */
    private final Runnable f29655k = m33043x();

    /* JADX INFO: renamed from: m */
    private final InterfaceC7529p2 f29657m = new C7102T0();

    /* JADX INFO: renamed from: n */
    private final C7699s f29658n = new C7699s();

    static {
        C7245z c7245z = new C7245z(NativeRNSentrySpec.NAME);
        f29641o = c7245z;
        f29642p = new C7133e0(c7245z);
        f29643q = Charset.forName("UTF-8");
        f29644r = -1L;
    }

    public C7601n(ReactApplicationContext reactApplicationContext) {
        this.f29646b = m33010S(reactApplicationContext);
        this.f29645a = reactApplicationContext;
    }

    /* JADX INFO: renamed from: O */
    private Activity m33009O() {
        return this.f29645a.getCurrentActivity();
    }

    /* JADX INFO: renamed from: S */
    private static PackageInfo m33010S(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            f29641o.mo30530c(EnumC7422f3.WARNING, "Error getting package info.", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: T */
    private String m33011T() {
        if (this.f29653i == null) {
            this.f29653i = new File(m33013V().getCacheDir(), "sentry/react").getAbsolutePath();
        }
        File file = new File(this.f29653i, "profiling_trace");
        file.mkdirs();
        return file.getAbsolutePath();
    }

    /* JADX INFO: renamed from: U */
    private String m33012U() {
        if (this.f29651g) {
            return this.f29652h;
        }
        this.f29651g = true;
        List listMo31161a = new C7142a(m33013V(), f29641o).mo31161a();
        if (listMo31161a == null) {
            return null;
        }
        Iterator it = listMo31161a.iterator();
        while (it.hasNext()) {
            String strM33379m = AbstractC7681d.m33379m((Properties) it.next());
            this.f29652h = strM33379m;
            if (strM33379m != null) {
                f29641o.mo30530c(EnumC7422f3.INFO, "Proguard uuid found: " + this.f29652h, new Object[0]);
                return this.f29652h;
            }
        }
        f29641o.mo30530c(EnumC7422f3.WARNING, "No proguard uuid found in debug meta properties file!", new Object[0]);
        return null;
    }

    /* JADX INFO: renamed from: V */
    private ReactApplicationContext m33013V() {
        return this.f29645a;
    }

    /* JADX INFO: renamed from: W */
    private C7735y3 m33014W(ReadableMap readableMap) {
        ReadableMap map;
        C7735y3 c7735y3 = new C7735y3(false, new C7568r("sentry.javascript.react-native", "7.11.0"));
        if (readableMap.hasKey("replaysSessionSampleRate") || readableMap.hasKey("replaysOnErrorSampleRate")) {
            c7735y3.m33678N(readableMap.hasKey("replaysSessionSampleRate") ? Double.valueOf(readableMap.getDouble("replaysSessionSampleRate")) : null);
            c7735y3.m33674J(readableMap.hasKey("replaysOnErrorSampleRate") ? Double.valueOf(readableMap.getDouble("replaysOnErrorSampleRate")) : null);
            if (readableMap.hasKey("replaysSessionQuality")) {
                c7735y3.m33675K(m33034j0(readableMap.getString("replaysSessionQuality")));
            }
            if (readableMap.hasKey("mobileReplayOptions") && (map = readableMap.getMap("mobileReplayOptions")) != null) {
                c7735y3.m33667C(!map.hasKey("maskAllText") || map.getBoolean("maskAllText"));
                c7735y3.m33666B(!map.hasKey("maskAllImages") || map.getBoolean("maskAllImages"));
                if (!map.hasKey("maskAllVectors") || map.getBoolean("maskAllVectors")) {
                    c7735y3.m33680a("com.horcrux.svg.SvgView");
                }
                if (map.hasKey("screenshotStrategy")) {
                    c7735y3.m33676L(m33036k0(map.getString("screenshotStrategy")));
                }
                c7735y3.m33668D(C7607b.class.getName());
                c7735y3.m33679O(C7608c.class.getName());
                return c7735y3;
            }
        }
        return c7735y3;
    }

    /* JADX INFO: renamed from: Y */
    public static String m33015Y(String str) {
        if (str == null) {
            return null;
        }
        try {
            URI uri = new URI(str);
            return uri.getScheme() + "://" + uri.getHost();
        } catch (URISyntaxException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m33016Z() {
        AbstractC3714w supportFragmentManager;
        C7609s c7609s = new C7609s(f29642p, this.f29655k, f29641o);
        AbstractActivityC3701j abstractActivityC3701j = (AbstractActivityC3701j) m33009O();
        if (abstractActivityC3701j == null || (supportFragmentManager = abstractActivityC3701j.getSupportFragmentManager()) == null) {
            return;
        }
        supportFragmentManager.m16090c1(c7609s, true);
    }

    /* JADX INFO: renamed from: a0 */
    private void m33018a0() {
        AbstractC3714w supportFragmentManager;
        C7606a c7606a = new C7606a(f29641o);
        Activity activityM33009O = m33009O();
        if ((activityM33009O instanceof AbstractActivityC3701j) && (supportFragmentManager = ((AbstractActivityC3701j) activityM33009O).getSupportFragmentManager()) != null) {
            supportFragmentManager.m16090c1(c7606a, true);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ C7410e m33021d(String str, String str2, C7410e c7410e, C6950H c6950h) {
        Object objM32107m = c7410e.m32107m(ImagesContract.URL);
        String str3 = objM32107m instanceof String ? (String) objM32107m : "";
        if ("http".equals(c7410e.m32113s())) {
            if (str != null && str3.startsWith(str)) {
                return null;
            }
            if (str2 != null && str3.startsWith(str2)) {
                return null;
            }
        }
        return c7410e;
    }

    /* JADX INFO: renamed from: d0 */
    private void m33022d0() {
        if (this.f29654j == null) {
            this.f29654j = new C7043Z2();
        }
        String strM33011T = m33011T();
        int micros = ((int) TimeUnit.SECONDS.toMicros(1L)) / this.f29649e;
        ReactApplicationContext reactApplicationContext = this.f29645a;
        ILogger iLogger = f29641o;
        this.f29650f = new C7082M(strM33011T, micros, new C7175E(reactApplicationContext, iLogger, f29642p), this.f29654j, iLogger);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m33023e(ReadableMap readableMap, ReadableMap readableMap2, InterfaceC7035Y interfaceC7035Y) {
        ReadableMap map;
        if (readableMap == null && readableMap2 == null) {
            interfaceC7035Y.mo30412k(null);
            return;
        }
        C7545I c7545i = new C7545I();
        if (readableMap != null) {
            if (readableMap.hasKey(Scopes.EMAIL)) {
                c7545i.m32651m(readableMap.getString(Scopes.EMAIL));
            }
            if (readableMap.hasKey("id")) {
                c7545i.m32653o(readableMap.getString("id"));
            }
            if (readableMap.hasKey("username")) {
                c7545i.m32656r(readableMap.getString("username"));
            }
            if (readableMap.hasKey("ip_address")) {
                c7545i.m32654p(readableMap.getString("ip_address"));
            }
            if (readableMap.hasKey("geo") && (map = readableMap.getMap("geo")) != null) {
                C7556i c7556i = new C7556i();
                if (map.hasKey("city")) {
                    c7556i.m32812d(map.getString("city"));
                }
                if (map.hasKey("country_code")) {
                    c7556i.m32813e(map.getString("country_code"));
                }
                if (map.hasKey("region")) {
                    c7556i.m32814f(map.getString("region"));
                }
                c7545i.m32652n(c7556i);
            }
        }
        if (readableMap2 != null) {
            HashMap map2 = new HashMap();
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap2.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                String string = readableMap2.getString(strNextKey);
                if (string != null) {
                    map2.put(strNextKey, string);
                }
            }
            c7545i.m32650l(map2);
        }
        interfaceC7035Y.mo30412k(c7545i);
    }

    /* JADX INFO: renamed from: e0 */
    private boolean m33024e0() {
        return this.f29648d && this.f29647c != null;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m33025f(ReadableMap readableMap, String str, InterfaceC7035Y interfaceC7035Y) {
        if (readableMap == null) {
            interfaceC7035Y.mo30421t(str);
        } else {
            interfaceC7035Y.mo30387I(str, readableMap.toHashMap());
        }
    }

    /* JADX INFO: renamed from: f0 */
    private boolean m33026f0(C7735y3 c7735y3) {
        return (c7735y3.m33695q() == null && c7735y3.m33690l() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public /* synthetic */ void m33028g0() {
        AbstractC7614w.m33110f(Double.valueOf(this.f29657m.now().mo31898f() / 1.0E9d));
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m33029h(byte[][] bArr, Activity activity, CountDownLatch countDownLatch) {
        bArr[0] = AbstractC7199x.m31339f(activity, f29641o, f29642p);
        countDownLatch.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public /* synthetic */ C7023V2 m33030h0(SentryAndroidOptions sentryAndroidOptions, C7023V2 c7023v2, C6950H c6950h) {
        m33041t0(c7023v2);
        m33038n(c7023v2, sentryAndroidOptions.getSdkVersion());
        return c7023v2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public /* synthetic */ void m33032i0(ReadableMap readableMap, SentryAndroidOptions sentryAndroidOptions) {
        m33063X(sentryAndroidOptions, readableMap, f29641o);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m33033j(ReadableMap readableMap, InterfaceC7035Y interfaceC7035Y) {
        interfaceC7035Y.mo30405c(AbstractC7588a.m33003a(readableMap));
        String strM33004b = AbstractC7588a.m33004b(readableMap);
        if (strM33004b != null) {
            interfaceC7035Y.mo30379A(strM33004b);
        }
    }

    /* JADX INFO: renamed from: j0 */
    private C7735y3.a m33034j0(String str) {
        if (str == null) {
            return C7735y3.a.MEDIUM;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (lowerCase) {
            case "medium":
                return C7735y3.a.MEDIUM;
            case "low":
                return C7735y3.a.LOW;
            case "high":
                return C7735y3.a.HIGH;
            default:
                return C7735y3.a.MEDIUM;
        }
    }

    /* JADX INFO: renamed from: k0 */
    private EnumC7006S1 m33036k0(String str) {
        if (str == null) {
            return EnumC7006S1.PIXEL_COPY;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return !lowerCase.equals("canvas") ? EnumC7006S1.PIXEL_COPY : EnumC7006S1.CANVAS;
    }

    /* JADX INFO: renamed from: m0 */
    private String m33037m0(File file) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        try {
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    String string = sb2.toString();
                    bufferedReader.close();
                    return string;
                }
                sb2.append(line);
                sb2.append('\n');
            }
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: n */
    private void m33038n(C7023V2 c7023v2, C7568r c7568r) {
        C7568r c7568rM32358L = c7023v2.m32358L();
        if (c7568rM32358L == null || !"sentry.javascript.react-native".equals(c7568rM32358L.m32922f()) || c7568r == null) {
            return;
        }
        Set<C7575y> setM32923g = c7568r.m32923g();
        if (setM32923g != null) {
            for (C7575y c7575y : setM32923g) {
                c7568rM32358L.m32920d(c7575y.m32953a(), c7575y.m32954b());
            }
        }
        Set setM32921e = c7568r.m32921e();
        if (setM32921e != null) {
            Iterator it = setM32921e.iterator();
            while (it.hasNext()) {
                c7568rM32358L.m32919c((String) it.next());
            }
        }
        c7023v2.m32374b0(c7568rM32358L);
    }

    /* JADX INFO: renamed from: r */
    private boolean m33039r() {
        return true;
    }

    /* JADX INFO: renamed from: s0 */
    private void m33040s0(C7023V2 c7023v2, String str) {
        c7023v2.m32376d0("event.origin", "android");
        c7023v2.m32376d0("event.environment", str);
    }

    /* JADX INFO: renamed from: t0 */
    private void m33041t0(C7023V2 c7023v2) {
        C7568r c7568rM32358L = c7023v2.m32358L();
        if (c7568rM32358L != null) {
            String strM32922f = c7568rM32358L.m32922f();
            strM32922f.getClass();
            if (strM32922f.equals("sentry.java.android.react-native")) {
                m33040s0(c7023v2, "java");
            } else if (strM32922f.equals("sentry.native.android.react-native")) {
                m33040s0(c7023v2, "native");
            }
        }
    }

    /* JADX INFO: renamed from: u */
    private void m33042u(SentryAndroidOptions sentryAndroidOptions, ReadableMap readableMap) {
        ReadableMap map;
        ReadableMap map2;
        if (readableMap.hasKey("_experiments") && (map = readableMap.getMap("_experiments")) != null && map.hasKey("androidProfilingOptions") && (map2 = map.getMap("androidProfilingOptions")) != null) {
            if (map2.hasKey("profileSessionSampleRate")) {
                double d10 = map2.getDouble("profileSessionSampleRate");
                sentryAndroidOptions.setProfileSessionSampleRate(Double.valueOf(d10));
                f29641o.mo30530c(EnumC7422f3.INFO, String.format("Android UI Profiling profileSessionSampleRate set to: %.2f", Double.valueOf(d10)), new Object[0]);
            }
            if (map2.hasKey("lifecycle")) {
                String string = map2.getString("lifecycle");
                if ("manual".equalsIgnoreCase(string)) {
                    sentryAndroidOptions.setProfileLifecycle(EnumC7632t1.MANUAL);
                    f29641o.mo30530c(EnumC7422f3.INFO, "Android UI Profile Lifecycle set to MANUAL", new Object[0]);
                } else if ("trace".equalsIgnoreCase(string)) {
                    sentryAndroidOptions.setProfileLifecycle(EnumC7632t1.TRACE);
                    f29641o.mo30530c(EnumC7422f3.INFO, "Android UI Profile Lifecycle set to TRACE", new Object[0]);
                }
            }
            if (map2.hasKey("startOnAppStart")) {
                boolean z10 = map2.getBoolean("startOnAppStart");
                sentryAndroidOptions.setStartProfilerOnAppStart(z10);
                f29641o.mo30530c(EnumC7422f3.INFO, String.format("Android UI Profiling startOnAppStart set to %b", Boolean.valueOf(z10)), new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    private Runnable m33043x() {
        return new Runnable() { // from class: io.sentry.react.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f29635a.m33028g0();
            }
        };
    }

    /* JADX INFO: renamed from: z0 */
    private static byte[] m33044z0(final Activity activity) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final byte[][] bArr = {new byte[0]};
        Runnable runnable = new Runnable() { // from class: io.sentry.react.i
            @Override // java.lang.Runnable
            public final void run() {
                C7601n.m33029h(bArr, activity, countDownLatch);
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            runnable.run();
        } else {
            UiThreadUtil.runOnUiThread(runnable);
        }
        try {
            countDownLatch.await(2L, TimeUnit.SECONDS);
            return bArr[0];
        } catch (InterruptedException unused) {
            f29641o.mo30530c(EnumC7422f3.ERROR, "Screenshot process was interrupted.", new Object[0]);
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: A */
    public void m33045A(ReadableArray readableArray, Promise promise) {
        byte[] bArr = new byte[readableArray.size()];
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            bArr[i10] = (byte) readableArray.getInt(i10);
        }
        promise.resolve(Base64.encodeToString(bArr, 0));
    }

    /* JADX INFO: renamed from: A0 */
    protected void m33046A0(SentryAndroidOptions sentryAndroidOptions, ReadableMap readableMap) {
        ReadableArray array = readableMap.hasKey("ignoreErrorsRegex") ? readableMap.getArray("ignoreErrorsRegex") : null;
        ReadableArray array2 = readableMap.hasKey("ignoreErrorsStr") ? readableMap.getArray("ignoreErrorsStr") : null;
        if (array == null && array2 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList((array != null ? array.size() : 0) + (array2 != null ? array2.size() : 0));
        if (array != null) {
            for (int i10 = 0; i10 < array.size(); i10++) {
                arrayList.add(array.getString(i10));
            }
        }
        if (array2 != null) {
            for (int i11 = 0; i11 < array2.size(); i11++) {
                arrayList.add(C7725w3.DEFAULT_PROPAGATION_TARGETS + Pattern.quote(array2.getString(i11)) + C7725w3.DEFAULT_PROPAGATION_TARGETS);
            }
        }
        sentryAndroidOptions.setIgnoredErrors(arrayList);
    }

    /* JADX INFO: renamed from: B */
    public void m33047B(Promise promise) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(m33013V().getResources().getAssets().open("modules.json"));
            try {
                byte[] bArr = new byte[bufferedInputStream.available()];
                bufferedInputStream.read(bArr);
                bufferedInputStream.close();
                promise.resolve(new String(bArr, f29643q));
                bufferedInputStream.close();
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException unused) {
            promise.resolve(null);
        } catch (Throwable unused2) {
            f29641o.mo30530c(EnumC7422f3.WARNING, "Fetching JS Modules failed.", new Object[0]);
            promise.resolve(null);
        }
    }

    /* JADX INFO: renamed from: C */
    public void m33048C(Promise promise) {
        m33049D(promise, C7223h.m31405q(), AbstractC7066E0.m30937i(), f29641o);
    }

    /* JADX INFO: renamed from: D */
    protected void m33049D(Promise promise, C7223h c7223h, Map map, ILogger iLogger) {
        if (!c7223h.m31418s()) {
            iLogger.mo30530c(EnumC7422f3.WARNING, "Invalid app start data: app not launched in foreground.", new Object[0]);
            promise.resolve(null);
            return;
        }
        WritableMap writableMap = (WritableMap) AbstractC7589b.m33007c(map);
        long jM31433j = c7223h.m31412l().m31433j();
        long j10 = f29644r;
        boolean z10 = j10 > 0 && j10 == jM31433j;
        writableMap.putBoolean("has_fetched", z10);
        if (f29644r < 0) {
            iLogger.mo30530c(EnumC7422f3.DEBUG, "App Start data reported to the RN layer for the first time.", new Object[0]);
        } else if (z10) {
            iLogger.mo30530c(EnumC7422f3.DEBUG, "App Start data already fetched from native before.", new Object[0]);
        } else {
            iLogger.mo30530c(EnumC7422f3.DEBUG, "App Start data updated, reporting to the RN layer again.", new Object[0]);
        }
        f29644r = jM31433j;
        c7223h.m31419t();
        promise.resolve(writableMap);
    }

    /* JADX INFO: renamed from: E */
    public void m33050E(Promise promise) {
        m33051F(promise, C6997Q1.m30636z().mo30559j(), m33013V().getApplicationContext(), AbstractC7066E0.m30938j());
    }

    /* JADX INFO: renamed from: F */
    protected void m33051F(Promise promise, C7725w3 c7725w3, Context context, InterfaceC7035Y interfaceC7035Y) {
        if (!(c7725w3 instanceof SentryAndroidOptions)) {
            promise.resolve(null);
            return;
        }
        if (context == null) {
            promise.resolve(null);
            return;
        }
        if (interfaceC7035Y != null) {
            Iterator it = interfaceC7035Y.mo30423v().iterator();
            while (it.hasNext()) {
                if ("react-native".equals(((C7410e) it.next()).m32111q())) {
                    it.remove();
                }
            }
        }
        promise.resolve(AbstractC7589b.m33007c(AbstractC7066E0.m30939k(context, (SentryAndroidOptions) c7725w3, interfaceC7035Y)));
    }

    /* JADX INFO: renamed from: G */
    public void m33052G(Promise promise) {
        int i10;
        int i11;
        int i12;
        SparseIntArray sparseIntArray;
        if (!m33024e0()) {
            promise.resolve(null);
            return;
        }
        try {
            SparseIntArray[] sparseIntArrayArrM14439b = this.f29647c.m14439b();
            if (sparseIntArrayArrM14439b == null || (sparseIntArray = sparseIntArrayArrM14439b[0]) == null) {
                i10 = 0;
                i11 = 0;
                i12 = 0;
            } else {
                i10 = 0;
                i11 = 0;
                i12 = 0;
                for (int i13 = 0; i13 < sparseIntArray.size(); i13++) {
                    int iKeyAt = sparseIntArray.keyAt(i13);
                    int iValueAt = sparseIntArray.valueAt(i13);
                    i10 += iValueAt;
                    if (iKeyAt > 700) {
                        i12 += iValueAt;
                    } else if (iKeyAt > 16) {
                        i11 += iValueAt;
                    }
                }
            }
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("totalFrames", i10);
            writableMapCreateMap.putInt("slowFrames", i11);
            writableMapCreateMap.putInt("frozenFrames", i12);
            promise.resolve(writableMapCreateMap);
        } catch (Throwable unused) {
            f29641o.mo30530c(EnumC7422f3.WARNING, "Error fetching native frames.", new Object[0]);
            promise.resolve(null);
        }
    }

    /* JADX INFO: renamed from: H */
    public void m33053H(Promise promise) {
        m33054I(promise, C6997Q1.m30636z().mo30559j(), m33013V().getApplicationContext(), AbstractC7066E0.m30938j());
    }

    /* JADX INFO: renamed from: I */
    protected void m33054I(Promise promise, C7725w3 c7725w3, Context context, InterfaceC7035Y interfaceC7035Y) {
        if (!(c7725w3 instanceof SentryAndroidOptions) || context == null) {
            promise.resolve(null);
            return;
        }
        Object obj = AbstractC7066E0.m30939k(context, (SentryAndroidOptions) c7725w3, interfaceC7035Y).get("contexts");
        if (!(obj instanceof Map)) {
            promise.resolve(null);
            return;
        }
        Map map = (Map) obj;
        HashMap map2 = new HashMap();
        if (map.containsKey("os")) {
            map2.put("os", map.get("os"));
        }
        if (map.containsKey("device")) {
            map2.put("device", map.get("device"));
        }
        map2.put("release", c7725w3.getRelease());
        HashMap map3 = new HashMap();
        map3.put("contexts", map2);
        promise.resolve(AbstractC7589b.m33007c(map3));
    }

    /* JADX INFO: renamed from: J */
    public String m33055J() {
        return this.f29646b.packageName;
    }

    /* JADX INFO: renamed from: K */
    public void m33056K(Promise promise) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("id", this.f29646b.packageName);
        writableMapCreateMap.putString("version", this.f29646b.versionName);
        writableMapCreateMap.putString("build", String.valueOf(this.f29646b.versionCode));
        promise.resolve(writableMapCreateMap);
    }

    /* JADX INFO: renamed from: L */
    public void m33057L(Promise promise) {
        C7568r sdkVersion = C6997Q1.m30636z().mo30559j().getSdkVersion();
        if (sdkVersion == null) {
            promise.resolve(null);
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString(AppMeasurementSdk.ConditionalUserProperty.NAME, sdkVersion.m32922f());
        writableNativeMap.putString("version", sdkVersion.m32924h());
        promise.resolve(writableNativeMap);
    }

    /* JADX INFO: renamed from: M */
    public void m33058M(Promise promise) {
        Activity activityM33009O = m33009O();
        ILogger iLogger = f29641o;
        C7546J c7546jM31050d = ViewHierarchyEventProcessor.m31050d(activityM33009O, iLogger);
        if (c7546jM31050d == null) {
            iLogger.mo30530c(EnumC7422f3.ERROR, "Could not get ViewHierarchy.", new Object[0]);
            promise.resolve(null);
            return;
        }
        byte[] bArrM33415c = AbstractC7693o.m33415c(C6997Q1.m30636z().mo30559j().getSerializer(), iLogger, c7546jM31050d);
        if (bArrM33415c == null) {
            iLogger.mo30530c(EnumC7422f3.ERROR, "Could not serialize ViewHierarchy.", new Object[0]);
            promise.resolve(null);
        } else {
            if (bArrM33415c.length < 1) {
                iLogger.mo30530c(EnumC7422f3.ERROR, "Got empty bytes array after serializing ViewHierarchy.", new Object[0]);
                promise.resolve(null);
                return;
            }
            WritableNativeArray writableNativeArray = new WritableNativeArray();
            for (byte b10 : bArrM33415c) {
                writableNativeArray.pushInt(b10);
            }
            promise.resolve(writableNativeArray);
        }
    }

    /* JADX INFO: renamed from: N */
    protected Context m33059N() {
        Context applicationContext = m33013V().getApplicationContext();
        if (applicationContext != null) {
            return applicationContext;
        }
        f29641o.mo30530c(EnumC7422f3.ERROR, "ApplicationContext is null, using ReactApplicationContext fallback.", new Object[0]);
        return m33013V();
    }

    /* JADX INFO: renamed from: P */
    public String m33060P() {
        C7574x c7574xMo30425x;
        InterfaceC7035Y interfaceC7035YM30938j = AbstractC7066E0.m30938j();
        if (interfaceC7035YM30938j == null || (c7574xMo30425x = interfaceC7035YM30938j.mo30425x()) == C7574x.f29569b) {
            return null;
        }
        return c7574xMo30425x.toString();
    }

    /* JADX INFO: renamed from: Q */
    public void m33061Q(String str, Promise promise) {
        try {
            InputStream inputStreamOpenInputStream = m33013V().getContentResolver().openInputStream(Uri.parse(str));
            try {
                if (inputStreamOpenInputStream == null) {
                    String str2 = "File not found for uri: " + str;
                    f29641o.mo30530c(EnumC7422f3.ERROR, str2, new Object[0]);
                    promise.reject(new Exception(str2));
                    if (inputStreamOpenInputStream == null) {
                        return;
                    }
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[UserVerificationMethods.USER_VERIFY_ALL];
                    while (true) {
                        int i10 = inputStreamOpenInputStream.read(bArr);
                        if (i10 == -1) {
                            break;
                        } else {
                            byteArrayOutputStream.write(bArr, 0, i10);
                        }
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    WritableArray writableArrayCreateArray = Arguments.createArray();
                    for (byte b10 : byteArray) {
                        writableArrayCreateArray.pushInt(b10 & 255);
                    }
                    promise.resolve(writableArrayCreateArray);
                }
                inputStreamOpenInputStream.close();
            } catch (Throwable th) {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e10) {
            String str3 = "Error reading uri: " + str + ": " + e10.getMessage();
            f29641o.mo30530c(EnumC7422f3.ERROR, str3, new Object[0]);
            promise.reject(new Exception(str3));
        }
    }

    /* JADX INFO: renamed from: R */
    public void m33062R(Promise promise) {
        AbstractC7614w.m33107c(promise, this.f29657m);
    }

    /* JADX INFO: renamed from: X */
    protected void m33063X(final SentryAndroidOptions sentryAndroidOptions, ReadableMap readableMap, ILogger iLogger) {
        C7568r sdkVersion = sentryAndroidOptions.getSdkVersion();
        if (sdkVersion == null) {
            sdkVersion = new C7568r("sentry.java.android.react-native", "8.31.0");
        } else {
            sdkVersion.m32925i("sentry.java.android.react-native");
        }
        sdkVersion.m32920d("npm:@sentry/react-native", "7.11.0");
        sentryAndroidOptions.setSentryClientName(sdkVersion.m32922f() + "/" + sdkVersion.m32924h());
        sentryAndroidOptions.setNativeSdkName("sentry.native.android.react-native");
        sentryAndroidOptions.setSdkVersion(sdkVersion);
        if (readableMap.hasKey("debug") && readableMap.getBoolean("debug")) {
            sentryAndroidOptions.setDebug(true);
        }
        if (readableMap.hasKey("enabled")) {
            sentryAndroidOptions.setEnabled(readableMap.getBoolean("enabled"));
        }
        if (!readableMap.hasKey("dsn") || readableMap.getString("dsn") == null) {
            sentryAndroidOptions.setDsn("");
        } else {
            String string = readableMap.getString("dsn");
            iLogger.mo30530c(EnumC7422f3.INFO, String.format("Starting with DSN: '%s'", string), new Object[0]);
            sentryAndroidOptions.setDsn(string);
        }
        if (readableMap.hasKey("sampleRate")) {
            sentryAndroidOptions.setSampleRate(Double.valueOf(readableMap.getDouble("sampleRate")));
        }
        if (readableMap.hasKey("sendClientReports")) {
            sentryAndroidOptions.setSendClientReports(readableMap.getBoolean("sendClientReports"));
        }
        if (readableMap.hasKey("maxBreadcrumbs")) {
            sentryAndroidOptions.setMaxBreadcrumbs(readableMap.getInt("maxBreadcrumbs"));
        }
        if (readableMap.hasKey("maxCacheItems")) {
            sentryAndroidOptions.setMaxCacheItems(readableMap.getInt("maxCacheItems"));
        }
        if (readableMap.hasKey("environment") && readableMap.getString("environment") != null) {
            sentryAndroidOptions.setEnvironment(readableMap.getString("environment"));
        }
        if (readableMap.hasKey("release") && readableMap.getString("release") != null) {
            sentryAndroidOptions.setRelease(readableMap.getString("release"));
        }
        if (readableMap.hasKey("dist") && readableMap.getString("dist") != null) {
            sentryAndroidOptions.setDist(readableMap.getString("dist"));
        }
        if (readableMap.hasKey("enableAutoSessionTracking")) {
            sentryAndroidOptions.setEnableAutoSessionTracking(readableMap.getBoolean("enableAutoSessionTracking"));
        }
        if (readableMap.hasKey("sessionTrackingIntervalMillis")) {
            sentryAndroidOptions.setSessionTrackingIntervalMillis(readableMap.getInt("sessionTrackingIntervalMillis"));
        }
        if (readableMap.hasKey("shutdownTimeout")) {
            sentryAndroidOptions.setShutdownTimeoutMillis(readableMap.getInt("shutdownTimeout"));
        }
        if (readableMap.hasKey("enableNdkScopeSync")) {
            sentryAndroidOptions.setEnableScopeSync(readableMap.getBoolean("enableNdkScopeSync"));
        }
        if (readableMap.hasKey("attachStacktrace")) {
            sentryAndroidOptions.setAttachStacktrace(readableMap.getBoolean("attachStacktrace"));
        }
        if (readableMap.hasKey("attachThreads")) {
            sentryAndroidOptions.setAttachThreads(readableMap.getBoolean("attachThreads"));
        }
        if (readableMap.hasKey("attachScreenshot")) {
            sentryAndroidOptions.setAttachScreenshot(readableMap.getBoolean("attachScreenshot"));
        }
        if (readableMap.hasKey("attachViewHierarchy")) {
            sentryAndroidOptions.setAttachViewHierarchy(readableMap.getBoolean("attachViewHierarchy"));
        }
        if (readableMap.hasKey("sendDefaultPii")) {
            sentryAndroidOptions.setSendDefaultPii(readableMap.getBoolean("sendDefaultPii"));
        }
        if (readableMap.hasKey("maxQueueSize")) {
            sentryAndroidOptions.setMaxQueueSize(readableMap.getInt("maxQueueSize"));
        }
        if (readableMap.hasKey("enableNdk")) {
            sentryAndroidOptions.setEnableNdk(readableMap.getBoolean("enableNdk"));
        }
        if (readableMap.hasKey("enableLogs")) {
            sentryAndroidOptions.getLogs().m33620c(readableMap.getBoolean("enableLogs"));
        }
        if (readableMap.hasKey("spotlight")) {
            if (readableMap.getType("spotlight") == ReadableType.Boolean) {
                sentryAndroidOptions.setEnableSpotlight(readableMap.getBoolean("spotlight"));
                sentryAndroidOptions.setSpotlightConnectionUrl(readableMap.getString("defaultSidecarUrl"));
            } else if (readableMap.getType("spotlight") == ReadableType.String) {
                sentryAndroidOptions.setEnableSpotlight(true);
                sentryAndroidOptions.setSpotlightConnectionUrl(readableMap.getString("spotlight"));
            }
        }
        C7735y3 c7735y3M33014W = m33014W(readableMap);
        sentryAndroidOptions.setSessionReplay(c7735y3M33014W);
        boolean zM33424c = this.f29658n.m33424c("io.sentry.android.replay.ReplayIntegration", iLogger);
        if (m33026f0(c7735y3M33014W) && zM33424c) {
            sentryAndroidOptions.getReplayController().mo30632A(new C7610t());
            m33018a0();
        }
        m33042u(sentryAndroidOptions, readableMap);
        final String strM33015Y = m33015Y(readableMap.getString("dsn"));
        final String string2 = readableMap.getString("devServerUrl");
        sentryAndroidOptions.setBeforeBreadcrumb(new C7725w3.a() { // from class: io.sentry.react.m
            @Override // io.sentry.C7725w3.a
            /* JADX INFO: renamed from: a */
            public final C7410e mo31537a(C7410e c7410e, C6950H c6950h) {
                return C7601n.m33021d(strM33015Y, string2, c7410e, c6950h);
            }
        });
        sentryAndroidOptions.addIgnoredExceptionForType(JavascriptException.class);
        m33046A0(sentryAndroidOptions, readableMap);
        sentryAndroidOptions.setBeforeSend(new C7725w3.c() { // from class: io.sentry.react.d
            @Override // io.sentry.C7725w3.c
            /* JADX INFO: renamed from: a */
            public final C7023V2 mo33008a(C7023V2 c7023v2, C6950H c6950h) {
                return this.f29624a.m33030h0(sentryAndroidOptions, c7023v2, c6950h);
            }
        });
        if (readableMap.hasKey("enableNativeCrashHandling") && !readableMap.getBoolean("enableNativeCrashHandling")) {
            List<InterfaceC7527p0> integrations = sentryAndroidOptions.getIntegrations();
            for (InterfaceC7527p0 interfaceC7527p0 : integrations) {
                if ((interfaceC7527p0 instanceof UncaughtExceptionHandlerIntegration) || (interfaceC7527p0 instanceof AnrIntegration) || (interfaceC7527p0 instanceof NdkIntegration)) {
                    integrations.remove(interfaceC7527p0);
                }
            }
        }
        iLogger.mo30530c(EnumC7422f3.INFO, String.format("Native Integrations '%s'", sentryAndroidOptions.getIntegrations()), new Object[0]);
        C7207l0 c7207l0M31369c = C7207l0.m31369c();
        Activity activityM33009O = m33009O();
        if (activityM33009O != null) {
            c7207l0M31369c.m31372d(activityM33009O);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void m33064b0(Promise promise) {
        m33016Z();
    }

    /* JADX INFO: renamed from: c0 */
    public void m33065c0(final ReadableMap readableMap, Promise promise) {
        AbstractC7096S0.m31014g(m33059N(), new AbstractC7431g2.a() { // from class: io.sentry.react.f
            @Override // io.sentry.AbstractC7431g2.a
            /* JADX INFO: renamed from: a */
            public final void mo31006a(C7725w3 c7725w3) {
                this.f29628a.m33032i0(readableMap, (SentryAndroidOptions) c7725w3);
            }
        });
        promise.resolve(Boolean.TRUE);
    }

    /* JADX INFO: renamed from: l */
    public void m33066l(final ReadableMap readableMap) {
        AbstractC7431g2.m32207l(new InterfaceC6947G1() { // from class: io.sentry.react.l
            @Override // io.sentry.InterfaceC6947G1
            /* JADX INFO: renamed from: a */
            public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                C7601n.m33033j(readableMap, interfaceC7035Y);
            }
        });
    }

    /* JADX INFO: renamed from: l0 */
    public void m33067l0(String str, Promise promise) {
        if (str != null) {
            promise.resolve(AbstractC7614w.m33108d(str));
        } else {
            promise.resolve(null);
        }
    }

    /* JADX INFO: renamed from: m */
    public void m33068m(String str) {
        f29641o.mo30530c(EnumC7422f3.ERROR, "addListener of NativeEventEmitter can't be used on Android!", new Object[0]);
    }

    /* JADX INFO: renamed from: n0 */
    public void m33069n0(double d10) {
        f29641o.mo30530c(EnumC7422f3.ERROR, "removeListeners of NativeEventEmitter can't be used on Android!", new Object[0]);
    }

    /* JADX INFO: renamed from: o */
    public void m33070o(String str, ReadableMap readableMap, Promise promise) {
        try {
            AbstractC7066E0.m30934f(AbstractC7715a.m33505a(str, 0), (readableMap.hasKey("hardCrashed") && readableMap.getBoolean("hardCrashed")) ? false : true);
        } catch (Throwable unused) {
            f29641o.mo30530c(EnumC7422f3.ERROR, "Error while capturing envelope", new Object[0]);
            promise.resolve(Boolean.FALSE);
        }
        promise.resolve(Boolean.TRUE);
    }

    /* JADX INFO: renamed from: o0 */
    public boolean m33071o0(String str) {
        AbstractC7614w.m33111g(str);
        return true;
    }

    /* JADX INFO: renamed from: p */
    public void m33072p(boolean z10, Promise promise) {
        AbstractC7431g2.m32213r().mo30559j().getReplayController().mo30634g(Boolean.valueOf(z10));
        promise.resolve(m33060P());
    }

    /* JADX INFO: renamed from: q */
    public void m33074q(Promise promise) {
        Activity activityM33009O = m33009O();
        if (activityM33009O == null) {
            f29641o.mo30530c(EnumC7422f3.WARNING, "CurrentActivity is null, can't capture screenshot.", new Object[0]);
            promise.resolve(null);
            return;
        }
        byte[] bArrM33044z0 = m33044z0(activityM33009O);
        if (bArrM33044z0 == null || bArrM33044z0.length == 0) {
            f29641o.mo30530c(EnumC7422f3.WARNING, "Screenshot is null, screen was not captured.", new Object[0]);
            promise.resolve(null);
            return;
        }
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        for (byte b10 : bArrM33044z0) {
            writableNativeArray.pushInt(b10);
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("contentType", "image/png");
        writableNativeMap.putArray(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, writableNativeArray);
        writableNativeMap.putString("filename", "screenshot.png");
        WritableNativeArray writableNativeArray2 = new WritableNativeArray();
        writableNativeArray2.pushMap(writableNativeMap);
        promise.resolve(writableNativeArray2);
    }

    /* JADX INFO: renamed from: r0 */
    public void m33076r0(final String str, final ReadableMap readableMap) {
        if (str == null) {
            f29641o.mo30530c(EnumC7422f3.ERROR, "RNSentry.setContext called with null key, can't change context.", new Object[0]);
        } else {
            AbstractC7431g2.m32207l(new InterfaceC6947G1() { // from class: io.sentry.react.k
                @Override // io.sentry.InterfaceC6947G1
                /* JADX INFO: renamed from: a */
                public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                    C7601n.m33025f(readableMap, str, interfaceC7035Y);
                }
            });
        }
    }

    /* JADX INFO: renamed from: s */
    public void m33077s() {
        AbstractC7431g2.m32207l(new InterfaceC6947G1() { // from class: io.sentry.react.h
            @Override // io.sentry.InterfaceC6947G1
            /* JADX INFO: renamed from: a */
            public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                interfaceC7035Y.mo30382D();
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public void m33078t(Promise promise) {
        AbstractC7431g2.m32206k();
        m33085y();
        promise.resolve(Boolean.TRUE);
    }

    /* JADX INFO: renamed from: u0 */
    public void m33079u0(final String str, final String str2) {
        if (str == null || str2 == null) {
            f29641o.mo30530c(EnumC7422f3.ERROR, "RNSentry.setExtra called with null key or value, can't change extra.", new Object[0]);
        } else {
            AbstractC7431g2.m32207l(new InterfaceC6947G1() { // from class: io.sentry.react.e
                @Override // io.sentry.InterfaceC6947G1
                /* JADX INFO: renamed from: a */
                public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                    interfaceC7035Y.mo30403a(str, str2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: v */
    public void m33080v() {
        throw new RuntimeException("TEST - Sentry Client Crash (only works in release mode)");
    }

    /* JADX INFO: renamed from: v0 */
    public void m33081v0(final String str, final String str2) {
        AbstractC7431g2.m32207l(new InterfaceC6947G1() { // from class: io.sentry.react.g
            @Override // io.sentry.InterfaceC6947G1
            /* JADX INFO: renamed from: a */
            public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                interfaceC7035Y.mo30406d(str, str2);
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public void m33082w(Promise promise) {
        promise.resolve(AbstractC7431g2.m32187E());
    }

    /* JADX INFO: renamed from: w0 */
    public void m33083w0(final ReadableMap readableMap, final ReadableMap readableMap2) {
        AbstractC7431g2.m32207l(new InterfaceC6947G1() { // from class: io.sentry.react.c
            @Override // io.sentry.InterfaceC6947G1
            /* JADX INFO: renamed from: a */
            public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                C7601n.m33023e(readableMap, readableMap2, interfaceC7035Y);
            }
        });
    }

    /* JADX INFO: renamed from: x0 */
    public WritableMap m33084x0(boolean z10) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        if (this.f29650f == null && z10) {
            m33022d0();
        }
        try {
            HermesSamplingProfiler.enable();
            C7082M c7082m = this.f29650f;
            if (c7082m != null) {
                c7082m.m30986j();
            }
            writableNativeMap.putBoolean("started", true);
            return writableNativeMap;
        } catch (Throwable th) {
            writableNativeMap.putBoolean("started", false);
            writableNativeMap.putString(Constants.IPC_BUNDLE_KEY_SEND_ERROR, th.toString());
            return writableNativeMap;
        }
    }

    /* JADX INFO: renamed from: y */
    public void m33085y() {
        if (m33024e0()) {
            this.f29647c.m14442e();
            this.f29647c = null;
        }
    }

    /* JADX INFO: renamed from: y0 */
    public WritableMap m33086y0() {
        boolean zDelete;
        boolean zIsDebug = C6997Q1.m30636z().mo30559j().isDebug();
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        File fileCreateTempFile = null;
        try {
            C7082M c7082m = this.f29650f;
            C7082M.b bVarM30984g = c7082m != null ? c7082m.m30984g(false, null) : null;
            HermesSamplingProfiler.disable();
            fileCreateTempFile = File.createTempFile("sampling-profiler-trace", ".cpuprofile", this.f29645a.getCacheDir());
            if (zIsDebug) {
                f29641o.mo30530c(EnumC7422f3.INFO, "Profile saved to: " + fileCreateTempFile.getAbsolutePath(), new Object[0]);
            }
            HermesSamplingProfiler.dumpSampledTraceToFile(fileCreateTempFile.getPath());
            writableNativeMap.putString(Scopes.PROFILE, m33037m0(fileCreateTempFile));
            if (bVarM30984g != null) {
                WritableNativeMap writableNativeMap2 = new WritableNativeMap();
                writableNativeMap2.putString("sampled_profile", AbstractC7715a.m33510f(AbstractC7686i.m33390b(bVarM30984g.f27944c.getPath(), this.f29656l), 3));
                writableNativeMap2.putInt("android_api_level", f29642p.m31140d());
                writableNativeMap2.putString("build_id", m33012U());
                writableNativeMap.putMap("androidProfile", writableNativeMap2);
            }
            try {
                if (!fileCreateTempFile.delete()) {
                    f29641o.mo30530c(EnumC7422f3.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                    return writableNativeMap;
                }
            } catch (Throwable unused) {
                f29641o.mo30530c(EnumC7422f3.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
            }
        } catch (Throwable th) {
            try {
                writableNativeMap.putString(Constants.IPC_BUNDLE_KEY_SEND_ERROR, th.toString());
                if (fileCreateTempFile != null) {
                    try {
                        if (!zDelete) {
                            f29641o.mo30530c(EnumC7422f3.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                        }
                    } catch (Throwable unused2) {
                        f29641o.mo30530c(EnumC7422f3.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                    }
                }
            } finally {
                if (fileCreateTempFile != null) {
                    try {
                        if (!fileCreateTempFile.delete()) {
                            f29641o.mo30530c(EnumC7422f3.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                        }
                    } catch (Throwable unused3) {
                        f29641o.mo30530c(EnumC7422f3.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                    }
                }
            }
        }
        return writableNativeMap;
    }

    /* JADX INFO: renamed from: z */
    public void m33087z() {
        boolean zM33039r = m33039r();
        this.f29648d = zM33039r;
        if (!zM33039r) {
            f29641o.mo30530c(EnumC7422f3.WARNING, "androidx.core' isn't available as a dependency.", new Object[0]);
            return;
        }
        this.f29647c = new FrameMetricsAggregator();
        Activity activityM33009O = m33009O();
        FrameMetricsAggregator frameMetricsAggregator = this.f29647c;
        if (frameMetricsAggregator == null || activityM33009O == null) {
            f29641o.mo30530c(EnumC7422f3.INFO, "currentActivity isn't available.", new Object[0]);
            return;
        }
        try {
            frameMetricsAggregator.m14438a(activityM33009O);
            f29641o.mo30530c(EnumC7422f3.INFO, "FrameMetricsAggregator installed.", new Object[0]);
        } catch (Throwable unused) {
            f29641o.mo30530c(EnumC7422f3.ERROR, "Error adding Activity to frameMetricsAggregator.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: p0 */
    public void m33073p0(String str, String str2) {
    }

    /* JADX INFO: renamed from: q0 */
    public void m33075q0(ReadableMap readableMap) {
    }
}
