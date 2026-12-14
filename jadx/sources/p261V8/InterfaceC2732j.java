package p261V8;

import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1398g0;
import p141L8.InterfaceC1407l;
import p336b9.InterfaceC4019g;
import p336b9.InterfaceC4024l;
import p336b9.InterfaceC4026n;
import p336b9.InterfaceC4029q;
import p449k9.C7919c;

/* JADX INFO: renamed from: V8.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC2732j {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC2732j f9752a = new a();

    /* JADX INFO: renamed from: V8.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a implements InterfaceC2732j {
        a() {
        }

        /* JADX INFO: renamed from: f */
        private static /* synthetic */ void m10636f(int i10) {
            Object[] objArr = new Object[3];
            switch (i10) {
                case 1:
                    objArr[0] = "member";
                    break;
                case 2:
                case 4:
                case 6:
                case 8:
                    objArr[0] = "descriptor";
                    break;
                case 3:
                    objArr[0] = "element";
                    break;
                case 5:
                    objArr[0] = "field";
                    break;
                case 7:
                    objArr[0] = "javaClass";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
            switch (i10) {
                case 1:
                case 2:
                    objArr[2] = "recordMethod";
                    break;
                case 3:
                case 4:
                    objArr[2] = "recordConstructor";
                    break;
                case 5:
                case 6:
                    objArr[2] = "recordField";
                    break;
                case 7:
                case 8:
                    objArr[2] = "recordClass";
                    break;
                default:
                    objArr[2] = "getClassResolvedFromSource";
                    break;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p261V8.InterfaceC2732j
        /* JADX INFO: renamed from: a */
        public void mo10631a(InterfaceC4029q interfaceC4029q, InterfaceC1398g0 interfaceC1398g0) {
            if (interfaceC4029q == null) {
                m10636f(1);
            }
            if (interfaceC1398g0 == null) {
                m10636f(2);
            }
        }

        @Override // p261V8.InterfaceC2732j
        /* JADX INFO: renamed from: b */
        public void mo10632b(InterfaceC4019g interfaceC4019g, InterfaceC1393e interfaceC1393e) {
            if (interfaceC4019g == null) {
                m10636f(7);
            }
            if (interfaceC1393e == null) {
                m10636f(8);
            }
        }

        @Override // p261V8.InterfaceC2732j
        /* JADX INFO: renamed from: c */
        public void mo10633c(InterfaceC4026n interfaceC4026n, InterfaceC1384Z interfaceC1384Z) {
            if (interfaceC4026n == null) {
                m10636f(5);
            }
            if (interfaceC1384Z == null) {
                m10636f(6);
            }
        }

        @Override // p261V8.InterfaceC2732j
        /* JADX INFO: renamed from: d */
        public InterfaceC1393e mo10634d(C7919c c7919c) {
            if (c7919c != null) {
                return null;
            }
            m10636f(0);
            return null;
        }

        @Override // p261V8.InterfaceC2732j
        /* JADX INFO: renamed from: e */
        public void mo10635e(InterfaceC4024l interfaceC4024l, InterfaceC1407l interfaceC1407l) {
            if (interfaceC4024l == null) {
                m10636f(3);
            }
            if (interfaceC1407l == null) {
                m10636f(4);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void mo10631a(InterfaceC4029q interfaceC4029q, InterfaceC1398g0 interfaceC1398g0);

    /* JADX INFO: renamed from: b */
    void mo10632b(InterfaceC4019g interfaceC4019g, InterfaceC1393e interfaceC1393e);

    /* JADX INFO: renamed from: c */
    void mo10633c(InterfaceC4026n interfaceC4026n, InterfaceC1384Z interfaceC1384Z);

    /* JADX INFO: renamed from: d */
    InterfaceC1393e mo10634d(C7919c c7919c);

    /* JADX INFO: renamed from: e */
    void mo10635e(InterfaceC4024l interfaceC4024l, InterfaceC1407l interfaceC1407l);
}
