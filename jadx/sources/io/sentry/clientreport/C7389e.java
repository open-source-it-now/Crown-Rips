package io.sentry.clientreport;

import io.sentry.AbstractC7487l;
import io.sentry.C7012T2;
import io.sentry.C7480j3;
import io.sentry.C7517n3;
import io.sentry.C7580q2;
import io.sentry.C7725w3;
import io.sentry.EnumC7414e3;
import io.sentry.EnumC7422f3;
import io.sentry.EnumC7482k;
import io.sentry.protocol.C7541E;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: io.sentry.clientreport.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7389e implements InterfaceC7392h {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7393i f29041a = new C7386b();

    /* JADX INFO: renamed from: b */
    private final C7725w3 f29042b;

    public C7389e(C7725w3 c7725w3) {
        this.f29042b = c7725w3;
    }

    /* JADX INFO: renamed from: f */
    private EnumC7482k m32018f(EnumC7414e3 enumC7414e3) {
        if (EnumC7414e3.Event.equals(enumC7414e3)) {
            return EnumC7482k.Error;
        }
        if (EnumC7414e3.Session.equals(enumC7414e3)) {
            return EnumC7482k.Session;
        }
        if (EnumC7414e3.Transaction.equals(enumC7414e3)) {
            return EnumC7482k.Transaction;
        }
        if (EnumC7414e3.UserFeedback.equals(enumC7414e3)) {
            return EnumC7482k.UserReport;
        }
        if (EnumC7414e3.Feedback.equals(enumC7414e3)) {
            return EnumC7482k.Feedback;
        }
        if (EnumC7414e3.Profile.equals(enumC7414e3)) {
            return EnumC7482k.Profile;
        }
        if (EnumC7414e3.ProfileChunk.equals(enumC7414e3)) {
            return EnumC7482k.ProfileChunkUi;
        }
        if (EnumC7414e3.Attachment.equals(enumC7414e3)) {
            return EnumC7482k.Attachment;
        }
        if (EnumC7414e3.CheckIn.equals(enumC7414e3)) {
            return EnumC7482k.Monitor;
        }
        if (EnumC7414e3.ReplayVideo.equals(enumC7414e3)) {
            return EnumC7482k.Replay;
        }
        if (EnumC7414e3.Log.equals(enumC7414e3)) {
            return EnumC7482k.LogItem;
        }
        if (EnumC7414e3.Span.equals(enumC7414e3)) {
            return EnumC7482k.Span;
        }
        return EnumC7414e3.TraceMetric.equals(enumC7414e3) ? EnumC7482k.TraceMetric : EnumC7482k.Default;
    }

    /* JADX INFO: renamed from: g */
    private void m32019g(EnumC7390f enumC7390f, EnumC7482k enumC7482k, Long l10) {
        this.f29042b.getOnDiscard();
    }

    /* JADX INFO: renamed from: h */
    private void m32020h(String str, String str2, Long l10) {
        this.f29041a.mo32011b(new C7388d(str, str2), l10);
    }

    /* JADX INFO: renamed from: j */
    private void m32021j(C7387c c7387c) {
        if (c7387c == null) {
            return;
        }
        for (C7391g c7391g : c7387c.m32012a()) {
            m32020h(c7391g.m32030c(), c7391g.m32028a(), c7391g.m32029b());
        }
    }

    @Override // io.sentry.clientreport.InterfaceC7392h
    /* JADX INFO: renamed from: a */
    public void mo32022a(EnumC7390f enumC7390f, EnumC7482k enumC7482k) {
        mo32024c(enumC7390f, enumC7482k, 1L);
    }

    @Override // io.sentry.clientreport.InterfaceC7392h
    /* JADX INFO: renamed from: b */
    public void mo32023b(EnumC7390f enumC7390f, C7580q2 c7580q2) {
        if (c7580q2 == null) {
            return;
        }
        try {
            Iterator it = c7580q2.m32969c().iterator();
            while (it.hasNext()) {
                mo32026e(enumC7390f, (C7012T2) it.next());
            }
        } catch (Throwable th) {
            this.f29042b.getLogger().mo30528a(EnumC7422f3.ERROR, th, "Unable to record lost envelope.", new Object[0]);
        }
    }

    @Override // io.sentry.clientreport.InterfaceC7392h
    /* JADX INFO: renamed from: c */
    public void mo32024c(EnumC7390f enumC7390f, EnumC7482k enumC7482k, long j10) {
        try {
            m32020h(enumC7390f.getReason(), enumC7482k.getCategory(), Long.valueOf(j10));
            m32019g(enumC7390f, enumC7482k, Long.valueOf(j10));
        } catch (Throwable th) {
            this.f29042b.getLogger().mo30528a(EnumC7422f3.ERROR, th, "Unable to record lost event.", new Object[0]);
        }
    }

    @Override // io.sentry.clientreport.InterfaceC7392h
    /* JADX INFO: renamed from: d */
    public C7580q2 mo32025d(C7580q2 c7580q2) {
        C7387c c7387cM32027i = m32027i();
        if (c7387cM32027i == null) {
            return c7580q2;
        }
        try {
            this.f29042b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Attaching client report to envelope.", new Object[0]);
            ArrayList arrayList = new ArrayList();
            Iterator it = c7580q2.m32969c().iterator();
            while (it.hasNext()) {
                arrayList.add((C7012T2) it.next());
            }
            arrayList.add(C7012T2.m30689D(this.f29042b.getSerializer(), c7387cM32027i));
            return new C7580q2(c7580q2.m32968b(), arrayList);
        } catch (Throwable th) {
            this.f29042b.getLogger().mo30528a(EnumC7422f3.ERROR, th, "Unable to attach client report to envelope.", new Object[0]);
            return c7580q2;
        }
    }

    @Override // io.sentry.clientreport.InterfaceC7392h
    /* JADX INFO: renamed from: e */
    public void mo32026e(EnumC7390f enumC7390f, C7012T2 c7012t2) {
        if (c7012t2 == null) {
            return;
        }
        try {
            EnumC7414e3 enumC7414e3M30737b = c7012t2.m30727O().m30737b();
            if (EnumC7414e3.ClientReport.equals(enumC7414e3M30737b)) {
                try {
                    m32021j(c7012t2.m30724L(this.f29042b.getSerializer()));
                    return;
                } catch (Exception unused) {
                    this.f29042b.getLogger().mo30530c(EnumC7422f3.ERROR, "Unable to restore counts from previous client report.", new Object[0]);
                    return;
                }
            }
            EnumC7482k enumC7482kM32018f = m32018f(enumC7414e3M30737b);
            if (enumC7482kM32018f.equals(EnumC7482k.Transaction)) {
                C7541E c7541eM30730R = c7012t2.m30730R(this.f29042b.getSerializer());
                if (c7541eM30730R != null) {
                    List listM32628o0 = c7541eM30730R.m32628o0();
                    String reason = enumC7390f.getReason();
                    EnumC7482k enumC7482k = EnumC7482k.Span;
                    m32020h(reason, enumC7482k.getCategory(), Long.valueOf(((long) listM32628o0.size()) + 1));
                    m32019g(enumC7390f, enumC7482k, Long.valueOf(((long) listM32628o0.size()) + 1));
                }
                m32020h(enumC7390f.getReason(), enumC7482kM32018f.getCategory(), 1L);
                m32019g(enumC7390f, enumC7482kM32018f, 1L);
                return;
            }
            if (enumC7482kM32018f.equals(EnumC7482k.LogItem)) {
                C7480j3 c7480j3M30728P = c7012t2.m30728P(this.f29042b.getSerializer());
                if (c7480j3M30728P == null) {
                    this.f29042b.getLogger().mo30530c(EnumC7422f3.ERROR, "Unable to parse lost logs envelope item.", new Object[0]);
                    return;
                }
                long size = c7480j3M30728P.m32381a().size();
                m32020h(enumC7390f.getReason(), enumC7482kM32018f.getCategory(), Long.valueOf(size));
                m32020h(enumC7390f.getReason(), EnumC7482k.LogByte.getCategory(), Long.valueOf(c7012t2.m30725M().length));
                m32019g(enumC7390f, enumC7482kM32018f, Long.valueOf(size));
                return;
            }
            if (!enumC7482kM32018f.equals(EnumC7482k.TraceMetric)) {
                m32020h(enumC7390f.getReason(), enumC7482kM32018f.getCategory(), 1L);
                m32019g(enumC7390f, enumC7482kM32018f, 1L);
                return;
            }
            C7517n3 c7517n3M30729Q = c7012t2.m30729Q(this.f29042b.getSerializer());
            if (c7517n3M30729Q == null) {
                this.f29042b.getLogger().mo30530c(EnumC7422f3.ERROR, "Unable to parse lost metrics envelope item.", new Object[0]);
                return;
            }
            long size2 = c7517n3M30729Q.m32483a().size();
            m32020h(enumC7390f.getReason(), enumC7482kM32018f.getCategory(), Long.valueOf(size2));
            m32019g(enumC7390f, enumC7482kM32018f, Long.valueOf(size2));
        } catch (Throwable th) {
            this.f29042b.getLogger().mo30528a(EnumC7422f3.ERROR, th, "Unable to record lost envelope item.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: i */
    C7387c m32027i() {
        Date dateM32407d = AbstractC7487l.m32407d();
        List listMo32010a = this.f29041a.mo32010a();
        if (listMo32010a.isEmpty()) {
            return null;
        }
        return new C7387c(dateM32407d, listMo32010a);
    }
}
