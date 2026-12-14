package com.google.gson.internal.bind;

import com.google.gson.AbstractC5741r;
import com.google.gson.C5671d;
import com.google.gson.InterfaceC5742s;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import p030C5.AbstractC0313b;
import p030C5.C0314c;
import p030C5.InterfaceC0319h;
import p066F5.C0617a;
import p078G5.C0799a;
import p078G5.C0801c;
import p078G5.EnumC0800b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class CollectionTypeAdapterFactory implements InterfaceC5742s {

    /* JADX INFO: renamed from: a */
    private final C0314c f22051a;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.CollectionTypeAdapterFactory$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C5679a extends AbstractC5741r {

        /* JADX INFO: renamed from: a */
        private final AbstractC5741r f22052a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC0319h f22053b;

        public C5679a(C5671d c5671d, Type type, AbstractC5741r abstractC5741r, InterfaceC0319h interfaceC0319h) {
            this.f22052a = new C5728c(c5671d, abstractC5741r, type);
            this.f22053b = interfaceC0319h;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() == EnumC0800b.NULL) {
                c0799a.m3162B();
                return null;
            }
            Collection collection = (Collection) this.f22053b.mo1195a();
            c0799a.m3175z();
            while (c0799a.hasNext()) {
                collection.add(this.f22052a.mo24341b(c0799a));
            }
            c0799a.m3173w();
            return collection;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, Collection collection) throws IOException {
            if (collection == null) {
                c0801c.mo3204x0();
                return;
            }
            c0801c.mo3195h();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                this.f22052a.mo24342d(c0801c, it.next());
            }
            c0801c.mo3200o();
        }
    }

    public CollectionTypeAdapterFactory(C0314c c0314c) {
        this.f22051a = c0314c;
    }

    @Override // com.google.gson.InterfaceC5742s
    /* JADX INFO: renamed from: a */
    public AbstractC5741r mo24370a(C5671d c5671d, C0617a c0617a) {
        Type typeM2537d = c0617a.m2537d();
        Class clsM2536c = c0617a.m2536c();
        if (!Collection.class.isAssignableFrom(clsM2536c)) {
            return null;
        }
        Type typeM1177h = AbstractC0313b.m1177h(typeM2537d, clsM2536c);
        return new C5679a(c5671d, typeM1177h, c5671d.m24329k(C0617a.m2535b(typeM1177h)), this.f22051a.m1194a(c0617a));
    }
}
