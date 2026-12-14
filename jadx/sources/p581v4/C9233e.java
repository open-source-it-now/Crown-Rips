package p581v4;

import com.facebook.soloader.AbstractC5046E;

/* JADX INFO: renamed from: v4.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9233e implements InterfaceC9236h {

    /* JADX INFO: renamed from: a */
    private final InterfaceC9236h[] f34735a;

    /* JADX INFO: renamed from: b */
    private int f34736b = 0;

    public C9233e(InterfaceC9236h... interfaceC9236hArr) {
        this.f34735a = interfaceC9236hArr;
    }

    @Override // p581v4.InterfaceC9236h
    /* JADX INFO: renamed from: a */
    public boolean mo39644a(UnsatisfiedLinkError unsatisfiedLinkError, AbstractC5046E[] abstractC5046EArr) {
        int i10;
        InterfaceC9236h[] interfaceC9236hArr;
        do {
            i10 = this.f34736b;
            interfaceC9236hArr = this.f34735a;
            if (i10 >= interfaceC9236hArr.length) {
                return false;
            }
            this.f34736b = i10 + 1;
        } while (!interfaceC9236hArr[i10].mo39644a(unsatisfiedLinkError, abstractC5046EArr));
        return true;
    }
}
