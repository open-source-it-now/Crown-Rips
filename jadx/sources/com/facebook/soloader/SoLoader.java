package com.facebook.soloader;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p556t4.AbstractC9044a;
import p556t4.C9046c;
import p569u4.AbstractC9118b;
import p581v4.C9234f;
import p581v4.InterfaceC9236h;
import p581v4.InterfaceC9237i;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class SoLoader {

    /* JADX INFO: renamed from: b */
    static InterfaceC5073x f20119b;

    /* JADX INFO: renamed from: m */
    private static int f20130m;

    /* JADX INFO: renamed from: c */
    private static final ReentrantReadWriteLock f20120c = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: d */
    static Context f20121d = null;

    /* JADX INFO: renamed from: e */
    private static volatile AbstractC5046E[] f20122e = null;

    /* JADX INFO: renamed from: f */
    private static final AtomicInteger f20123f = new AtomicInteger(0);

    /* JADX INFO: renamed from: g */
    private static InterfaceC9237i f20124g = null;

    /* JADX INFO: renamed from: h */
    private static final Set f20125h = Collections.newSetFromMap(new ConcurrentHashMap());

    /* JADX INFO: renamed from: i */
    private static final Map f20126i = new HashMap();

    /* JADX INFO: renamed from: j */
    private static final Set f20127j = Collections.newSetFromMap(new ConcurrentHashMap());

    /* JADX INFO: renamed from: k */
    private static final Map f20128k = new HashMap();

    /* JADX INFO: renamed from: l */
    private static boolean f20129l = true;

    /* JADX INFO: renamed from: n */
    private static int f20131n = 0;

    /* JADX INFO: renamed from: o */
    private static InterfaceC5061l f20132o = null;

    /* JADX INFO: renamed from: a */
    static final boolean f20118a = true;

    /* JADX INFO: renamed from: com.facebook.soloader.SoLoader$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C5049a extends UnsatisfiedLinkError {
        C5049a(Throwable th, String str) {
            super("APK was built for a different platform. Supported ABIs: " + Arrays.toString(SysUtil.m22143j()) + " error: " + str);
            initCause(th);
        }
    }

    /* JADX INFO: renamed from: A */
    private static int m22104A() {
        f20120c.writeLock().lock();
        try {
            int i10 = f20130m;
            int i11 = (i10 & 2) != 0 ? 1 : 0;
            if ((i10 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0) {
                i11 |= 4;
            }
            if ((i10 & 128) == 0) {
                i11 |= 8;
            }
            return i11;
        } finally {
            f20120c.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: B */
    private static int m22105B(int i10) {
        return (i10 & 2048) != 0 ? 1 : 0;
    }

    /* JADX INFO: renamed from: C */
    private static InterfaceC9236h m22106C(String str, UnsatisfiedLinkError unsatisfiedLinkError, InterfaceC9236h interfaceC9236h) {
        AbstractC5065p.m22187g("SoLoader", "Running a recovery step for " + str + " due to " + unsatisfiedLinkError.toString());
        ReentrantReadWriteLock reentrantReadWriteLock = f20120c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (interfaceC9236h == null) {
                try {
                    interfaceC9236h = m22117j();
                    if (interfaceC9236h == null) {
                        AbstractC5065p.m22187g("SoLoader", "No recovery strategy");
                        throw unsatisfiedLinkError;
                    }
                } catch (C5071v e10) {
                    AbstractC5065p.m22183c("SoLoader", "Base APK not found during recovery", e10);
                    throw e10;
                } catch (Exception e11) {
                    AbstractC5065p.m22183c("SoLoader", "Got an exception during recovery, will throw the initial error instead", e11);
                    throw unsatisfiedLinkError;
                }
            }
            if (m22107D(unsatisfiedLinkError, interfaceC9236h)) {
                f20123f.getAndIncrement();
                reentrantReadWriteLock.writeLock().unlock();
                return interfaceC9236h;
            }
            reentrantReadWriteLock.writeLock().unlock();
            AbstractC5065p.m22187g("SoLoader", "Failed to recover");
            throw unsatisfiedLinkError;
        } catch (Throwable th) {
            f20120c.writeLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: D */
    private static boolean m22107D(UnsatisfiedLinkError unsatisfiedLinkError, InterfaceC9236h interfaceC9236h) {
        AbstractC9118b.m39225h(interfaceC9236h);
        try {
            boolean zMo39644a = interfaceC9236h.mo39644a(unsatisfiedLinkError, f20122e);
            AbstractC9118b.m39224g(null);
            return zMo39644a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9118b.m39224g(th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m22108a(ArrayList arrayList, int i10) {
        C5050a c5050a = new C5050a(f20121d, i10);
        AbstractC5065p.m22181a("SoLoader", "Adding application source: " + c5050a.toString());
        arrayList.add(0, c5050a);
    }

    /* JADX INFO: renamed from: b */
    private static void m22109b(Context context, ArrayList arrayList, boolean z10) {
        if ((f20130m & 8) != 0) {
            return;
        }
        arrayList.add(0, new C5052c(context, "lib-main", !z10));
    }

    /* JADX INFO: renamed from: c */
    private static void m22110c(Context context, ArrayList arrayList) {
        C5053d c5053d = new C5053d(context);
        AbstractC5065p.m22181a("SoLoader", "validating/adding directApk source: " + c5053d.toString());
        if (c5053d.m22165o()) {
            arrayList.add(0, c5053d);
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m22111d(ArrayList arrayList) {
        String str = SysUtil.m22144k() ? "/system/lib64:/vendor/lib64" : "/system/lib:/vendor/lib";
        String str2 = System.getenv("LD_LIBRARY_PATH");
        if (str2 != null && !str2.equals("")) {
            str = str2 + ":" + str;
        }
        for (String str3 : new HashSet(Arrays.asList(str.split(":")))) {
            AbstractC5065p.m22181a("SoLoader", "adding system library source: " + str3);
            arrayList.add(new C5055f(new File(str3), 2));
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m22112e(Context context, ArrayList arrayList) {
        C5047F c5047f = new C5047F();
        AbstractC5065p.m22181a("SoLoader", "adding systemLoadWrapper source: " + c5047f);
        arrayList.add(0, c5047f);
    }

    /* JADX INFO: renamed from: f */
    private static void m22113f() {
        if (!m22125r()) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m22114g(String str, String str2, int i10, StrictMode.ThreadPolicy threadPolicy) {
        boolean z10;
        ReentrantReadWriteLock reentrantReadWriteLock = f20120c;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (f20122e == null) {
                AbstractC5065p.m22182b("SoLoader", "Could not load: " + str + " because SoLoader is not initialized");
                throw new UnsatisfiedLinkError("SoLoader not initialized, couldn't find DSO to load: " + str);
            }
            reentrantReadWriteLock.readLock().unlock();
            if (threadPolicy == null) {
                threadPolicy = StrictMode.allowThreadDiskReads();
                z10 = true;
            } else {
                z10 = false;
            }
            if (f20118a) {
                if (str2 != null) {
                    Api18TraceUtils.m22076a("SoLoader.loadLibrary[", str2, "]");
                }
                Api18TraceUtils.m22076a("SoLoader.loadLibrary[", str, "]");
            }
            try {
                reentrantReadWriteLock.readLock().lock();
                try {
                    try {
                        for (AbstractC5046E abstractC5046E : f20122e) {
                            if (m22131x(abstractC5046E, str, i10, threadPolicy)) {
                                f20120c.readLock().unlock();
                                if (f20118a) {
                                    if (str2 != null) {
                                        Api18TraceUtils.m22077b();
                                    }
                                    Api18TraceUtils.m22077b();
                                }
                                if (z10) {
                                    StrictMode.setThreadPolicy(threadPolicy);
                                    return;
                                }
                                return;
                            }
                        }
                        throw C5043B.m22078b(str, f20121d, f20122e);
                    } catch (IOException e10) {
                        C5044C c5044c = new C5044C(str, e10.toString());
                        c5044c.initCause(e10);
                        throw c5044c;
                    }
                } catch (Throwable th) {
                    f20120c.readLock().unlock();
                    throw th;
                }
            } catch (Throwable th2) {
                if (f20118a) {
                    if (str2 != null) {
                        Api18TraceUtils.m22077b();
                    }
                    Api18TraceUtils.m22077b();
                }
                if (z10) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            f20120c.readLock().unlock();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: h */
    private static int m22115h(Context context) {
        int i10 = f20131n;
        if (i10 != 0) {
            return i10;
        }
        int i11 = 1;
        if (context == null) {
            AbstractC5065p.m22181a("SoLoader", "context is null, fallback to THIRD_PARTY_APP appType");
            return 1;
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i12 = applicationInfo.flags;
        if ((i12 & 1) != 0) {
            i11 = (i12 & 128) != 0 ? 3 : 2;
        }
        AbstractC5065p.m22181a("SoLoader", "ApplicationInfo.flags is: " + applicationInfo.flags + " appType is: " + i11);
        return i11;
    }

    /* JADX INFO: renamed from: i */
    private static int m22116i() {
        int i10 = f20131n;
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2 || i10 == 3) {
            return 1;
        }
        throw new RuntimeException("Unsupported app type, we should not reach here");
    }

    public static void init(Context context, int i10) {
        m22118k(context, i10, null);
    }

    /* JADX INFO: renamed from: j */
    private static synchronized InterfaceC9236h m22117j() {
        InterfaceC9237i interfaceC9237i;
        interfaceC9237i = f20124g;
        return interfaceC9237i == null ? null : interfaceC9237i.get();
    }

    /* JADX INFO: renamed from: k */
    public static void m22118k(Context context, int i10, InterfaceC5073x interfaceC5073x) {
        if (m22125r()) {
            AbstractC5065p.m22187g("SoLoader", "SoLoader already initialized");
            return;
        }
        AbstractC5065p.m22187g("SoLoader", "Initializing SoLoader: " + i10);
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        try {
            boolean zM22122o = m22122o(context);
            f20129l = zM22122o;
            if (zM22122o) {
                int iM22115h = m22115h(context);
                f20131n = iM22115h;
                if ((i10 & 128) == 0 && SysUtil.m22145l(context, iM22115h)) {
                    i10 |= 8;
                }
                m22123p(context, interfaceC5073x, i10);
                m22124q(context, i10);
                AbstractC5065p.m22186f("SoLoader", "Init SoLoader delegate");
                AbstractC9044a.m38764b(new C5070u());
            } else {
                m22121n();
                AbstractC5065p.m22186f("SoLoader", "Init System Loader delegate");
                AbstractC9044a.m38764b(new C9046c());
            }
            AbstractC5065p.m22187g("SoLoader", "SoLoader initialized: " + i10);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m22119l(Context context, InterfaceC5061l interfaceC5061l) {
        synchronized (SoLoader.class) {
            f20132o = interfaceC5061l;
        }
        init(context, 0);
    }

    /* JADX INFO: renamed from: m */
    public static void m22120m(Context context, boolean z10) {
        try {
            m22118k(context, z10 ? 1 : 0, null);
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: renamed from: n */
    private static void m22121n() {
        if (f20122e != null) {
            return;
        }
        f20120c.writeLock().lock();
        try {
            if (f20122e == null) {
                f20122e = new AbstractC5046E[0];
            }
        } finally {
            f20120c.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: o */
    private static boolean m22122o(Context context) {
        String packageName;
        if (f20132o != null) {
            return true;
        }
        Bundle bundle = null;
        try {
            packageName = context.getPackageName();
            try {
                bundle = context.getPackageManager().getApplicationInfo(packageName, 128).metaData;
            } catch (Exception e10) {
                e = e10;
                AbstractC5065p.m22188h("SoLoader", "Unexpected issue with package manager (" + packageName + ")", e);
            }
        } catch (Exception e11) {
            e = e11;
            packageName = null;
        }
        return bundle == null || bundle.getBoolean("com.facebook.soloader.enabled", true);
    }

    /* JADX INFO: renamed from: p */
    private static synchronized void m22123p(Context context, InterfaceC5073x interfaceC5073x, int i10) {
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    AbstractC5065p.m22187g("SoLoader", "context.getApplicationContext returned null, holding reference to original context.ApplicationSoSource fallbacks to: " + context.getApplicationInfo().nativeLibraryDir);
                } else {
                    context = applicationContext;
                }
                f20121d = context;
                f20124g = new C9234f(context, m22105B(i10));
            } catch (Throwable th) {
                throw th;
            }
        }
        if (interfaceC5073x != null || f20119b == null) {
            if (interfaceC5073x != null) {
                f20119b = interfaceC5073x;
            } else {
                f20119b = new C5064o(new C5074y());
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private static void m22124q(Context context, int i10) {
        ReentrantReadWriteLock.WriteLock writeLock;
        if (f20122e != null) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f20120c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (f20122e != null) {
                writeLock = reentrantReadWriteLock.writeLock();
            } else {
                f20130m = i10;
                ArrayList arrayList = new ArrayList();
                boolean z10 = true;
                boolean z11 = (i10 & UserVerificationMethods.USER_VERIFY_NONE) != 0;
                boolean z12 = (i10 & UserVerificationMethods.USER_VERIFY_ALL) != 0;
                if (z11) {
                    m22112e(context, arrayList);
                } else if (z12) {
                    m22111d(arrayList);
                    arrayList.add(0, new C5054e("base"));
                } else {
                    m22111d(arrayList);
                    if (context != null) {
                        if ((i10 & 1) != 0) {
                            m22108a(arrayList, m22116i());
                            AbstractC5065p.m22181a("SoLoader", "Adding exo package source: lib-main");
                            arrayList.add(0, new C5060k(context, "lib-main"));
                        } else {
                            if (SysUtil.m22145l(context, f20131n)) {
                                m22110c(context, arrayList);
                            }
                            m22108a(arrayList, m22116i());
                            if ((i10 & 4096) == 0) {
                                z10 = false;
                            }
                            m22109b(context, arrayList, z10);
                        }
                    }
                }
                AbstractC5046E[] abstractC5046EArr = (AbstractC5046E[]) arrayList.toArray(new AbstractC5046E[arrayList.size()]);
                int iM22104A = m22104A();
                int length = abstractC5046EArr.length;
                while (true) {
                    int i11 = length - 1;
                    if (length <= 0) {
                        break;
                    }
                    AbstractC5065p.m22184d("SoLoader", "Preparing SO source: " + abstractC5046EArr[i11]);
                    boolean z13 = f20118a;
                    if (z13) {
                        Api18TraceUtils.m22076a("SoLoader", "_", abstractC5046EArr[i11].getClass().getSimpleName());
                    }
                    abstractC5046EArr[i11].mo22084e(iM22104A);
                    if (z13) {
                        Api18TraceUtils.m22077b();
                    }
                    length = i11;
                }
                f20122e = abstractC5046EArr;
                f20123f.getAndIncrement();
                AbstractC5065p.m22184d("SoLoader", "init finish: " + f20122e.length + " SO sources prepared");
                writeLock = f20120c.writeLock();
            }
            writeLock.unlock();
        } catch (Throwable th) {
            f20120c.writeLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: r */
    public static boolean m22125r() {
        if (f20122e != null) {
            return true;
        }
        f20120c.readLock().lock();
        try {
            return f20122e != null;
        } finally {
            f20120c.readLock().unlock();
        }
    }

    /* JADX INFO: renamed from: s */
    static void m22126s(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        AbstractC9118b.m39221d(str, i10);
        try {
            AbstractC9118b.m39220c(null, m22130w(str, null, null, i10 | 1, threadPolicy));
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9118b.m39220c(th, false);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static boolean m22127t(String str) {
        return f20129l ? m22128u(str, 0) : AbstractC9044a.m38766d(str);
    }

    /* JADX INFO: renamed from: u */
    public static boolean m22128u(String str, int i10) {
        Boolean boolM22133z = m22133z(str);
        if (boolM22133z != null) {
            return boolM22133z.booleanValue();
        }
        if (!f20129l) {
            return AbstractC9044a.m38766d(str);
        }
        if (f20131n != 2) {
        }
        return m22132y(str, i10);
    }

    /* JADX INFO: renamed from: v */
    private static boolean m22129v(String str, String str2, String str3, int i10, StrictMode.ThreadPolicy threadPolicy) {
        InterfaceC9236h interfaceC9236hM22106C = null;
        while (true) {
            try {
                return m22130w(str, str2, str3, i10, threadPolicy);
            } catch (UnsatisfiedLinkError e10) {
                interfaceC9236hM22106C = m22106C(str, e10, interfaceC9236hM22106C);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    private static boolean m22130w(String str, String str2, String str3, int i10, StrictMode.ThreadPolicy threadPolicy) {
        boolean z10;
        Object obj;
        Object obj2;
        if (!TextUtils.isEmpty(str2) && f20127j.contains(str2)) {
            return false;
        }
        Set set = f20125h;
        if (set.contains(str) && str3 == null) {
            return false;
        }
        synchronized (SoLoader.class) {
            try {
                if (!set.contains(str)) {
                    z10 = false;
                } else {
                    if (str3 == null) {
                        return false;
                    }
                    z10 = true;
                }
                Map map = f20126i;
                if (map.containsKey(str)) {
                    obj = map.get(str);
                } else {
                    Object obj3 = new Object();
                    map.put(str, obj3);
                    obj = obj3;
                }
                Map map2 = f20128k;
                if (map2.containsKey(str2)) {
                    obj2 = map2.get(str2);
                } else {
                    Object obj4 = new Object();
                    map2.put(str2, obj4);
                    obj2 = obj4;
                }
                ReentrantReadWriteLock reentrantReadWriteLock = f20120c;
                reentrantReadWriteLock.readLock().lock();
                try {
                    synchronized (obj) {
                        if (!z10) {
                            if (set.contains(str)) {
                                if (str3 == null) {
                                    reentrantReadWriteLock.readLock().unlock();
                                    return false;
                                }
                                z10 = true;
                            }
                            if (!z10) {
                                try {
                                    AbstractC5065p.m22181a("SoLoader", "About to load: " + str);
                                    m22114g(str, str2, i10, threadPolicy);
                                    AbstractC5065p.m22181a("SoLoader", "Loaded: " + str);
                                    set.add(str);
                                } catch (UnsatisfiedLinkError e10) {
                                    String message = e10.getMessage();
                                    if (message == null || !message.contains("unexpected e_machine:")) {
                                        throw e10;
                                    }
                                    throw new C5049a(e10, message.substring(message.lastIndexOf("unexpected e_machine:")));
                                }
                            }
                        }
                        synchronized (obj2) {
                            if ((i10 & 16) == 0 && str3 != null) {
                                try {
                                    if (TextUtils.isEmpty(str2) || !f20127j.contains(str2)) {
                                        boolean z11 = f20118a;
                                        if (z11 && f20132o == null) {
                                            Api18TraceUtils.m22076a("MergedSoMapping.invokeJniOnload[", str2, "]");
                                        }
                                        try {
                                            try {
                                                AbstractC5065p.m22181a("SoLoader", "About to invoke JNI_OnLoad for merged library " + str2 + ", which was merged into " + str);
                                                InterfaceC5061l interfaceC5061l = f20132o;
                                                if (interfaceC5061l != null) {
                                                    interfaceC5061l.mo20940a(str2);
                                                } else {
                                                    AbstractC5067r.m22193a(str2);
                                                }
                                                f20127j.add(str2);
                                                if (z11 && f20132o == null) {
                                                    Api18TraceUtils.m22077b();
                                                }
                                            } catch (UnsatisfiedLinkError e11) {
                                                throw new RuntimeException("Failed to call JNI_OnLoad from '" + str2 + "', which has been merged into '" + str + "'.  See comment for details.", e11);
                                            }
                                        } catch (Throwable th) {
                                            if (f20118a && f20132o == null) {
                                                Api18TraceUtils.m22077b();
                                            }
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                        reentrantReadWriteLock.readLock().unlock();
                        return !z10;
                    }
                } catch (Throwable th3) {
                    f20120c.readLock().unlock();
                    throw th3;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    private static boolean m22131x(AbstractC5046E abstractC5046E, String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        AbstractC9118b.m39229l(abstractC5046E);
        try {
            boolean z10 = abstractC5046E.mo22083d(str, i10, threadPolicy) != 0;
            AbstractC9118b.m39228k(null);
            return z10;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9118b.m39228k(th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private static boolean m22132y(String str, int i10) {
        InterfaceC5061l interfaceC5061l = f20132o;
        String strMo20941b = interfaceC5061l != null ? interfaceC5061l.mo20941b(str) : AbstractC5067r.m22194b(str);
        String str2 = strMo20941b != null ? strMo20941b : str;
        AbstractC9118b.m39223f(str, strMo20941b, i10);
        try {
            boolean zM22129v = m22129v(System.mapLibraryName(str2), str, strMo20941b, i10, null);
            AbstractC9118b.m39222e(null, zM22129v);
            return zM22129v;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9118b.m39222e(th, false);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    private static Boolean m22133z(String str) {
        Boolean boolValueOf;
        if (f20122e != null) {
            return null;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f20120c;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (f20122e == null) {
                if (!"http://www.android.com/".equals(System.getProperty("java.vendor.url"))) {
                    synchronized (SoLoader.class) {
                        try {
                            boolean zContains = f20125h.contains(str);
                            boolean z10 = !zContains;
                            if (!zContains) {
                                System.loadLibrary(str);
                            }
                            boolValueOf = Boolean.valueOf(z10);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    reentrantReadWriteLock.readLock().unlock();
                    return boolValueOf;
                }
                m22113f();
            }
            reentrantReadWriteLock.readLock().unlock();
            return null;
        } catch (Throwable th2) {
            f20120c.readLock().unlock();
            throw th2;
        }
    }
}
