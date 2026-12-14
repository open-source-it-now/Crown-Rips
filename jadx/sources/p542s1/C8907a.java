package p542s1;

import java.util.Currency;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8907a {

    /* JADX INFO: renamed from: a */
    private final String f33313a;

    /* JADX INFO: renamed from: b */
    private final double f33314b;

    /* JADX INFO: renamed from: c */
    private final Currency f33315c;

    public C8907a(String eventName, double d10, Currency currency) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.f33313a = eventName;
        this.f33314b = d10;
        this.f33315c = currency;
    }

    /* JADX INFO: renamed from: a */
    public final double m38061a() {
        return this.f33314b;
    }

    /* JADX INFO: renamed from: b */
    public final Currency m38062b() {
        return this.f33315c;
    }

    /* JADX INFO: renamed from: c */
    public final String m38063c() {
        return this.f33313a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8907a)) {
            return false;
        }
        C8907a c8907a = (C8907a) obj;
        return Intrinsics.m34617b(this.f33313a, c8907a.f33313a) && Double.compare(this.f33314b, c8907a.f33314b) == 0 && Intrinsics.m34617b(this.f33315c, c8907a.f33315c);
    }

    public int hashCode() {
        return (((this.f33313a.hashCode() * 31) + Double.hashCode(this.f33314b)) * 31) + this.f33315c.hashCode();
    }

    public String toString() {
        return "InAppPurchase(eventName=" + this.f33313a + ", amount=" + this.f33314b + ", currency=" + this.f33315c + ')';
    }
}
