package p546s5;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: renamed from: s5.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8991t {

    /* JADX INFO: renamed from: s5.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a implements InterfaceC8990s, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        final InterfaceC8990s f33747a;

        /* JADX INFO: renamed from: b */
        volatile transient boolean f33748b;

        /* JADX INFO: renamed from: c */
        transient Object f33749c;

        a(InterfaceC8990s interfaceC8990s) {
            this.f33747a = (InterfaceC8990s) AbstractC8985n.m38504j(interfaceC8990s);
        }

        @Override // p546s5.InterfaceC8990s
        public Object get() {
            if (!this.f33748b) {
                synchronized (this) {
                    try {
                        if (!this.f33748b) {
                            Object obj = this.f33747a.get();
                            this.f33749c = obj;
                            this.f33748b = true;
                            return obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return AbstractC8980i.m38484a(this.f33749c);
        }

        public String toString() {
            Object string;
            if (this.f33748b) {
                String strValueOf = String.valueOf(this.f33749c);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 25);
                sb2.append("<supplier that returned ");
                sb2.append(strValueOf);
                sb2.append(">");
                string = sb2.toString();
            } else {
                string = this.f33747a;
            }
            String strValueOf2 = String.valueOf(string);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 19);
            sb3.append("Suppliers.memoize(");
            sb3.append(strValueOf2);
            sb3.append(")");
            return sb3.toString();
        }
    }

    /* JADX INFO: renamed from: s5.t$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b implements InterfaceC8990s {

        /* JADX INFO: renamed from: a */
        volatile InterfaceC8990s f33750a;

        /* JADX INFO: renamed from: b */
        volatile boolean f33751b;

        /* JADX INFO: renamed from: c */
        Object f33752c;

        b(InterfaceC8990s interfaceC8990s) {
            this.f33750a = (InterfaceC8990s) AbstractC8985n.m38504j(interfaceC8990s);
        }

        @Override // p546s5.InterfaceC8990s
        public Object get() {
            if (!this.f33751b) {
                synchronized (this) {
                    try {
                        if (!this.f33751b) {
                            InterfaceC8990s interfaceC8990s = this.f33750a;
                            Objects.requireNonNull(interfaceC8990s);
                            Object obj = interfaceC8990s.get();
                            this.f33752c = obj;
                            this.f33751b = true;
                            this.f33750a = null;
                            return obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return AbstractC8980i.m38484a(this.f33752c);
        }

        public String toString() {
            Object string = this.f33750a;
            if (string == null) {
                String strValueOf = String.valueOf(this.f33752c);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 25);
                sb2.append("<supplier that returned ");
                sb2.append(strValueOf);
                sb2.append(">");
                string = sb2.toString();
            }
            String strValueOf2 = String.valueOf(string);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 19);
            sb3.append("Suppliers.memoize(");
            sb3.append(strValueOf2);
            sb3.append(")");
            return sb3.toString();
        }
    }

    /* JADX INFO: renamed from: s5.t$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c implements InterfaceC8990s, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        final Object f33753a;

        c(Object obj) {
            this.f33753a = obj;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return AbstractC8981j.m38485a(this.f33753a, ((c) obj).f33753a);
            }
            return false;
        }

        @Override // p546s5.InterfaceC8990s
        public Object get() {
            return this.f33753a;
        }

        public int hashCode() {
            return AbstractC8981j.m38486b(this.f33753a);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f33753a);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 22);
            sb2.append("Suppliers.ofInstance(");
            sb2.append(strValueOf);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC8990s m38540a(InterfaceC8990s interfaceC8990s) {
        if ((interfaceC8990s instanceof b) || (interfaceC8990s instanceof a)) {
            return interfaceC8990s;
        }
        return interfaceC8990s instanceof Serializable ? new a(interfaceC8990s) : new b(interfaceC8990s);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC8990s m38541b(Object obj) {
        return new c(obj);
    }
}
