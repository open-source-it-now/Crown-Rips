package p017B4;

import java.util.Set;
import p632z4.C9486c;
import p632z4.InterfaceC9490g;
import p632z4.InterfaceC9491h;
import p632z4.InterfaceC9492i;

/* JADX INFO: renamed from: B4.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0166p implements InterfaceC9492i {

    /* JADX INFO: renamed from: a */
    private final Set f611a;

    /* JADX INFO: renamed from: b */
    private final AbstractC0165o f612b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0169s f613c;

    C0166p(Set set, AbstractC0165o abstractC0165o, InterfaceC0169s interfaceC0169s) {
        this.f611a = set;
        this.f612b = abstractC0165o;
        this.f613c = interfaceC0169s;
    }

    @Override // p632z4.InterfaceC9492i
    /* JADX INFO: renamed from: a */
    public InterfaceC9491h mo686a(String str, Class cls, C9486c c9486c, InterfaceC9490g interfaceC9490g) {
        if (this.f611a.contains(c9486c)) {
            return new C0168r(this.f612b, str, c9486c, interfaceC9490g, this.f613c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", c9486c, this.f611a));
    }
}
