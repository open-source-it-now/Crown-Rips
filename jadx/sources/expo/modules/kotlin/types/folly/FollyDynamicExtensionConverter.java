package expo.modules.kotlin.types.folly;

import android.util.ArrayMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p548s7.C8999a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m34231d2 = {"Lexpo/modules/kotlin/types/folly/FollyDynamicExtensionConverter;", "", "<init>", "()V", "a", "expo-modules-core_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class FollyDynamicExtensionConverter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b */
    private static final ArrayMap f23959b = new ArrayMap();

    /* JADX INFO: renamed from: c */
    private static int f23960c;

    /* JADX INFO: renamed from: expo.modules.kotlin.types.folly.FollyDynamicExtensionConverter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized Object get(String payload) {
            String strSubstring;
            Intrinsics.checkNotNullParameter(payload, "payload");
            if (!StringsKt.m35015K(payload, "__expo_dynamic_extension__#", false, 2, null)) {
                throw new C8999a();
            }
            strSubstring = payload.substring(27);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return FollyDynamicExtensionConverter.f23959b.remove(Integer.valueOf(Integer.parseInt(strSubstring)));
        }

        public final synchronized String put(Object any) {
            int i10;
            Intrinsics.checkNotNullParameter(any, "any");
            i10 = FollyDynamicExtensionConverter.f23960c;
            FollyDynamicExtensionConverter.f23960c = i10 + 1;
            FollyDynamicExtensionConverter.f23959b.put(Integer.valueOf(i10), any);
            return "__expo_dynamic_extension__#" + i10;
        }

        private Companion() {
        }
    }

    public static final synchronized Object get(String str) {
        return INSTANCE.get(str);
    }

    public static final synchronized String put(Object obj) {
        return INSTANCE.put(obj);
    }
}
