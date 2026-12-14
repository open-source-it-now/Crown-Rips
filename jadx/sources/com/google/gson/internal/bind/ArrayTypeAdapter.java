package com.google.gson.internal.bind;

import com.google.gson.AbstractC5741r;
import com.google.gson.C5671d;
import com.google.gson.InterfaceC5742s;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import p030C5.AbstractC0313b;
import p066F5.C0617a;
import p078G5.C0799a;
import p078G5.C0801c;
import p078G5.EnumC0800b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class ArrayTypeAdapter extends AbstractC5741r {

    /* JADX INFO: renamed from: c */
    public static final InterfaceC5742s f22048c = new InterfaceC5742s() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter.1
        @Override // com.google.gson.InterfaceC5742s
        /* JADX INFO: renamed from: a */
        public AbstractC5741r mo24370a(C5671d c5671d, C0617a c0617a) {
            Type typeM2537d = c0617a.m2537d();
            if (!(typeM2537d instanceof GenericArrayType) && (!(typeM2537d instanceof Class) || !((Class) typeM2537d).isArray())) {
                return null;
            }
            Type typeM1176g = AbstractC0313b.m1176g(typeM2537d);
            return new ArrayTypeAdapter(c5671d, c5671d.m24329k(C0617a.m2535b(typeM1176g)), AbstractC0313b.m1180k(typeM1176g));
        }
    };

    /* JADX INFO: renamed from: a */
    private final Class f22049a;

    /* JADX INFO: renamed from: b */
    private final AbstractC5741r f22050b;

    public ArrayTypeAdapter(C5671d c5671d, AbstractC5741r abstractC5741r, Class cls) {
        this.f22050b = new C5728c(c5671d, abstractC5741r, cls);
        this.f22049a = cls;
    }

    @Override // com.google.gson.AbstractC5741r
    /* JADX INFO: renamed from: b */
    public Object mo24341b(C0799a c0799a) throws IOException {
        if (c0799a.m3174x0() == EnumC0800b.NULL) {
            c0799a.m3162B();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c0799a.m3175z();
        while (c0799a.hasNext()) {
            arrayList.add(this.f22050b.mo24341b(c0799a));
        }
        c0799a.m3173w();
        int size = arrayList.size();
        Object objNewInstance = Array.newInstance((Class<?>) this.f22049a, size);
        for (int i10 = 0; i10 < size; i10++) {
            Array.set(objNewInstance, i10, arrayList.get(i10));
        }
        return objNewInstance;
    }

    @Override // com.google.gson.AbstractC5741r
    /* JADX INFO: renamed from: d */
    public void mo24342d(C0801c c0801c, Object obj) throws IOException {
        if (obj == null) {
            c0801c.mo3204x0();
            return;
        }
        c0801c.mo3195h();
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            this.f22050b.mo24342d(c0801c, Array.get(obj, i10));
        }
        c0801c.mo3200o();
    }
}
