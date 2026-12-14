package expo.modules.adapters.react;

import com.facebook.react.InterfaceC4486M;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p043D6.InterfaceC0447d;

/* JADX INFO: renamed from: expo.modules.adapters.react.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6211d implements InterfaceC0447d {

    /* JADX INFO: renamed from: a */
    private Collection f23665a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public void m26617a(InterfaceC4486M interfaceC4486M) {
        this.f23665a.add(interfaceC4486M);
    }

    /* JADX INFO: renamed from: b */
    public Collection m26618b() {
        return this.f23665a;
    }

    @Override // p043D6.InterfaceC0447d
    /* JADX INFO: renamed from: c */
    public List mo1713c() {
        return Collections.singletonList(C6211d.class);
    }
}
