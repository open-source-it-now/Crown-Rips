package androidx.work;

import android.app.Notification;

/* JADX INFO: renamed from: androidx.work.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3929h {

    /* JADX INFO: renamed from: a */
    private final int f16087a;

    /* JADX INFO: renamed from: b */
    private final int f16088b;

    /* JADX INFO: renamed from: c */
    private final Notification f16089c;

    public C3929h(int i10, Notification notification, int i11) {
        this.f16087a = i10;
        this.f16089c = notification;
        this.f16088b = i11;
    }

    /* JADX INFO: renamed from: a */
    public int m17849a() {
        return this.f16088b;
    }

    /* JADX INFO: renamed from: b */
    public Notification m17850b() {
        return this.f16089c;
    }

    /* JADX INFO: renamed from: c */
    public int m17851c() {
        return this.f16087a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3929h.class != obj.getClass()) {
            return false;
        }
        C3929h c3929h = (C3929h) obj;
        if (this.f16087a == c3929h.f16087a && this.f16088b == c3929h.f16088b) {
            return this.f16089c.equals(c3929h.f16089c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f16087a * 31) + this.f16088b) * 31) + this.f16089c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f16087a + ", mForegroundServiceType=" + this.f16088b + ", mNotification=" + this.f16089c + '}';
    }
}
