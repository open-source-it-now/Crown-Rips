package p276X;

import androidx.datastore.preferences.protobuf.AbstractC3625k0;
import androidx.datastore.preferences.protobuf.AbstractC3635t;
import androidx.datastore.preferences.protobuf.C3581C;
import androidx.datastore.preferences.protobuf.C3582D;
import androidx.datastore.preferences.protobuf.InterfaceC3589K;
import androidx.datastore.preferences.protobuf.InterfaceC3596S;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: X.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2799f extends AbstractC3635t implements InterfaceC3589K {
    private static final C2799f DEFAULT_INSTANCE;
    private static volatile InterfaceC3596S PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private C3582D preferences_ = C3582D.m14816e();

    /* JADX INFO: renamed from: X.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC3635t.a implements InterfaceC3589K {
        /* synthetic */ a(AbstractC2798e abstractC2798e) {
            this();
        }

        /* JADX INFO: renamed from: r */
        public a m10847r(String str, C2801h c2801h) {
            str.getClass();
            c2801h.getClass();
            m15577m();
            ((C2799f) this.f14362b).m10840Q().put(str, c2801h);
            return this;
        }

        private a() {
            super(C2799f.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: X.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        static final C3581C f9987a = C3581C.m14809d(AbstractC3625k0.b.f14253q, "", AbstractC3625k0.b.f14255s, C2801h.m10865Z());
    }

    static {
        C2799f c2799f = new C2799f();
        DEFAULT_INSTANCE = c2799f;
        AbstractC3635t.m15547L(C2799f.class, c2799f);
    }

    private C2799f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public Map m10840Q() {
        return m10841S();
    }

    /* JADX INFO: renamed from: S */
    private C3582D m10841S() {
        if (!this.preferences_.m14820k()) {
            this.preferences_ = this.preferences_.m14823n();
        }
        return this.preferences_;
    }

    /* JADX INFO: renamed from: T */
    private C3582D m10842T() {
        return this.preferences_;
    }

    /* JADX INFO: renamed from: U */
    public static a m10843U() {
        return (a) DEFAULT_INSTANCE.m15565p();
    }

    /* JADX INFO: renamed from: V */
    public static C2799f m10844V(InputStream inputStream) {
        return (C2799f) AbstractC3635t.m15545J(DEFAULT_INSTANCE, inputStream);
    }

    /* JADX INFO: renamed from: R */
    public Map m10845R() {
        return Collections.unmodifiableMap(m10842T());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3635t
    /* JADX INFO: renamed from: s */
    protected final Object mo10846s(AbstractC3635t.d dVar, Object obj, Object obj2) {
        InterfaceC3596S bVar;
        int i10 = AbstractC2798e.f9986a[dVar.ordinal()];
        AbstractC2798e abstractC2798e = null;
        switch (i10) {
            case 1:
                return new C2799f();
            case 2:
                return new a(abstractC2798e);
            case 3:
                return AbstractC3635t.m15544H(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", b.f9987a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3596S interfaceC3596S = PARSER;
                if (interfaceC3596S != null) {
                    return interfaceC3596S;
                }
                synchronized (C2799f.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC3635t.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
