package com.google.gson.internal.bind;

import com.google.gson.AbstractC5674g;
import com.google.gson.AbstractC5741r;
import com.google.gson.C5671d;
import com.google.gson.C5735l;
import com.google.gson.C5737n;
import com.google.gson.InterfaceC5742s;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import p030C5.AbstractC0313b;
import p030C5.AbstractC0316e;
import p030C5.AbstractC0322k;
import p030C5.C0314c;
import p030C5.InterfaceC0319h;
import p066F5.C0617a;
import p078G5.C0799a;
import p078G5.C0801c;
import p078G5.EnumC0800b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class MapTypeAdapterFactory implements InterfaceC5742s {

    /* JADX INFO: renamed from: a */
    private final C0314c f22057a;

    /* JADX INFO: renamed from: b */
    final boolean f22058b;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.MapTypeAdapterFactory$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class C5681a extends AbstractC5741r {

        /* JADX INFO: renamed from: a */
        private final AbstractC5741r f22059a;

        /* JADX INFO: renamed from: b */
        private final AbstractC5741r f22060b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC0319h f22061c;

        public C5681a(C5671d c5671d, Type type, AbstractC5741r abstractC5741r, Type type2, AbstractC5741r abstractC5741r2, InterfaceC0319h interfaceC0319h) {
            this.f22059a = new C5728c(c5671d, abstractC5741r, type);
            this.f22060b = new C5728c(c5671d, abstractC5741r2, type2);
            this.f22061c = interfaceC0319h;
        }

        /* JADX INFO: renamed from: e */
        private String m24382e(AbstractC5674g abstractC5674g) {
            if (!abstractC5674g.m24361i()) {
                if (abstractC5674g.m24359f()) {
                    return "null";
                }
                throw new AssertionError();
            }
            C5735l c5735lM24357d = abstractC5674g.m24357d();
            if (c5735lM24357d.m24478r()) {
                return String.valueOf(c5735lM24357d.m24475l());
            }
            if (c5735lM24357d.m24477n()) {
                return Boolean.toString(c5735lM24357d.m24474k());
            }
            if (c5735lM24357d.m24479s()) {
                return c5735lM24357d.m24476m();
            }
            throw new AssertionError();
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map mo24341b(C0799a c0799a) throws IOException {
            EnumC0800b enumC0800bM3174x0 = c0799a.m3174x0();
            if (enumC0800bM3174x0 == EnumC0800b.NULL) {
                c0799a.m3162B();
                return null;
            }
            Map map = (Map) this.f22061c.mo1195a();
            if (enumC0800bM3174x0 != EnumC0800b.BEGIN_ARRAY) {
                c0799a.m3171u();
                while (c0799a.hasNext()) {
                    AbstractC0316e.f1230a.mo1202a(c0799a);
                    Object objMo24341b = this.f22059a.mo24341b(c0799a);
                    if (map.put(objMo24341b, this.f22060b.mo24341b(c0799a)) != null) {
                        throw new C5737n("duplicate key: " + objMo24341b);
                    }
                }
                c0799a.m3169q();
                return map;
            }
            c0799a.m3175z();
            while (c0799a.hasNext()) {
                c0799a.m3175z();
                Object objMo24341b2 = this.f22059a.mo24341b(c0799a);
                if (map.put(objMo24341b2, this.f22060b.mo24341b(c0799a)) != null) {
                    throw new C5737n("duplicate key: " + objMo24341b2);
                }
                c0799a.m3173w();
            }
            c0799a.m3173w();
            return map;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, Map map) throws IOException {
            if (map == null) {
                c0801c.mo3204x0();
                return;
            }
            if (!MapTypeAdapterFactory.this.f22058b) {
                c0801c.mo3196i();
                for (Map.Entry entry : map.entrySet()) {
                    c0801c.mo3189F(String.valueOf(entry.getKey()));
                    this.f22060b.mo24342d(c0801c, entry.getValue());
                }
                c0801c.mo3201p();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i10 = 0;
            boolean z10 = false;
            for (Map.Entry entry2 : map.entrySet()) {
                AbstractC5674g abstractC5674gM24484c = this.f22059a.m24484c(entry2.getKey());
                arrayList.add(abstractC5674gM24484c);
                arrayList2.add(entry2.getValue());
                z10 |= abstractC5674gM24484c.m24358e() || abstractC5674gM24484c.m24360g();
            }
            if (!z10) {
                c0801c.mo3196i();
                int size = arrayList.size();
                while (i10 < size) {
                    c0801c.mo3189F(m24382e((AbstractC5674g) arrayList.get(i10)));
                    this.f22060b.mo24342d(c0801c, arrayList2.get(i10));
                    i10++;
                }
                c0801c.mo3201p();
                return;
            }
            c0801c.mo3195h();
            int size2 = arrayList.size();
            while (i10 < size2) {
                c0801c.mo3195h();
                AbstractC0322k.m1223a((AbstractC5674g) arrayList.get(i10), c0801c);
                this.f22060b.mo24342d(c0801c, arrayList2.get(i10));
                c0801c.mo3200o();
                i10++;
            }
            c0801c.mo3200o();
        }
    }

    public MapTypeAdapterFactory(C0314c c0314c, boolean z10) {
        this.f22057a = c0314c;
        this.f22058b = z10;
    }

    /* JADX INFO: renamed from: b */
    private AbstractC5741r m24381b(C5671d c5671d, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? TypeAdapters.f22126f : c5671d.m24329k(C0617a.m2535b(type));
    }

    @Override // com.google.gson.InterfaceC5742s
    /* JADX INFO: renamed from: a */
    public AbstractC5741r mo24370a(C5671d c5671d, C0617a c0617a) {
        Type typeM2537d = c0617a.m2537d();
        if (!Map.class.isAssignableFrom(c0617a.m2536c())) {
            return null;
        }
        Type[] typeArrM1179j = AbstractC0313b.m1179j(typeM2537d, AbstractC0313b.m1180k(typeM2537d));
        return new C5681a(c5671d, typeArrM1179j[0], m24381b(c5671d, typeArrM1179j[0]), typeArrM1179j[1], c5671d.m24329k(C0617a.m2535b(typeArrM1179j[1])), this.f22057a.m1194a(c0617a));
    }
}
