package p300Z;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Log;
import java.util.ArrayList;
import p012B.AbstractC0094e;

/* JADX INFO: renamed from: Z.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3100d extends AbstractC3097a {

    /* JADX INFO: renamed from: b */
    private Context f11107b;

    /* JADX INFO: renamed from: c */
    private Uri f11108c;

    C3100d(AbstractC3097a abstractC3097a, Context context, Uri uri) {
        super(abstractC3097a);
        this.f11107b = context;
        this.f11108c = uri;
    }

    /* JADX INFO: renamed from: s */
    private static void m12120s(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                AbstractC0094e.m401a(autoCloseable);
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private static Uri m12121t(Context context, Uri uri, String str, String str2) {
        try {
            return DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: a */
    public boolean mo12090a() {
        return AbstractC3098b.m12106a(this.f11107b, this.f11108c);
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: b */
    public boolean mo12091b() {
        return AbstractC3098b.m12107b(this.f11107b, this.f11108c);
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: c */
    public AbstractC3097a mo12092c(String str) {
        Uri uriM12121t = m12121t(this.f11107b, this.f11108c, "vnd.android.document/directory", str);
        if (uriM12121t != null) {
            return new C3100d(this, this.f11107b, uriM12121t);
        }
        return null;
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: d */
    public AbstractC3097a mo12093d(String str, String str2) {
        Uri uriM12121t = m12121t(this.f11107b, this.f11108c, str, str2);
        if (uriM12121t != null) {
            return new C3100d(this, this.f11107b, uriM12121t);
        }
        return null;
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: e */
    public boolean mo12094e() {
        try {
            return DocumentsContract.deleteDocument(this.f11107b.getContentResolver(), this.f11108c);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: f */
    public boolean mo12095f() {
        return AbstractC3098b.m12109d(this.f11107b, this.f11108c);
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: j */
    public String mo12097j() {
        return AbstractC3098b.m12110e(this.f11107b, this.f11108c);
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: l */
    public String mo12099l() {
        return AbstractC3098b.m12112g(this.f11107b, this.f11108c);
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: m */
    public Uri mo12100m() {
        return this.f11108c;
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: n */
    public boolean mo12101n() {
        return AbstractC3098b.m12113h(this.f11107b, this.f11108c);
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: o */
    public boolean mo12102o() {
        return AbstractC3098b.m12114i(this.f11107b, this.f11108c);
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: p */
    public long mo12103p() {
        return AbstractC3098b.m12115j(this.f11107b, this.f11108c);
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: q */
    public long mo12104q() {
        return AbstractC3098b.m12116k(this.f11107b, this.f11108c);
    }

    @Override // p300Z.AbstractC3097a
    /* JADX INFO: renamed from: r */
    public AbstractC3097a[] mo12105r() {
        ContentResolver contentResolver = this.f11107b.getContentResolver();
        Uri uri = this.f11108c;
        Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = contentResolver.query(uriBuildChildDocumentsUriUsingTree, new String[]{"document_id"}, null, null, null);
                while (cursorQuery.moveToNext()) {
                    arrayList.add(DocumentsContract.buildDocumentUriUsingTree(this.f11108c, cursorQuery.getString(0)));
                }
            } catch (Exception e10) {
                Log.w("DocumentFile", "Failed query: " + e10);
            }
            m12120s(cursorQuery);
            Uri[] uriArr = (Uri[]) arrayList.toArray(new Uri[0]);
            AbstractC3097a[] abstractC3097aArr = new AbstractC3097a[uriArr.length];
            for (int i10 = 0; i10 < uriArr.length; i10++) {
                abstractC3097aArr[i10] = new C3100d(this, this.f11107b, uriArr[i10]);
            }
            return abstractC3097aArr;
        } catch (Throwable th) {
            m12120s(cursorQuery);
            throw th;
        }
    }
}
