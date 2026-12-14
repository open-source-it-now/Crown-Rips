package io.sentry;

import com.google.firebase.messaging.Constants;
import io.sentry.rrweb.AbstractC7618d;
import io.sentry.rrweb.C7615a;
import io.sentry.rrweb.C7619e;
import io.sentry.rrweb.C7620f;
import io.sentry.rrweb.C7621g;
import io.sentry.rrweb.C7623i;
import io.sentry.rrweb.C7624j;
import io.sentry.rrweb.EnumC7617c;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7704u;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.A1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6917A1 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private Integer f27482a;

    /* JADX INFO: renamed from: b */
    private List f27483b;

    /* JADX INFO: renamed from: c */
    private Map f27484c;

    /* JADX INFO: renamed from: io.sentry.A1$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f27485a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f27486b;

        static {
            int[] iArr = new int[EnumC7617c.values().length];
            f27486b = iArr;
            try {
                iArr[EnumC7617c.IncrementalSnapshot.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27486b[EnumC7617c.Meta.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27486b[EnumC7617c.Custom.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[AbstractC7618d.b.values().length];
            f27485a = iArr2;
            try {
                iArr2[AbstractC7618d.b.MouseInteraction.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f27485a[AbstractC7618d.b.TouchMove.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.A1$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C6917A1 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            C6917A1 c6917a1 = new C6917A1();
            interfaceC7478j1.mo32315u();
            ArrayList arrayList = null;
            HashMap map = null;
            Integer numMo32304Q = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals("segment_id")) {
                    numMo32304Q = interfaceC7478j1.mo32304Q();
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                }
            }
            interfaceC7478j1.mo32314q();
            interfaceC7478j1.mo32310m(true);
            List list = (List) interfaceC7478j1.mo32312n1();
            interfaceC7478j1.mo32310m(false);
            if (list != null) {
                arrayList = new ArrayList(list.size());
                for (Object obj : list) {
                    if (obj instanceof Map) {
                        Map map2 = (Map) obj;
                        C7704u c7704u = new C7704u(map2);
                        for (Map.Entry entry : map2.entrySet()) {
                            String str = (String) entry.getKey();
                            Object value = entry.getValue();
                            if (str.equals("type")) {
                                EnumC7617c enumC7617c = EnumC7617c.values()[((Integer) value).intValue()];
                                int i10 = a.f27486b[enumC7617c.ordinal()];
                                if (i10 == 1) {
                                    Map map3 = (Map) map2.get(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
                                    if (map3 == null) {
                                        map3 = Collections.EMPTY_MAP;
                                    }
                                    Integer num = (Integer) map3.get("source");
                                    if (num != null) {
                                        AbstractC7618d.b bVar = AbstractC7618d.b.values()[num.intValue()];
                                        int i11 = a.f27485a[bVar.ordinal()];
                                        if (i11 == 1) {
                                            arrayList.add(new C7619e.a().mo30240a(c7704u, iLogger));
                                        } else if (i11 != 2) {
                                            iLogger.mo30530c(EnumC7422f3.DEBUG, "Unsupported rrweb incremental snapshot type %s", bVar);
                                        } else {
                                            arrayList.add(new C7620f.a().mo30240a(c7704u, iLogger));
                                        }
                                    }
                                } else if (i10 == 2) {
                                    arrayList.add(new C7621g.a().mo30240a(c7704u, iLogger));
                                } else if (i10 != 3) {
                                    iLogger.mo30530c(EnumC7422f3.DEBUG, "Unsupported rrweb event type %s", enumC7617c);
                                } else {
                                    Map map4 = (Map) map2.get(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
                                    if (map4 == null) {
                                        map4 = Collections.EMPTY_MAP;
                                    }
                                    String str2 = (String) map4.get("tag");
                                    if (str2 != null) {
                                        switch (str2) {
                                            case "performanceSpan":
                                                arrayList.add(new C7623i.a().mo30240a(c7704u, iLogger));
                                                break;
                                            case "video":
                                                arrayList.add(new C7624j.a().mo30240a(c7704u, iLogger));
                                                break;
                                            case "breadcrumb":
                                                arrayList.add(new C7615a.a().mo30240a(c7704u, iLogger));
                                                break;
                                            default:
                                                iLogger.mo30530c(EnumC7422f3.DEBUG, "Unsupported rrweb event type %s", enumC7617c);
                                                break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            c6917a1.m30238c(numMo32304Q);
            c6917a1.m30237b(arrayList);
            c6917a1.m30239d(map);
            return c6917a1;
        }
    }

    /* JADX INFO: renamed from: a */
    public List m30236a() {
        return this.f27483b;
    }

    /* JADX INFO: renamed from: b */
    public void m30237b(List list) {
        this.f27483b = list;
    }

    /* JADX INFO: renamed from: c */
    public void m30238c(Integer num) {
        this.f27482a = num;
    }

    /* JADX INFO: renamed from: d */
    public void m30239d(Map map) {
        this.f27484c = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6917A1.class == obj.getClass()) {
            C6917A1 c6917a1 = (C6917A1) obj;
            if (AbstractC7706w.m33456a(this.f27482a, c6917a1.f27482a) && AbstractC7706w.m33456a(this.f27483b, c6917a1.f27483b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f27482a, this.f27483b);
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f27482a != null) {
            interfaceC7484k1.mo32397l("segment_id").mo32393h(this.f27482a);
        }
        Map map = this.f27484c;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f27484c.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
        interfaceC7484k1.mo32398m(true);
        if (this.f27482a != null) {
            interfaceC7484k1.mo32391f("\n");
        }
        List list = this.f27483b;
        if (list != null) {
            interfaceC7484k1.mo32394i(iLogger, list);
        }
        interfaceC7484k1.mo32398m(false);
    }
}
