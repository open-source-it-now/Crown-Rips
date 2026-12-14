package p441k1;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC7821b {
    ANON_ID("anon_id"),
    APP_USER_ID("app_user_id"),
    ADVERTISER_ID("advertiser_id"),
    PAGE_ID("page_id"),
    PAGE_SCOPED_USER_ID("page_scoped_user_id"),
    USER_DATA("ud"),
    ADV_TE("advertiser_tracking_enabled"),
    APP_TE("application_tracking_enabled"),
    CONSIDER_VIEWS("consider_views"),
    DEVICE_TOKEN("device_token"),
    EXT_INFO("extInfo"),
    INCLUDE_DWELL_DATA("include_dwell_data"),
    INCLUDE_VIDEO_DATA("include_video_data"),
    INSTALL_REFERRER("install_referrer"),
    INSTALLER_PACKAGE("installer_package"),
    RECEIPT_DATA("receipt_data"),
    URL_SCHEMES("url_schemes"),
    ADD_TO_MESSAGING_CUSTOMER_BASE_FOR_WHATSAPP("add_to_messaging_customer_base_for_whatsapp");


    /* JADX INFO: renamed from: b */
    public static final a f30224b = new a(null);

    /* JADX INFO: renamed from: a */
    private final String f30243a;

    /* JADX INFO: renamed from: k1.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final EnumC7821b m33964a(String rawValue) {
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            for (EnumC7821b enumC7821b : EnumC7821b.values()) {
                if (Intrinsics.m34617b(enumC7821b.m33963b(), rawValue)) {
                    return enumC7821b;
                }
            }
            return null;
        }

        private a() {
        }
    }

    EnumC7821b(String str) {
        this.f30243a = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m33963b() {
        return this.f30243a;
    }
}
