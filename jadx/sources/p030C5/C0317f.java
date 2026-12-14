package p030C5;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.math.BigDecimal;

/* JADX INFO: renamed from: C5.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0317f extends Number {

    /* JADX INFO: renamed from: a */
    private final String f1231a;

    public C0317f(String str) {
        this.f1231a = str;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private Object writeReplace() {
        return new BigDecimal(this.f1231a);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f1231a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0317f)) {
            return false;
        }
        String str = this.f1231a;
        String str2 = ((C0317f) obj).f1231a;
        return str == str2 || str.equals(str2);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f1231a);
    }

    public int hashCode() {
        return this.f1231a.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f1231a);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f1231a);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f1231a).intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f1231a);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f1231a).longValue();
        }
    }

    public String toString() {
        return this.f1231a;
    }
}
