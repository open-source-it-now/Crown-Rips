package p392g2;

import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import java.util.Iterator;
import java.util.List;
import p098I1.AbstractC0924k;
import p379f2.InterfaceC6441q;

/* JADX INFO: renamed from: g2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C6648b {

    /* JADX INFO: renamed from: t */
    public static final InterfaceC6441q f25939t = InterfaceC6441q.f24886h;

    /* JADX INFO: renamed from: u */
    public static final InterfaceC6441q f25940u = InterfaceC6441q.f24887i;

    /* JADX INFO: renamed from: a */
    private Resources f25941a;

    /* JADX INFO: renamed from: b */
    private int f25942b;

    /* JADX INFO: renamed from: c */
    private float f25943c;

    /* JADX INFO: renamed from: d */
    private Drawable f25944d;

    /* JADX INFO: renamed from: e */
    private InterfaceC6441q f25945e;

    /* JADX INFO: renamed from: f */
    private Drawable f25946f;

    /* JADX INFO: renamed from: g */
    private InterfaceC6441q f25947g;

    /* JADX INFO: renamed from: h */
    private Drawable f25948h;

    /* JADX INFO: renamed from: i */
    private InterfaceC6441q f25949i;

    /* JADX INFO: renamed from: j */
    private Drawable f25950j;

    /* JADX INFO: renamed from: k */
    private InterfaceC6441q f25951k;

    /* JADX INFO: renamed from: l */
    private InterfaceC6441q f25952l;

    /* JADX INFO: renamed from: m */
    private Matrix f25953m;

    /* JADX INFO: renamed from: n */
    private PointF f25954n;

    /* JADX INFO: renamed from: o */
    private ColorFilter f25955o;

    /* JADX INFO: renamed from: p */
    private Drawable f25956p;

    /* JADX INFO: renamed from: q */
    private List f25957q;

    /* JADX INFO: renamed from: r */
    private Drawable f25958r;

    /* JADX INFO: renamed from: s */
    private C6650d f25959s;

    public C6648b(Resources resources) {
        this.f25941a = resources;
        m29094s();
    }

    /* JADX INFO: renamed from: s */
    private void m29094s() {
        this.f25942b = 300;
        this.f25943c = 0.0f;
        this.f25944d = null;
        InterfaceC6441q interfaceC6441q = f25939t;
        this.f25945e = interfaceC6441q;
        this.f25946f = null;
        this.f25947g = interfaceC6441q;
        this.f25948h = null;
        this.f25949i = interfaceC6441q;
        this.f25950j = null;
        this.f25951k = interfaceC6441q;
        this.f25952l = f25940u;
        this.f25953m = null;
        this.f25954n = null;
        this.f25955o = null;
        this.f25956p = null;
        this.f25957q = null;
        this.f25958r = null;
        this.f25959s = null;
    }

    /* JADX INFO: renamed from: u */
    private void m29095u() {
        List list = this.f25957q;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC0924k.m3502g((Drawable) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public C6647a m29096a() {
        m29095u();
        return new C6647a(this);
    }

    /* JADX INFO: renamed from: b */
    public ColorFilter m29097b() {
        return this.f25955o;
    }

    /* JADX INFO: renamed from: c */
    public PointF m29098c() {
        return this.f25954n;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC6441q m29099d() {
        return this.f25952l;
    }

    /* JADX INFO: renamed from: e */
    public Drawable m29100e() {
        return this.f25956p;
    }

    /* JADX INFO: renamed from: f */
    public int m29101f() {
        return this.f25942b;
    }

    /* JADX INFO: renamed from: g */
    public Drawable m29102g() {
        return this.f25948h;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC6441q m29103h() {
        return this.f25949i;
    }

    /* JADX INFO: renamed from: i */
    public List m29104i() {
        return this.f25957q;
    }

    /* JADX INFO: renamed from: j */
    public Drawable m29105j() {
        return this.f25944d;
    }

    /* JADX INFO: renamed from: k */
    public InterfaceC6441q m29106k() {
        return this.f25945e;
    }

    /* JADX INFO: renamed from: l */
    public Drawable m29107l() {
        return this.f25958r;
    }

    /* JADX INFO: renamed from: m */
    public Drawable m29108m() {
        return this.f25950j;
    }

    /* JADX INFO: renamed from: n */
    public InterfaceC6441q m29109n() {
        return this.f25951k;
    }

    /* JADX INFO: renamed from: o */
    public Resources m29110o() {
        return this.f25941a;
    }

    /* JADX INFO: renamed from: p */
    public Drawable m29111p() {
        return this.f25946f;
    }

    /* JADX INFO: renamed from: q */
    public InterfaceC6441q m29112q() {
        return this.f25947g;
    }

    /* JADX INFO: renamed from: r */
    public C6650d m29113r() {
        return this.f25959s;
    }

    /* JADX INFO: renamed from: t */
    public C6648b m29114t(C6650d c6650d) {
        this.f25959s = c6650d;
        return this;
    }
}
