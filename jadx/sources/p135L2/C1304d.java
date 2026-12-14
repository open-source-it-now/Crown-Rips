package p135L2;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.google.android.gms.common.api.Api;
import p183P2.InterfaceC1902c;
import p316a3.InterfaceC3202a;

/* JADX INFO: renamed from: L2.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1304d {

    /* JADX INFO: renamed from: a */
    private int f4307a = 100;

    /* JADX INFO: renamed from: b */
    private int f4308b = Api.BaseClientBuilder.API_PRIORITY_OTHER;

    /* JADX INFO: renamed from: c */
    private boolean f4309c;

    /* JADX INFO: renamed from: d */
    private boolean f4310d;

    /* JADX INFO: renamed from: e */
    private boolean f4311e;

    /* JADX INFO: renamed from: f */
    private boolean f4312f;

    /* JADX INFO: renamed from: g */
    private boolean f4313g;

    /* JADX INFO: renamed from: h */
    private Bitmap.Config f4314h;

    /* JADX INFO: renamed from: i */
    private Bitmap.Config f4315i;

    /* JADX INFO: renamed from: j */
    private InterfaceC1902c f4316j;

    /* JADX INFO: renamed from: k */
    private ColorSpace f4317k;

    /* JADX INFO: renamed from: l */
    private boolean f4318l;

    public C1304d() {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        this.f4314h = config;
        this.f4315i = config;
    }

    /* JADX INFO: renamed from: a */
    public C1303c m4882a() {
        return new C1303c(this);
    }

    /* JADX INFO: renamed from: b */
    public Bitmap.Config m4883b() {
        return this.f4315i;
    }

    /* JADX INFO: renamed from: c */
    public Bitmap.Config m4884c() {
        return this.f4314h;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC3202a m4885d() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public ColorSpace m4886e() {
        return this.f4317k;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC1902c m4887f() {
        return this.f4316j;
    }

    /* JADX INFO: renamed from: g */
    public boolean m4888g() {
        return this.f4312f;
    }

    /* JADX INFO: renamed from: h */
    public boolean m4889h() {
        return this.f4309c;
    }

    /* JADX INFO: renamed from: i */
    public boolean m4890i() {
        return this.f4318l;
    }

    /* JADX INFO: renamed from: j */
    public boolean m4891j() {
        return this.f4313g;
    }

    /* JADX INFO: renamed from: k */
    public int m4892k() {
        return this.f4308b;
    }

    /* JADX INFO: renamed from: l */
    public int m4893l() {
        return this.f4307a;
    }

    /* JADX INFO: renamed from: m */
    public boolean m4894m() {
        return this.f4311e;
    }

    /* JADX INFO: renamed from: n */
    public boolean m4895n() {
        return this.f4310d;
    }
}
