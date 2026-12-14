package p306Z5;

import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: Z5.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C3148g extends AbstractC3144c {

    /* JADX INFO: renamed from: b */
    private ExecutorService f11208b;

    public C3148g(ExecutorService executorService) {
        this.f11208b = executorService;
    }

    @Override // p306Z5.AbstractC3144c
    /* JADX INFO: renamed from: a */
    public void mo12242a(final List list) {
        this.f11208b.submit(new Runnable() { // from class: Z5.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f11206a.m12244b(list);
            }
        });
    }
}
