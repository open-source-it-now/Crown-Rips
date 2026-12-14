package p243U2;

import android.graphics.Bitmap;
import com.facebook.imageutils.BitmapUtil;
import p098I1.AbstractC0924k;
import p146M1.InterfaceC1467h;

/* JADX INFO: renamed from: U2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2472b {

    /* JADX INFO: renamed from: a */
    private int f8695a;

    /* JADX INFO: renamed from: b */
    private long f8696b;

    /* JADX INFO: renamed from: c */
    private final int f8697c;

    /* JADX INFO: renamed from: d */
    private final int f8698d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1467h f8699e;

    /* JADX INFO: renamed from: U2.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC1467h {
        a() {
        }

        @Override // p146M1.InterfaceC1467h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4003a(Bitmap bitmap) {
            try {
                C2472b.this.m9539a(bitmap);
            } finally {
                bitmap.recycle();
            }
        }
    }

    public C2472b(int i10, int i11) {
        AbstractC0924k.m3497b(Boolean.valueOf(i10 > 0));
        AbstractC0924k.m3497b(Boolean.valueOf(i11 > 0));
        this.f8697c = i10;
        this.f8698d = i11;
        this.f8699e = new a();
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m9539a(Bitmap bitmap) {
        int sizeInBytes = BitmapUtil.getSizeInBytes(bitmap);
        AbstractC0924k.m3498c(this.f8695a > 0, "No bitmaps registered.");
        long j10 = sizeInBytes;
        AbstractC0924k.m3499d(j10 <= this.f8696b, "Bitmap size bigger than the total registered size: %d, %d", Integer.valueOf(sizeInBytes), Long.valueOf(this.f8696b));
        this.f8696b -= j10;
        this.f8695a--;
    }

    /* JADX INFO: renamed from: b */
    public synchronized int m9540b() {
        return this.f8695a;
    }

    /* JADX INFO: renamed from: c */
    public synchronized int m9541c() {
        return this.f8697c;
    }

    /* JADX INFO: renamed from: d */
    public synchronized int m9542d() {
        return this.f8698d;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC1467h m9543e() {
        return this.f8699e;
    }

    /* JADX INFO: renamed from: f */
    public synchronized long m9544f() {
        return this.f8696b;
    }

    /* JADX INFO: renamed from: g */
    public synchronized boolean m9545g(Bitmap bitmap) {
        int sizeInBytes = BitmapUtil.getSizeInBytes(bitmap);
        int i10 = this.f8695a;
        if (i10 < this.f8697c) {
            long j10 = this.f8696b;
            long j11 = sizeInBytes;
            if (j10 + j11 <= this.f8698d) {
                this.f8695a = i10 + 1;
                this.f8696b = j10 + j11;
                return true;
            }
        }
        return false;
    }
}
