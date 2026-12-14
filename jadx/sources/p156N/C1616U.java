package p156N;

import android.view.MotionEvent;

/* JADX INFO: renamed from: N.U */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C1616U {

    /* JADX INFO: renamed from: a */
    private final float[] f5352a = new float[20];

    /* JADX INFO: renamed from: b */
    private final long[] f5353b = new long[20];

    /* JADX INFO: renamed from: c */
    private float f5354c = 0.0f;

    /* JADX INFO: renamed from: d */
    private int f5355d = 0;

    /* JADX INFO: renamed from: e */
    private int f5356e = 0;

    C1616U() {
    }

    /* JADX INFO: renamed from: b */
    private void m6052b() {
        this.f5355d = 0;
        this.f5354c = 0.0f;
    }

    /* JADX INFO: renamed from: e */
    private float m6053e() {
        long[] jArr;
        long j10;
        int i10 = this.f5355d;
        if (i10 < 2) {
            return 0.0f;
        }
        int i11 = this.f5356e;
        int i12 = ((i11 + 20) - (i10 - 1)) % 20;
        long j11 = this.f5353b[i11];
        while (true) {
            jArr = this.f5353b;
            j10 = jArr[i12];
            if (j11 - j10 <= 100) {
                break;
            }
            this.f5355d--;
            i12 = (i12 + 1) % 20;
        }
        int i13 = this.f5355d;
        if (i13 < 2) {
            return 0.0f;
        }
        if (i13 == 2) {
            int i14 = (i12 + 1) % 20;
            long j12 = jArr[i14];
            if (j10 == j12) {
                return 0.0f;
            }
            return this.f5352a[i14] / (j12 - j10);
        }
        float fAbs = 0.0f;
        int i15 = 0;
        for (int i16 = 0; i16 < this.f5355d - 1; i16++) {
            int i17 = i16 + i12;
            long[] jArr2 = this.f5353b;
            long j13 = jArr2[i17 % 20];
            int i18 = (i17 + 1) % 20;
            if (jArr2[i18] != j13) {
                i15++;
                float fM6054f = m6054f(fAbs);
                float f10 = this.f5352a[i18] / (this.f5353b[i18] - j13);
                fAbs += (f10 - fM6054f) * Math.abs(f10);
                if (i15 == 1) {
                    fAbs *= 0.5f;
                }
            }
        }
        return m6054f(fAbs);
    }

    /* JADX INFO: renamed from: f */
    private static float m6054f(float f10) {
        return (f10 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f10) * 2.0f));
    }

    /* JADX INFO: renamed from: a */
    void m6055a(MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.f5355d != 0 && eventTime - this.f5353b[this.f5356e] > 40) {
            m6052b();
        }
        int i10 = (this.f5356e + 1) % 20;
        this.f5356e = i10;
        int i11 = this.f5355d;
        if (i11 != 20) {
            this.f5355d = i11 + 1;
        }
        this.f5352a[i10] = motionEvent.getAxisValue(26);
        this.f5353b[this.f5356e] = eventTime;
    }

    /* JADX INFO: renamed from: c */
    void m6056c(int i10, float f10) {
        float fM6053e = m6053e() * i10;
        this.f5354c = fM6053e;
        if (fM6053e < (-Math.abs(f10))) {
            this.f5354c = -Math.abs(f10);
        } else if (this.f5354c > Math.abs(f10)) {
            this.f5354c = Math.abs(f10);
        }
    }

    /* JADX INFO: renamed from: d */
    float m6057d(int i10) {
        if (i10 != 26) {
            return 0.0f;
        }
        return this.f5354c;
    }
}
