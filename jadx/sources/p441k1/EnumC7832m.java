package p441k1;

import com.appsflyer.AdRevenueScheme;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k1.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC7832m {
    EVENT_TIME("_logTime"),
    EVENT_NAME("_eventName"),
    VALUE_TO_SUM("_valueToSum"),
    CONTENT_IDS("fb_content_id"),
    CONTENTS("fb_content"),
    CONTENT_TYPE("fb_content_type"),
    DESCRIPTION("fb_description"),
    LEVEL("fb_level"),
    MAX_RATING_VALUE("fb_max_rating_value"),
    NUM_ITEMS("fb_num_items"),
    PAYMENT_INFO_AVAILABLE("fb_payment_info_available"),
    REGISTRATION_METHOD("fb_registration_method"),
    SEARCH_STRING("fb_search_string"),
    SUCCESS("fb_success"),
    ORDER_ID("fb_order_id"),
    AD_TYPE(AdRevenueScheme.AD_TYPE),
    CURRENCY("fb_currency");


    /* JADX INFO: renamed from: b */
    public static final a f30343b = new a(null);

    /* JADX INFO: renamed from: a */
    private final String f30362a;

    /* JADX INFO: renamed from: k1.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final EnumC7832m m34022a(String rawValue) {
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            for (EnumC7832m enumC7832m : EnumC7832m.values()) {
                if (Intrinsics.m34617b(enumC7832m.m34021b(), rawValue)) {
                    return enumC7832m;
                }
            }
            return null;
        }

        private a() {
        }
    }

    EnumC7832m(String str) {
        this.f30362a = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m34021b() {
        return this.f30362a;
    }
}
