package p169O0;

import androidx.work.EnumC3963w;
import androidx.work.InterfaceC3956p;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;
import p073G0.AbstractC0766f;
import p073G0.C0763c;
import p073G0.C0769i;
import p073G0.InterfaceC0765e;
import p157N0.InterfaceC1675b;
import p157N0.InterfaceC1690q;

/* JADX INFO: renamed from: O0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC1763a implements Runnable {

    /* JADX INFO: renamed from: a */
    private final C0763c f5827a = new C0763c();

    /* JADX INFO: renamed from: O0.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractRunnableC1763a {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C0769i f5828b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ UUID f5829c;

        a(C0769i c0769i, UUID uuid) {
            this.f5828b = c0769i;
            this.f5829c = uuid;
        }

        @Override // p169O0.AbstractRunnableC1763a
        /* JADX INFO: renamed from: g */
        void mo6983g() {
            WorkDatabase workDatabaseM3058s = this.f5828b.m3058s();
            workDatabaseM3058s.m37303e();
            try {
                m6980a(this.f5828b, this.f5829c.toString());
                workDatabaseM3058s.m37300B();
                workDatabaseM3058s.m37305i();
                m6982f(this.f5828b);
            } catch (Throwable th) {
                workDatabaseM3058s.m37305i();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: O0.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractRunnableC1763a {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C0769i f5830b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f5831c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ boolean f5832d;

        b(C0769i c0769i, String str, boolean z10) {
            this.f5830b = c0769i;
            this.f5831c = str;
            this.f5832d = z10;
        }

        @Override // p169O0.AbstractRunnableC1763a
        /* JADX INFO: renamed from: g */
        void mo6983g() {
            WorkDatabase workDatabaseM3058s = this.f5830b.m3058s();
            workDatabaseM3058s.m37303e();
            try {
                Iterator it = workDatabaseM3058s.mo17861M().mo6524k(this.f5831c).iterator();
                while (it.hasNext()) {
                    m6980a(this.f5830b, (String) it.next());
                }
                workDatabaseM3058s.m37300B();
                workDatabaseM3058s.m37305i();
                if (this.f5832d) {
                    m6982f(this.f5830b);
                }
            } catch (Throwable th) {
                workDatabaseM3058s.m37305i();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static AbstractRunnableC1763a m6977b(UUID uuid, C0769i c0769i) {
        return new a(c0769i, uuid);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractRunnableC1763a m6978c(String str, C0769i c0769i, boolean z10) {
        return new b(c0769i, str, z10);
    }

    /* JADX INFO: renamed from: e */
    private void m6979e(WorkDatabase workDatabase, String str) {
        InterfaceC1690q interfaceC1690qMo17861M = workDatabase.mo17861M();
        InterfaceC1675b interfaceC1675bMo17856E = workDatabase.mo17856E();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            EnumC3963w enumC3963wMo6525l = interfaceC1690qMo17861M.mo6525l(str2);
            if (enumC3963wMo6525l != EnumC3963w.SUCCEEDED && enumC3963wMo6525l != EnumC3963w.FAILED) {
                interfaceC1690qMo17861M.mo6515b(EnumC3963w.CANCELLED, str2);
            }
            linkedList.addAll(interfaceC1675bMo17856E.mo6486a(str2));
        }
    }

    /* JADX INFO: renamed from: a */
    void m6980a(C0769i c0769i, String str) {
        m6979e(c0769i.m3058s(), str);
        c0769i.m3056q().m3014l(str);
        Iterator it = c0769i.m3057r().iterator();
        while (it.hasNext()) {
            ((InterfaceC0765e) it.next()).mo3019e(str);
        }
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC3956p m6981d() {
        return this.f5827a;
    }

    /* JADX INFO: renamed from: f */
    void m6982f(C0769i c0769i) {
        AbstractC0766f.m3021b(c0769i.m3054m(), c0769i.m3058s(), c0769i.m3057r());
    }

    /* JADX INFO: renamed from: g */
    abstract void mo6983g();

    @Override // java.lang.Runnable
    public void run() {
        try {
            mo6983g();
            this.f5827a.m3002a(InterfaceC3956p.f16244a);
        } catch (Throwable th) {
            this.f5827a.m3002a(new InterfaceC3956p.b.a(th));
        }
    }
}
