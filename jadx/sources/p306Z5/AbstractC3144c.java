package p306Z5;

import java.util.List;

/* JADX INFO: renamed from: Z5.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3144c {

    /* JADX INFO: renamed from: a */
    protected AbstractC3144c f11202a;

    /* JADX INFO: renamed from: a */
    public abstract void mo12242a(List list);

    /* JADX INFO: renamed from: b */
    protected void m12244b(List list) {
        AbstractC3144c abstractC3144c = this.f11202a;
        if (abstractC3144c == null) {
            return;
        }
        abstractC3144c.mo12242a(list);
    }

    /* JADX INFO: renamed from: c */
    public void mo12245c(AbstractC3144c abstractC3144c) {
        this.f11202a = abstractC3144c;
    }
}
