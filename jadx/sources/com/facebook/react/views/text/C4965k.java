package com.facebook.react.views.text;

import android.text.TextUtils;
import com.facebook.react.common.mapbuffer.InterfaceC4545a;
import com.facebook.react.uimanager.C4801B;
import com.facebook.react.uimanager.C4815N;
import com.facebook.react.uimanager.C4878z;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: com.facebook.react.views.text.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4965k {

    /* JADX INFO: renamed from: C */
    public static final a f19800C = new a(null);

    /* JADX INFO: renamed from: D */
    private static final int f19801D = 0;

    /* JADX INFO: renamed from: A */
    private float f19802A;

    /* JADX INFO: renamed from: B */
    private int f19803B;

    /* JADX INFO: renamed from: a */
    private float f19804a;

    /* JADX INFO: renamed from: b */
    private boolean f19805b;

    /* JADX INFO: renamed from: c */
    private boolean f19806c;

    /* JADX INFO: renamed from: d */
    private float f19807d;

    /* JADX INFO: renamed from: e */
    private boolean f19808e;

    /* JADX INFO: renamed from: f */
    private float f19809f;

    /* JADX INFO: renamed from: g */
    private int f19810g;

    /* JADX INFO: renamed from: h */
    private int f19811h;

    /* JADX INFO: renamed from: i */
    private float f19812i;

    /* JADX INFO: renamed from: j */
    private float f19813j;

    /* JADX INFO: renamed from: k */
    private float f19814k;

    /* JADX INFO: renamed from: l */
    private int f19815l;

    /* JADX INFO: renamed from: m */
    private EnumC4970p f19816m;

    /* JADX INFO: renamed from: n */
    private boolean f19817n;

    /* JADX INFO: renamed from: o */
    private boolean f19818o;

    /* JADX INFO: renamed from: p */
    private boolean f19819p;

    /* JADX INFO: renamed from: q */
    private C4801B.b f19820q;

    /* JADX INFO: renamed from: r */
    private C4801B.d f19821r;

    /* JADX INFO: renamed from: s */
    private int f19822s;

    /* JADX INFO: renamed from: t */
    private int f19823t;

    /* JADX INFO: renamed from: u */
    private String f19824u;

    /* JADX INFO: renamed from: v */
    private String f19825v;

    /* JADX INFO: renamed from: w */
    private Integer f19826w;

    /* JADX INFO: renamed from: x */
    private Integer f19827x;

    /* JADX INFO: renamed from: y */
    private float f19828y;

    /* JADX INFO: renamed from: z */
    private float f19829z;

    /* JADX INFO: renamed from: com.facebook.react.views.text.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4965k m21770a(InterfaceC4545a props) {
            Intrinsics.checkNotNullParameter(props, "props");
            C4965k c4965k = new C4965k(null);
            Iterator it = props.iterator();
            while (it.hasNext()) {
                InterfaceC4545a.c cVar = (InterfaceC4545a.c) it.next();
                switch (cVar.getKey()) {
                    case 0:
                        c4965k.m21711U(Integer.valueOf(cVar.mo20180d()));
                        break;
                    case 1:
                        c4965k.m21710T(Integer.valueOf(cVar.mo20180d()));
                        break;
                    case 2:
                        c4965k.f19809f = (float) cVar.mo20178b();
                        break;
                    case 3:
                        c4965k.f19824u = cVar.mo20179c();
                        break;
                    case 4:
                        c4965k.m21712V((float) cVar.mo20178b());
                        break;
                    case 6:
                        c4965k.m21715Y(cVar.mo20179c());
                        break;
                    case 7:
                        c4965k.m21713W(cVar.mo20179c());
                        break;
                    case 8:
                        c4965k.m21714X(cVar.mo20181e());
                        break;
                    case 9:
                        c4965k.m21709S(cVar.mo20182f());
                        break;
                    case 10:
                        c4965k.m21718a0((float) cVar.mo20178b());
                        break;
                    case 11:
                        c4965k.m21720b0((float) cVar.mo20178b());
                        break;
                    case 15:
                        c4965k.m21726e0(cVar.mo20179c());
                        break;
                    case ConnectionResult.SERVICE_UPDATING /* 18 */:
                        c4965k.m21734i0((float) cVar.mo20178b());
                        break;
                    case 19:
                        c4965k.m21728f0(cVar.mo20180d());
                        break;
                    case 20:
                        c4965k.m21730g0((float) cVar.mo20178b());
                        break;
                    case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                        c4965k.m21732h0((float) cVar.mo20178b());
                        break;
                    case ConnectionResult.API_DISABLED /* 23 */:
                        c4965k.m21716Z(cVar.mo20179c());
                        break;
                    case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                        c4965k.m21708R(cVar.mo20179c());
                        break;
                    case 26:
                        c4965k.m21724d0((C4801B.d) C4801B.d.m20981c().get(cVar.mo20180d()));
                        break;
                    case 27:
                        c4965k.m21736j0(cVar.mo20179c());
                        break;
                    case 29:
                        c4965k.m21722c0((float) cVar.mo20178b());
                        break;
                }
            }
            return c4965k;
        }

        /* JADX INFO: renamed from: b */
        public final TextUtils.TruncateAt m21771b(String str) {
            if (str == null) {
                return null;
            }
            switch (str.hashCode()) {
                case -1074341483:
                    if (str.equals("middle")) {
                        return TextUtils.TruncateAt.MIDDLE;
                    }
                    return null;
                case 3056464:
                    str.equals("clip");
                    return null;
                case 3198432:
                    if (str.equals("head")) {
                        return TextUtils.TruncateAt.START;
                    }
                    return null;
                case 3552336:
                    if (str.equals("tail")) {
                        return TextUtils.TruncateAt.END;
                    }
                    return null;
                default:
                    return null;
            }
        }

        /* JADX INFO: renamed from: c */
        public final int m21772c(String str) {
            if (str == null || Intrinsics.m34617b(str, DevicePublicKeyStringDef.NONE)) {
                return 0;
            }
            return Intrinsics.m34617b(str, "normal") ? 1 : 2;
        }

        /* JADX INFO: renamed from: d */
        public final int m21773d(C4815N props, int i10) {
            Intrinsics.checkNotNullParameter(props, "props");
            if (!props.m21042b("textAlign")) {
                return i10;
            }
            if (Intrinsics.m34617b("justify", props.m21041a("textAlign"))) {
                return 1;
            }
            return C4965k.f19801D;
        }

        /* JADX INFO: renamed from: e */
        public final int m21774e(String str) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1038130864) {
                    if (iHashCode != 107498) {
                        if (iHashCode == 113258 && str.equals("rtl")) {
                            return 1;
                        }
                    } else if (str.equals("ltr")) {
                        return 0;
                    }
                } else if (!str.equals("undefined")) {
                }
                AbstractC1026a.m3944F("ReactNative", "Invalid layoutDirection: " + str);
            }
            return -1;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
        
            if (r2.equals("auto") == false) goto L31;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: f */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int m21775f(C4815N props, boolean z10, int i10) {
            Intrinsics.checkNotNullParameter(props, "props");
            if (!props.m21042b("textAlign")) {
                return i10;
            }
            String strM21041a = props.m21041a("textAlign");
            if (strM21041a != null) {
                switch (strM21041a.hashCode()) {
                    case -1364013995:
                        if (strM21041a.equals("center")) {
                            return 1;
                        }
                        AbstractC1026a.m3944F("ReactNative", "Invalid textAlign: " + strM21041a);
                        return 0;
                    case -1249482096:
                        if (strM21041a.equals("justify")) {
                            return 3;
                        }
                        AbstractC1026a.m3944F("ReactNative", "Invalid textAlign: " + strM21041a);
                        return 0;
                    case 3005871:
                        break;
                    case 3317767:
                        if (strM21041a.equals("left")) {
                            return z10 ? 5 : 3;
                        }
                        AbstractC1026a.m3944F("ReactNative", "Invalid textAlign: " + strM21041a);
                        return 0;
                    case 108511772:
                        if (strM21041a.equals("right")) {
                            return z10 ? 3 : 5;
                        }
                        AbstractC1026a.m3944F("ReactNative", "Invalid textAlign: " + strM21041a);
                        return 0;
                    default:
                        AbstractC1026a.m3944F("ReactNative", "Invalid textAlign: " + strM21041a);
                        return 0;
                }
            }
            return 0;
        }

        /* JADX INFO: renamed from: g */
        public final int m21776g(String str) {
            if (str == null) {
                return 1;
            }
            if (Intrinsics.m34617b(str, "simple")) {
                return 0;
            }
            return Intrinsics.m34617b(str, "balanced") ? 2 : 1;
        }

        private a() {
        }
    }

    public /* synthetic */ C4965k(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final void m21708R(String str) {
        this.f19820q = str == null ? null : C4801B.b.f19157a.m20962b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public final void m21709S(boolean z10) {
        if (z10 != this.f19806c) {
            this.f19806c = z10;
            m21712V(this.f19812i);
            m21720b0(this.f19813j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public final void m21710T(Integer num) {
        this.f19808e = num != null;
        if (num != null) {
            this.f19827x = num;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public final void m21711U(Integer num) {
        this.f19805b = num != null;
        if (num != null) {
            this.f19826w = num;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public final void m21712V(float f10) {
        this.f19812i = f10;
        if (f10 != -1.0f) {
            f10 = (float) (this.f19806c ? Math.ceil(C4878z.m21284l(f10, this.f19807d)) : Math.ceil(C4878z.m21281i(f10)));
        }
        this.f19811h = (int) f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public final void m21713W(String str) {
        this.f19822s = C4964j.m21705b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: X */
    public final void m21714X(InterfaceC4545a interfaceC4545a) {
        if (interfaceC4545a == null || interfaceC4545a.getCount() == 0) {
            this.f19825v = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = interfaceC4545a.iterator();
        while (it.hasNext()) {
            String strMo20179c = ((InterfaceC4545a.c) it.next()).mo20179c();
            if (strMo20179c != null) {
                switch (strMo20179c.hashCode()) {
                    case -1983120972:
                        if (strMo20179c.equals("stylistic-thirteen")) {
                            arrayList.add("'ss13'");
                        }
                        break;
                    case -1933522176:
                        if (strMo20179c.equals("stylistic-fifteen")) {
                            arrayList.add("'ss15'");
                        }
                        break;
                    case -1534462052:
                        if (strMo20179c.equals("stylistic-eighteen")) {
                            arrayList.add("'ss18'");
                        }
                        break;
                    case -1195362251:
                        if (strMo20179c.equals("proportional-nums")) {
                            arrayList.add("'pnum'");
                        }
                        break;
                    case -1061392823:
                        if (strMo20179c.equals("lining-nums")) {
                            arrayList.add("'lnum'");
                        }
                        break;
                    case -771984547:
                        if (strMo20179c.equals("tabular-nums")) {
                            arrayList.add("'tnum'");
                        }
                        break;
                    case -659678800:
                        if (strMo20179c.equals("oldstyle-nums")) {
                            arrayList.add("'onum'");
                        }
                        break;
                    case 296506098:
                        if (strMo20179c.equals("stylistic-eight")) {
                            arrayList.add("'ss08'");
                        }
                        break;
                    case 309330544:
                        if (strMo20179c.equals("stylistic-seven")) {
                            arrayList.add("'ss07'");
                        }
                        break;
                    case 310339585:
                        if (strMo20179c.equals("stylistic-three")) {
                            arrayList.add("'ss03'");
                        }
                        break;
                    case 604478526:
                        if (strMo20179c.equals("stylistic-eleven")) {
                            arrayList.add("'ss11'");
                        }
                        break;
                    case 979426287:
                        if (strMo20179c.equals("stylistic-five")) {
                            arrayList.add("'ss05'");
                        }
                        break;
                    case 979432035:
                        if (strMo20179c.equals("stylistic-four")) {
                            arrayList.add("'ss04'");
                        }
                        break;
                    case 979664367:
                        if (strMo20179c.equals("stylistic-nine")) {
                            arrayList.add("'ss09'");
                        }
                        break;
                    case 1001434505:
                        if (strMo20179c.equals("stylistic-one")) {
                            arrayList.add("'ss01'");
                        }
                        break;
                    case 1001438213:
                        if (strMo20179c.equals("stylistic-six")) {
                            arrayList.add("'ss06'");
                        }
                        break;
                    case 1001439040:
                        if (strMo20179c.equals("stylistic-ten")) {
                            arrayList.add("'ss10'");
                        }
                        break;
                    case 1001439599:
                        if (strMo20179c.equals("stylistic-two")) {
                            arrayList.add("'ss02'");
                        }
                        break;
                    case 1030714463:
                        if (strMo20179c.equals("stylistic-sixteen")) {
                            arrayList.add("'ss16'");
                        }
                        break;
                    case 1044065430:
                        if (strMo20179c.equals("stylistic-twelve")) {
                            arrayList.add("'ss12'");
                        }
                        break;
                    case 1044067310:
                        if (strMo20179c.equals("stylistic-twenty")) {
                            arrayList.add("'ss20'");
                        }
                        break;
                    case 1183323111:
                        if (strMo20179c.equals("small-caps")) {
                            arrayList.add("'smcp'");
                        }
                        break;
                    case 1463562569:
                        if (strMo20179c.equals("stylistic-nineteen")) {
                            arrayList.add("'ss19'");
                        }
                        break;
                    case 1648446397:
                        if (strMo20179c.equals("stylistic-fourteen")) {
                            arrayList.add("'ss14'");
                        }
                        break;
                    case 2097122634:
                        if (strMo20179c.equals("stylistic-seventeen")) {
                            arrayList.add("'ss17'");
                        }
                        break;
                }
            }
        }
        this.f19825v = CollectionsKt.m34297s0(arrayList, ", ", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public final void m21715Y(String str) {
        this.f19823t = C4964j.m21707d(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public final void m21716Z(String str) {
        this.f19815l = f19800C.m21774e(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public final void m21718a0(float f10) {
        this.f19814k = f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public final void m21720b0(float f10) {
        float fM21285m;
        this.f19813j = f10;
        if (f10 == -1.0f) {
            fM21285m = Float.NaN;
        } else {
            fM21285m = this.f19806c ? C4878z.m21285m(f10, 0.0f, 2, null) : C4878z.m21281i(f10);
        }
        this.f19804a = fM21285m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public final void m21722c0(float f10) {
        if (f10 == this.f19807d) {
            return;
        }
        this.f19807d = f10;
        m21712V(this.f19812i);
        m21720b0(this.f19813j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public final void m21724d0(C4801B.d dVar) {
        this.f19821r = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public final void m21726e0(String str) {
        List listM;
        this.f19817n = false;
        this.f19818o = false;
        if (str != null) {
            List listM34837g = new Regex("-").m34837g(str, 0);
            if (listM34837g.isEmpty()) {
                listM = CollectionsKt.m34527m();
                break;
            }
            ListIterator listIterator = listM34837g.listIterator(listM34837g.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listM = CollectionsKt.m34255M0(listM34837g, listIterator.nextIndex() + 1);
                        break;
                    }
                } else {
                    listM = CollectionsKt.m34527m();
                    break;
                }
            }
            for (String str2 : (String[]) listM.toArray(new String[0])) {
                if (Intrinsics.m34617b("underline", str2)) {
                    this.f19817n = true;
                } else if (Intrinsics.m34617b("strikethrough", str2)) {
                    this.f19818o = true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public final void m21728f0(int i10) {
        if (i10 != this.f19803B) {
            this.f19803B = i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public final void m21730g0(float f10) {
        this.f19828y = C4878z.m21281i(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public final void m21732h0(float f10) {
        this.f19829z = C4878z.m21281i(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public final void m21734i0(float f10) {
        if (f10 == this.f19802A) {
            return;
        }
        this.f19802A = f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x0033, please report this as an issue */
    /* JADX INFO: renamed from: j0 */
    public final void m21736j0(String str) {
        EnumC4970p enumC4970p;
        if (str != null) {
            switch (str) {
                case "capitalize":
                    enumC4970p = EnumC4970p.CAPITALIZE;
                    break;
                case "lowercase":
                    enumC4970p = EnumC4970p.LOWERCASE;
                    break;
                case "none":
                    enumC4970p = EnumC4970p.NONE;
                    break;
                case "uppercase":
                    enumC4970p = EnumC4970p.UPPERCASE;
                    break;
                default:
                    AbstractC1026a.m3944F("ReactNative", "Invalid textTransform: " + str);
                    enumC4970p = EnumC4970p.NONE;
                    break;
            }
        } else {
            enumC4970p = EnumC4970p.NONE;
        }
        this.f19816m = enumC4970p;
    }

    /* JADX INFO: renamed from: A */
    public final String m21749A() {
        return this.f19825v;
    }

    /* JADX INFO: renamed from: B */
    public final int m21750B() {
        return this.f19811h;
    }

    /* JADX INFO: renamed from: C */
    public final int m21751C() {
        return this.f19822s;
    }

    /* JADX INFO: renamed from: D */
    public final int m21752D() {
        return this.f19823t;
    }

    /* JADX INFO: renamed from: E */
    public final float m21753E() {
        float fM21285m = this.f19806c ? C4878z.m21285m(this.f19814k, 0.0f, 2, null) : C4878z.m21281i(this.f19814k);
        int i10 = this.f19811h;
        if (i10 > 0) {
            return fM21285m / i10;
        }
        throw new IllegalArgumentException(("FontSize should be a positive value. Current value: " + i10).toString());
    }

    /* JADX INFO: renamed from: F */
    public final float m21754F() {
        return this.f19804a;
    }

    /* JADX INFO: renamed from: G */
    public final float m21755G() {
        return this.f19809f;
    }

    /* JADX INFO: renamed from: H */
    public final C4801B.d m21756H() {
        return this.f19821r;
    }

    /* JADX INFO: renamed from: I */
    public final int m21757I() {
        return this.f19803B;
    }

    /* JADX INFO: renamed from: J */
    public final float m21758J() {
        return this.f19828y;
    }

    /* JADX INFO: renamed from: K */
    public final float m21759K() {
        return this.f19829z;
    }

    /* JADX INFO: renamed from: L */
    public final float m21760L() {
        return this.f19802A;
    }

    /* JADX INFO: renamed from: M */
    public final EnumC4970p m21761M() {
        return this.f19816m;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m21762N() {
        return this.f19808e;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m21763O() {
        return this.f19805b;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m21764P() {
        return this.f19818o;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m21765Q() {
        return this.f19817n;
    }

    /* JADX INFO: renamed from: w */
    public final C4801B.b m21766w() {
        return this.f19820q;
    }

    /* JADX INFO: renamed from: x */
    public final Integer m21767x() {
        return this.f19827x;
    }

    /* JADX INFO: renamed from: y */
    public final Integer m21768y() {
        return this.f19826w;
    }

    /* JADX INFO: renamed from: z */
    public final String m21769z() {
        return this.f19824u;
    }

    private C4965k() {
        this.f19804a = Float.NaN;
        this.f19806c = true;
        this.f19807d = Float.NaN;
        this.f19809f = Float.NaN;
        this.f19810g = -1;
        this.f19811h = -1;
        this.f19812i = -1.0f;
        this.f19813j = -1.0f;
        this.f19814k = Float.NaN;
        this.f19815l = -1;
        this.f19816m = EnumC4970p.NONE;
        this.f19819p = true;
        this.f19822s = -1;
        this.f19823t = -1;
        this.f19827x = 0;
        this.f19803B = 1426063360;
    }
}
