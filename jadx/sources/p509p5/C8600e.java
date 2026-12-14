package p509p5;

import android.app.PendingIntent;

/* JADX INFO: renamed from: p5.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8600e extends AbstractC8597b {

    /* JADX INFO: renamed from: a */
    private final PendingIntent f32438a;

    /* JADX INFO: renamed from: b */
    private final boolean f32439b;

    C8600e(PendingIntent pendingIntent, boolean z10) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f32438a = pendingIntent;
        this.f32439b = z10;
    }

    @Override // p509p5.AbstractC8597b
    /* JADX INFO: renamed from: a */
    final PendingIntent mo37139a() {
        return this.f32438a;
    }

    @Override // p509p5.AbstractC8597b
    /* JADX INFO: renamed from: b */
    final boolean mo37140b() {
        return this.f32439b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC8597b) {
            AbstractC8597b abstractC8597b = (AbstractC8597b) obj;
            if (this.f32438a.equals(abstractC8597b.mo37139a()) && this.f32439b == abstractC8597b.mo37140b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (true != this.f32439b ? 1237 : 1231) ^ ((this.f32438a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.f32438a.toString() + ", isNoOp=" + this.f32439b + "}";
    }
}
