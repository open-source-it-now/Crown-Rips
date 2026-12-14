package p581v4;

import com.facebook.soloader.AbstractC5046E;
import com.facebook.soloader.AbstractC5065p;
import com.facebook.soloader.C5043B;
import com.facebook.soloader.C5044C;
import com.facebook.soloader.C5052c;
import com.facebook.soloader.C5055f;
import java.io.IOException;

/* JADX INFO: renamed from: v4.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9238j implements InterfaceC9236h {

    /* JADX INFO: renamed from: a */
    private int f34743a;

    public C9238j(int i10) {
        this.f34743a = i10;
    }

    /* JADX INFO: renamed from: b */
    private boolean m39648b(AbstractC5046E[] abstractC5046EArr, String str) {
        for (AbstractC5046E abstractC5046E : abstractC5046EArr) {
            if (abstractC5046E instanceof C5052c) {
                C5052c c5052c = (C5052c) abstractC5046E;
                try {
                    AbstractC5065p.m22182b("SoLoader", "Preparing BackupSoSource for the first time " + c5052c.mo22082c());
                    c5052c.mo22084e(0);
                    for (AbstractC5046E abstractC5046E2 : abstractC5046EArr) {
                        if ((abstractC5046E2 instanceof C5055f) && !(abstractC5046E2 instanceof C5052c)) {
                            ((C5055f) abstractC5046E2).m22171h();
                        }
                    }
                    return true;
                } catch (Exception e10) {
                    AbstractC5065p.m22183c("SoLoader", "Encountered an exception while reunpacking BackupSoSource " + c5052c.mo22082c() + " for library " + str + ": ", e10);
                    break;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private void m39649c(Error error, String str) {
        AbstractC5065p.m22182b("SoLoader", "Reunpacking BackupSoSources due to " + error + ", retrying for specific library " + str);
    }

    /* JADX INFO: renamed from: d */
    private boolean m39650d(AbstractC5046E[] abstractC5046EArr, String str, int i10) {
        try {
            for (AbstractC5046E abstractC5046E : abstractC5046EArr) {
                if ((abstractC5046E instanceof C5052c) && ((C5052c) abstractC5046E).m22153x(str, i10)) {
                    return true;
                }
            }
            return false;
        } catch (IOException e10) {
            AbstractC5065p.m22182b("SoLoader", "Failed to run recovery for backup so source due to: " + e10);
            return false;
        }
    }

    @Override // p581v4.InterfaceC9236h
    /* JADX INFO: renamed from: a */
    public boolean mo39644a(UnsatisfiedLinkError unsatisfiedLinkError, AbstractC5046E[] abstractC5046EArr) {
        if (!(unsatisfiedLinkError instanceof C5044C)) {
            return false;
        }
        C5044C c5044c = (C5044C) unsatisfiedLinkError;
        String strM22079a = c5044c.m22079a();
        String message = c5044c.getMessage();
        if (strM22079a == null) {
            AbstractC5065p.m22182b("SoLoader", "No so name provided in ULE, cannot recover");
            return false;
        }
        if (c5044c instanceof C5043B) {
            if ((this.f34743a & 1) == 0) {
                return false;
            }
            m39649c(c5044c, strM22079a);
            return m39650d(abstractC5046EArr, strM22079a, 0);
        }
        if (message == null || !(message.contains("/app/") || message.contains("/mnt/"))) {
            return false;
        }
        m39649c(c5044c, strM22079a);
        return m39648b(abstractC5046EArr, strM22079a);
    }
}
