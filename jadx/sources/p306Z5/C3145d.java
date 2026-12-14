package p306Z5;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: Z5.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C3145d extends AbstractC3144c {

    /* JADX INFO: renamed from: b */
    private LinkedList f11203b = new LinkedList();

    /* JADX INFO: renamed from: c */
    private int f11204c;

    public C3145d(int i10) {
        this.f11204c = i10;
    }

    /* JADX INFO: renamed from: d */
    private void m12246d(List list) {
        if (this.f11203b.size() < this.f11204c) {
            this.f11203b.addAll(list);
        }
    }

    @Override // p306Z5.AbstractC3144c
    /* JADX INFO: renamed from: a */
    public void mo12242a(List list) {
        if (this.f11202a == null) {
            m12246d(list);
        } else {
            m12244b(list);
        }
    }

    @Override // p306Z5.AbstractC3144c
    /* JADX INFO: renamed from: c */
    public void mo12245c(AbstractC3144c abstractC3144c) {
        this.f11202a = abstractC3144c;
        m12247e();
    }

    /* JADX INFO: renamed from: e */
    public void m12247e() {
        m12244b(new ArrayList(this.f11203b));
        this.f11203b.clear();
    }
}
