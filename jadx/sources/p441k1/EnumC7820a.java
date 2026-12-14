package p441k1;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC7820a {
    MOBILE_APP_INSTALL,
    CUSTOM,
    OTHER;


    /* JADX INFO: renamed from: a */
    public static final a f30218a = new a(null);

    /* JADX INFO: renamed from: k1.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final EnumC7820a m33961a(String rawValue) {
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            if (Intrinsics.m34617b(rawValue, "MOBILE_APP_INSTALL")) {
                return EnumC7820a.MOBILE_APP_INSTALL;
            }
            return Intrinsics.m34617b(rawValue, "CUSTOM_APP_EVENTS") ? EnumC7820a.CUSTOM : EnumC7820a.OTHER;
        }

        private a() {
        }
    }
}
