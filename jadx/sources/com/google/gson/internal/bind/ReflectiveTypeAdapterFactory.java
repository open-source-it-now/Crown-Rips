package com.google.gson.internal.bind;

import com.google.gson.AbstractC5741r;
import com.google.gson.C5671d;
import com.google.gson.C5737n;
import com.google.gson.InterfaceC5670c;
import com.google.gson.InterfaceC5742s;
import com.google.gson.internal.Excluder;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p018B5.InterfaceC0174b;
import p018B5.InterfaceC0175c;
import p030C5.AbstractC0313b;
import p030C5.AbstractC0321j;
import p030C5.C0314c;
import p030C5.InterfaceC0319h;
import p054E5.AbstractC0525b;
import p066F5.C0617a;
import p078G5.C0799a;
import p078G5.C0801c;
import p078G5.EnumC0800b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectiveTypeAdapterFactory implements InterfaceC5742s {

    /* JADX INFO: renamed from: a */
    private final C0314c f22072a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC5670c f22073b;

    /* JADX INFO: renamed from: c */
    private final Excluder f22074c;

    /* JADX INFO: renamed from: d */
    private final JsonAdapterAnnotationTypeAdapterFactory f22075d;

    /* JADX INFO: renamed from: e */
    private final AbstractC0525b f22076e = AbstractC0525b.m2115a();

    /* JADX INFO: renamed from: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5686a extends AbstractC5688c {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Field f22077d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ boolean f22078e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ AbstractC5741r f22079f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ C5671d f22080g;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ C0617a f22081h;

        /* JADX INFO: renamed from: i */
        final /* synthetic */ boolean f22082i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5686a(String str, boolean z10, boolean z11, Field field, boolean z12, AbstractC5741r abstractC5741r, C5671d c5671d, C0617a c0617a, boolean z13) {
            super(str, z10, z11);
            this.f22077d = field;
            this.f22078e = z12;
            this.f22079f = abstractC5741r;
            this.f22080g = c5671d;
            this.f22081h = c0617a;
            this.f22082i = z13;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.AbstractC5688c
        /* JADX INFO: renamed from: a */
        void mo24396a(C0799a c0799a, Object obj) throws IllegalAccessException {
            Object objMo24341b = this.f22079f.mo24341b(c0799a);
            if (objMo24341b == null && this.f22082i) {
                return;
            }
            this.f22077d.set(obj, objMo24341b);
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.AbstractC5688c
        /* JADX INFO: renamed from: b */
        void mo24397b(C0801c c0801c, Object obj) throws IllegalAccessException {
            (this.f22078e ? this.f22079f : new C5728c(this.f22080g, this.f22079f, this.f22081h.m2537d())).mo24342d(c0801c, this.f22077d.get(obj));
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.AbstractC5688c
        /* JADX INFO: renamed from: c */
        public boolean mo24398c(Object obj) {
            return this.f22087b && this.f22077d.get(obj) != obj;
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C5687b extends AbstractC5741r {

        /* JADX INFO: renamed from: a */
        private final InterfaceC0319h f22084a;

        /* JADX INFO: renamed from: b */
        private final Map f22085b;

        C5687b(InterfaceC0319h interfaceC0319h, Map map) {
            this.f22084a = interfaceC0319h;
            this.f22085b = map;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: b */
        public Object mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() == EnumC0800b.NULL) {
                c0799a.m3162B();
                return null;
            }
            Object objMo1195a = this.f22084a.mo1195a();
            try {
                c0799a.m3171u();
                while (c0799a.hasNext()) {
                    AbstractC5688c abstractC5688c = (AbstractC5688c) this.f22085b.get(c0799a.m3176z0());
                    if (abstractC5688c == null || !abstractC5688c.f22088c) {
                        c0799a.m3164O();
                    } else {
                        abstractC5688c.mo24396a(c0799a, objMo1195a);
                    }
                }
                c0799a.m3169q();
                return objMo1195a;
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            } catch (IllegalStateException e11) {
                throw new C5737n(e11);
            }
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: d */
        public void mo24342d(C0801c c0801c, Object obj) throws IOException {
            if (obj == null) {
                c0801c.mo3204x0();
                return;
            }
            c0801c.mo3196i();
            try {
                for (AbstractC5688c abstractC5688c : this.f22085b.values()) {
                    if (abstractC5688c.mo24398c(obj)) {
                        c0801c.mo3189F(abstractC5688c.f22086a);
                        abstractC5688c.mo24397b(c0801c, obj);
                    }
                }
                c0801c.mo3201p();
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static abstract class AbstractC5688c {

        /* JADX INFO: renamed from: a */
        final String f22086a;

        /* JADX INFO: renamed from: b */
        final boolean f22087b;

        /* JADX INFO: renamed from: c */
        final boolean f22088c;

        protected AbstractC5688c(String str, boolean z10, boolean z11) {
            this.f22086a = str;
            this.f22087b = z10;
            this.f22088c = z11;
        }

        /* JADX INFO: renamed from: a */
        abstract void mo24396a(C0799a c0799a, Object obj);

        /* JADX INFO: renamed from: b */
        abstract void mo24397b(C0801c c0801c, Object obj);

        /* JADX INFO: renamed from: c */
        abstract boolean mo24398c(Object obj);
    }

    public ReflectiveTypeAdapterFactory(C0314c c0314c, InterfaceC5670c interfaceC5670c, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory) {
        this.f22072a = c0314c;
        this.f22073b = interfaceC5670c;
        this.f22074c = excluder;
        this.f22075d = jsonAdapterAnnotationTypeAdapterFactory;
    }

    /* JADX INFO: renamed from: b */
    private AbstractC5688c m24391b(C5671d c5671d, Field field, String str, C0617a c0617a, boolean z10, boolean z11) {
        boolean zM1221a = AbstractC0321j.m1221a(c0617a.m2536c());
        InterfaceC0174b interfaceC0174b = (InterfaceC0174b) field.getAnnotation(InterfaceC0174b.class);
        AbstractC5741r abstractC5741rM24380b = interfaceC0174b != null ? this.f22075d.m24380b(this.f22072a, c5671d, c0617a, interfaceC0174b) : null;
        boolean z12 = abstractC5741rM24380b != null;
        if (abstractC5741rM24380b == null) {
            abstractC5741rM24380b = c5671d.m24329k(c0617a);
        }
        return new C5686a(str, z10, z11, field, z12, abstractC5741rM24380b, c5671d, c0617a, zM1221a);
    }

    /* JADX INFO: renamed from: d */
    static boolean m24392d(Field field, boolean z10, Excluder excluder) {
        return (excluder.m24372c(field.getType(), z10) || excluder.m24373f(field, z10)) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    private Map m24393e(C5671d c5671d, C0617a c0617a, Class cls) {
        C0617a c0617a2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls.isInterface()) {
            Type typeM2537d = c0617a.m2537d();
            C0617a c0617aM2535b = c0617a;
            Class clsM2536c = cls;
            while (clsM2536c != Object.class) {
                Field[] declaredFields = clsM2536c.getDeclaredFields();
                int length = declaredFields.length;
                boolean z10 = false;
                int i10 = 0;
                ReflectiveTypeAdapterFactory reflectiveTypeAdapterFactory = this;
                while (i10 < length) {
                    Field field = declaredFields[i10];
                    boolean zM24395c = reflectiveTypeAdapterFactory.m24395c(field, true);
                    boolean zM24395c2 = reflectiveTypeAdapterFactory.m24395c(field, z10);
                    if (zM24395c || zM24395c2) {
                        reflectiveTypeAdapterFactory.f22076e.mo2114b(field);
                        Type typeM1185p = AbstractC0313b.m1185p(c0617aM2535b.m2537d(), clsM2536c, field.getGenericType());
                        List listM24394f = reflectiveTypeAdapterFactory.m24394f(field);
                        int size = listM24394f.size();
                        AbstractC5688c abstractC5688c = null;
                        ReflectiveTypeAdapterFactory reflectiveTypeAdapterFactory2 = reflectiveTypeAdapterFactory;
                        List list = listM24394f;
                        for (int i11 = z10; i11 < size; i11++) {
                            String str = (String) list.get(i11);
                            if (i11 != 0) {
                                zM24395c = false;
                            }
                            int i12 = size;
                            List list2 = list;
                            C0617a c0617a3 = c0617aM2535b;
                            AbstractC5688c abstractC5688c2 = abstractC5688c;
                            boolean z11 = zM24395c;
                            AbstractC5688c abstractC5688c3 = (AbstractC5688c) linkedHashMap.put(str, reflectiveTypeAdapterFactory2.m24391b(c5671d, field, str, C0617a.m2535b(typeM1185p), z11, zM24395c2));
                            if (abstractC5688c2 != null) {
                                abstractC5688c3 = abstractC5688c2;
                            }
                            c0617aM2535b = c0617a3;
                            zM24395c = z11;
                            list = list2;
                            size = i12;
                            abstractC5688c = abstractC5688c3;
                            reflectiveTypeAdapterFactory2 = this;
                        }
                        c0617a2 = c0617aM2535b;
                        AbstractC5688c abstractC5688c4 = abstractC5688c;
                        if (abstractC5688c4 != null) {
                            throw new IllegalArgumentException(typeM2537d + " declares multiple JSON fields named " + abstractC5688c4.f22086a);
                        }
                    } else {
                        c0617a2 = c0617aM2535b;
                    }
                    i10++;
                    z10 = false;
                    reflectiveTypeAdapterFactory = this;
                    c0617aM2535b = c0617a2;
                }
                c0617aM2535b = C0617a.m2535b(AbstractC0313b.m1185p(c0617aM2535b.m2537d(), clsM2536c, clsM2536c.getGenericSuperclass()));
                clsM2536c = c0617aM2535b.m2536c();
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: f */
    private List m24394f(Field field) {
        InterfaceC0175c interfaceC0175c = (InterfaceC0175c) field.getAnnotation(InterfaceC0175c.class);
        if (interfaceC0175c == null) {
            return Collections.singletonList(this.f22073b.mo24317a(field));
        }
        String strValue = interfaceC0175c.value();
        String[] strArrAlternate = interfaceC0175c.alternate();
        if (strArrAlternate.length == 0) {
            return Collections.singletonList(strValue);
        }
        ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
        arrayList.add(strValue);
        for (String str : strArrAlternate) {
            arrayList.add(str);
        }
        return arrayList;
    }

    @Override // com.google.gson.InterfaceC5742s
    /* JADX INFO: renamed from: a */
    public AbstractC5741r mo24370a(C5671d c5671d, C0617a c0617a) {
        Class clsM2536c = c0617a.m2536c();
        if (Object.class.isAssignableFrom(clsM2536c)) {
            return new C5687b(this.f22072a.m1194a(c0617a), m24393e(c5671d, c0617a, clsM2536c));
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m24395c(Field field, boolean z10) {
        return m24392d(field, z10, this.f22074c);
    }
}
