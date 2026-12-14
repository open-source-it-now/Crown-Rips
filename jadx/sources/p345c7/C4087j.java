package p345c7;

import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c7.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4087j {

    /* JADX INFO: renamed from: a */
    private final int f16791a;

    /* JADX INFO: renamed from: b */
    private final int f16792b;

    /* JADX INFO: renamed from: c */
    private final Intent f16793c;

    public C4087j(int i10, int i11, Intent intent) {
        this.f16791a = i10;
        this.f16792b = i11;
        this.f16793c = intent;
    }

    /* JADX INFO: renamed from: a */
    public final int m18481a() {
        return this.f16791a;
    }

    /* JADX INFO: renamed from: b */
    public final int m18482b() {
        return this.f16792b;
    }

    /* JADX INFO: renamed from: c */
    public final Intent m18483c() {
        return this.f16793c;
    }

    /* JADX INFO: renamed from: d */
    public final int m18484d() {
        return this.f16791a;
    }

    /* JADX INFO: renamed from: e */
    public final int m18485e() {
        return this.f16792b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4087j)) {
            return false;
        }
        C4087j c4087j = (C4087j) obj;
        return this.f16791a == c4087j.f16791a && this.f16792b == c4087j.f16792b && Intrinsics.m34617b(this.f16793c, c4087j.f16793c);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f16791a) * 31) + Integer.hashCode(this.f16792b)) * 31;
        Intent intent = this.f16793c;
        return iHashCode + (intent == null ? 0 : intent.hashCode());
    }

    public String toString() {
        return "OnActivityResultPayload(requestCode=" + this.f16791a + ", resultCode=" + this.f16792b + ", data=" + this.f16793c + ")";
    }
}
