package p387fa;

import java.io.IOException;

/* JADX INFO: renamed from: fa.h */
/* JADX INFO: loaded from: classes3.dex */
public class C6587h extends IOException {

    /* JADX INFO: renamed from: a */
    private Throwable f25830a;

    C6587h(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f25830a;
    }

    C6587h(String str, Throwable th) {
        super(str);
        this.f25830a = th;
    }
}
