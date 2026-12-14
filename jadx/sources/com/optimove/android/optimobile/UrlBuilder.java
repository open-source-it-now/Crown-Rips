package com.optimove.android.optimobile;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class UrlBuilder {
    private final Map<Service, String> baseUrlMap;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum Service {
        CRM,
        DDL,
        EVENTS,
        IAR,
        MEDIA,
        PUSH,
        OVERLAY_MESSAGING
    }

    UrlBuilder(Map<Service, String> map) {
        for (Service service : Service.values()) {
            if (!map.containsKey(service)) {
                throw new IllegalArgumentException("baseUrlMap must contain an entry for every Service entry");
            }
        }
        this.baseUrlMap = map;
    }

    public static Map<Service, String> defaultMapping(String str) {
        HashMap map = new HashMap(Service.values().length);
        map.put(Service.IAR, "https://iar.app.delivery");
        map.put(Service.PUSH, "https://push-" + str + ".kumulos.com");
        map.put(Service.CRM, "https://crm-" + str + ".kumulos.com");
        map.put(Service.EVENTS, "https://events-" + str + ".kumulos.com");
        map.put(Service.DDL, "https://links-" + str + ".kumulos.com");
        map.put(Service.MEDIA, "https://i-" + str + ".app.delivery");
        map.put(Service.OVERLAY_MESSAGING, "https://optimobile-overlay-srv-" + str + ".optimove.net");
        return map;
    }

    String urlForService(Service service, String str) {
        return this.baseUrlMap.get(service) + str;
    }
}
