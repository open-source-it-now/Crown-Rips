package io.sentry.android.replay.util;

import android.os.Build;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8206k;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: io.sentry.android.replay.util.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7333n {

    /* JADX INFO: renamed from: a */
    public static final C7333n f28853a = new C7333n();

    /* JADX INFO: renamed from: io.sentry.android.replay.util.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        SOC_MODEL,
        SOC_MANUFACTURER;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC8800a.m37687a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.util.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f28854a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.SOC_MODEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.SOC_MANUFACTURER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f28854a = iArr;
        }
    }

    private C7333n() {
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m31799b(C7333n c7333n, a aVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "";
        }
        return c7333n.m31800a(aVar, str);
    }

    /* JADX INFO: renamed from: a */
    public final String m31800a(a key, String defaultValue) {
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (Build.VERSION.SDK_INT < 31) {
            return defaultValue;
        }
        int i10 = b.f28854a[key.ordinal()];
        if (i10 == 1) {
            str = Build.SOC_MODEL;
        } else {
            if (i10 != 2) {
                throw new C8206k();
            }
            str = Build.SOC_MANUFACTURER;
        }
        Intrinsics.m34619d(str);
        return str;
    }
}
