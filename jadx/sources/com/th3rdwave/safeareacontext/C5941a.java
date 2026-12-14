package com.th3rdwave.safeareacontext;

/* JADX INFO: renamed from: com.th3rdwave.safeareacontext.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5941a {

    /* JADX INFO: renamed from: a */
    private final float f22713a;

    /* JADX INFO: renamed from: b */
    private final float f22714b;

    /* JADX INFO: renamed from: c */
    private final float f22715c;

    /* JADX INFO: renamed from: d */
    private final float f22716d;

    public C5941a(float f10, float f11, float f12, float f13) {
        this.f22713a = f10;
        this.f22714b = f11;
        this.f22715c = f12;
        this.f22716d = f13;
    }

    /* JADX INFO: renamed from: a */
    public final float m25371a() {
        return this.f22715c;
    }

    /* JADX INFO: renamed from: b */
    public final float m25372b() {
        return this.f22716d;
    }

    /* JADX INFO: renamed from: c */
    public final float m25373c() {
        return this.f22714b;
    }

    /* JADX INFO: renamed from: d */
    public final float m25374d() {
        return this.f22713a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5941a)) {
            return false;
        }
        C5941a c5941a = (C5941a) obj;
        return Float.compare(this.f22713a, c5941a.f22713a) == 0 && Float.compare(this.f22714b, c5941a.f22714b) == 0 && Float.compare(this.f22715c, c5941a.f22715c) == 0 && Float.compare(this.f22716d, c5941a.f22716d) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f22713a) * 31) + Float.hashCode(this.f22714b)) * 31) + Float.hashCode(this.f22715c)) * 31) + Float.hashCode(this.f22716d);
    }

    public String toString() {
        return "EdgeInsets(top=" + this.f22713a + ", right=" + this.f22714b + ", bottom=" + this.f22715c + ", left=" + this.f22716d + ")";
    }
}
