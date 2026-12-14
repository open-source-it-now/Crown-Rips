package p581v4;

import com.facebook.soloader.AbstractC5046E;
import com.facebook.soloader.AbstractC5065p;
import com.facebook.soloader.C5062m;
import com.facebook.soloader.InterfaceC5051b;

/* JADX INFO: renamed from: v4.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9240l implements InterfaceC9236h {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p581v4.InterfaceC9236h
    /* JADX INFO: renamed from: a */
    public boolean mo39644a(UnsatisfiedLinkError unsatisfiedLinkError, AbstractC5046E[] abstractC5046EArr) {
        for (C5062m c5062m : abstractC5046EArr) {
            if (c5062m instanceof InterfaceC5051b) {
                AbstractC5065p.m22182b("SoLoader", "Waiting on SoSource " + c5062m.mo22082c());
                c5062m.mo22092a();
            }
        }
        return true;
    }
}
