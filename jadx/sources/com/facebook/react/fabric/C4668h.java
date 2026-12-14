package com.facebook.react.fabric;

import java.util.PriorityQueue;
import java.util.Queue;
import p485n8.AbstractC8343a;

/* JADX INFO: renamed from: com.facebook.react.fabric.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4668h {

    /* JADX INFO: renamed from: a */
    private final Queue f18730a = new PriorityQueue(11);

    /* JADX INFO: renamed from: b */
    private final Queue f18731b = new PriorityQueue(11, AbstractC8343a.m35923e());

    /* JADX INFO: renamed from: c */
    private double f18732c;

    /* JADX INFO: renamed from: d */
    private int f18733d;

    /* JADX INFO: renamed from: e */
    private long f18734e;

    /* JADX INFO: renamed from: a */
    public final void m20520a(long j10) {
        double d10;
        if (j10 != 0) {
            if (this.f18730a.size() == this.f18731b.size()) {
                this.f18731b.offer(Long.valueOf(j10));
                this.f18730a.offer(this.f18731b.poll());
            } else {
                this.f18730a.offer(Long.valueOf(j10));
                this.f18731b.offer(this.f18730a.poll());
            }
        }
        int i10 = this.f18733d;
        int i11 = i10 + 1;
        this.f18733d = i11;
        if (i11 == 1) {
            d10 = j10;
        } else {
            d10 = (j10 / ((long) i11)) + (this.f18732c / ((double) (i11 / i10)));
        }
        this.f18732c = d10;
        long j11 = this.f18734e;
        if (j10 <= j11) {
            j10 = j11;
        }
        this.f18734e = j10;
    }

    /* JADX INFO: renamed from: b */
    public final double m20521b() {
        return this.f18732c;
    }

    /* JADX INFO: renamed from: c */
    public final long m20522c() {
        return this.f18734e;
    }

    /* JADX INFO: renamed from: d */
    public final double m20523d() {
        Long lValueOf;
        if (this.f18730a.isEmpty() && this.f18731b.isEmpty()) {
            return 0.0d;
        }
        if (this.f18730a.size() > this.f18731b.size()) {
            lValueOf = (Long) this.f18730a.peek();
        } else {
            Long l10 = (Long) this.f18730a.peek();
            long jLongValue = l10 != null ? l10.longValue() : 0L;
            Long l11 = (Long) this.f18731b.peek();
            lValueOf = Long.valueOf((jLongValue + (l11 != null ? l11.longValue() : 0L)) / ((long) 2));
        }
        return lValueOf.longValue();
    }
}
