package p017B4;

import p632z4.AbstractC9487d;
import p632z4.C9486c;
import p632z4.InterfaceC9490g;

/* JADX INFO: renamed from: B4.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0164n {

    /* JADX INFO: renamed from: B4.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract AbstractC0164n mo644a();

        /* JADX INFO: renamed from: b */
        abstract a mo645b(C9486c c9486c);

        /* JADX INFO: renamed from: c */
        abstract a mo646c(AbstractC9487d abstractC9487d);

        /* JADX INFO: renamed from: d */
        abstract a mo647d(InterfaceC9490g interfaceC9490g);

        /* JADX INFO: renamed from: e */
        public abstract a mo648e(AbstractC0165o abstractC0165o);

        /* JADX INFO: renamed from: f */
        public abstract a mo649f(String str);
    }

    AbstractC0164n() {
    }

    /* JADX INFO: renamed from: a */
    public static a m681a() {
        return new C0153c.b();
    }

    /* JADX INFO: renamed from: b */
    public abstract C9486c mo639b();

    /* JADX INFO: renamed from: c */
    abstract AbstractC9487d mo640c();

    /* JADX INFO: renamed from: d */
    public byte[] m682d() {
        return (byte[]) mo641e().apply(mo640c().mo40338b());
    }

    /* JADX INFO: renamed from: e */
    abstract InterfaceC9490g mo641e();

    /* JADX INFO: renamed from: f */
    public abstract AbstractC0165o mo642f();

    /* JADX INFO: renamed from: g */
    public abstract String mo643g();
}
