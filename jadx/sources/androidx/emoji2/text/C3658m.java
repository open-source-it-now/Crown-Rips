package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.nio.ByteBuffer;
import p096I.AbstractC0909n;
import p144M.AbstractC1455f;
import p350d0.C5962b;

/* JADX INFO: renamed from: androidx.emoji2.text.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3658m {

    /* JADX INFO: renamed from: a */
    private final C5962b f14478a;

    /* JADX INFO: renamed from: b */
    private final char[] f14479b;

    /* JADX INFO: renamed from: c */
    private final a f14480c = new a(UserVerificationMethods.USER_VERIFY_ALL);

    /* JADX INFO: renamed from: d */
    private final Typeface f14481d;

    /* JADX INFO: renamed from: androidx.emoji2.text.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {

        /* JADX INFO: renamed from: a */
        private final SparseArray f14482a;

        /* JADX INFO: renamed from: b */
        private C3660o f14483b;

        private a() {
            this(1);
        }

        /* JADX INFO: renamed from: a */
        a m15716a(int i10) {
            SparseArray sparseArray = this.f14482a;
            if (sparseArray == null) {
                return null;
            }
            return (a) sparseArray.get(i10);
        }

        /* JADX INFO: renamed from: b */
        final C3660o m15717b() {
            return this.f14483b;
        }

        /* JADX INFO: renamed from: c */
        void m15718c(C3660o c3660o, int i10, int i11) {
            a aVarM15716a = m15716a(c3660o.m15733b(i10));
            if (aVarM15716a == null) {
                aVarM15716a = new a();
                this.f14482a.put(c3660o.m15733b(i10), aVarM15716a);
            }
            if (i11 > i10) {
                aVarM15716a.m15718c(c3660o, i10 + 1, i11);
            } else {
                aVarM15716a.f14483b = c3660o;
            }
        }

        a(int i10) {
            this.f14482a = new SparseArray(i10);
        }
    }

    private C3658m(Typeface typeface, C5962b c5962b) {
        this.f14481d = typeface;
        this.f14478a = c5962b;
        this.f14479b = new char[c5962b.m25424k() * 2];
        m15708a(c5962b);
    }

    /* JADX INFO: renamed from: a */
    private void m15708a(C5962b c5962b) {
        int iM25424k = c5962b.m25424k();
        for (int i10 = 0; i10 < iM25424k; i10++) {
            C3660o c3660o = new C3660o(this, i10);
            Character.toChars(c3660o.m15737f(), this.f14479b, i10 * 2);
            m15715h(c3660o);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C3658m m15709b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            AbstractC0909n.m3462a("EmojiCompat.MetadataRepo.create");
            return new C3658m(typeface, AbstractC3657l.m15701b(byteBuffer));
        } finally {
            AbstractC0909n.m3463b();
        }
    }

    /* JADX INFO: renamed from: c */
    public char[] m15710c() {
        return this.f14479b;
    }

    /* JADX INFO: renamed from: d */
    public C5962b m15711d() {
        return this.f14478a;
    }

    /* JADX INFO: renamed from: e */
    int m15712e() {
        return this.f14478a.m25425l();
    }

    /* JADX INFO: renamed from: f */
    a m15713f() {
        return this.f14480c;
    }

    /* JADX INFO: renamed from: g */
    Typeface m15714g() {
        return this.f14481d;
    }

    /* JADX INFO: renamed from: h */
    void m15715h(C3660o c3660o) {
        AbstractC1455f.m5378h(c3660o, "emoji metadata cannot be null");
        AbstractC1455f.m5372b(c3660o.m15734c() > 0, "invalid metadata codepoint length");
        this.f14480c.m15718c(c3660o, 0, c3660o.m15734c() - 1);
    }
}
