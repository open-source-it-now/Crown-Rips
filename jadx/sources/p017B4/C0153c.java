package p017B4;

import p632z4.AbstractC9487d;
import p632z4.C9486c;
import p632z4.InterfaceC9490g;

/* JADX INFO: renamed from: B4.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0153c extends AbstractC0164n {

    /* JADX INFO: renamed from: a */
    private final AbstractC0165o f575a;

    /* JADX INFO: renamed from: b */
    private final String f576b;

    /* JADX INFO: renamed from: c */
    private final AbstractC9487d f577c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC9490g f578d;

    /* JADX INFO: renamed from: e */
    private final C9486c f579e;

    /* JADX INFO: renamed from: B4.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC0164n.a {

        /* JADX INFO: renamed from: a */
        private AbstractC0165o f580a;

        /* JADX INFO: renamed from: b */
        private String f581b;

        /* JADX INFO: renamed from: c */
        private AbstractC9487d f582c;

        /* JADX INFO: renamed from: d */
        private InterfaceC9490g f583d;

        /* JADX INFO: renamed from: e */
        private C9486c f584e;

        b() {
        }

        @Override // p017B4.AbstractC0164n.a
        /* JADX INFO: renamed from: a */
        public AbstractC0164n mo644a() {
            String str = "";
            if (this.f580a == null) {
                str = " transportContext";
            }
            if (this.f581b == null) {
                str = str + " transportName";
            }
            if (this.f582c == null) {
                str = str + " event";
            }
            if (this.f583d == null) {
                str = str + " transformer";
            }
            if (this.f584e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new C0153c(this.f580a, this.f581b, this.f582c, this.f583d, this.f584e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p017B4.AbstractC0164n.a
        /* JADX INFO: renamed from: b */
        AbstractC0164n.a mo645b(C9486c c9486c) {
            if (c9486c == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f584e = c9486c;
            return this;
        }

        @Override // p017B4.AbstractC0164n.a
        /* JADX INFO: renamed from: c */
        AbstractC0164n.a mo646c(AbstractC9487d abstractC9487d) {
            if (abstractC9487d == null) {
                throw new NullPointerException("Null event");
            }
            this.f582c = abstractC9487d;
            return this;
        }

        @Override // p017B4.AbstractC0164n.a
        /* JADX INFO: renamed from: d */
        AbstractC0164n.a mo647d(InterfaceC9490g interfaceC9490g) {
            if (interfaceC9490g == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f583d = interfaceC9490g;
            return this;
        }

        @Override // p017B4.AbstractC0164n.a
        /* JADX INFO: renamed from: e */
        public AbstractC0164n.a mo648e(AbstractC0165o abstractC0165o) {
            if (abstractC0165o == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f580a = abstractC0165o;
            return this;
        }

        @Override // p017B4.AbstractC0164n.a
        /* JADX INFO: renamed from: f */
        public AbstractC0164n.a mo649f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f581b = str;
            return this;
        }
    }

    @Override // p017B4.AbstractC0164n
    /* JADX INFO: renamed from: b */
    public C9486c mo639b() {
        return this.f579e;
    }

    @Override // p017B4.AbstractC0164n
    /* JADX INFO: renamed from: c */
    AbstractC9487d mo640c() {
        return this.f577c;
    }

    @Override // p017B4.AbstractC0164n
    /* JADX INFO: renamed from: e */
    InterfaceC9490g mo641e() {
        return this.f578d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0164n) {
            AbstractC0164n abstractC0164n = (AbstractC0164n) obj;
            if (this.f575a.equals(abstractC0164n.mo642f()) && this.f576b.equals(abstractC0164n.mo643g()) && this.f577c.equals(abstractC0164n.mo640c()) && this.f578d.equals(abstractC0164n.mo641e()) && this.f579e.equals(abstractC0164n.mo639b())) {
                return true;
            }
        }
        return false;
    }

    @Override // p017B4.AbstractC0164n
    /* JADX INFO: renamed from: f */
    public AbstractC0165o mo642f() {
        return this.f575a;
    }

    @Override // p017B4.AbstractC0164n
    /* JADX INFO: renamed from: g */
    public String mo643g() {
        return this.f576b;
    }

    public int hashCode() {
        return this.f579e.hashCode() ^ ((((((((this.f575a.hashCode() ^ 1000003) * 1000003) ^ this.f576b.hashCode()) * 1000003) ^ this.f577c.hashCode()) * 1000003) ^ this.f578d.hashCode()) * 1000003);
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f575a + ", transportName=" + this.f576b + ", event=" + this.f577c + ", transformer=" + this.f578d + ", encoding=" + this.f579e + "}";
    }

    private C0153c(AbstractC0165o abstractC0165o, String str, AbstractC9487d abstractC9487d, InterfaceC9490g interfaceC9490g, C9486c c9486c) {
        this.f575a = abstractC0165o;
        this.f576b = str;
        this.f577c = abstractC9487d;
        this.f578d = interfaceC9490g;
        this.f579e = c9486c;
    }
}
