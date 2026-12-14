package p157N0;

import androidx.work.C3926e;
import p516q0.AbstractC8667i;
import p516q0.AbstractC8675q;
import p516q0.AbstractC8682x;
import p565u0.InterfaceC9097k;

/* JADX INFO: renamed from: N0.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1688o implements InterfaceC1687n {

    /* JADX INFO: renamed from: a */
    private final AbstractC8675q f5510a;

    /* JADX INFO: renamed from: b */
    private final AbstractC8667i f5511b;

    /* JADX INFO: renamed from: c */
    private final AbstractC8682x f5512c;

    /* JADX INFO: renamed from: d */
    private final AbstractC8682x f5513d;

    /* JADX INFO: renamed from: N0.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC8667i {
        a(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // p516q0.AbstractC8667i
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo6491i(InterfaceC9097k interfaceC9097k, C1686m c1686m) throws Throwable {
            String str = c1686m.f5508a;
            if (str == null) {
                interfaceC9097k.mo37278c1(1);
            } else {
                interfaceC9097k.mo37275M(1, str);
            }
            byte[] bArrM17840l = C3926e.m17840l(c1686m.f5509b);
            if (bArrM17840l == null) {
                interfaceC9097k.mo37278c1(2);
            } else {
                interfaceC9097k.mo37280w0(2, bArrM17840l);
            }
        }
    }

    /* JADX INFO: renamed from: N0.o$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC8682x {
        b(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* JADX INFO: renamed from: N0.o$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c extends AbstractC8682x {
        c(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "DELETE FROM WorkProgress";
        }
    }

    public C1688o(AbstractC8675q abstractC8675q) {
        this.f5510a = abstractC8675q;
        this.f5511b = new a(abstractC8675q);
        this.f5512c = new b(abstractC8675q);
        this.f5513d = new c(abstractC8675q);
    }

    @Override // p157N0.InterfaceC1687n
    /* JADX INFO: renamed from: a */
    public void mo6504a(String str) {
        this.f5510a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f5512c.m37368b();
        if (str == null) {
            interfaceC9097kM37368b.mo37278c1(1);
        } else {
            interfaceC9097kM37368b.mo37275M(1, str);
        }
        this.f5510a.m37303e();
        try {
            interfaceC9097kM37368b.mo37276R();
            this.f5510a.m37300B();
        } finally {
            this.f5510a.m37305i();
            this.f5512c.m37370h(interfaceC9097kM37368b);
        }
    }

    @Override // p157N0.InterfaceC1687n
    /* JADX INFO: renamed from: b */
    public void mo6505b(C1686m c1686m) {
        this.f5510a.m37302d();
        this.f5510a.m37303e();
        try {
            this.f5511b.m37288j(c1686m);
            this.f5510a.m37300B();
        } finally {
            this.f5510a.m37305i();
        }
    }

    @Override // p157N0.InterfaceC1687n
    /* JADX INFO: renamed from: c */
    public void mo6506c() {
        this.f5510a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f5513d.m37368b();
        this.f5510a.m37303e();
        try {
            interfaceC9097kM37368b.mo37276R();
            this.f5510a.m37300B();
        } finally {
            this.f5510a.m37305i();
            this.f5513d.m37370h(interfaceC9097kM37368b);
        }
    }
}
