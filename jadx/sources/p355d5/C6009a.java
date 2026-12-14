package p355d5;

import android.graphics.Typeface;

/* JADX INFO: renamed from: d5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6009a extends AbstractC6014f {

    /* JADX INFO: renamed from: a */
    private final Typeface f22856a;

    /* JADX INFO: renamed from: b */
    private final a f22857b;

    /* JADX INFO: renamed from: c */
    private boolean f22858c;

    /* JADX INFO: renamed from: d5.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo23220a(Typeface typeface);
    }

    public C6009a(a aVar, Typeface typeface) {
        this.f22856a = typeface;
        this.f22857b = aVar;
    }

    /* JADX INFO: renamed from: d */
    private void m25541d(Typeface typeface) {
        if (this.f22858c) {
            return;
        }
        this.f22857b.mo23220a(typeface);
    }

    @Override // p355d5.AbstractC6014f
    /* JADX INFO: renamed from: a */
    public void mo22836a(int i10) {
        m25541d(this.f22856a);
    }

    @Override // p355d5.AbstractC6014f
    /* JADX INFO: renamed from: b */
    public void mo22837b(Typeface typeface, boolean z10) {
        m25541d(typeface);
    }

    /* JADX INFO: renamed from: c */
    public void m25542c() {
        this.f22858c = true;
    }
}
