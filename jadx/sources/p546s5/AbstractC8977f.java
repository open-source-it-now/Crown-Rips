package p546s5;

import java.io.Serializable;

/* JADX INFO: renamed from: s5.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8977f {

    /* JADX INFO: renamed from: s5.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a implements InterfaceC8976e, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        private final Object f33714a;

        public a(Object obj) {
            this.f33714a = obj;
        }

        @Override // p546s5.InterfaceC8976e
        public Object apply(Object obj) {
            return this.f33714a;
        }

        @Override // p546s5.InterfaceC8976e
        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return AbstractC8981j.m38485a(this.f33714a, ((a) obj).f33714a);
            }
            return false;
        }

        public int hashCode() {
            Object obj = this.f33714a;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f33714a);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 20);
            sb2.append("Functions.constant(");
            sb2.append(strValueOf);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC8976e m38471a(Object obj) {
        return new a(obj);
    }
}
