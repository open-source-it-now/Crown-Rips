package p119Ja;

/* JADX INFO: renamed from: Ja.h */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1139h {
    /* JADX INFO: renamed from: a */
    public static C1142k m4304a(C1145n c1145n, C1136e c1136e, int i10, byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr2.length >= c1145n.m4334d()) {
            return new C1142k(c1145n, c1136e, i10, bArr, 1 << c1145n.m4333c(), bArr2);
        }
        throw new IllegalArgumentException("root seed is less than " + c1145n.m4334d());
    }

    /* JADX INFO: renamed from: b */
    public static C1144m m4305b(C1140i c1140i) {
        return new C1144m(c1140i.m4309h().m4301d(), AbstractC1146o.m4338c(c1140i.m4309h(), c1140i.m4310i(), c1140i.m4307f()), c1140i.m4311j(), c1140i.m4308g());
    }

    /* JADX INFO: renamed from: c */
    public static C1144m m4306c(C1142k c1142k, byte[] bArr) {
        C1140i c1140iM4316e = c1142k.m4316e();
        c1140iM4316e.update(bArr, 0, bArr.length);
        return m4305b(c1140iM4316e);
    }
}
