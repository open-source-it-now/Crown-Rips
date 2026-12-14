package kotlin.random;

import java.util.Random;

/* JADX INFO: renamed from: kotlin.random.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8045a extends AbstractC8048d {
    @Override // kotlin.random.AbstractC8048d
    /* JADX INFO: renamed from: b */
    public int mo34675b(int i10) {
        return AbstractC8049e.m34685d(mo756g().nextInt(), i10);
    }

    @Override // kotlin.random.AbstractC8048d
    /* JADX INFO: renamed from: c */
    public double mo34676c() {
        return mo756g().nextDouble();
    }

    @Override // kotlin.random.AbstractC8048d
    /* JADX INFO: renamed from: d */
    public int mo34677d() {
        return mo756g().nextInt();
    }

    @Override // kotlin.random.AbstractC8048d
    /* JADX INFO: renamed from: e */
    public int mo34678e(int i10) {
        return mo756g().nextInt(i10);
    }

    /* JADX INFO: renamed from: g */
    public abstract Random mo756g();
}
