package p104I7;

import java.util.Objects;

/* JADX INFO: renamed from: I7.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0978p implements InterfaceC0969g {

    /* JADX INFO: renamed from: a */
    private final String f3044a;

    /* JADX INFO: renamed from: b */
    private final C0973k f3045b;

    private C0978p(String str, C0973k c0973k) {
        Objects.requireNonNull(str, "value must not be null");
        this.f3044a = m3672d(str);
        Objects.requireNonNull(c0973k, "params must not be null");
        this.f3045b = c0973k;
    }

    /* JADX INFO: renamed from: d */
    private static String m3672d(String str) {
        if (str.length() == 0) {
            throw new IllegalArgumentException("Token can not be empty");
        }
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if ((i10 == 0 && cCharAt != '*' && !AbstractC0980r.m3678c(cCharAt)) || cCharAt <= ' ' || cCharAt >= 127 || "\"(),;<=>?@[\\]{}".indexOf(cCharAt) >= 0) {
                throw new IllegalArgumentException(String.format("Invalid character in Token at position %d: '%c' (0x%04x)", Integer.valueOf(i10), Character.valueOf(cCharAt), Integer.valueOf(cCharAt)));
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: f */
    public static C0978p m3673f(String str) {
        return new C0978p(str, C0973k.f3035b);
    }

    @Override // p104I7.InterfaceC0974l
    /* JADX INFO: renamed from: a */
    public C0973k mo3596a() {
        return this.f3045b;
    }

    @Override // p104I7.InterfaceC0979q
    /* JADX INFO: renamed from: c */
    public StringBuilder mo3598c(StringBuilder sb2) {
        sb2.append(this.f3044a);
        this.f3045b.m3634o(sb2);
        return sb2;
    }

    @Override // p144M.InterfaceC1457h
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public String get() {
        return this.f3044a;
    }

    @Override // p104I7.InterfaceC0969g
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C0978p mo3597b(C0973k c0973k) {
        Objects.requireNonNull(c0973k, "params must not be null");
        return c0973k.isEmpty() ? this : new C0978p(this.f3044a, c0973k);
    }
}
