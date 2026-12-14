package com.facebook.react.views.scroll;

import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p124K3.C1212b;

/* JADX INFO: renamed from: com.facebook.react.views.scroll.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C4918b {

    /* JADX INFO: renamed from: a */
    private final int f19497a;

    /* JADX INFO: renamed from: b */
    private final int f19498b;

    /* JADX INFO: renamed from: c */
    private final String f19499c;

    public C4918b(int i10, int i11, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.f19497a = i10;
        this.f19498b = i11;
        this.f19499c = id;
    }

    /* JADX INFO: renamed from: a */
    public final int m21360a() {
        return this.f19498b;
    }

    /* JADX INFO: renamed from: b */
    public final String m21361b() {
        return this.f19499c;
    }

    /* JADX INFO: renamed from: c */
    public final int m21362c() {
        return this.f19497a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m21363d(C4918b other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (AbstractC4936t.m21620a() && C1212b.m4527B()) {
            AbstractC1026a.m3951b("VirtualViewContainerStateExperimental:Interval: intersect", this.f19499c + ":(" + this.f19497a + ", " + this.f19498b + ") vs " + other.f19499c + ":(" + other.f19497a + ", " + other.f19498b + ")");
        }
        return this.f19497a < other.f19498b && other.f19497a < this.f19498b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4918b)) {
            return false;
        }
        C4918b c4918b = (C4918b) obj;
        return this.f19497a == c4918b.f19497a && this.f19498b == c4918b.f19498b && Intrinsics.m34617b(this.f19499c, c4918b.f19499c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f19497a) * 31) + Integer.hashCode(this.f19498b)) * 31) + this.f19499c.hashCode();
    }

    public String toString() {
        return "Interval(start=" + this.f19497a + ", end=" + this.f19498b + ", id=" + this.f19499c + ")";
    }
}
