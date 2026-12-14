package p282X5;

import com.optimove.android.optistream.OptistreamEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import p319a6.AbstractC3224a;

/* JADX INFO: renamed from: X5.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2826e {

    /* JADX INFO: renamed from: a */
    private final int f10136a;

    /* JADX INFO: renamed from: b */
    private final C2828g f10137b;

    public C2826e(int i10, C2828g c2828g) {
        this.f10136a = i10;
        this.f10137b = c2828g;
    }

    /* JADX INFO: renamed from: a */
    public OptistreamEvent m11052a(AbstractC3224a abstractC3224a, boolean z10) {
        SimpleDateFormat simpleDateFormat;
        try {
            simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.US);
        } catch (Throwable unused) {
            simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZZZZZ", Locale.US);
        }
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return OptistreamEvent.m25127a().mo25140b(this.f10136a).mo25139a("track").mo25145g(abstractC3224a.mo12516a()).mo25147i("sdk").mo25144f(this.f10137b.m11062e()).mo25143e(this.f10137b.m11063f()).mo25141c(simpleDateFormat.format(new Date(abstractC3224a.m12519d()))).mo25146h(abstractC3224a.mo12517b()).mo25142d(new OptistreamEvent.C5884m(z10, this.f10137b.m11059b(), "Android", "7.14.0", abstractC3224a.m12518c())).build();
    }
}
