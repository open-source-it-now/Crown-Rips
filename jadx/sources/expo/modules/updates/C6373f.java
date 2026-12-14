package expo.modules.updates;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import p152M7.EnumC1538f;
import p236T7.InterfaceC2374a;
import p272W7.C2766g;
import p272W7.EnumC2761b;
import p358d8.C6045a;
import p462l8.C8206k;

/* JADX INFO: renamed from: expo.modules.updates.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6373f {

    /* JADX INFO: renamed from: a */
    public static final C6373f f24214a = new C6373f();

    /* JADX INFO: renamed from: b */
    private static volatile InterfaceC6359c f24215b;

    /* JADX INFO: renamed from: c */
    private static volatile C6360d f24216c;

    /* JADX INFO: renamed from: expo.modules.updates.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f24217a;

        static {
            int[] iArr = new int[EnumC1538f.values().length];
            try {
                iArr[EnumC1538f.VALID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1538f.INVALID_NOT_ENABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1538f.INVALID_MISSING_URL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1538f.INVALID_MISSING_RUNTIME_VERSION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f24217a = iArr;
        }
    }

    private C6373f() {
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC6359c m27255a() {
        InterfaceC6359c interfaceC6359c = f24215b;
        if (interfaceC6359c != null) {
            return interfaceC6359c;
        }
        throw new IllegalStateException("UpdatesController.instance was called before the module was initialized");
    }

    /* JADX INFO: renamed from: b */
    public static final synchronized void m27256b(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (f24215b == null) {
            m27258d(context, z10);
            InterfaceC6359c interfaceC6359c = f24215b;
            if (interfaceC6359c != null) {
                interfaceC6359c.start();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m27257c(Context context, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        m27256b(context, z10);
    }

    /* JADX INFO: renamed from: d */
    public static final void m27258d(Context context, boolean z10) throws IOException {
        InterfaceC6359c c6357a;
        Intrinsics.checkNotNullParameter(context, "context");
        if (f24215b != null) {
            return;
        }
        if (z10 && !UpdatesPackage.f24052a.m27067b()) {
            f24215b = new C6357a(context, null);
            return;
        }
        File filesDir = context.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        C2766g c2766g = new C2766g(filesDir);
        try {
            File fileM27266e = C6374g.f24218a.m27266e(context);
            C6360d c6360d = f24216c;
            if (c6360d == null) {
                int i10 = a.f24217a[C6360d.f24168u.m27186s(context, null).ordinal()];
                if (i10 != 1) {
                    if (i10 == 2) {
                        c2766g.m10737o("The expo-updates system is explicitly disabled. To enable it, set the enabled setting to true.", EnumC2761b.InitializationError);
                    } else if (i10 == 3) {
                        c2766g.m10737o("The expo-updates system is disabled due to an invalid configuration. Ensure a valid URL is supplied.", EnumC2761b.InitializationError);
                    } else {
                        if (i10 != 4) {
                            throw new C8206k();
                        }
                        c2766g.m10737o("The expo-updates system is disabled due to an invalid configuration. Ensure a runtime version is supplied.", EnumC2761b.InitializationError);
                    }
                    c6360d = null;
                } else {
                    c6360d = new C6360d(context, null);
                }
            }
            if (c6360d != null) {
                c6357a = new C6358b(context, c6360d, fileM27266e);
                C6045a.f22904a.m25617b(new WeakReference(c6357a));
            } else {
                c6357a = new C6357a(context, null);
                C6045a.f22904a.m25617b(new WeakReference(c6357a));
            }
            f24215b = c6357a;
        } catch (Exception e10) {
            c2766g.m10733f("The expo-updates system is disabled due to a storage access error", e10, EnumC2761b.InitializationError);
            f24215b = new C6357a(context, e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m27259e() {
        InterfaceC2374a interfaceC2374aMo27087e;
        InterfaceC6359c interfaceC6359c = f24215b;
        if (interfaceC6359c == null || (interfaceC2374aMo27087e = interfaceC6359c.mo27087e()) == null) {
            return;
        }
        interfaceC2374aMo27087e.mo9305a(null);
    }

    /* JADX INFO: renamed from: f */
    public final void m27260f(WeakReference observer) {
        InterfaceC2374a interfaceC2374aMo27087e;
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC6359c interfaceC6359c = f24215b;
        if (interfaceC6359c != null && (interfaceC2374aMo27087e = interfaceC6359c.mo27087e()) != null) {
            interfaceC2374aMo27087e.mo9305a(observer);
        }
        InterfaceC6359c interfaceC6359c2 = f24215b;
        if (interfaceC6359c2 != null) {
            interfaceC6359c2.mo27090h();
        }
    }
}
