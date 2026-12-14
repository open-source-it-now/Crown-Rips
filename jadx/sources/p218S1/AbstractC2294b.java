package p218S1;

/* JADX INFO: renamed from: S1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2294b implements InterfaceC2297e {
    @Override // p218S1.InterfaceC2297e
    /* JADX INFO: renamed from: a */
    public void mo8973a(InterfaceC2295c interfaceC2295c) {
        boolean zMo8958a = interfaceC2295c.mo8958a();
        try {
            mo8978f(interfaceC2295c);
        } finally {
            if (zMo8958a) {
                interfaceC2295c.close();
            }
        }
    }

    @Override // p218S1.InterfaceC2297e
    /* JADX INFO: renamed from: c */
    public void mo8975c(InterfaceC2295c interfaceC2295c) {
        try {
            mo8977e(interfaceC2295c);
        } finally {
            interfaceC2295c.close();
        }
    }

    /* JADX INFO: renamed from: e */
    protected abstract void mo8977e(InterfaceC2295c interfaceC2295c);

    /* JADX INFO: renamed from: f */
    protected abstract void mo8978f(InterfaceC2295c interfaceC2295c);

    @Override // p218S1.InterfaceC2297e
    /* JADX INFO: renamed from: b */
    public void mo8974b(InterfaceC2295c interfaceC2295c) {
    }

    @Override // p218S1.InterfaceC2297e
    /* JADX INFO: renamed from: d */
    public void mo8976d(InterfaceC2295c interfaceC2295c) {
    }
}
