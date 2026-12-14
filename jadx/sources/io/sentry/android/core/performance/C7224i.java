package io.sentry.android.core.performance;

import android.os.SystemClock;
import io.sentry.AbstractC7487l;
import io.sentry.AbstractC7523o2;
import io.sentry.C7491l3;

/* JADX INFO: renamed from: io.sentry.android.core.performance.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7224i implements Comparable {

    /* JADX INFO: renamed from: a */
    private String f28402a;

    /* JADX INFO: renamed from: b */
    private long f28403b;

    /* JADX INFO: renamed from: c */
    private long f28404c;

    /* JADX INFO: renamed from: d */
    private long f28405d;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C7224i c7224i) {
        return Long.compare(this.f28403b, c7224i.f28403b);
    }

    /* JADX INFO: renamed from: b */
    public String m31427b() {
        return this.f28402a;
    }

    /* JADX INFO: renamed from: c */
    public long m31428c() {
        if (m31439p()) {
            return this.f28405d - this.f28404c;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: d */
    public AbstractC7523o2 m31429d() {
        if (m31439p()) {
            return new C7491l3(AbstractC7487l.m32412i(m31430e()));
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public long m31430e() {
        if (m31438o()) {
            return this.f28403b + m31428c();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: f */
    public double m31431f() {
        return AbstractC7487l.m32413j(m31430e());
    }

    /* JADX INFO: renamed from: h */
    public AbstractC7523o2 m31432h() {
        if (m31438o()) {
            return new C7491l3(AbstractC7487l.m32412i(m31433j()));
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public long m31433j() {
        return this.f28403b;
    }

    /* JADX INFO: renamed from: k */
    public double m31434k() {
        return AbstractC7487l.m32413j(this.f28403b);
    }

    /* JADX INFO: renamed from: l */
    public long m31435l() {
        return this.f28404c;
    }

    /* JADX INFO: renamed from: m */
    public boolean m31436m() {
        return this.f28404c == 0;
    }

    /* JADX INFO: renamed from: n */
    public boolean m31437n() {
        return this.f28405d == 0;
    }

    /* JADX INFO: renamed from: o */
    public boolean m31438o() {
        return this.f28404c != 0;
    }

    /* JADX INFO: renamed from: p */
    public boolean m31439p() {
        return this.f28405d != 0;
    }

    /* JADX INFO: renamed from: q */
    public void m31440q() {
        this.f28402a = null;
        this.f28404c = 0L;
        this.f28405d = 0L;
        this.f28403b = 0L;
    }

    /* JADX INFO: renamed from: r */
    public void m31441r(long j10) {
        this.f28404c = j10;
        this.f28403b = System.currentTimeMillis() - (SystemClock.uptimeMillis() - this.f28404c);
    }

    /* JADX INFO: renamed from: s */
    public void m31442s(String str, long j10, long j11, long j12) {
        this.f28402a = str;
        this.f28403b = j10;
        this.f28404c = j11;
        this.f28405d = j12;
    }

    /* JADX INFO: renamed from: t */
    public void m31443t() {
        this.f28404c = SystemClock.uptimeMillis();
        this.f28403b = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: u */
    public void m31444u() {
        this.f28405d = SystemClock.uptimeMillis();
    }
}
