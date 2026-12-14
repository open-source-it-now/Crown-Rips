package p405h4;

import android.content.Context;
import com.facebook.react.modules.i18nmanager.C4734a;
import com.facebook.react.uimanager.C4874v;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8206k;

/* JADX INFO: renamed from: h4.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6719j {

    /* JADX INFO: renamed from: a */
    private C4874v f26585a;

    /* JADX INFO: renamed from: b */
    private C4874v f26586b;

    /* JADX INFO: renamed from: c */
    private C4874v f26587c;

    /* JADX INFO: renamed from: d */
    private C4874v f26588d;

    /* JADX INFO: renamed from: e */
    private C4874v f26589e;

    /* JADX INFO: renamed from: f */
    private C4874v f26590f;

    /* JADX INFO: renamed from: g */
    private C4874v f26591g;

    /* JADX INFO: renamed from: h */
    private C4874v f26592h;

    /* JADX INFO: renamed from: i */
    private C4874v f26593i;

    /* JADX INFO: renamed from: j */
    private C4874v f26594j;

    /* JADX INFO: renamed from: k */
    private C4874v f26595k;

    /* JADX INFO: renamed from: l */
    private C4874v f26596l;

    /* JADX INFO: renamed from: m */
    private C4874v f26597m;

    /* JADX INFO: renamed from: h4.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26598a;

        static {
            int[] iArr = new int[EnumC6718i.values().length];
            try {
                iArr[EnumC6718i.BORDER_RADIUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6718i.BORDER_TOP_LEFT_RADIUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6718i.BORDER_TOP_RIGHT_RADIUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6718i.BORDER_BOTTOM_LEFT_RADIUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC6718i.BORDER_BOTTOM_RIGHT_RADIUS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC6718i.BORDER_TOP_START_RADIUS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC6718i.BORDER_TOP_END_RADIUS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC6718i.BORDER_BOTTOM_START_RADIUS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC6718i.BORDER_BOTTOM_END_RADIUS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC6718i.BORDER_START_START_RADIUS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC6718i.BORDER_START_END_RADIUS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC6718i.BORDER_END_START_RADIUS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC6718i.BORDER_END_END_RADIUS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f26598a = iArr;
        }
    }

    public C6719j(C4874v c4874v, C4874v c4874v2, C4874v c4874v3, C4874v c4874v4, C4874v c4874v5, C4874v c4874v6, C4874v c4874v7, C4874v c4874v8, C4874v c4874v9, C4874v c4874v10, C4874v c4874v11, C4874v c4874v12, C4874v c4874v13) {
        this.f26585a = c4874v;
        this.f26586b = c4874v2;
        this.f26587c = c4874v3;
        this.f26588d = c4874v4;
        this.f26589e = c4874v5;
        this.f26590f = c4874v6;
        this.f26591g = c4874v7;
        this.f26592h = c4874v8;
        this.f26593i = c4874v9;
        this.f26594j = c4874v10;
        this.f26595k = c4874v11;
        this.f26596l = c4874v12;
        this.f26597m = c4874v13;
    }

    /* JADX INFO: renamed from: a */
    private final C6725p m29490a(C6726q c6726q, C6726q c6726q2, C6726q c6726q3, C6726q c6726q4, float f10, float f11) {
        float fM29520b = c6726q.m29520b() + c6726q3.m29520b();
        float fM29519a = c6726q.m29519a() + c6726q2.m29519a();
        float fM29520b2 = c6726q2.m29520b() + c6726q4.m29520b();
        float fM29519a2 = c6726q3.m29519a() + c6726q4.m29519a();
        float fMin = fM29520b > 0.0f ? Math.min(f11 / fM29520b, 1.0f) : 0.0f;
        float fMin2 = fM29519a > 0.0f ? Math.min(f10 / fM29519a, 1.0f) : 0.0f;
        float fMin3 = fM29520b2 > 0.0f ? Math.min(f11 / fM29520b2, 1.0f) : 0.0f;
        float fMin4 = fM29519a2 > 0.0f ? Math.min(f10 / fM29519a2, 1.0f) : 0.0f;
        return new C6725p(new C6726q(c6726q.m29519a() * Math.min(fMin2, fMin), c6726q.m29520b() * Math.min(fMin2, fMin)), new C6726q(c6726q2.m29519a() * Math.min(fMin3, fMin2), c6726q2.m29520b() * Math.min(fMin3, fMin2)), new C6726q(c6726q3.m29519a() * Math.min(fMin4, fMin), c6726q3.m29520b() * Math.min(fMin4, fMin)), new C6726q(c6726q4.m29519a() * Math.min(fMin4, fMin3), c6726q4.m29520b() * Math.min(fMin4, fMin3)));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m29491b() {
        return (this.f26585a == null && this.f26586b == null && this.f26587c == null && this.f26588d == null && this.f26589e == null && this.f26590f == null && this.f26591g == null && this.f26592h == null && this.f26593i == null && this.f26594j == null && this.f26595k == null && this.f26596l == null && this.f26597m == null) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public final C6725p m29492c(int i10, Context context, float f10, float f11) {
        Intrinsics.checkNotNullParameter(context, "context");
        C6726q c6726q = new C6726q(0.0f, 0.0f);
        if (i10 == 0) {
            C4874v c4874v = this.f26594j;
            if (c4874v == null && (c4874v = this.f26590f) == null && (c4874v = this.f26586b) == null) {
                c4874v = this.f26585a;
            }
            C6726q c6726q2 = c4874v != null ? new C6726q(c4874v, f10, f11) : c6726q;
            C4874v c4874v2 = this.f26596l;
            if (c4874v2 == null && (c4874v2 = this.f26591g) == null && (c4874v2 = this.f26587c) == null) {
                c4874v2 = this.f26585a;
            }
            C6726q c6726q3 = c4874v2 != null ? new C6726q(c4874v2, f10, f11) : c6726q;
            C4874v c4874v3 = this.f26595k;
            if (c4874v3 == null && (c4874v3 = this.f26592h) == null && (c4874v3 = this.f26588d) == null) {
                c4874v3 = this.f26585a;
            }
            C6726q c6726q4 = c4874v3 != null ? new C6726q(c4874v3, f10, f11) : c6726q;
            C4874v c4874v4 = this.f26597m;
            if (c4874v4 == null && (c4874v4 = this.f26593i) == null && (c4874v4 = this.f26589e) == null) {
                c4874v4 = this.f26585a;
            }
            if (c4874v4 != null) {
                c6726q = new C6726q(c4874v4, f10, f11);
            }
            return m29490a(c6726q2, c6726q3, c6726q4, c6726q, f10, f11);
        }
        if (i10 != 1) {
            throw new IllegalArgumentException("Expected?.resolved layout direction");
        }
        if (C4734a.f18910a.m20693b().m20688d(context)) {
            C4874v c4874v5 = this.f26596l;
            if (c4874v5 == null && (c4874v5 = this.f26591g) == null && (c4874v5 = this.f26587c) == null) {
                c4874v5 = this.f26585a;
            }
            C6726q c6726q5 = c4874v5 != null ? new C6726q(c4874v5, f10, f11) : c6726q;
            C4874v c4874v6 = this.f26594j;
            if (c4874v6 == null && (c4874v6 = this.f26590f) == null && (c4874v6 = this.f26586b) == null) {
                c4874v6 = this.f26585a;
            }
            C6726q c6726q6 = c4874v6 != null ? new C6726q(c4874v6, f10, f11) : c6726q;
            C4874v c4874v7 = this.f26597m;
            if (c4874v7 == null && (c4874v7 = this.f26593i) == null && (c4874v7 = this.f26589e) == null) {
                c4874v7 = this.f26585a;
            }
            C6726q c6726q7 = c4874v7 != null ? new C6726q(c4874v7, f10, f11) : c6726q;
            C4874v c4874v8 = this.f26595k;
            if (c4874v8 == null && (c4874v8 = this.f26592h) == null && (c4874v8 = this.f26588d) == null) {
                c4874v8 = this.f26585a;
            }
            if (c4874v8 != null) {
                c6726q = new C6726q(c4874v8, f10, f11);
            }
            return m29490a(c6726q5, c6726q6, c6726q7, c6726q, f10, f11);
        }
        C4874v c4874v9 = this.f26596l;
        if (c4874v9 == null && (c4874v9 = this.f26591g) == null && (c4874v9 = this.f26586b) == null) {
            c4874v9 = this.f26585a;
        }
        C6726q c6726q8 = c4874v9 != null ? new C6726q(c4874v9, f10, f11) : c6726q;
        C4874v c4874v10 = this.f26594j;
        if (c4874v10 == null && (c4874v10 = this.f26590f) == null && (c4874v10 = this.f26587c) == null) {
            c4874v10 = this.f26585a;
        }
        C6726q c6726q9 = c4874v10 != null ? new C6726q(c4874v10, f10, f11) : c6726q;
        C4874v c4874v11 = this.f26597m;
        if (c4874v11 == null && (c4874v11 = this.f26592h) == null && (c4874v11 = this.f26588d) == null) {
            c4874v11 = this.f26585a;
        }
        C6726q c6726q10 = c4874v11 != null ? new C6726q(c4874v11, f10, f11) : c6726q;
        C4874v c4874v12 = this.f26595k;
        if (c4874v12 == null && (c4874v12 = this.f26593i) == null && (c4874v12 = this.f26589e) == null) {
            c4874v12 = this.f26585a;
        }
        if (c4874v12 != null) {
            c6726q = new C6726q(c4874v12, f10, f11);
        }
        return m29490a(c6726q8, c6726q9, c6726q10, c6726q, f10, f11);
    }

    /* JADX INFO: renamed from: d */
    public final void m29493d(EnumC6718i property, C4874v c4874v) {
        Intrinsics.checkNotNullParameter(property, "property");
        switch (a.f26598a[property.ordinal()]) {
            case 1:
                this.f26585a = c4874v;
                return;
            case 2:
                this.f26586b = c4874v;
                return;
            case 3:
                this.f26587c = c4874v;
                return;
            case 4:
                this.f26588d = c4874v;
                return;
            case 5:
                this.f26589e = c4874v;
                return;
            case 6:
                this.f26590f = c4874v;
                return;
            case 7:
                this.f26591g = c4874v;
                return;
            case 8:
                this.f26592h = c4874v;
                return;
            case 9:
                this.f26593i = c4874v;
                return;
            case 10:
                this.f26594j = c4874v;
                return;
            case 11:
                this.f26595k = c4874v;
                return;
            case 12:
                this.f26596l = c4874v;
                return;
            case 13:
                this.f26597m = c4874v;
                return;
            default:
                throw new C8206k();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6719j)) {
            return false;
        }
        C6719j c6719j = (C6719j) obj;
        return Intrinsics.m34617b(this.f26585a, c6719j.f26585a) && Intrinsics.m34617b(this.f26586b, c6719j.f26586b) && Intrinsics.m34617b(this.f26587c, c6719j.f26587c) && Intrinsics.m34617b(this.f26588d, c6719j.f26588d) && Intrinsics.m34617b(this.f26589e, c6719j.f26589e) && Intrinsics.m34617b(this.f26590f, c6719j.f26590f) && Intrinsics.m34617b(this.f26591g, c6719j.f26591g) && Intrinsics.m34617b(this.f26592h, c6719j.f26592h) && Intrinsics.m34617b(this.f26593i, c6719j.f26593i) && Intrinsics.m34617b(this.f26594j, c6719j.f26594j) && Intrinsics.m34617b(this.f26595k, c6719j.f26595k) && Intrinsics.m34617b(this.f26596l, c6719j.f26596l) && Intrinsics.m34617b(this.f26597m, c6719j.f26597m);
    }

    public int hashCode() {
        C4874v c4874v = this.f26585a;
        int iHashCode = (c4874v == null ? 0 : c4874v.hashCode()) * 31;
        C4874v c4874v2 = this.f26586b;
        int iHashCode2 = (iHashCode + (c4874v2 == null ? 0 : c4874v2.hashCode())) * 31;
        C4874v c4874v3 = this.f26587c;
        int iHashCode3 = (iHashCode2 + (c4874v3 == null ? 0 : c4874v3.hashCode())) * 31;
        C4874v c4874v4 = this.f26588d;
        int iHashCode4 = (iHashCode3 + (c4874v4 == null ? 0 : c4874v4.hashCode())) * 31;
        C4874v c4874v5 = this.f26589e;
        int iHashCode5 = (iHashCode4 + (c4874v5 == null ? 0 : c4874v5.hashCode())) * 31;
        C4874v c4874v6 = this.f26590f;
        int iHashCode6 = (iHashCode5 + (c4874v6 == null ? 0 : c4874v6.hashCode())) * 31;
        C4874v c4874v7 = this.f26591g;
        int iHashCode7 = (iHashCode6 + (c4874v7 == null ? 0 : c4874v7.hashCode())) * 31;
        C4874v c4874v8 = this.f26592h;
        int iHashCode8 = (iHashCode7 + (c4874v8 == null ? 0 : c4874v8.hashCode())) * 31;
        C4874v c4874v9 = this.f26593i;
        int iHashCode9 = (iHashCode8 + (c4874v9 == null ? 0 : c4874v9.hashCode())) * 31;
        C4874v c4874v10 = this.f26594j;
        int iHashCode10 = (iHashCode9 + (c4874v10 == null ? 0 : c4874v10.hashCode())) * 31;
        C4874v c4874v11 = this.f26595k;
        int iHashCode11 = (iHashCode10 + (c4874v11 == null ? 0 : c4874v11.hashCode())) * 31;
        C4874v c4874v12 = this.f26596l;
        int iHashCode12 = (iHashCode11 + (c4874v12 == null ? 0 : c4874v12.hashCode())) * 31;
        C4874v c4874v13 = this.f26597m;
        return iHashCode12 + (c4874v13 != null ? c4874v13.hashCode() : 0);
    }

    public String toString() {
        return "BorderRadiusStyle(uniform=" + this.f26585a + ", topLeft=" + this.f26586b + ", topRight=" + this.f26587c + ", bottomLeft=" + this.f26588d + ", bottomRight=" + this.f26589e + ", topStart=" + this.f26590f + ", topEnd=" + this.f26591g + ", bottomStart=" + this.f26592h + ", bottomEnd=" + this.f26593i + ", startStart=" + this.f26594j + ", startEnd=" + this.f26595k + ", endStart=" + this.f26596l + ", endEnd=" + this.f26597m + ")";
    }

    public /* synthetic */ C6719j(C4874v c4874v, C4874v c4874v2, C4874v c4874v3, C4874v c4874v4, C4874v c4874v5, C4874v c4874v6, C4874v c4874v7, C4874v c4874v8, C4874v c4874v9, C4874v c4874v10, C4874v c4874v11, C4874v c4874v12, C4874v c4874v13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : c4874v, (i10 & 2) != 0 ? null : c4874v2, (i10 & 4) != 0 ? null : c4874v3, (i10 & 8) != 0 ? null : c4874v4, (i10 & 16) != 0 ? null : c4874v5, (i10 & 32) != 0 ? null : c4874v6, (i10 & 64) != 0 ? null : c4874v7, (i10 & 128) != 0 ? null : c4874v8, (i10 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? null : c4874v9, (i10 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? null : c4874v10, (i10 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : c4874v11, (i10 & 2048) != 0 ? null : c4874v12, (i10 & 4096) != 0 ? null : c4874v13);
    }
}
