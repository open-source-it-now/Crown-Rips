package p017B4;

import java.util.Arrays;
import p632z4.EnumC9488e;

/* JADX INFO: renamed from: B4.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0154d extends AbstractC0165o {

    /* JADX INFO: renamed from: a */
    private final String f585a;

    /* JADX INFO: renamed from: b */
    private final byte[] f586b;

    /* JADX INFO: renamed from: c */
    private final EnumC9488e f587c;

    /* JADX INFO: renamed from: B4.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC0165o.a {

        /* JADX INFO: renamed from: a */
        private String f588a;

        /* JADX INFO: renamed from: b */
        private byte[] f589b;

        /* JADX INFO: renamed from: c */
        private EnumC9488e f590c;

        b() {
        }

        @Override // p017B4.AbstractC0165o.a
        /* JADX INFO: renamed from: a */
        public AbstractC0165o mo653a() {
            String str = "";
            if (this.f588a == null) {
                str = " backendName";
            }
            if (this.f590c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new C0154d(this.f588a, this.f589b, this.f590c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p017B4.AbstractC0165o.a
        /* JADX INFO: renamed from: b */
        public AbstractC0165o.a mo654b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f588a = str;
            return this;
        }

        @Override // p017B4.AbstractC0165o.a
        /* JADX INFO: renamed from: c */
        public AbstractC0165o.a mo655c(byte[] bArr) {
            this.f589b = bArr;
            return this;
        }

        @Override // p017B4.AbstractC0165o.a
        /* JADX INFO: renamed from: d */
        public AbstractC0165o.a mo656d(EnumC9488e enumC9488e) {
            if (enumC9488e == null) {
                throw new NullPointerException("Null priority");
            }
            this.f590c = enumC9488e;
            return this;
        }
    }

    @Override // p017B4.AbstractC0165o
    /* JADX INFO: renamed from: b */
    public String mo650b() {
        return this.f585a;
    }

    @Override // p017B4.AbstractC0165o
    /* JADX INFO: renamed from: c */
    public byte[] mo651c() {
        return this.f586b;
    }

    @Override // p017B4.AbstractC0165o
    /* JADX INFO: renamed from: d */
    public EnumC9488e mo652d() {
        return this.f587c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0165o) {
            AbstractC0165o abstractC0165o = (AbstractC0165o) obj;
            if (this.f585a.equals(abstractC0165o.mo650b())) {
                if (Arrays.equals(this.f586b, abstractC0165o instanceof C0154d ? ((C0154d) abstractC0165o).f586b : abstractC0165o.mo651c()) && this.f587c.equals(abstractC0165o.mo652d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f587c.hashCode() ^ ((((this.f585a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f586b)) * 1000003);
    }

    private C0154d(String str, byte[] bArr, EnumC9488e enumC9488e) {
        this.f585a = str;
        this.f586b = bArr;
        this.f587c = enumC9488e;
    }
}
