package com.facebook.react.defaults;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import p124K3.C1212b;
import p124K3.C1216f;
import p124K3.C1217g;
import p124K3.C1218h;
import p462l8.AbstractC8213r;
import p462l8.C8206k;
import p555t3.EnumC9038d;

/* JADX INFO: renamed from: com.facebook.react.defaults.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4549a {

    /* JADX INFO: renamed from: a */
    public static final C4549a f18402a = new C4549a();

    /* JADX INFO: renamed from: b */
    private static EnumC9038d f18403b = EnumC9038d.STABLE;

    /* JADX INFO: renamed from: c */
    private static boolean f18404c;

    /* JADX INFO: renamed from: d */
    private static boolean f18405d;

    /* JADX INFO: renamed from: e */
    private static boolean f18406e;

    /* JADX INFO: renamed from: f */
    private static boolean f18407f;

    /* JADX INFO: renamed from: com.facebook.react.defaults.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18408a;

        static {
            int[] iArr = new int[EnumC9038d.values().length];
            try {
                iArr[EnumC9038d.EXPERIMENTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC9038d.CANARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC9038d.STABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f18408a = iArr;
        }
    }

    private C4549a() {
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m20191a() {
        return f18404c;
    }

    /* JADX INFO: renamed from: c */
    public static final void m20192c() {
        m20193d(true, true, true);
    }

    /* JADX INFO: renamed from: d */
    public static final void m20193d(boolean z10, boolean z11, boolean z12) {
        Pair pairM20194b = f18402a.m20194b(z10, z11, z12);
        boolean zBooleanValue = ((Boolean) pairM20194b.getFirst()).booleanValue();
        String str = (String) pairM20194b.getSecond();
        if (!zBooleanValue) {
            throw new IllegalStateException(str.toString());
        }
        int i10 = a.f18408a[f18403b.ordinal()];
        if (i10 == 1) {
            C1212b.m4528C(new C1217g());
        } else if (i10 == 2) {
            C1212b.m4528C(new C1216f());
        } else {
            if (i10 != 3) {
                throw new C8206k();
            }
            C1212b.m4528C(new C1218h());
        }
        f18404c = z11;
        f18405d = z10;
        f18406e = z11;
        f18407f = z12;
        C4551c.m20196a();
    }

    /* JADX INFO: renamed from: b */
    public final Pair m20194b(boolean z10, boolean z11, boolean z12) {
        if (z10 && z11 && z12) {
            return AbstractC8213r.m35247a(Boolean.TRUE, "");
        }
        return AbstractC8213r.m35247a(Boolean.FALSE, "You cannot load React Native with the New Architecture disabled. Please use DefaultNewArchitectureEntryPoint.load() instead of DefaultNewArchitectureEntryPoint.load(turboModulesEnabled=" + z10 + ", fabricEnabled=" + z11 + ", bridgelessEnabled=" + z12 + ")");
    }

    /* JADX INFO: renamed from: e */
    public final void m20195e(EnumC9038d enumC9038d) {
        Intrinsics.checkNotNullParameter(enumC9038d, "<set-?>");
        f18403b = enumC9038d;
    }
}
