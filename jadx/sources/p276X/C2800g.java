package p276X;

import androidx.datastore.preferences.protobuf.AbstractC3604a;
import androidx.datastore.preferences.protobuf.AbstractC3635t;
import androidx.datastore.preferences.protobuf.AbstractC3636u;
import androidx.datastore.preferences.protobuf.InterfaceC3589K;
import androidx.datastore.preferences.protobuf.InterfaceC3596S;
import java.util.List;

/* JADX INFO: renamed from: X.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2800g extends AbstractC3635t implements InterfaceC3589K {
    private static final C2800g DEFAULT_INSTANCE;
    private static volatile InterfaceC3596S PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private AbstractC3636u.b strings_ = AbstractC3635t.m15550t();

    /* JADX INFO: renamed from: X.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC3635t.a implements InterfaceC3589K {
        /* synthetic */ a(AbstractC2798e abstractC2798e) {
            this();
        }

        /* JADX INFO: renamed from: r */
        public a m10855r(Iterable iterable) {
            m15577m();
            ((C2800g) this.f14362b).m10850Q(iterable);
            return this;
        }

        private a() {
            super(C2800g.DEFAULT_INSTANCE);
        }
    }

    static {
        C2800g c2800g = new C2800g();
        DEFAULT_INSTANCE = c2800g;
        AbstractC3635t.m15547L(C2800g.class, c2800g);
    }

    private C2800g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public void m10850Q(Iterable iterable) {
        m10851R();
        AbstractC3604a.m14980e(iterable, this.strings_);
    }

    /* JADX INFO: renamed from: R */
    private void m10851R() {
        AbstractC3636u.b bVar = this.strings_;
        if (bVar.mo15069B()) {
            return;
        }
        this.strings_ = AbstractC3635t.m15543F(bVar);
    }

    /* JADX INFO: renamed from: S */
    public static C2800g m10852S() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: U */
    public static a m10853U() {
        return (a) DEFAULT_INSTANCE.m15565p();
    }

    /* JADX INFO: renamed from: T */
    public List m10854T() {
        return this.strings_;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3635t
    /* JADX INFO: renamed from: s */
    protected final Object mo10846s(AbstractC3635t.d dVar, Object obj, Object obj2) {
        InterfaceC3596S bVar;
        int i10 = AbstractC2798e.f9986a[dVar.ordinal()];
        AbstractC2798e abstractC2798e = null;
        switch (i10) {
            case 1:
                return new C2800g();
            case 2:
                return new a(abstractC2798e);
            case 3:
                return AbstractC3635t.m15544H(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3596S interfaceC3596S = PARSER;
                if (interfaceC3596S != null) {
                    return interfaceC3596S;
                }
                synchronized (C2800g.class) {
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
