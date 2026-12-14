package com.google.gson.internal.bind;

import com.google.gson.AbstractC5741r;
import com.google.gson.C5671d;
import com.google.gson.EnumC5739p;
import com.google.gson.InterfaceC5740q;
import com.google.gson.InterfaceC5742s;
import java.io.IOException;
import java.util.ArrayList;
import p030C5.C0318g;
import p066F5.C0617a;
import p078G5.C0799a;
import p078G5.C0801c;
import p078G5.EnumC0800b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class ObjectTypeAdapter extends AbstractC5741r {

    /* JADX INFO: renamed from: c */
    private static final InterfaceC5742s f22067c = m24390f(EnumC5739p.f22193a);

    /* JADX INFO: renamed from: a */
    private final C5671d f22068a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC5740q f22069b;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.ObjectTypeAdapter$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class C5685a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f22071a;

        static {
            int[] iArr = new int[EnumC0800b.values().length];
            f22071a = iArr;
            try {
                iArr[EnumC0800b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22071a[EnumC0800b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22071a[EnumC0800b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22071a[EnumC0800b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22071a[EnumC0800b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22071a[EnumC0800b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC5742s m24389e(InterfaceC5740q interfaceC5740q) {
        return interfaceC5740q == EnumC5739p.f22193a ? f22067c : m24390f(interfaceC5740q);
    }

    /* JADX INFO: renamed from: f */
    private static InterfaceC5742s m24390f(final InterfaceC5740q interfaceC5740q) {
        return new InterfaceC5742s() { // from class: com.google.gson.internal.bind.ObjectTypeAdapter.1
            @Override // com.google.gson.InterfaceC5742s
            /* JADX INFO: renamed from: a */
            public AbstractC5741r mo24370a(C5671d c5671d, C0617a c0617a) {
                if (c0617a.m2536c() == Object.class) {
                    return new ObjectTypeAdapter(c5671d, interfaceC5740q);
                }
                return null;
            }
        };
    }

    @Override // com.google.gson.AbstractC5741r
    /* JADX INFO: renamed from: b */
    public Object mo24341b(C0799a c0799a) throws IOException {
        switch (C5685a.f22071a[c0799a.m3174x0().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                c0799a.m3175z();
                while (c0799a.hasNext()) {
                    arrayList.add(mo24341b(c0799a));
                }
                c0799a.m3173w();
                return arrayList;
            case 2:
                C0318g c0318g = new C0318g();
                c0799a.m3171u();
                while (c0799a.hasNext()) {
                    c0318g.put(c0799a.m3176z0(), mo24341b(c0799a));
                }
                c0799a.m3169q();
                return c0318g;
            case 3:
                return c0799a.m3163I();
            case 4:
                return this.f22069b.mo24480a(c0799a);
            case 5:
                return Boolean.valueOf(c0799a.m3172v());
            case 6:
                c0799a.m3162B();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.AbstractC5741r
    /* JADX INFO: renamed from: d */
    public void mo24342d(C0801c c0801c, Object obj) throws IOException {
        if (obj == null) {
            c0801c.mo3204x0();
            return;
        }
        AbstractC5741r abstractC5741rM24330l = this.f22068a.m24330l(obj.getClass());
        if (!(abstractC5741rM24330l instanceof ObjectTypeAdapter)) {
            abstractC5741rM24330l.mo24342d(c0801c, obj);
        } else {
            c0801c.mo3196i();
            c0801c.mo3201p();
        }
    }

    private ObjectTypeAdapter(C5671d c5671d, InterfaceC5740q interfaceC5740q) {
        this.f22068a = c5671d;
        this.f22069b = interfaceC5740q;
    }
}
