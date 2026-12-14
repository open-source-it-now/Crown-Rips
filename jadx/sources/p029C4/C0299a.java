package p029C4;

import java.util.Arrays;

/* JADX INFO: renamed from: C4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0299a extends AbstractC0304f {

    /* JADX INFO: renamed from: a */
    private final Iterable f1175a;

    /* JADX INFO: renamed from: b */
    private final byte[] f1176b;

    /* JADX INFO: renamed from: C4.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC0304f.a {

        /* JADX INFO: renamed from: a */
        private Iterable f1177a;

        /* JADX INFO: renamed from: b */
        private byte[] f1178b;

        b() {
        }

        @Override // p029C4.AbstractC0304f.a
        /* JADX INFO: renamed from: a */
        public AbstractC0304f mo1139a() {
            String str = "";
            if (this.f1177a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new C0299a(this.f1177a, this.f1178b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p029C4.AbstractC0304f.a
        /* JADX INFO: renamed from: b */
        public AbstractC0304f.a mo1140b(Iterable iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f1177a = iterable;
            return this;
        }

        @Override // p029C4.AbstractC0304f.a
        /* JADX INFO: renamed from: c */
        public AbstractC0304f.a mo1141c(byte[] bArr) {
            this.f1178b = bArr;
            return this;
        }
    }

    @Override // p029C4.AbstractC0304f
    /* JADX INFO: renamed from: b */
    public Iterable mo1137b() {
        return this.f1175a;
    }

    @Override // p029C4.AbstractC0304f
    /* JADX INFO: renamed from: c */
    public byte[] mo1138c() {
        return this.f1176b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0304f) {
            AbstractC0304f abstractC0304f = (AbstractC0304f) obj;
            if (this.f1175a.equals(abstractC0304f.mo1137b())) {
                if (Arrays.equals(this.f1176b, abstractC0304f instanceof C0299a ? ((C0299a) abstractC0304f).f1176b : abstractC0304f.mo1138c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f1176b) ^ ((this.f1175a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f1175a + ", extras=" + Arrays.toString(this.f1176b) + "}";
    }

    private C0299a(Iterable iterable, byte[] bArr) {
        this.f1175a = iterable;
        this.f1176b = bArr;
    }
}
