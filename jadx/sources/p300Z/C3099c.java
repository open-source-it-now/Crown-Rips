package p300Z;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;

/* JADX INFO: renamed from: Z.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3099c extends AbstractC3097a {

    /* JADX INFO: renamed from: b */
    private Context f11105b;

    /* JADX INFO: renamed from: c */
    private Uri f11106c;

    C3099c(AbstractC3097a abstractC3097a, Context context, Uri uri) {
        super(abstractC3097a);
        this.f11105b = context;
        this.f11106c = uri;
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: a */
    public boolean mo12090a() {
        return AbstractC3098b.m12106a(this.f11105b, this.f11106c);
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: b */
    public boolean mo12091b() {
        return AbstractC3098b.m12107b(this.f11105b, this.f11106c);
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: c */
    public AbstractC3097a mo12092c(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: d */
    public AbstractC3097a mo12093d(String str, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: e */
    public boolean mo12094e() {
        try {
            return DocumentsContract.deleteDocument(this.f11105b.getContentResolver(), this.f11106c);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: f */
    public boolean mo12095f() {
        return AbstractC3098b.m12109d(this.f11105b, this.f11106c);
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: j */
    public String mo12097j() {
        return AbstractC3098b.m12110e(this.f11105b, this.f11106c);
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: l */
    public String mo12099l() {
        return AbstractC3098b.m12112g(this.f11105b, this.f11106c);
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: m */
    public Uri mo12100m() {
        return this.f11106c;
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: n */
    public boolean mo12101n() {
        return AbstractC3098b.m12113h(this.f11105b, this.f11106c);
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: o */
    public boolean mo12102o() {
        return AbstractC3098b.m12114i(this.f11105b, this.f11106c);
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: p */
    public long mo12103p() {
        return AbstractC3098b.m12115j(this.f11105b, this.f11106c);
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: q */
    public long mo12104q() {
        return AbstractC3098b.m12116k(this.f11105b, this.f11106c);
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: r */
    public AbstractC3097a[] mo12105r() {
        throw new UnsupportedOperationException();
    }
}
