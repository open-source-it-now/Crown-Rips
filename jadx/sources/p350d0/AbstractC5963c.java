package p350d0;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: d0.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5963c {

    /* JADX INFO: renamed from: a */
    protected int f22758a;

    /* JADX INFO: renamed from: b */
    protected ByteBuffer f22759b;

    /* JADX INFO: renamed from: c */
    private int f22760c;

    /* JADX INFO: renamed from: d */
    private int f22761d;

    /* JADX INFO: renamed from: e */
    AbstractC5964d f22762e = AbstractC5964d.m25431a();

    /* JADX INFO: renamed from: a */
    protected int m25426a(int i10) {
        return i10 + this.f22759b.getInt(i10);
    }

    /* JADX INFO: renamed from: b */
    protected int m25427b(int i10) {
        if (i10 < this.f22761d) {
            return this.f22759b.getShort(this.f22760c + i10);
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    protected void m25428c(int i10, ByteBuffer byteBuffer) {
        this.f22759b = byteBuffer;
        if (byteBuffer == null) {
            this.f22758a = 0;
            this.f22760c = 0;
            this.f22761d = 0;
        } else {
            this.f22758a = i10;
            int i11 = i10 - byteBuffer.getInt(i10);
            this.f22760c = i11;
            this.f22761d = this.f22759b.getShort(i11);
        }
    }

    /* JADX INFO: renamed from: d */
    protected int m25429d(int i10) {
        int i11 = i10 + this.f22758a;
        return i11 + this.f22759b.getInt(i11) + 4;
    }

    /* JADX INFO: renamed from: e */
    protected int m25430e(int i10) {
        int i11 = i10 + this.f22758a;
        return this.f22759b.getInt(i11 + this.f22759b.getInt(i11));
    }
}
