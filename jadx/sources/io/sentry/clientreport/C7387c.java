package io.sentry.clientreport;

import io.sentry.AbstractC7487l;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.clientreport.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7387c implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private final Date f29036a;

    /* JADX INFO: renamed from: b */
    private final List f29037b;

    /* JADX INFO: renamed from: c */
    private Map f29038c;

    /* JADX INFO: renamed from: io.sentry.clientreport.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        /* JADX INFO: renamed from: c */
        private Exception m32014c(String str, ILogger iLogger) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            iLogger.mo30529b(EnumC7422f3.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7387c mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) throws Exception {
            ArrayList arrayList = new ArrayList();
            interfaceC7478j1.mo32315u();
            Date dateMo32301I0 = null;
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals("discarded_events")) {
                    arrayList.addAll(interfaceC7478j1.mo32316u1(iLogger, new C7391g.a()));
                } else if (strMo32320z0.equals("timestamp")) {
                    dateMo32301I0 = interfaceC7478j1.mo32301I0(iLogger);
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                }
            }
            interfaceC7478j1.mo32314q();
            if (dateMo32301I0 == null) {
                throw m32014c("timestamp", iLogger);
            }
            if (arrayList.isEmpty()) {
                throw m32014c("discarded_events", iLogger);
            }
            C7387c c7387c = new C7387c(dateMo32301I0, arrayList);
            c7387c.m32013b(map);
            return c7387c;
        }
    }

    public C7387c(Date date, List list) {
        this.f29036a = date;
        this.f29037b = list;
    }

    /* JADX INFO: renamed from: a */
    public List m32012a() {
        return this.f29037b;
    }

    /* JADX INFO: renamed from: b */
    public void m32013b(Map map) {
        this.f29038c = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("timestamp").mo32388c(AbstractC7487l.m32411h(this.f29036a));
        interfaceC7484k1.mo32397l("discarded_events").mo32394i(iLogger, this.f29037b);
        Map map = this.f29038c;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29038c.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
