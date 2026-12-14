package p581v4;

import com.facebook.soloader.AbstractC5046E;
import com.facebook.soloader.AbstractC5048G;
import com.facebook.soloader.AbstractC5065p;
import com.facebook.soloader.C5043B;
import com.facebook.soloader.C5044C;
import com.facebook.soloader.C5052c;

/* JADX INFO: renamed from: v4.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9239k implements InterfaceC9236h {
    @Override // p581v4.InterfaceC9236h
    /* JADX INFO: renamed from: a */
    public boolean mo39644a(UnsatisfiedLinkError unsatisfiedLinkError, AbstractC5046E[] abstractC5046EArr) {
        if (!(unsatisfiedLinkError instanceof C5044C) || (unsatisfiedLinkError instanceof C5043B)) {
            return false;
        }
        String strM22079a = ((C5044C) unsatisfiedLinkError).m22079a();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Reunpacking NonApk UnpackingSoSources due to ");
        sb2.append(unsatisfiedLinkError);
        sb2.append(strM22079a == null ? "" : ", retrying for specific library " + strM22079a);
        AbstractC5065p.m22182b("SoLoader", sb2.toString());
        for (AbstractC5046E abstractC5046E : abstractC5046EArr) {
            if (abstractC5046E instanceof AbstractC5048G) {
                AbstractC5048G abstractC5048G = (AbstractC5048G) abstractC5046E;
                if (abstractC5048G instanceof C5052c) {
                    continue;
                } else {
                    try {
                        AbstractC5065p.m22182b("SoLoader", "Runpacking " + abstractC5048G.mo22082c());
                        abstractC5048G.mo22084e(2);
                    } catch (Exception e10) {
                        AbstractC5065p.m22183c("SoLoader", "Encountered an exception while reunpacking " + abstractC5048G.mo22082c() + " for library " + strM22079a + ": ", e10);
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
