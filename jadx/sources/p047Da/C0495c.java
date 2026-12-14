package p047Da;

import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import la.InterfaceC8224b;

/* JADX INFO: renamed from: Da.c */
/* JADX INFO: loaded from: classes.dex */
public class C0495c implements InterfaceC8224b {

    /* JADX INFO: renamed from: p */
    public static final C0495c f1608p = new C0495c("bike128", 12323, 142, 134, UserVerificationMethods.USER_VERIFY_HANDPRINT, 5, 3, 128);

    /* JADX INFO: renamed from: q */
    public static final C0495c f1609q = new C0495c("bike192", 24659, 206, 199, UserVerificationMethods.USER_VERIFY_HANDPRINT, 5, 3, JfifUtil.MARKER_SOFn);

    /* JADX INFO: renamed from: r */
    public static final C0495c f1610r = new C0495c("bike256", 40973, TiffUtil.TIFF_TAG_ORIENTATION, 264, UserVerificationMethods.USER_VERIFY_HANDPRINT, 5, 3, UserVerificationMethods.USER_VERIFY_HANDPRINT);

    /* JADX INFO: renamed from: a */
    private String f1611a;

    /* JADX INFO: renamed from: b */
    private int f1612b;

    /* JADX INFO: renamed from: c */
    private int f1613c;

    /* JADX INFO: renamed from: d */
    private int f1614d;

    /* JADX INFO: renamed from: e */
    private int f1615e;

    /* JADX INFO: renamed from: f */
    private int f1616f;

    /* JADX INFO: renamed from: i */
    private int f1617i;

    /* JADX INFO: renamed from: n */
    private final int f1618n;

    /* JADX INFO: renamed from: o */
    private C0493a f1619o;

    private C0495c(String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f1611a = str;
        this.f1612b = i10;
        this.f1613c = i11;
        this.f1614d = i12;
        this.f1615e = i13;
        this.f1616f = i14;
        this.f1617i = i15;
        this.f1618n = i16;
        this.f1619o = new C0493a(i10, i11, i12, i13, i14, i15);
    }

    /* JADX INFO: renamed from: a */
    public String m2001a() {
        return this.f1611a;
    }

    /* JADX INFO: renamed from: b */
    public int m2002b() {
        return (this.f1612b + 7) / 8;
    }
}
