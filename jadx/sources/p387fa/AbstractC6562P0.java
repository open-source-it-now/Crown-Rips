package p387fa;

import java.io.InputStream;

/* JADX INFO: renamed from: fa.P0 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC6562P0 extends InputStream {

    /* JADX INFO: renamed from: a */
    protected final InputStream f25787a;

    /* JADX INFO: renamed from: b */
    private int f25788b;

    AbstractC6562P0(InputStream inputStream, int i10) {
        this.f25787a = inputStream;
        this.f25788b = i10;
    }

    /* JADX INFO: renamed from: c */
    int m28894c() {
        return this.f25788b;
    }

    /* JADX INFO: renamed from: g */
    protected void m28895g(boolean z10) {
        InputStream inputStream = this.f25787a;
        if (inputStream instanceof C6556M0) {
            ((C6556M0) inputStream).m28886i(z10);
        }
    }
}
