package com.facebook.react.fabric;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.fabric.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4669i {

    /* JADX INFO: renamed from: a */
    private final int f18735a;

    /* JADX INFO: renamed from: b */
    private final int f18736b;

    /* JADX INFO: renamed from: c */
    private final String f18737c;

    public C4669i(int i10, int i11, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.f18735a = i10;
        this.f18736b = i11;
        this.f18737c = eventName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4669i)) {
            return false;
        }
        C4669i c4669i = (C4669i) obj;
        return this.f18735a == c4669i.f18735a && this.f18736b == c4669i.f18736b && Intrinsics.m34617b(this.f18737c, c4669i.f18737c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f18735a) * 31) + Integer.hashCode(this.f18736b)) * 31) + this.f18737c.hashCode();
    }

    public String toString() {
        return "SynchronousEvent(surfaceId=" + this.f18735a + ", viewTag=" + this.f18736b + ", eventName=" + this.f18737c + ")";
    }
}
