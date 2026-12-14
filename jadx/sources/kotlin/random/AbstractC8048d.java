package kotlin.random;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p536r8.AbstractC8890b;

/* JADX INFO: renamed from: kotlin.random.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8048d {

    /* JADX INFO: renamed from: a */
    public static final a f30757a = new a(null);

    /* JADX INFO: renamed from: b */
    private static final AbstractC8048d f30758b = AbstractC8890b.f33269a.mo38018b();

    /* JADX INFO: renamed from: kotlin.random.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC8048d implements Serializable {

        /* JADX INFO: renamed from: kotlin.random.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private static final class C9623a implements Serializable {

            /* JADX INFO: renamed from: a */
            public static final C9623a f30759a = new C9623a();
            private static final long serialVersionUID = 0;

            private C9623a() {
            }

            private final Object readResolve() {
                return AbstractC8048d.f30757a;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Deserialization is supported via proxy only");
        }

        private final Object writeReplace() {
            return C9623a.f30759a;
        }

        @Override // kotlin.random.AbstractC8048d
        /* JADX INFO: renamed from: b */
        public int mo34675b(int i10) {
            return AbstractC8048d.f30758b.mo34675b(i10);
        }

        @Override // kotlin.random.AbstractC8048d
        /* JADX INFO: renamed from: c */
        public double mo34676c() {
            return AbstractC8048d.f30758b.mo34676c();
        }

        @Override // kotlin.random.AbstractC8048d
        /* JADX INFO: renamed from: d */
        public int mo34677d() {
            return AbstractC8048d.f30758b.mo34677d();
        }

        @Override // kotlin.random.AbstractC8048d
        /* JADX INFO: renamed from: e */
        public int mo34678e(int i10) {
            return AbstractC8048d.f30758b.mo34678e(i10);
        }

        @Override // kotlin.random.AbstractC8048d
        /* JADX INFO: renamed from: f */
        public int mo755f(int i10, int i11) {
            return AbstractC8048d.f30758b.mo755f(i10, i11);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo34675b(int i10);

    /* JADX INFO: renamed from: c */
    public double mo34676c() {
        return AbstractC8047c.m34680a(mo34675b(26), mo34675b(27));
    }

    /* JADX INFO: renamed from: d */
    public int mo34677d() {
        return mo34675b(32);
    }

    /* JADX INFO: renamed from: e */
    public int mo34678e(int i10) {
        return mo755f(0, i10);
    }

    /* JADX INFO: renamed from: f */
    public int mo755f(int i10, int i11) {
        int iMo34677d;
        int i12;
        int iMo34675b;
        AbstractC8049e.m34683b(i10, i11);
        int i13 = i11 - i10;
        if (i13 > 0 || i13 == Integer.MIN_VALUE) {
            if (((-i13) & i13) == i13) {
                iMo34675b = mo34675b(AbstractC8049e.m34684c(i13));
            } else {
                do {
                    iMo34677d = mo34677d() >>> 1;
                    i12 = iMo34677d % i13;
                } while ((iMo34677d - i12) + (i13 - 1) < 0);
                iMo34675b = i12;
            }
            return i10 + iMo34675b;
        }
        while (true) {
            int iMo34677d2 = mo34677d();
            if (i10 <= iMo34677d2 && iMo34677d2 < i11) {
                return iMo34677d2;
            }
        }
    }
}
