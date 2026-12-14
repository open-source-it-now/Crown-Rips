package p474m9;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: m9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8289b implements InterfaceC8305r {

    /* JADX INFO: renamed from: a */
    private static final C8294g f31369a = C8294g.m35658c();

    /* JADX INFO: renamed from: d */
    private InterfaceC8303p m35500d(InterfaceC8303p interfaceC8303p) throws C8298k {
        if (interfaceC8303p == null || interfaceC8303p.mo27667d()) {
            return interfaceC8303p;
        }
        throw m35501e(interfaceC8303p).m35792a().m35737i(interfaceC8303p);
    }

    /* JADX INFO: renamed from: e */
    private C8309v m35501e(InterfaceC8303p interfaceC8303p) {
        return interfaceC8303p instanceof AbstractC8288a ? ((AbstractC8288a) interfaceC8303p).m35497g() : new C8309v(interfaceC8303p);
    }

    @Override // p474m9.InterfaceC8305r
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceC8303p mo35503b(InputStream inputStream, C8294g c8294g) {
        return m35500d(m35506h(inputStream, c8294g));
    }

    @Override // p474m9.InterfaceC8305r
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public InterfaceC8303p mo35502a(InputStream inputStream, C8294g c8294g) {
        return m35500d(m35507i(inputStream, c8294g));
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC8303p m35506h(InputStream inputStream, C8294g c8294g) throws C8298k {
        try {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return null;
            }
            return m35507i(new AbstractC8288a.a.C9626a(inputStream, C8292e.m35536A(i10, inputStream)), c8294g);
        } catch (IOException e10) {
            throw new C8298k(e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC8303p m35507i(InputStream inputStream, C8294g c8294g) throws C8298k {
        C8292e c8292eM35544g = C8292e.m35544g(inputStream);
        InterfaceC8303p interfaceC8303p = (InterfaceC8303p) mo27673c(c8292eM35544g, c8294g);
        try {
            c8292eM35544g.m35560a(0);
            return interfaceC8303p;
        } catch (C8298k e10) {
            throw e10.m35737i(interfaceC8303p);
        }
    }
}
