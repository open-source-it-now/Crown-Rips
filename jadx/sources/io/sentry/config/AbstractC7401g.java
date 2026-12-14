package io.sentry.config;

import io.sentry.C7351b4;
import java.util.ArrayList;
import java.util.Properties;

/* JADX INFO: renamed from: io.sentry.config.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7401g {
    /* JADX INFO: renamed from: a */
    public static InterfaceC7400f m32043a() {
        Properties propertiesM32036a;
        Properties propertiesM32036a2;
        C7351b4 c7351b4 = new C7351b4();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C7403i());
        arrayList.add(new C7398d());
        String property = System.getProperty("sentry.properties.file");
        if (property != null && (propertiesM32036a2 = new C7399e(property, c7351b4).m32036a()) != null) {
            arrayList.add(new C7402h(propertiesM32036a2));
        }
        String str = System.getenv("SENTRY_PROPERTIES_FILE");
        if (str != null && (propertiesM32036a = new C7399e(str, c7351b4).m32036a()) != null) {
            arrayList.add(new C7402h(propertiesM32036a));
        }
        Properties propertiesM32034a = new C7396b(c7351b4).m32034a();
        if (propertiesM32034a != null) {
            arrayList.add(new C7402h(propertiesM32034a));
        }
        Properties propertiesM32036a3 = new C7399e("sentry.properties", c7351b4, false).m32036a();
        if (propertiesM32036a3 != null) {
            arrayList.add(new C7402h(propertiesM32036a3));
        }
        return new C7397c(arrayList);
    }
}
