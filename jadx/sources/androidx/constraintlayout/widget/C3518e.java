package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.appsflyer.attribution.RequestError;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p540s.C8900a;
import p588w.AbstractC9283a;
import p588w.AbstractC9284b;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3518e {

    /* JADX INFO: renamed from: f */
    private static final int[] f13229f = {0, 4, 8};

    /* JADX INFO: renamed from: g */
    private static SparseIntArray f13230g = new SparseIntArray();

    /* JADX INFO: renamed from: h */
    private static SparseIntArray f13231h = new SparseIntArray();

    /* JADX INFO: renamed from: a */
    public String f13232a = "";

    /* JADX INFO: renamed from: b */
    public int f13233b = 0;

    /* JADX INFO: renamed from: c */
    private HashMap f13234c = new HashMap();

    /* JADX INFO: renamed from: d */
    private boolean f13235d = true;

    /* JADX INFO: renamed from: e */
    private HashMap f13236e = new HashMap();

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a {

        /* JADX INFO: renamed from: a */
        int f13237a;

        /* JADX INFO: renamed from: b */
        String f13238b;

        /* JADX INFO: renamed from: c */
        public final d f13239c = new d();

        /* JADX INFO: renamed from: d */
        public final c f13240d = new c();

        /* JADX INFO: renamed from: e */
        public final b f13241e = new b();

        /* JADX INFO: renamed from: f */
        public final e f13242f = new e();

        /* JADX INFO: renamed from: g */
        public HashMap f13243g = new HashMap();

        /* JADX INFO: renamed from: h */
        C9551a f13244h;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class C9551a {

            /* JADX INFO: renamed from: a */
            int[] f13245a = new int[10];

            /* JADX INFO: renamed from: b */
            int[] f13246b = new int[10];

            /* JADX INFO: renamed from: c */
            int f13247c = 0;

            /* JADX INFO: renamed from: d */
            int[] f13248d = new int[10];

            /* JADX INFO: renamed from: e */
            float[] f13249e = new float[10];

            /* JADX INFO: renamed from: f */
            int f13250f = 0;

            /* JADX INFO: renamed from: g */
            int[] f13251g = new int[5];

            /* JADX INFO: renamed from: h */
            String[] f13252h = new String[5];

            /* JADX INFO: renamed from: i */
            int f13253i = 0;

            /* JADX INFO: renamed from: j */
            int[] f13254j = new int[4];

            /* JADX INFO: renamed from: k */
            boolean[] f13255k = new boolean[4];

            /* JADX INFO: renamed from: l */
            int f13256l = 0;

            C9551a() {
            }

            /* JADX INFO: renamed from: a */
            void m14317a(int i10, float f10) {
                int i11 = this.f13250f;
                int[] iArr = this.f13248d;
                if (i11 >= iArr.length) {
                    this.f13248d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f13249e;
                    this.f13249e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f13248d;
                int i12 = this.f13250f;
                iArr2[i12] = i10;
                float[] fArr2 = this.f13249e;
                this.f13250f = i12 + 1;
                fArr2[i12] = f10;
            }

            /* JADX INFO: renamed from: b */
            void m14318b(int i10, int i11) {
                int i12 = this.f13247c;
                int[] iArr = this.f13245a;
                if (i12 >= iArr.length) {
                    this.f13245a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f13246b;
                    this.f13246b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f13245a;
                int i13 = this.f13247c;
                iArr3[i13] = i10;
                int[] iArr4 = this.f13246b;
                this.f13247c = i13 + 1;
                iArr4[i13] = i11;
            }

            /* JADX INFO: renamed from: c */
            void m14319c(int i10, String str) {
                int i11 = this.f13253i;
                int[] iArr = this.f13251g;
                if (i11 >= iArr.length) {
                    this.f13251g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f13252h;
                    this.f13252h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f13251g;
                int i12 = this.f13253i;
                iArr2[i12] = i10;
                String[] strArr2 = this.f13252h;
                this.f13253i = i12 + 1;
                strArr2[i12] = str;
            }

            /* JADX INFO: renamed from: d */
            void m14320d(int i10, boolean z10) {
                int i11 = this.f13256l;
                int[] iArr = this.f13254j;
                if (i11 >= iArr.length) {
                    this.f13254j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f13255k;
                    this.f13255k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f13254j;
                int i12 = this.f13256l;
                iArr2[i12] = i10;
                boolean[] zArr2 = this.f13255k;
                this.f13256l = i12 + 1;
                zArr2[i12] = z10;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public void m14314d(int i10, ConstraintLayout.C3512b c3512b) {
            this.f13237a = i10;
            b bVar = this.f13241e;
            bVar.f13300i = c3512b.f13133d;
            bVar.f13302j = c3512b.f13135e;
            bVar.f13304k = c3512b.f13137f;
            bVar.f13306l = c3512b.f13139g;
            bVar.f13308m = c3512b.f13141h;
            bVar.f13310n = c3512b.f13143i;
            bVar.f13312o = c3512b.f13145j;
            bVar.f13314p = c3512b.f13147k;
            bVar.f13316q = c3512b.f13149l;
            bVar.f13317r = c3512b.f13151m;
            bVar.f13318s = c3512b.f13153n;
            bVar.f13319t = c3512b.f13161r;
            bVar.f13320u = c3512b.f13163s;
            bVar.f13321v = c3512b.f13165t;
            bVar.f13322w = c3512b.f13167u;
            bVar.f13323x = c3512b.f13106F;
            bVar.f13324y = c3512b.f13107G;
            bVar.f13325z = c3512b.f13108H;
            bVar.f13258A = c3512b.f13155o;
            bVar.f13259B = c3512b.f13157p;
            bVar.f13260C = c3512b.f13159q;
            bVar.f13261D = c3512b.f13123W;
            bVar.f13262E = c3512b.f13124X;
            bVar.f13263F = c3512b.f13125Y;
            bVar.f13298h = c3512b.f13131c;
            bVar.f13294f = c3512b.f13127a;
            bVar.f13296g = c3512b.f13129b;
            bVar.f13290d = ((ViewGroup.MarginLayoutParams) c3512b).width;
            bVar.f13292e = ((ViewGroup.MarginLayoutParams) c3512b).height;
            bVar.f13264G = ((ViewGroup.MarginLayoutParams) c3512b).leftMargin;
            bVar.f13265H = ((ViewGroup.MarginLayoutParams) c3512b).rightMargin;
            bVar.f13266I = ((ViewGroup.MarginLayoutParams) c3512b).topMargin;
            bVar.f13267J = ((ViewGroup.MarginLayoutParams) c3512b).bottomMargin;
            bVar.f13270M = c3512b.f13103C;
            bVar.f13278U = c3512b.f13112L;
            bVar.f13279V = c3512b.f13111K;
            bVar.f13281X = c3512b.f13114N;
            bVar.f13280W = c3512b.f13113M;
            bVar.f13309m0 = c3512b.f13126Z;
            bVar.f13311n0 = c3512b.f13128a0;
            bVar.f13282Y = c3512b.f13115O;
            bVar.f13283Z = c3512b.f13116P;
            bVar.f13285a0 = c3512b.f13119S;
            bVar.f13287b0 = c3512b.f13120T;
            bVar.f13289c0 = c3512b.f13117Q;
            bVar.f13291d0 = c3512b.f13118R;
            bVar.f13293e0 = c3512b.f13121U;
            bVar.f13295f0 = c3512b.f13122V;
            bVar.f13307l0 = c3512b.f13130b0;
            bVar.f13272O = c3512b.f13171w;
            bVar.f13274Q = c3512b.f13173y;
            bVar.f13271N = c3512b.f13169v;
            bVar.f13273P = c3512b.f13172x;
            bVar.f13276S = c3512b.f13174z;
            bVar.f13275R = c3512b.f13101A;
            bVar.f13277T = c3512b.f13102B;
            bVar.f13315p0 = c3512b.f13132c0;
            bVar.f13268K = c3512b.getMarginEnd();
            this.f13241e.f13269L = c3512b.getMarginStart();
        }

        /* JADX INFO: renamed from: b */
        public void m14315b(ConstraintLayout.C3512b c3512b) {
            b bVar = this.f13241e;
            c3512b.f13133d = bVar.f13300i;
            c3512b.f13135e = bVar.f13302j;
            c3512b.f13137f = bVar.f13304k;
            c3512b.f13139g = bVar.f13306l;
            c3512b.f13141h = bVar.f13308m;
            c3512b.f13143i = bVar.f13310n;
            c3512b.f13145j = bVar.f13312o;
            c3512b.f13147k = bVar.f13314p;
            c3512b.f13149l = bVar.f13316q;
            c3512b.f13151m = bVar.f13317r;
            c3512b.f13153n = bVar.f13318s;
            c3512b.f13161r = bVar.f13319t;
            c3512b.f13163s = bVar.f13320u;
            c3512b.f13165t = bVar.f13321v;
            c3512b.f13167u = bVar.f13322w;
            ((ViewGroup.MarginLayoutParams) c3512b).leftMargin = bVar.f13264G;
            ((ViewGroup.MarginLayoutParams) c3512b).rightMargin = bVar.f13265H;
            ((ViewGroup.MarginLayoutParams) c3512b).topMargin = bVar.f13266I;
            ((ViewGroup.MarginLayoutParams) c3512b).bottomMargin = bVar.f13267J;
            c3512b.f13174z = bVar.f13276S;
            c3512b.f13101A = bVar.f13275R;
            c3512b.f13171w = bVar.f13272O;
            c3512b.f13173y = bVar.f13274Q;
            c3512b.f13106F = bVar.f13323x;
            c3512b.f13107G = bVar.f13324y;
            c3512b.f13155o = bVar.f13258A;
            c3512b.f13157p = bVar.f13259B;
            c3512b.f13159q = bVar.f13260C;
            c3512b.f13108H = bVar.f13325z;
            c3512b.f13123W = bVar.f13261D;
            c3512b.f13124X = bVar.f13262E;
            c3512b.f13112L = bVar.f13278U;
            c3512b.f13111K = bVar.f13279V;
            c3512b.f13114N = bVar.f13281X;
            c3512b.f13113M = bVar.f13280W;
            c3512b.f13126Z = bVar.f13309m0;
            c3512b.f13128a0 = bVar.f13311n0;
            c3512b.f13115O = bVar.f13282Y;
            c3512b.f13116P = bVar.f13283Z;
            c3512b.f13119S = bVar.f13285a0;
            c3512b.f13120T = bVar.f13287b0;
            c3512b.f13117Q = bVar.f13289c0;
            c3512b.f13118R = bVar.f13291d0;
            c3512b.f13121U = bVar.f13293e0;
            c3512b.f13122V = bVar.f13295f0;
            c3512b.f13125Y = bVar.f13263F;
            c3512b.f13131c = bVar.f13298h;
            c3512b.f13127a = bVar.f13294f;
            c3512b.f13129b = bVar.f13296g;
            ((ViewGroup.MarginLayoutParams) c3512b).width = bVar.f13290d;
            ((ViewGroup.MarginLayoutParams) c3512b).height = bVar.f13292e;
            String str = bVar.f13307l0;
            if (str != null) {
                c3512b.f13130b0 = str;
            }
            c3512b.f13132c0 = bVar.f13315p0;
            c3512b.setMarginStart(bVar.f13269L);
            c3512b.setMarginEnd(this.f13241e.f13268K);
            c3512b.m14268a();
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f13241e.m14321a(this.f13241e);
            aVar.f13240d.m14323a(this.f13240d);
            aVar.f13239c.m14325a(this.f13239c);
            aVar.f13242f.m14327a(this.f13242f);
            aVar.f13237a = this.f13237a;
            aVar.f13244h = this.f13244h;
            return aVar;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b {

        /* JADX INFO: renamed from: q0 */
        private static SparseIntArray f13257q0;

        /* JADX INFO: renamed from: d */
        public int f13290d;

        /* JADX INFO: renamed from: e */
        public int f13292e;

        /* JADX INFO: renamed from: j0 */
        public int[] f13303j0;

        /* JADX INFO: renamed from: k0 */
        public String f13305k0;

        /* JADX INFO: renamed from: l0 */
        public String f13307l0;

        /* JADX INFO: renamed from: a */
        public boolean f13284a = false;

        /* JADX INFO: renamed from: b */
        public boolean f13286b = false;

        /* JADX INFO: renamed from: c */
        public boolean f13288c = false;

        /* JADX INFO: renamed from: f */
        public int f13294f = -1;

        /* JADX INFO: renamed from: g */
        public int f13296g = -1;

        /* JADX INFO: renamed from: h */
        public float f13298h = -1.0f;

        /* JADX INFO: renamed from: i */
        public int f13300i = -1;

        /* JADX INFO: renamed from: j */
        public int f13302j = -1;

        /* JADX INFO: renamed from: k */
        public int f13304k = -1;

        /* JADX INFO: renamed from: l */
        public int f13306l = -1;

        /* JADX INFO: renamed from: m */
        public int f13308m = -1;

        /* JADX INFO: renamed from: n */
        public int f13310n = -1;

        /* JADX INFO: renamed from: o */
        public int f13312o = -1;

        /* JADX INFO: renamed from: p */
        public int f13314p = -1;

        /* JADX INFO: renamed from: q */
        public int f13316q = -1;

        /* JADX INFO: renamed from: r */
        public int f13317r = -1;

        /* JADX INFO: renamed from: s */
        public int f13318s = -1;

        /* JADX INFO: renamed from: t */
        public int f13319t = -1;

        /* JADX INFO: renamed from: u */
        public int f13320u = -1;

        /* JADX INFO: renamed from: v */
        public int f13321v = -1;

        /* JADX INFO: renamed from: w */
        public int f13322w = -1;

        /* JADX INFO: renamed from: x */
        public float f13323x = 0.5f;

        /* JADX INFO: renamed from: y */
        public float f13324y = 0.5f;

        /* JADX INFO: renamed from: z */
        public String f13325z = null;

        /* JADX INFO: renamed from: A */
        public int f13258A = -1;

        /* JADX INFO: renamed from: B */
        public int f13259B = 0;

        /* JADX INFO: renamed from: C */
        public float f13260C = 0.0f;

        /* JADX INFO: renamed from: D */
        public int f13261D = -1;

        /* JADX INFO: renamed from: E */
        public int f13262E = -1;

        /* JADX INFO: renamed from: F */
        public int f13263F = -1;

        /* JADX INFO: renamed from: G */
        public int f13264G = 0;

        /* JADX INFO: renamed from: H */
        public int f13265H = 0;

        /* JADX INFO: renamed from: I */
        public int f13266I = 0;

        /* JADX INFO: renamed from: J */
        public int f13267J = 0;

        /* JADX INFO: renamed from: K */
        public int f13268K = 0;

        /* JADX INFO: renamed from: L */
        public int f13269L = 0;

        /* JADX INFO: renamed from: M */
        public int f13270M = 0;

        /* JADX INFO: renamed from: N */
        public int f13271N = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: O */
        public int f13272O = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: P */
        public int f13273P = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: Q */
        public int f13274Q = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: R */
        public int f13275R = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: S */
        public int f13276S = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: T */
        public int f13277T = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: U */
        public float f13278U = -1.0f;

        /* JADX INFO: renamed from: V */
        public float f13279V = -1.0f;

        /* JADX INFO: renamed from: W */
        public int f13280W = 0;

        /* JADX INFO: renamed from: X */
        public int f13281X = 0;

        /* JADX INFO: renamed from: Y */
        public int f13282Y = 0;

        /* JADX INFO: renamed from: Z */
        public int f13283Z = 0;

        /* JADX INFO: renamed from: a0 */
        public int f13285a0 = -1;

        /* JADX INFO: renamed from: b0 */
        public int f13287b0 = -1;

        /* JADX INFO: renamed from: c0 */
        public int f13289c0 = -1;

        /* JADX INFO: renamed from: d0 */
        public int f13291d0 = -1;

        /* JADX INFO: renamed from: e0 */
        public float f13293e0 = 1.0f;

        /* JADX INFO: renamed from: f0 */
        public float f13295f0 = 1.0f;

        /* JADX INFO: renamed from: g0 */
        public int f13297g0 = -1;

        /* JADX INFO: renamed from: h0 */
        public int f13299h0 = 0;

        /* JADX INFO: renamed from: i0 */
        public int f13301i0 = -1;

        /* JADX INFO: renamed from: m0 */
        public boolean f13309m0 = false;

        /* JADX INFO: renamed from: n0 */
        public boolean f13311n0 = false;

        /* JADX INFO: renamed from: o0 */
        public boolean f13313o0 = true;

        /* JADX INFO: renamed from: p0 */
        public int f13315p0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f13257q0 = sparseIntArray;
            sparseIntArray.append(AbstractC3522i.f13538U5, 24);
            f13257q0.append(AbstractC3522i.f13546V5, 25);
            f13257q0.append(AbstractC3522i.f13562X5, 28);
            f13257q0.append(AbstractC3522i.f13570Y5, 29);
            f13257q0.append(AbstractC3522i.f13614d6, 35);
            f13257q0.append(AbstractC3522i.f13605c6, 34);
            f13257q0.append(AbstractC3522i.f13403E5, 4);
            f13257q0.append(AbstractC3522i.f13394D5, 3);
            f13257q0.append(AbstractC3522i.f13376B5, 1);
            f13257q0.append(AbstractC3522i.f13668j6, 6);
            f13257q0.append(AbstractC3522i.f13677k6, 7);
            f13257q0.append(AbstractC3522i.f13466L5, 17);
            f13257q0.append(AbstractC3522i.f13474M5, 18);
            f13257q0.append(AbstractC3522i.f13482N5, 19);
            f13257q0.append(AbstractC3522i.f13676k5, 26);
            f13257q0.append(AbstractC3522i.f13578Z5, 31);
            f13257q0.append(AbstractC3522i.f13587a6, 32);
            f13257q0.append(AbstractC3522i.f13457K5, 10);
            f13257q0.append(AbstractC3522i.f13448J5, 9);
            f13257q0.append(AbstractC3522i.f13704n6, 13);
            f13257q0.append(AbstractC3522i.f13731q6, 16);
            f13257q0.append(AbstractC3522i.f13713o6, 14);
            f13257q0.append(AbstractC3522i.f13686l6, 11);
            f13257q0.append(AbstractC3522i.f13722p6, 15);
            f13257q0.append(AbstractC3522i.f13695m6, 12);
            f13257q0.append(AbstractC3522i.f13641g6, 38);
            f13257q0.append(AbstractC3522i.f13522S5, 37);
            f13257q0.append(AbstractC3522i.f13514R5, 39);
            f13257q0.append(AbstractC3522i.f13632f6, 40);
            f13257q0.append(AbstractC3522i.f13506Q5, 20);
            f13257q0.append(AbstractC3522i.f13623e6, 36);
            f13257q0.append(AbstractC3522i.f13439I5, 5);
            f13257q0.append(AbstractC3522i.f13530T5, 76);
            f13257q0.append(AbstractC3522i.f13596b6, 76);
            f13257q0.append(AbstractC3522i.f13554W5, 76);
            f13257q0.append(AbstractC3522i.f13385C5, 76);
            f13257q0.append(AbstractC3522i.f13367A5, 76);
            f13257q0.append(AbstractC3522i.f13703n5, 23);
            f13257q0.append(AbstractC3522i.f13721p5, 27);
            f13257q0.append(AbstractC3522i.f13739r5, 30);
            f13257q0.append(AbstractC3522i.f13748s5, 8);
            f13257q0.append(AbstractC3522i.f13712o5, 33);
            f13257q0.append(AbstractC3522i.f13730q5, 2);
            f13257q0.append(AbstractC3522i.f13685l5, 22);
            f13257q0.append(AbstractC3522i.f13694m5, 21);
            f13257q0.append(AbstractC3522i.f13650h6, 41);
            f13257q0.append(AbstractC3522i.f13490O5, 42);
            f13257q0.append(AbstractC3522i.f13811z5, 41);
            f13257q0.append(AbstractC3522i.f13802y5, 42);
            f13257q0.append(AbstractC3522i.f13740r6, 97);
            f13257q0.append(AbstractC3522i.f13412F5, 61);
            f13257q0.append(AbstractC3522i.f13430H5, 62);
            f13257q0.append(AbstractC3522i.f13421G5, 63);
            f13257q0.append(AbstractC3522i.f13659i6, 69);
            f13257q0.append(AbstractC3522i.f13498P5, 70);
            f13257q0.append(AbstractC3522i.f13784w5, 71);
            f13257q0.append(AbstractC3522i.f13766u5, 72);
            f13257q0.append(AbstractC3522i.f13775v5, 73);
            f13257q0.append(AbstractC3522i.f13793x5, 74);
            f13257q0.append(AbstractC3522i.f13757t5, 75);
        }

        /* JADX INFO: renamed from: a */
        public void m14321a(b bVar) {
            this.f13284a = bVar.f13284a;
            this.f13290d = bVar.f13290d;
            this.f13286b = bVar.f13286b;
            this.f13292e = bVar.f13292e;
            this.f13294f = bVar.f13294f;
            this.f13296g = bVar.f13296g;
            this.f13298h = bVar.f13298h;
            this.f13300i = bVar.f13300i;
            this.f13302j = bVar.f13302j;
            this.f13304k = bVar.f13304k;
            this.f13306l = bVar.f13306l;
            this.f13308m = bVar.f13308m;
            this.f13310n = bVar.f13310n;
            this.f13312o = bVar.f13312o;
            this.f13314p = bVar.f13314p;
            this.f13316q = bVar.f13316q;
            this.f13317r = bVar.f13317r;
            this.f13318s = bVar.f13318s;
            this.f13319t = bVar.f13319t;
            this.f13320u = bVar.f13320u;
            this.f13321v = bVar.f13321v;
            this.f13322w = bVar.f13322w;
            this.f13323x = bVar.f13323x;
            this.f13324y = bVar.f13324y;
            this.f13325z = bVar.f13325z;
            this.f13258A = bVar.f13258A;
            this.f13259B = bVar.f13259B;
            this.f13260C = bVar.f13260C;
            this.f13261D = bVar.f13261D;
            this.f13262E = bVar.f13262E;
            this.f13263F = bVar.f13263F;
            this.f13264G = bVar.f13264G;
            this.f13265H = bVar.f13265H;
            this.f13266I = bVar.f13266I;
            this.f13267J = bVar.f13267J;
            this.f13268K = bVar.f13268K;
            this.f13269L = bVar.f13269L;
            this.f13270M = bVar.f13270M;
            this.f13271N = bVar.f13271N;
            this.f13272O = bVar.f13272O;
            this.f13273P = bVar.f13273P;
            this.f13274Q = bVar.f13274Q;
            this.f13275R = bVar.f13275R;
            this.f13276S = bVar.f13276S;
            this.f13277T = bVar.f13277T;
            this.f13278U = bVar.f13278U;
            this.f13279V = bVar.f13279V;
            this.f13280W = bVar.f13280W;
            this.f13281X = bVar.f13281X;
            this.f13282Y = bVar.f13282Y;
            this.f13283Z = bVar.f13283Z;
            this.f13285a0 = bVar.f13285a0;
            this.f13287b0 = bVar.f13287b0;
            this.f13289c0 = bVar.f13289c0;
            this.f13291d0 = bVar.f13291d0;
            this.f13293e0 = bVar.f13293e0;
            this.f13295f0 = bVar.f13295f0;
            this.f13297g0 = bVar.f13297g0;
            this.f13299h0 = bVar.f13299h0;
            this.f13301i0 = bVar.f13301i0;
            this.f13307l0 = bVar.f13307l0;
            int[] iArr = bVar.f13303j0;
            if (iArr != null) {
                this.f13303j0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f13303j0 = null;
            }
            this.f13305k0 = bVar.f13305k0;
            this.f13309m0 = bVar.f13309m0;
            this.f13311n0 = bVar.f13311n0;
            this.f13313o0 = bVar.f13313o0;
            this.f13315p0 = bVar.f13315p0;
        }

        /* JADX INFO: renamed from: b */
        void m14322b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3522i.f13667j5);
            this.f13286b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = f13257q0.get(index);
                if (i11 == 80) {
                    this.f13309m0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f13309m0);
                } else if (i11 == 81) {
                    this.f13311n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f13311n0);
                } else if (i11 != 97) {
                    switch (i11) {
                        case 1:
                            this.f13316q = C3518e.m14300m(typedArrayObtainStyledAttributes, index, this.f13316q);
                            break;
                        case 2:
                            this.f13267J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13267J);
                            break;
                        case 3:
                            this.f13314p = C3518e.m14300m(typedArrayObtainStyledAttributes, index, this.f13314p);
                            break;
                        case 4:
                            this.f13312o = C3518e.m14300m(typedArrayObtainStyledAttributes, index, this.f13312o);
                            break;
                        case 5:
                            this.f13325z = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            this.f13261D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f13261D);
                            break;
                        case 7:
                            this.f13262E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f13262E);
                            break;
                        case 8:
                            this.f13268K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13268K);
                            break;
                        case 9:
                            this.f13322w = C3518e.m14300m(typedArrayObtainStyledAttributes, index, this.f13322w);
                            break;
                        case 10:
                            this.f13321v = C3518e.m14300m(typedArrayObtainStyledAttributes, index, this.f13321v);
                            break;
                        case 11:
                            this.f13274Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13274Q);
                            break;
                        case 12:
                            this.f13275R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13275R);
                            break;
                        case 13:
                            this.f13271N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13271N);
                            break;
                        case 14:
                            this.f13273P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13273P);
                            break;
                        case 15:
                            this.f13276S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13276S);
                            break;
                        case 16:
                            this.f13272O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13272O);
                            break;
                        case 17:
                            this.f13294f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f13294f);
                            break;
                        case ConnectionResult.SERVICE_UPDATING /* 18 */:
                            this.f13296g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f13296g);
                            break;
                        case 19:
                            this.f13298h = typedArrayObtainStyledAttributes.getFloat(index, this.f13298h);
                            break;
                        case 20:
                            this.f13323x = typedArrayObtainStyledAttributes.getFloat(index, this.f13323x);
                            break;
                        case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                            this.f13292e = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f13292e);
                            break;
                        case 22:
                            this.f13290d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f13290d);
                            break;
                        case ConnectionResult.API_DISABLED /* 23 */:
                            this.f13264G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13264G);
                            break;
                        case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                            this.f13300i = C3518e.m14300m(typedArrayObtainStyledAttributes, index, this.f13300i);
                            break;
                        case 25:
                            this.f13302j = C3518e.m14300m(typedArrayObtainStyledAttributes, index, this.f13302j);
                            break;
                        case 26:
                            this.f13263F = typedArrayObtainStyledAttributes.getInt(index, this.f13263F);
                            break;
                        case 27:
                            this.f13265H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13265H);
                            break;
                        case 28:
                            this.f13304k = C3518e.m14300m(typedArrayObtainStyledAttributes, index, this.f13304k);
                            break;
                        case 29:
                            this.f13306l = C3518e.m14300m(typedArrayObtainStyledAttributes, index, this.f13306l);
                            break;
                        case 30:
                            this.f13269L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13269L);
                            break;
                        case 31:
                            this.f13319t = C3518e.m14300m(typedArrayObtainStyledAttributes, index, this.f13319t);
                            break;
                        case 32:
                            this.f13320u = C3518e.m14300m(typedArrayObtainStyledAttributes, index, this.f13320u);
                            break;
                        case 33:
                            this.f13266I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13266I);
                            break;
                        case 34:
                            this.f13310n = C3518e.m14300m(typedArrayObtainStyledAttributes, index, this.f13310n);
                            break;
                        case 35:
                            this.f13308m = C3518e.m14300m(typedArrayObtainStyledAttributes, index, this.f13308m);
                            break;
                        case 36:
                            this.f13324y = typedArrayObtainStyledAttributes.getFloat(index, this.f13324y);
                            break;
                        case 37:
                            this.f13279V = typedArrayObtainStyledAttributes.getFloat(index, this.f13279V);
                            break;
                        case 38:
                            this.f13278U = typedArrayObtainStyledAttributes.getFloat(index, this.f13278U);
                            break;
                        case 39:
                            this.f13280W = typedArrayObtainStyledAttributes.getInt(index, this.f13280W);
                            break;
                        case RequestError.NETWORK_FAILURE /* 40 */:
                            this.f13281X = typedArrayObtainStyledAttributes.getInt(index, this.f13281X);
                            break;
                        case RequestError.NO_DEV_KEY /* 41 */:
                            C3518e.m14301n(this, typedArrayObtainStyledAttributes, index, 0);
                            break;
                        case 42:
                            C3518e.m14301n(this, typedArrayObtainStyledAttributes, index, 1);
                            break;
                        default:
                            switch (i11) {
                                case 54:
                                    this.f13282Y = typedArrayObtainStyledAttributes.getInt(index, this.f13282Y);
                                    break;
                                case 55:
                                    this.f13283Z = typedArrayObtainStyledAttributes.getInt(index, this.f13283Z);
                                    break;
                                case 56:
                                    this.f13285a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13285a0);
                                    break;
                                case 57:
                                    this.f13287b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13287b0);
                                    break;
                                case 58:
                                    this.f13289c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13289c0);
                                    break;
                                case 59:
                                    this.f13291d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13291d0);
                                    break;
                                default:
                                    switch (i11) {
                                        case 61:
                                            this.f13258A = C3518e.m14300m(typedArrayObtainStyledAttributes, index, this.f13258A);
                                            break;
                                        case 62:
                                            this.f13259B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13259B);
                                            break;
                                        case 63:
                                            this.f13260C = typedArrayObtainStyledAttributes.getFloat(index, this.f13260C);
                                            break;
                                        default:
                                            switch (i11) {
                                                case 69:
                                                    this.f13293e0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 70:
                                                    this.f13295f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 71:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    break;
                                                case 72:
                                                    this.f13297g0 = typedArrayObtainStyledAttributes.getInt(index, this.f13297g0);
                                                    break;
                                                case 73:
                                                    this.f13299h0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13299h0);
                                                    break;
                                                case 74:
                                                    this.f13305k0 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                case 75:
                                                    this.f13313o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f13313o0);
                                                    break;
                                                case 76:
                                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f13257q0.get(index));
                                                    break;
                                                case 77:
                                                    this.f13307l0 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                default:
                                                    switch (i11) {
                                                        case 91:
                                                            this.f13317r = C3518e.m14300m(typedArrayObtainStyledAttributes, index, this.f13317r);
                                                            break;
                                                        case 92:
                                                            this.f13318s = C3518e.m14300m(typedArrayObtainStyledAttributes, index, this.f13318s);
                                                            break;
                                                        case 93:
                                                            this.f13270M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13270M);
                                                            break;
                                                        case 94:
                                                            this.f13277T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13277T);
                                                            break;
                                                        default:
                                                            Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f13257q0.get(index));
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    this.f13315p0 = typedArrayObtainStyledAttributes.getInt(index, this.f13315p0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c {

        /* JADX INFO: renamed from: o */
        private static SparseIntArray f13326o;

        /* JADX INFO: renamed from: a */
        public boolean f13327a = false;

        /* JADX INFO: renamed from: b */
        public int f13328b = -1;

        /* JADX INFO: renamed from: c */
        public int f13329c = 0;

        /* JADX INFO: renamed from: d */
        public String f13330d = null;

        /* JADX INFO: renamed from: e */
        public int f13331e = -1;

        /* JADX INFO: renamed from: f */
        public int f13332f = 0;

        /* JADX INFO: renamed from: g */
        public float f13333g = Float.NaN;

        /* JADX INFO: renamed from: h */
        public int f13334h = -1;

        /* JADX INFO: renamed from: i */
        public float f13335i = Float.NaN;

        /* JADX INFO: renamed from: j */
        public float f13336j = Float.NaN;

        /* JADX INFO: renamed from: k */
        public int f13337k = -1;

        /* JADX INFO: renamed from: l */
        public String f13338l = null;

        /* JADX INFO: renamed from: m */
        public int f13339m = -3;

        /* JADX INFO: renamed from: n */
        public int f13340n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f13326o = sparseIntArray;
            sparseIntArray.append(AbstractC3522i.f13395D6, 1);
            f13326o.append(AbstractC3522i.f13413F6, 2);
            f13326o.append(AbstractC3522i.f13449J6, 3);
            f13326o.append(AbstractC3522i.f13386C6, 4);
            f13326o.append(AbstractC3522i.f13377B6, 5);
            f13326o.append(AbstractC3522i.f13368A6, 6);
            f13326o.append(AbstractC3522i.f13404E6, 7);
            f13326o.append(AbstractC3522i.f13440I6, 8);
            f13326o.append(AbstractC3522i.f13431H6, 9);
            f13326o.append(AbstractC3522i.f13422G6, 10);
        }

        /* JADX INFO: renamed from: a */
        public void m14323a(c cVar) {
            this.f13327a = cVar.f13327a;
            this.f13328b = cVar.f13328b;
            this.f13330d = cVar.f13330d;
            this.f13331e = cVar.f13331e;
            this.f13332f = cVar.f13332f;
            this.f13335i = cVar.f13335i;
            this.f13333g = cVar.f13333g;
            this.f13334h = cVar.f13334h;
        }

        /* JADX INFO: renamed from: b */
        void m14324b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3522i.f13812z6);
            this.f13327a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f13326o.get(index)) {
                    case 1:
                        this.f13335i = typedArrayObtainStyledAttributes.getFloat(index, this.f13335i);
                        break;
                    case 2:
                        this.f13331e = typedArrayObtainStyledAttributes.getInt(index, this.f13331e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f13330d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f13330d = C8900a.f33283c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f13332f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f13328b = C3518e.m14300m(typedArrayObtainStyledAttributes, index, this.f13328b);
                        break;
                    case 6:
                        this.f13329c = typedArrayObtainStyledAttributes.getInteger(index, this.f13329c);
                        break;
                    case 7:
                        this.f13333g = typedArrayObtainStyledAttributes.getFloat(index, this.f13333g);
                        break;
                    case 8:
                        this.f13337k = typedArrayObtainStyledAttributes.getInteger(index, this.f13337k);
                        break;
                    case 9:
                        this.f13336j = typedArrayObtainStyledAttributes.getFloat(index, this.f13336j);
                        break;
                    case 10:
                        int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i11 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f13340n = resourceId;
                            if (resourceId != -1) {
                                this.f13339m = -2;
                            }
                        } else if (i11 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f13338l = string;
                            if (string.indexOf("/") > 0) {
                                this.f13340n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f13339m = -2;
                            } else {
                                this.f13339m = -1;
                            }
                        } else {
                            this.f13339m = typedArrayObtainStyledAttributes.getInteger(index, this.f13340n);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.e$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class d {

        /* JADX INFO: renamed from: a */
        public boolean f13341a = false;

        /* JADX INFO: renamed from: b */
        public int f13342b = 0;

        /* JADX INFO: renamed from: c */
        public int f13343c = 0;

        /* JADX INFO: renamed from: d */
        public float f13344d = 1.0f;

        /* JADX INFO: renamed from: e */
        public float f13345e = Float.NaN;

        /* JADX INFO: renamed from: a */
        public void m14325a(d dVar) {
            this.f13341a = dVar.f13341a;
            this.f13342b = dVar.f13342b;
            this.f13344d = dVar.f13344d;
            this.f13345e = dVar.f13345e;
            this.f13343c = dVar.f13343c;
        }

        /* JADX INFO: renamed from: b */
        void m14326b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3522i.f13539U6);
            this.f13341a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == AbstractC3522i.f13555W6) {
                    this.f13344d = typedArrayObtainStyledAttributes.getFloat(index, this.f13344d);
                } else if (index == AbstractC3522i.f13547V6) {
                    this.f13342b = typedArrayObtainStyledAttributes.getInt(index, this.f13342b);
                    this.f13342b = C3518e.f13229f[this.f13342b];
                } else if (index == AbstractC3522i.f13571Y6) {
                    this.f13343c = typedArrayObtainStyledAttributes.getInt(index, this.f13343c);
                } else if (index == AbstractC3522i.f13563X6) {
                    this.f13345e = typedArrayObtainStyledAttributes.getFloat(index, this.f13345e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.e$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class e {

        /* JADX INFO: renamed from: o */
        private static SparseIntArray f13346o;

        /* JADX INFO: renamed from: a */
        public boolean f13347a = false;

        /* JADX INFO: renamed from: b */
        public float f13348b = 0.0f;

        /* JADX INFO: renamed from: c */
        public float f13349c = 0.0f;

        /* JADX INFO: renamed from: d */
        public float f13350d = 0.0f;

        /* JADX INFO: renamed from: e */
        public float f13351e = 1.0f;

        /* JADX INFO: renamed from: f */
        public float f13352f = 1.0f;

        /* JADX INFO: renamed from: g */
        public float f13353g = Float.NaN;

        /* JADX INFO: renamed from: h */
        public float f13354h = Float.NaN;

        /* JADX INFO: renamed from: i */
        public int f13355i = -1;

        /* JADX INFO: renamed from: j */
        public float f13356j = 0.0f;

        /* JADX INFO: renamed from: k */
        public float f13357k = 0.0f;

        /* JADX INFO: renamed from: l */
        public float f13358l = 0.0f;

        /* JADX INFO: renamed from: m */
        public boolean f13359m = false;

        /* JADX INFO: renamed from: n */
        public float f13360n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f13346o = sparseIntArray;
            sparseIntArray.append(AbstractC3522i.f13759t7, 1);
            f13346o.append(AbstractC3522i.f13768u7, 2);
            f13346o.append(AbstractC3522i.f13777v7, 3);
            f13346o.append(AbstractC3522i.f13741r7, 4);
            f13346o.append(AbstractC3522i.f13750s7, 5);
            f13346o.append(AbstractC3522i.f13705n7, 6);
            f13346o.append(AbstractC3522i.f13714o7, 7);
            f13346o.append(AbstractC3522i.f13723p7, 8);
            f13346o.append(AbstractC3522i.f13732q7, 9);
            f13346o.append(AbstractC3522i.f13786w7, 10);
            f13346o.append(AbstractC3522i.f13795x7, 11);
            f13346o.append(AbstractC3522i.f13804y7, 12);
        }

        /* JADX INFO: renamed from: a */
        public void m14327a(e eVar) {
            this.f13347a = eVar.f13347a;
            this.f13348b = eVar.f13348b;
            this.f13349c = eVar.f13349c;
            this.f13350d = eVar.f13350d;
            this.f13351e = eVar.f13351e;
            this.f13352f = eVar.f13352f;
            this.f13353g = eVar.f13353g;
            this.f13354h = eVar.f13354h;
            this.f13355i = eVar.f13355i;
            this.f13356j = eVar.f13356j;
            this.f13357k = eVar.f13357k;
            this.f13358l = eVar.f13358l;
            this.f13359m = eVar.f13359m;
            this.f13360n = eVar.f13360n;
        }

        /* JADX INFO: renamed from: b */
        void m14328b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3522i.f13696m7);
            this.f13347a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f13346o.get(index)) {
                    case 1:
                        this.f13348b = typedArrayObtainStyledAttributes.getFloat(index, this.f13348b);
                        break;
                    case 2:
                        this.f13349c = typedArrayObtainStyledAttributes.getFloat(index, this.f13349c);
                        break;
                    case 3:
                        this.f13350d = typedArrayObtainStyledAttributes.getFloat(index, this.f13350d);
                        break;
                    case 4:
                        this.f13351e = typedArrayObtainStyledAttributes.getFloat(index, this.f13351e);
                        break;
                    case 5:
                        this.f13352f = typedArrayObtainStyledAttributes.getFloat(index, this.f13352f);
                        break;
                    case 6:
                        this.f13353g = typedArrayObtainStyledAttributes.getDimension(index, this.f13353g);
                        break;
                    case 7:
                        this.f13354h = typedArrayObtainStyledAttributes.getDimension(index, this.f13354h);
                        break;
                    case 8:
                        this.f13356j = typedArrayObtainStyledAttributes.getDimension(index, this.f13356j);
                        break;
                    case 9:
                        this.f13357k = typedArrayObtainStyledAttributes.getDimension(index, this.f13357k);
                        break;
                    case 10:
                        this.f13358l = typedArrayObtainStyledAttributes.getDimension(index, this.f13358l);
                        break;
                    case 11:
                        this.f13359m = true;
                        this.f13360n = typedArrayObtainStyledAttributes.getDimension(index, this.f13360n);
                        break;
                    case 12:
                        this.f13355i = C3518e.m14300m(typedArrayObtainStyledAttributes, index, this.f13355i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        f13230g.append(AbstractC3522i.f13806z0, 25);
        f13230g.append(AbstractC3522i.f13362A0, 26);
        f13230g.append(AbstractC3522i.f13380C0, 29);
        f13230g.append(AbstractC3522i.f13389D0, 30);
        f13230g.append(AbstractC3522i.f13443J0, 36);
        f13230g.append(AbstractC3522i.f13434I0, 35);
        f13230g.append(AbstractC3522i.f13635g0, 4);
        f13230g.append(AbstractC3522i.f13626f0, 3);
        f13230g.append(AbstractC3522i.f13590b0, 1);
        f13230g.append(AbstractC3522i.f13608d0, 91);
        f13230g.append(AbstractC3522i.f13599c0, 92);
        f13230g.append(AbstractC3522i.f13517S0, 6);
        f13230g.append(AbstractC3522i.f13525T0, 7);
        f13230g.append(AbstractC3522i.f13698n0, 17);
        f13230g.append(AbstractC3522i.f13707o0, 18);
        f13230g.append(AbstractC3522i.f13716p0, 19);
        f13230g.append(AbstractC3522i.f13760u, 27);
        f13230g.append(AbstractC3522i.f13398E0, 32);
        f13230g.append(AbstractC3522i.f13407F0, 33);
        f13230g.append(AbstractC3522i.f13689m0, 10);
        f13230g.append(AbstractC3522i.f13680l0, 9);
        f13230g.append(AbstractC3522i.f13549W0, 13);
        f13230g.append(AbstractC3522i.f13573Z0, 16);
        f13230g.append(AbstractC3522i.f13557X0, 14);
        f13230g.append(AbstractC3522i.f13533U0, 11);
        f13230g.append(AbstractC3522i.f13565Y0, 15);
        f13230g.append(AbstractC3522i.f13541V0, 12);
        f13230g.append(AbstractC3522i.f13469M0, 40);
        f13230g.append(AbstractC3522i.f13788x0, 39);
        f13230g.append(AbstractC3522i.f13779w0, 41);
        f13230g.append(AbstractC3522i.f13461L0, 42);
        f13230g.append(AbstractC3522i.f13770v0, 20);
        f13230g.append(AbstractC3522i.f13452K0, 37);
        f13230g.append(AbstractC3522i.f13671k0, 5);
        f13230g.append(AbstractC3522i.f13797y0, 87);
        f13230g.append(AbstractC3522i.f13425H0, 87);
        f13230g.append(AbstractC3522i.f13371B0, 87);
        f13230g.append(AbstractC3522i.f13617e0, 87);
        f13230g.append(AbstractC3522i.f13581a0, 87);
        f13230g.append(AbstractC3522i.f13805z, 24);
        f13230g.append(AbstractC3522i.f13370B, 28);
        f13230g.append(AbstractC3522i.f13476N, 31);
        f13230g.append(AbstractC3522i.f13484O, 8);
        f13230g.append(AbstractC3522i.f13361A, 34);
        f13230g.append(AbstractC3522i.f13379C, 2);
        f13230g.append(AbstractC3522i.f13787x, 23);
        f13230g.append(AbstractC3522i.f13796y, 21);
        f13230g.append(AbstractC3522i.f13477N0, 95);
        f13230g.append(AbstractC3522i.f13725q0, 96);
        f13230g.append(AbstractC3522i.f13778w, 22);
        f13230g.append(AbstractC3522i.f13388D, 43);
        f13230g.append(AbstractC3522i.f13500Q, 44);
        f13230g.append(AbstractC3522i.f13460L, 45);
        f13230g.append(AbstractC3522i.f13468M, 46);
        f13230g.append(AbstractC3522i.f13451K, 60);
        f13230g.append(AbstractC3522i.f13433I, 47);
        f13230g.append(AbstractC3522i.f13442J, 48);
        f13230g.append(AbstractC3522i.f13397E, 49);
        f13230g.append(AbstractC3522i.f13406F, 50);
        f13230g.append(AbstractC3522i.f13415G, 51);
        f13230g.append(AbstractC3522i.f13424H, 52);
        f13230g.append(AbstractC3522i.f13492P, 53);
        f13230g.append(AbstractC3522i.f13485O0, 54);
        f13230g.append(AbstractC3522i.f13734r0, 55);
        f13230g.append(AbstractC3522i.f13493P0, 56);
        f13230g.append(AbstractC3522i.f13743s0, 57);
        f13230g.append(AbstractC3522i.f13501Q0, 58);
        f13230g.append(AbstractC3522i.f13752t0, 59);
        f13230g.append(AbstractC3522i.f13644h0, 61);
        f13230g.append(AbstractC3522i.f13662j0, 62);
        f13230g.append(AbstractC3522i.f13653i0, 63);
        f13230g.append(AbstractC3522i.f13508R, 64);
        f13230g.append(AbstractC3522i.f13663j1, 65);
        f13230g.append(AbstractC3522i.f13556X, 66);
        f13230g.append(AbstractC3522i.f13672k1, 67);
        f13230g.append(AbstractC3522i.f13600c1, 79);
        f13230g.append(AbstractC3522i.f13769v, 38);
        f13230g.append(AbstractC3522i.f13591b1, 68);
        f13230g.append(AbstractC3522i.f13509R0, 69);
        f13230g.append(AbstractC3522i.f13761u0, 70);
        f13230g.append(AbstractC3522i.f13582a1, 97);
        f13230g.append(AbstractC3522i.f13540V, 71);
        f13230g.append(AbstractC3522i.f13524T, 72);
        f13230g.append(AbstractC3522i.f13532U, 73);
        f13230g.append(AbstractC3522i.f13548W, 74);
        f13230g.append(AbstractC3522i.f13516S, 75);
        f13230g.append(AbstractC3522i.f13609d1, 76);
        f13230g.append(AbstractC3522i.f13416G0, 77);
        f13230g.append(AbstractC3522i.f13681l1, 78);
        f13230g.append(AbstractC3522i.f13572Z, 80);
        f13230g.append(AbstractC3522i.f13564Y, 81);
        f13230g.append(AbstractC3522i.f13618e1, 82);
        f13230g.append(AbstractC3522i.f13654i1, 83);
        f13230g.append(AbstractC3522i.f13645h1, 84);
        f13230g.append(AbstractC3522i.f13636g1, 85);
        f13230g.append(AbstractC3522i.f13627f1, 86);
        f13231h.append(AbstractC3522i.f13711o4, 6);
        f13231h.append(AbstractC3522i.f13711o4, 7);
        f13231h.append(AbstractC3522i.f13665j3, 27);
        f13231h.append(AbstractC3522i.f13738r4, 13);
        f13231h.append(AbstractC3522i.f13765u4, 16);
        f13231h.append(AbstractC3522i.f13747s4, 14);
        f13231h.append(AbstractC3522i.f13720p4, 11);
        f13231h.append(AbstractC3522i.f13756t4, 15);
        f13231h.append(AbstractC3522i.f13729q4, 12);
        f13231h.append(AbstractC3522i.f13657i4, 40);
        f13231h.append(AbstractC3522i.f13594b4, 39);
        f13231h.append(AbstractC3522i.f13585a4, 41);
        f13231h.append(AbstractC3522i.f13648h4, 42);
        f13231h.append(AbstractC3522i.f13576Z3, 20);
        f13231h.append(AbstractC3522i.f13639g4, 37);
        f13231h.append(AbstractC3522i.f13528T3, 5);
        f13231h.append(AbstractC3522i.f13603c4, 87);
        f13231h.append(AbstractC3522i.f13630f4, 87);
        f13231h.append(AbstractC3522i.f13612d4, 87);
        f13231h.append(AbstractC3522i.f13504Q3, 87);
        f13231h.append(AbstractC3522i.f13496P3, 87);
        f13231h.append(AbstractC3522i.f13710o3, 24);
        f13231h.append(AbstractC3522i.f13728q3, 28);
        f13231h.append(AbstractC3522i.f13383C3, 31);
        f13231h.append(AbstractC3522i.f13392D3, 8);
        f13231h.append(AbstractC3522i.f13719p3, 34);
        f13231h.append(AbstractC3522i.f13737r3, 2);
        f13231h.append(AbstractC3522i.f13692m3, 23);
        f13231h.append(AbstractC3522i.f13701n3, 21);
        f13231h.append(AbstractC3522i.f13666j4, 95);
        f13231h.append(AbstractC3522i.f13536U3, 96);
        f13231h.append(AbstractC3522i.f13683l3, 22);
        f13231h.append(AbstractC3522i.f13746s3, 43);
        f13231h.append(AbstractC3522i.f13410F3, 44);
        f13231h.append(AbstractC3522i.f13365A3, 45);
        f13231h.append(AbstractC3522i.f13374B3, 46);
        f13231h.append(AbstractC3522i.f13809z3, 60);
        f13231h.append(AbstractC3522i.f13791x3, 47);
        f13231h.append(AbstractC3522i.f13800y3, 48);
        f13231h.append(AbstractC3522i.f13755t3, 49);
        f13231h.append(AbstractC3522i.f13764u3, 50);
        f13231h.append(AbstractC3522i.f13773v3, 51);
        f13231h.append(AbstractC3522i.f13782w3, 52);
        f13231h.append(AbstractC3522i.f13401E3, 53);
        f13231h.append(AbstractC3522i.f13675k4, 54);
        f13231h.append(AbstractC3522i.f13544V3, 55);
        f13231h.append(AbstractC3522i.f13684l4, 56);
        f13231h.append(AbstractC3522i.f13552W3, 57);
        f13231h.append(AbstractC3522i.f13693m4, 58);
        f13231h.append(AbstractC3522i.f13560X3, 59);
        f13231h.append(AbstractC3522i.f13520S3, 62);
        f13231h.append(AbstractC3522i.f13512R3, 63);
        f13231h.append(AbstractC3522i.f13419G3, 64);
        f13231h.append(AbstractC3522i.f13411F4, 65);
        f13231h.append(AbstractC3522i.f13472M3, 66);
        f13231h.append(AbstractC3522i.f13420G4, 67);
        f13231h.append(AbstractC3522i.f13792x4, 79);
        f13231h.append(AbstractC3522i.f13674k3, 38);
        f13231h.append(AbstractC3522i.f13801y4, 98);
        f13231h.append(AbstractC3522i.f13783w4, 68);
        f13231h.append(AbstractC3522i.f13702n4, 69);
        f13231h.append(AbstractC3522i.f13568Y3, 70);
        f13231h.append(AbstractC3522i.f13455K3, 71);
        f13231h.append(AbstractC3522i.f13437I3, 72);
        f13231h.append(AbstractC3522i.f13446J3, 73);
        f13231h.append(AbstractC3522i.f13464L3, 74);
        f13231h.append(AbstractC3522i.f13428H3, 75);
        f13231h.append(AbstractC3522i.f13810z4, 76);
        f13231h.append(AbstractC3522i.f13621e4, 77);
        f13231h.append(AbstractC3522i.f13429H4, 78);
        f13231h.append(AbstractC3522i.f13488O3, 80);
        f13231h.append(AbstractC3522i.f13480N3, 81);
        f13231h.append(AbstractC3522i.f13366A4, 82);
        f13231h.append(AbstractC3522i.f13402E4, 83);
        f13231h.append(AbstractC3522i.f13393D4, 84);
        f13231h.append(AbstractC3522i.f13384C4, 85);
        f13231h.append(AbstractC3522i.f13375B4, 86);
        f13231h.append(AbstractC3522i.f13774v4, 97);
    }

    /* JADX INFO: renamed from: h */
    private int[] m14297h(View view, String str) {
        int iIntValue;
        Object objM14259g;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < strArrSplit.length) {
            String strTrim = strArrSplit[i10].trim();
            try {
                iIntValue = AbstractC3521h.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objM14259g = ((ConstraintLayout) view.getParent()).m14259g(0, strTrim)) != null && (objM14259g instanceof Integer)) {
                iIntValue = ((Integer) objM14259g).intValue();
            }
            iArr[i11] = iIntValue;
            i10++;
            i11++;
        }
        return i11 != strArrSplit.length ? Arrays.copyOf(iArr, i11) : iArr;
    }

    /* JADX INFO: renamed from: i */
    private a m14298i(Context context, AttributeSet attributeSet, boolean z10) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z10 ? AbstractC3522i.f13656i3 : AbstractC3522i.f13751t);
        m14304q(context, aVar, typedArrayObtainStyledAttributes, z10);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    /* JADX INFO: renamed from: j */
    private a m14299j(int i10) {
        if (!this.f13236e.containsKey(Integer.valueOf(i10))) {
            this.f13236e.put(Integer.valueOf(i10), new a());
        }
        return (a) this.f13236e.get(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static int m14300m(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:23:0x0038  */
    /* JADX WARN: Code duplicated, block: B:25:0x003d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0042  */
    /* JADX WARN: Code duplicated, block: B:29:0x0046  */
    /* JADX WARN: Code duplicated, block: B:31:0x004a  */
    /* JADX WARN: Code duplicated, block: B:33:0x004f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0054  */
    /* JADX WARN: Code duplicated, block: B:37:0x0058  */
    /* JADX WARN: Code duplicated, block: B:39:0x005c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: n */
    static void m14301n(Object obj, TypedArray typedArray, int i10, int i11) {
        int dimensionPixelSize;
        boolean z10;
        a.C9551a c9551a;
        b bVar;
        ConstraintLayout.C3512b c3512b;
        if (obj == null) {
            return;
        }
        int i12 = typedArray.peekValue(i10).type;
        if (i12 == 3) {
            m14302o(obj, typedArray.getString(i10), i11);
            return;
        }
        int i13 = 0;
        if (i12 != 5) {
            dimensionPixelSize = typedArray.getInt(i10, 0);
            if (dimensionPixelSize == -4) {
                z10 = true;
                i13 = -2;
            } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                z10 = false;
            }
            if (obj instanceof ConstraintLayout.C3512b) {
                c3512b = (ConstraintLayout.C3512b) obj;
                if (i11 == 0) {
                    ((ViewGroup.MarginLayoutParams) c3512b).width = i13;
                    c3512b.f13126Z = z10;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) c3512b).height = i13;
                    c3512b.f13128a0 = z10;
                    return;
                }
            }
            if (obj instanceof b) {
                bVar = (b) obj;
                if (i11 == 0) {
                    bVar.f13290d = i13;
                    bVar.f13309m0 = z10;
                    return;
                } else {
                    bVar.f13292e = i13;
                    bVar.f13311n0 = z10;
                    return;
                }
            }
            if (obj instanceof a.C9551a) {
                c9551a = (a.C9551a) obj;
                if (i11 == 0) {
                    c9551a.m14318b(23, i13);
                    c9551a.m14320d(80, z10);
                } else {
                    c9551a.m14318b(21, i13);
                    c9551a.m14320d(81, z10);
                }
            }
        }
        dimensionPixelSize = typedArray.getDimensionPixelSize(i10, 0);
        i13 = dimensionPixelSize;
        z10 = false;
        if (obj instanceof ConstraintLayout.C3512b) {
            c3512b = (ConstraintLayout.C3512b) obj;
            if (i11 == 0) {
                ((ViewGroup.MarginLayoutParams) c3512b).width = i13;
                c3512b.f13126Z = z10;
                return;
            } else {
                ((ViewGroup.MarginLayoutParams) c3512b).height = i13;
                c3512b.f13128a0 = z10;
                return;
            }
        }
        if (obj instanceof b) {
            bVar = (b) obj;
            if (i11 == 0) {
                bVar.f13290d = i13;
                bVar.f13309m0 = z10;
                return;
            } else {
                bVar.f13292e = i13;
                bVar.f13311n0 = z10;
                return;
            }
        }
        if (obj instanceof a.C9551a) {
            c9551a = (a.C9551a) obj;
            if (i11 == 0) {
                c9551a.m14318b(23, i13);
                c9551a.m14320d(80, z10);
            } else {
                c9551a.m14318b(21, i13);
                c9551a.m14320d(81, z10);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    static void m14302o(Object obj, String str, int i10) {
        if (str == null) {
            return;
        }
        int iIndexOf = str.indexOf(61);
        int length = str.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.C3512b) {
                    ConstraintLayout.C3512b c3512b = (ConstraintLayout.C3512b) obj;
                    if (i10 == 0) {
                        ((ViewGroup.MarginLayoutParams) c3512b).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c3512b).height = 0;
                    }
                    m14303p(c3512b, strTrim2);
                    return;
                }
                if (obj instanceof b) {
                    ((b) obj).f13325z = strTrim2;
                    return;
                } else {
                    if (obj instanceof a.C9551a) {
                        ((a.C9551a) obj).m14319c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f10 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.C3512b) {
                        ConstraintLayout.C3512b c3512b2 = (ConstraintLayout.C3512b) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) c3512b2).width = 0;
                            c3512b2.f13111K = f10;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) c3512b2).height = 0;
                            c3512b2.f13112L = f10;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar = (b) obj;
                        if (i10 == 0) {
                            bVar.f13290d = 0;
                            bVar.f13279V = f10;
                            return;
                        } else {
                            bVar.f13292e = 0;
                            bVar.f13278U = f10;
                            return;
                        }
                    }
                    if (obj instanceof a.C9551a) {
                        a.C9551a c9551a = (a.C9551a) obj;
                        if (i10 == 0) {
                            c9551a.m14318b(23, 0);
                            c9551a.m14317a(39, f10);
                            return;
                        } else {
                            c9551a.m14318b(21, 0);
                            c9551a.m14317a(40, f10);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.C3512b) {
                        ConstraintLayout.C3512b c3512b3 = (ConstraintLayout.C3512b) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) c3512b3).width = 0;
                            c3512b3.f13121U = fMax;
                            c3512b3.f13115O = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) c3512b3).height = 0;
                            c3512b3.f13122V = fMax;
                            c3512b3.f13116P = 2;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar2 = (b) obj;
                        if (i10 == 0) {
                            bVar2.f13290d = 0;
                            bVar2.f13293e0 = fMax;
                            bVar2.f13282Y = 2;
                            return;
                        } else {
                            bVar2.f13292e = 0;
                            bVar2.f13295f0 = fMax;
                            bVar2.f13283Z = 2;
                            return;
                        }
                    }
                    if (obj instanceof a.C9551a) {
                        a.C9551a c9551a2 = (a.C9551a) obj;
                        if (i10 == 0) {
                            c9551a2.m14318b(23, 0);
                            c9551a2.m14318b(54, 2);
                        } else {
                            c9551a2.m14318b(21, 0);
                            c9551a2.m14318b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: p */
    static void m14303p(ConstraintLayout.C3512b c3512b, String str) {
        float fAbs = Float.NaN;
        int i10 = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i11 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i10 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i10 = 1;
                }
                i11 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i11);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i11, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f10 = Float.parseFloat(strSubstring3);
                        float f11 = Float.parseFloat(strSubstring4);
                        if (f10 > 0.0f && f11 > 0.0f) {
                            fAbs = i10 == 1 ? Math.abs(f11 / f10) : Math.abs(f10 / f11);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        c3512b.f13108H = str;
        c3512b.f13109I = fAbs;
        c3512b.f13110J = i10;
    }

    /* JADX INFO: renamed from: q */
    private void m14304q(Context context, a aVar, TypedArray typedArray, boolean z10) {
        if (z10) {
            m14305r(context, aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (index != AbstractC3522i.f13769v && AbstractC3522i.f13476N != index && AbstractC3522i.f13484O != index) {
                aVar.f13240d.f13327a = true;
                aVar.f13241e.f13286b = true;
                aVar.f13239c.f13341a = true;
                aVar.f13242f.f13347a = true;
            }
            switch (f13230g.get(index)) {
                case 1:
                    b bVar = aVar.f13241e;
                    bVar.f13316q = m14300m(typedArray, index, bVar.f13316q);
                    break;
                case 2:
                    b bVar2 = aVar.f13241e;
                    bVar2.f13267J = typedArray.getDimensionPixelSize(index, bVar2.f13267J);
                    break;
                case 3:
                    b bVar3 = aVar.f13241e;
                    bVar3.f13314p = m14300m(typedArray, index, bVar3.f13314p);
                    break;
                case 4:
                    b bVar4 = aVar.f13241e;
                    bVar4.f13312o = m14300m(typedArray, index, bVar4.f13312o);
                    break;
                case 5:
                    aVar.f13241e.f13325z = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = aVar.f13241e;
                    bVar5.f13261D = typedArray.getDimensionPixelOffset(index, bVar5.f13261D);
                    break;
                case 7:
                    b bVar6 = aVar.f13241e;
                    bVar6.f13262E = typedArray.getDimensionPixelOffset(index, bVar6.f13262E);
                    break;
                case 8:
                    b bVar7 = aVar.f13241e;
                    bVar7.f13268K = typedArray.getDimensionPixelSize(index, bVar7.f13268K);
                    break;
                case 9:
                    b bVar8 = aVar.f13241e;
                    bVar8.f13322w = m14300m(typedArray, index, bVar8.f13322w);
                    break;
                case 10:
                    b bVar9 = aVar.f13241e;
                    bVar9.f13321v = m14300m(typedArray, index, bVar9.f13321v);
                    break;
                case 11:
                    b bVar10 = aVar.f13241e;
                    bVar10.f13274Q = typedArray.getDimensionPixelSize(index, bVar10.f13274Q);
                    break;
                case 12:
                    b bVar11 = aVar.f13241e;
                    bVar11.f13275R = typedArray.getDimensionPixelSize(index, bVar11.f13275R);
                    break;
                case 13:
                    b bVar12 = aVar.f13241e;
                    bVar12.f13271N = typedArray.getDimensionPixelSize(index, bVar12.f13271N);
                    break;
                case 14:
                    b bVar13 = aVar.f13241e;
                    bVar13.f13273P = typedArray.getDimensionPixelSize(index, bVar13.f13273P);
                    break;
                case 15:
                    b bVar14 = aVar.f13241e;
                    bVar14.f13276S = typedArray.getDimensionPixelSize(index, bVar14.f13276S);
                    break;
                case 16:
                    b bVar15 = aVar.f13241e;
                    bVar15.f13272O = typedArray.getDimensionPixelSize(index, bVar15.f13272O);
                    break;
                case 17:
                    b bVar16 = aVar.f13241e;
                    bVar16.f13294f = typedArray.getDimensionPixelOffset(index, bVar16.f13294f);
                    break;
                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                    b bVar17 = aVar.f13241e;
                    bVar17.f13296g = typedArray.getDimensionPixelOffset(index, bVar17.f13296g);
                    break;
                case 19:
                    b bVar18 = aVar.f13241e;
                    bVar18.f13298h = typedArray.getFloat(index, bVar18.f13298h);
                    break;
                case 20:
                    b bVar19 = aVar.f13241e;
                    bVar19.f13323x = typedArray.getFloat(index, bVar19.f13323x);
                    break;
                case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                    b bVar20 = aVar.f13241e;
                    bVar20.f13292e = typedArray.getLayoutDimension(index, bVar20.f13292e);
                    break;
                case 22:
                    d dVar = aVar.f13239c;
                    dVar.f13342b = typedArray.getInt(index, dVar.f13342b);
                    d dVar2 = aVar.f13239c;
                    dVar2.f13342b = f13229f[dVar2.f13342b];
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    b bVar21 = aVar.f13241e;
                    bVar21.f13290d = typedArray.getLayoutDimension(index, bVar21.f13290d);
                    break;
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                    b bVar22 = aVar.f13241e;
                    bVar22.f13264G = typedArray.getDimensionPixelSize(index, bVar22.f13264G);
                    break;
                case 25:
                    b bVar23 = aVar.f13241e;
                    bVar23.f13300i = m14300m(typedArray, index, bVar23.f13300i);
                    break;
                case 26:
                    b bVar24 = aVar.f13241e;
                    bVar24.f13302j = m14300m(typedArray, index, bVar24.f13302j);
                    break;
                case 27:
                    b bVar25 = aVar.f13241e;
                    bVar25.f13263F = typedArray.getInt(index, bVar25.f13263F);
                    break;
                case 28:
                    b bVar26 = aVar.f13241e;
                    bVar26.f13265H = typedArray.getDimensionPixelSize(index, bVar26.f13265H);
                    break;
                case 29:
                    b bVar27 = aVar.f13241e;
                    bVar27.f13304k = m14300m(typedArray, index, bVar27.f13304k);
                    break;
                case 30:
                    b bVar28 = aVar.f13241e;
                    bVar28.f13306l = m14300m(typedArray, index, bVar28.f13306l);
                    break;
                case 31:
                    b bVar29 = aVar.f13241e;
                    bVar29.f13269L = typedArray.getDimensionPixelSize(index, bVar29.f13269L);
                    break;
                case 32:
                    b bVar30 = aVar.f13241e;
                    bVar30.f13319t = m14300m(typedArray, index, bVar30.f13319t);
                    break;
                case 33:
                    b bVar31 = aVar.f13241e;
                    bVar31.f13320u = m14300m(typedArray, index, bVar31.f13320u);
                    break;
                case 34:
                    b bVar32 = aVar.f13241e;
                    bVar32.f13266I = typedArray.getDimensionPixelSize(index, bVar32.f13266I);
                    break;
                case 35:
                    b bVar33 = aVar.f13241e;
                    bVar33.f13310n = m14300m(typedArray, index, bVar33.f13310n);
                    break;
                case 36:
                    b bVar34 = aVar.f13241e;
                    bVar34.f13308m = m14300m(typedArray, index, bVar34.f13308m);
                    break;
                case 37:
                    b bVar35 = aVar.f13241e;
                    bVar35.f13324y = typedArray.getFloat(index, bVar35.f13324y);
                    break;
                case 38:
                    aVar.f13237a = typedArray.getResourceId(index, aVar.f13237a);
                    break;
                case 39:
                    b bVar36 = aVar.f13241e;
                    bVar36.f13279V = typedArray.getFloat(index, bVar36.f13279V);
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    b bVar37 = aVar.f13241e;
                    bVar37.f13278U = typedArray.getFloat(index, bVar37.f13278U);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    b bVar38 = aVar.f13241e;
                    bVar38.f13280W = typedArray.getInt(index, bVar38.f13280W);
                    break;
                case 42:
                    b bVar39 = aVar.f13241e;
                    bVar39.f13281X = typedArray.getInt(index, bVar39.f13281X);
                    break;
                case 43:
                    d dVar3 = aVar.f13239c;
                    dVar3.f13344d = typedArray.getFloat(index, dVar3.f13344d);
                    break;
                case 44:
                    e eVar = aVar.f13242f;
                    eVar.f13359m = true;
                    eVar.f13360n = typedArray.getDimension(index, eVar.f13360n);
                    break;
                case 45:
                    e eVar2 = aVar.f13242f;
                    eVar2.f13349c = typedArray.getFloat(index, eVar2.f13349c);
                    break;
                case 46:
                    e eVar3 = aVar.f13242f;
                    eVar3.f13350d = typedArray.getFloat(index, eVar3.f13350d);
                    break;
                case 47:
                    e eVar4 = aVar.f13242f;
                    eVar4.f13351e = typedArray.getFloat(index, eVar4.f13351e);
                    break;
                case 48:
                    e eVar5 = aVar.f13242f;
                    eVar5.f13352f = typedArray.getFloat(index, eVar5.f13352f);
                    break;
                case 49:
                    e eVar6 = aVar.f13242f;
                    eVar6.f13353g = typedArray.getDimension(index, eVar6.f13353g);
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    e eVar7 = aVar.f13242f;
                    eVar7.f13354h = typedArray.getDimension(index, eVar7.f13354h);
                    break;
                case 51:
                    e eVar8 = aVar.f13242f;
                    eVar8.f13356j = typedArray.getDimension(index, eVar8.f13356j);
                    break;
                case 52:
                    e eVar9 = aVar.f13242f;
                    eVar9.f13357k = typedArray.getDimension(index, eVar9.f13357k);
                    break;
                case 53:
                    e eVar10 = aVar.f13242f;
                    eVar10.f13358l = typedArray.getDimension(index, eVar10.f13358l);
                    break;
                case 54:
                    b bVar40 = aVar.f13241e;
                    bVar40.f13282Y = typedArray.getInt(index, bVar40.f13282Y);
                    break;
                case 55:
                    b bVar41 = aVar.f13241e;
                    bVar41.f13283Z = typedArray.getInt(index, bVar41.f13283Z);
                    break;
                case 56:
                    b bVar42 = aVar.f13241e;
                    bVar42.f13285a0 = typedArray.getDimensionPixelSize(index, bVar42.f13285a0);
                    break;
                case 57:
                    b bVar43 = aVar.f13241e;
                    bVar43.f13287b0 = typedArray.getDimensionPixelSize(index, bVar43.f13287b0);
                    break;
                case 58:
                    b bVar44 = aVar.f13241e;
                    bVar44.f13289c0 = typedArray.getDimensionPixelSize(index, bVar44.f13289c0);
                    break;
                case 59:
                    b bVar45 = aVar.f13241e;
                    bVar45.f13291d0 = typedArray.getDimensionPixelSize(index, bVar45.f13291d0);
                    break;
                case 60:
                    e eVar11 = aVar.f13242f;
                    eVar11.f13348b = typedArray.getFloat(index, eVar11.f13348b);
                    break;
                case 61:
                    b bVar46 = aVar.f13241e;
                    bVar46.f13258A = m14300m(typedArray, index, bVar46.f13258A);
                    break;
                case 62:
                    b bVar47 = aVar.f13241e;
                    bVar47.f13259B = typedArray.getDimensionPixelSize(index, bVar47.f13259B);
                    break;
                case 63:
                    b bVar48 = aVar.f13241e;
                    bVar48.f13260C = typedArray.getFloat(index, bVar48.f13260C);
                    break;
                case 64:
                    c cVar = aVar.f13240d;
                    cVar.f13328b = m14300m(typedArray, index, cVar.f13328b);
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f13240d.f13330d = typedArray.getString(index);
                    } else {
                        aVar.f13240d.f13330d = C8900a.f33283c[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    aVar.f13240d.f13332f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = aVar.f13240d;
                    cVar2.f13335i = typedArray.getFloat(index, cVar2.f13335i);
                    break;
                case 68:
                    d dVar4 = aVar.f13239c;
                    dVar4.f13345e = typedArray.getFloat(index, dVar4.f13345e);
                    break;
                case 69:
                    aVar.f13241e.f13293e0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f13241e.f13295f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    b bVar49 = aVar.f13241e;
                    bVar49.f13297g0 = typedArray.getInt(index, bVar49.f13297g0);
                    break;
                case 73:
                    b bVar50 = aVar.f13241e;
                    bVar50.f13299h0 = typedArray.getDimensionPixelSize(index, bVar50.f13299h0);
                    break;
                case 74:
                    aVar.f13241e.f13305k0 = typedArray.getString(index);
                    break;
                case 75:
                    b bVar51 = aVar.f13241e;
                    bVar51.f13313o0 = typedArray.getBoolean(index, bVar51.f13313o0);
                    break;
                case 76:
                    c cVar3 = aVar.f13240d;
                    cVar3.f13331e = typedArray.getInt(index, cVar3.f13331e);
                    break;
                case 77:
                    aVar.f13241e.f13307l0 = typedArray.getString(index);
                    break;
                case 78:
                    d dVar5 = aVar.f13239c;
                    dVar5.f13343c = typedArray.getInt(index, dVar5.f13343c);
                    break;
                case 79:
                    c cVar4 = aVar.f13240d;
                    cVar4.f13333g = typedArray.getFloat(index, cVar4.f13333g);
                    break;
                case 80:
                    b bVar52 = aVar.f13241e;
                    bVar52.f13309m0 = typedArray.getBoolean(index, bVar52.f13309m0);
                    break;
                case 81:
                    b bVar53 = aVar.f13241e;
                    bVar53.f13311n0 = typedArray.getBoolean(index, bVar53.f13311n0);
                    break;
                case 82:
                    c cVar5 = aVar.f13240d;
                    cVar5.f13329c = typedArray.getInteger(index, cVar5.f13329c);
                    break;
                case 83:
                    e eVar12 = aVar.f13242f;
                    eVar12.f13355i = m14300m(typedArray, index, eVar12.f13355i);
                    break;
                case 84:
                    c cVar6 = aVar.f13240d;
                    cVar6.f13337k = typedArray.getInteger(index, cVar6.f13337k);
                    break;
                case 85:
                    c cVar7 = aVar.f13240d;
                    cVar7.f13336j = typedArray.getFloat(index, cVar7.f13336j);
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.f13240d.f13340n = typedArray.getResourceId(index, -1);
                        c cVar8 = aVar.f13240d;
                        if (cVar8.f13340n != -1) {
                            cVar8.f13339m = -2;
                        }
                    } else if (i11 == 3) {
                        aVar.f13240d.f13338l = typedArray.getString(index);
                        if (aVar.f13240d.f13338l.indexOf("/") > 0) {
                            aVar.f13240d.f13340n = typedArray.getResourceId(index, -1);
                            aVar.f13240d.f13339m = -2;
                        } else {
                            aVar.f13240d.f13339m = -1;
                        }
                    } else {
                        c cVar9 = aVar.f13240d;
                        cVar9.f13339m = typedArray.getInteger(index, cVar9.f13340n);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f13230g.get(index));
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f13230g.get(index));
                    break;
                case 91:
                    b bVar54 = aVar.f13241e;
                    bVar54.f13317r = m14300m(typedArray, index, bVar54.f13317r);
                    break;
                case 92:
                    b bVar55 = aVar.f13241e;
                    bVar55.f13318s = m14300m(typedArray, index, bVar55.f13318s);
                    break;
                case 93:
                    b bVar56 = aVar.f13241e;
                    bVar56.f13270M = typedArray.getDimensionPixelSize(index, bVar56.f13270M);
                    break;
                case 94:
                    b bVar57 = aVar.f13241e;
                    bVar57.f13277T = typedArray.getDimensionPixelSize(index, bVar57.f13277T);
                    break;
                case 95:
                    m14301n(aVar.f13241e, typedArray, index, 0);
                    break;
                case 96:
                    m14301n(aVar.f13241e, typedArray, index, 1);
                    break;
                case 97:
                    b bVar58 = aVar.f13241e;
                    bVar58.f13315p0 = typedArray.getInt(index, bVar58.f13315p0);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    private static void m14305r(Context context, a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C9551a c9551a = new a.C9551a();
        aVar.f13244h = c9551a;
        aVar.f13240d.f13327a = false;
        aVar.f13241e.f13286b = false;
        aVar.f13239c.f13341a = false;
        aVar.f13242f.f13347a = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            switch (f13231h.get(index)) {
                case 2:
                    c9551a.m14318b(2, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13267J));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f13230g.get(index));
                    break;
                case 5:
                    c9551a.m14319c(5, typedArray.getString(index));
                    break;
                case 6:
                    c9551a.m14318b(6, typedArray.getDimensionPixelOffset(index, aVar.f13241e.f13261D));
                    break;
                case 7:
                    c9551a.m14318b(7, typedArray.getDimensionPixelOffset(index, aVar.f13241e.f13262E));
                    break;
                case 8:
                    c9551a.m14318b(8, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13268K));
                    break;
                case 11:
                    c9551a.m14318b(11, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13274Q));
                    break;
                case 12:
                    c9551a.m14318b(12, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13275R));
                    break;
                case 13:
                    c9551a.m14318b(13, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13271N));
                    break;
                case 14:
                    c9551a.m14318b(14, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13273P));
                    break;
                case 15:
                    c9551a.m14318b(15, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13276S));
                    break;
                case 16:
                    c9551a.m14318b(16, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13272O));
                    break;
                case 17:
                    c9551a.m14318b(17, typedArray.getDimensionPixelOffset(index, aVar.f13241e.f13294f));
                    break;
                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                    c9551a.m14318b(18, typedArray.getDimensionPixelOffset(index, aVar.f13241e.f13296g));
                    break;
                case 19:
                    c9551a.m14317a(19, typedArray.getFloat(index, aVar.f13241e.f13298h));
                    break;
                case 20:
                    c9551a.m14317a(20, typedArray.getFloat(index, aVar.f13241e.f13323x));
                    break;
                case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                    c9551a.m14318b(21, typedArray.getLayoutDimension(index, aVar.f13241e.f13292e));
                    break;
                case 22:
                    c9551a.m14318b(22, f13229f[typedArray.getInt(index, aVar.f13239c.f13342b)]);
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    c9551a.m14318b(23, typedArray.getLayoutDimension(index, aVar.f13241e.f13290d));
                    break;
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                    c9551a.m14318b(24, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13264G));
                    break;
                case 27:
                    c9551a.m14318b(27, typedArray.getInt(index, aVar.f13241e.f13263F));
                    break;
                case 28:
                    c9551a.m14318b(28, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13265H));
                    break;
                case 31:
                    c9551a.m14318b(31, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13269L));
                    break;
                case 34:
                    c9551a.m14318b(34, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13266I));
                    break;
                case 37:
                    c9551a.m14317a(37, typedArray.getFloat(index, aVar.f13241e.f13324y));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.f13237a);
                    aVar.f13237a = resourceId;
                    c9551a.m14318b(38, resourceId);
                    break;
                case 39:
                    c9551a.m14317a(39, typedArray.getFloat(index, aVar.f13241e.f13279V));
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    c9551a.m14317a(40, typedArray.getFloat(index, aVar.f13241e.f13278U));
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    c9551a.m14318b(41, typedArray.getInt(index, aVar.f13241e.f13280W));
                    break;
                case 42:
                    c9551a.m14318b(42, typedArray.getInt(index, aVar.f13241e.f13281X));
                    break;
                case 43:
                    c9551a.m14317a(43, typedArray.getFloat(index, aVar.f13239c.f13344d));
                    break;
                case 44:
                    c9551a.m14320d(44, true);
                    c9551a.m14317a(44, typedArray.getDimension(index, aVar.f13242f.f13360n));
                    break;
                case 45:
                    c9551a.m14317a(45, typedArray.getFloat(index, aVar.f13242f.f13349c));
                    break;
                case 46:
                    c9551a.m14317a(46, typedArray.getFloat(index, aVar.f13242f.f13350d));
                    break;
                case 47:
                    c9551a.m14317a(47, typedArray.getFloat(index, aVar.f13242f.f13351e));
                    break;
                case 48:
                    c9551a.m14317a(48, typedArray.getFloat(index, aVar.f13242f.f13352f));
                    break;
                case 49:
                    c9551a.m14317a(49, typedArray.getDimension(index, aVar.f13242f.f13353g));
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    c9551a.m14317a(50, typedArray.getDimension(index, aVar.f13242f.f13354h));
                    break;
                case 51:
                    c9551a.m14317a(51, typedArray.getDimension(index, aVar.f13242f.f13356j));
                    break;
                case 52:
                    c9551a.m14317a(52, typedArray.getDimension(index, aVar.f13242f.f13357k));
                    break;
                case 53:
                    c9551a.m14317a(53, typedArray.getDimension(index, aVar.f13242f.f13358l));
                    break;
                case 54:
                    c9551a.m14318b(54, typedArray.getInt(index, aVar.f13241e.f13282Y));
                    break;
                case 55:
                    c9551a.m14318b(55, typedArray.getInt(index, aVar.f13241e.f13283Z));
                    break;
                case 56:
                    c9551a.m14318b(56, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13285a0));
                    break;
                case 57:
                    c9551a.m14318b(57, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13287b0));
                    break;
                case 58:
                    c9551a.m14318b(58, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13289c0));
                    break;
                case 59:
                    c9551a.m14318b(59, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13291d0));
                    break;
                case 60:
                    c9551a.m14317a(60, typedArray.getFloat(index, aVar.f13242f.f13348b));
                    break;
                case 62:
                    c9551a.m14318b(62, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13259B));
                    break;
                case 63:
                    c9551a.m14317a(63, typedArray.getFloat(index, aVar.f13241e.f13260C));
                    break;
                case 64:
                    c9551a.m14318b(64, m14300m(typedArray, index, aVar.f13240d.f13328b));
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (typedArray.peekValue(index).type == 3) {
                        c9551a.m14319c(65, typedArray.getString(index));
                    } else {
                        c9551a.m14319c(65, C8900a.f33283c[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    c9551a.m14318b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c9551a.m14317a(67, typedArray.getFloat(index, aVar.f13240d.f13335i));
                    break;
                case 68:
                    c9551a.m14317a(68, typedArray.getFloat(index, aVar.f13239c.f13345e));
                    break;
                case 69:
                    c9551a.m14317a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    c9551a.m14317a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    c9551a.m14318b(72, typedArray.getInt(index, aVar.f13241e.f13297g0));
                    break;
                case 73:
                    c9551a.m14318b(73, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13299h0));
                    break;
                case 74:
                    c9551a.m14319c(74, typedArray.getString(index));
                    break;
                case 75:
                    c9551a.m14320d(75, typedArray.getBoolean(index, aVar.f13241e.f13313o0));
                    break;
                case 76:
                    c9551a.m14318b(76, typedArray.getInt(index, aVar.f13240d.f13331e));
                    break;
                case 77:
                    c9551a.m14319c(77, typedArray.getString(index));
                    break;
                case 78:
                    c9551a.m14318b(78, typedArray.getInt(index, aVar.f13239c.f13343c));
                    break;
                case 79:
                    c9551a.m14317a(79, typedArray.getFloat(index, aVar.f13240d.f13333g));
                    break;
                case 80:
                    c9551a.m14320d(80, typedArray.getBoolean(index, aVar.f13241e.f13309m0));
                    break;
                case 81:
                    c9551a.m14320d(81, typedArray.getBoolean(index, aVar.f13241e.f13311n0));
                    break;
                case 82:
                    c9551a.m14318b(82, typedArray.getInteger(index, aVar.f13240d.f13329c));
                    break;
                case 83:
                    c9551a.m14318b(83, m14300m(typedArray, index, aVar.f13242f.f13355i));
                    break;
                case 84:
                    c9551a.m14318b(84, typedArray.getInteger(index, aVar.f13240d.f13337k));
                    break;
                case 85:
                    c9551a.m14317a(85, typedArray.getFloat(index, aVar.f13240d.f13336j));
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.f13240d.f13340n = typedArray.getResourceId(index, -1);
                        c9551a.m14318b(89, aVar.f13240d.f13340n);
                        c cVar = aVar.f13240d;
                        if (cVar.f13340n != -1) {
                            cVar.f13339m = -2;
                            c9551a.m14318b(88, -2);
                        }
                    } else if (i11 == 3) {
                        aVar.f13240d.f13338l = typedArray.getString(index);
                        c9551a.m14319c(90, aVar.f13240d.f13338l);
                        if (aVar.f13240d.f13338l.indexOf("/") > 0) {
                            aVar.f13240d.f13340n = typedArray.getResourceId(index, -1);
                            c9551a.m14318b(89, aVar.f13240d.f13340n);
                            aVar.f13240d.f13339m = -2;
                            c9551a.m14318b(88, -2);
                        } else {
                            aVar.f13240d.f13339m = -1;
                            c9551a.m14318b(88, -1);
                        }
                    } else {
                        c cVar2 = aVar.f13240d;
                        cVar2.f13339m = typedArray.getInteger(index, cVar2.f13340n);
                        c9551a.m14318b(88, aVar.f13240d.f13339m);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f13230g.get(index));
                    break;
                case 93:
                    c9551a.m14318b(93, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13270M));
                    break;
                case 94:
                    c9551a.m14318b(94, typedArray.getDimensionPixelSize(index, aVar.f13241e.f13277T));
                    break;
                case 95:
                    m14301n(c9551a, typedArray, index, 0);
                    break;
                case 96:
                    m14301n(c9551a, typedArray, index, 1);
                    break;
                case 97:
                    c9551a.m14318b(97, typedArray.getInt(index, aVar.f13241e.f13315p0));
                    break;
                case 98:
                    if (AbstractC9284b.f34856E) {
                        int resourceId2 = typedArray.getResourceId(index, aVar.f13237a);
                        aVar.f13237a = resourceId2;
                        if (resourceId2 == -1) {
                            aVar.f13238b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f13238b = typedArray.getString(index);
                    } else {
                        aVar.f13237a = typedArray.getResourceId(index, aVar.f13237a);
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m14306c(ConstraintLayout constraintLayout) {
        m14307d(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* JADX INFO: renamed from: d */
    void m14307d(ConstraintLayout constraintLayout, boolean z10) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f13236e.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id = childAt.getId();
            if (!this.f13236e.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + AbstractC9283a.m39775a(childAt));
            } else {
                if (this.f13235d && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.f13236e.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        a aVar = (a) this.f13236e.get(Integer.valueOf(id));
                        if (aVar != null) {
                            if (childAt instanceof C3514a) {
                                aVar.f13241e.f13301i0 = 1;
                                C3514a c3514a = (C3514a) childAt;
                                c3514a.setId(id);
                                c3514a.setType(aVar.f13241e.f13297g0);
                                c3514a.setMargin(aVar.f13241e.f13299h0);
                                c3514a.setAllowsGoneWidget(aVar.f13241e.f13313o0);
                                b bVar = aVar.f13241e;
                                int[] iArr = bVar.f13303j0;
                                if (iArr != null) {
                                    c3514a.setReferencedIds(iArr);
                                } else {
                                    String str = bVar.f13305k0;
                                    if (str != null) {
                                        bVar.f13303j0 = m14297h(c3514a, str);
                                        c3514a.setReferencedIds(aVar.f13241e.f13303j0);
                                    }
                                }
                            }
                            ConstraintLayout.C3512b c3512b = (ConstraintLayout.C3512b) childAt.getLayoutParams();
                            c3512b.m14268a();
                            aVar.m14315b(c3512b);
                            if (z10) {
                                C3515b.m14276c(childAt, aVar.f13243g);
                            }
                            childAt.setLayoutParams(c3512b);
                            d dVar = aVar.f13239c;
                            if (dVar.f13343c == 0) {
                                childAt.setVisibility(dVar.f13342b);
                            }
                            childAt.setAlpha(aVar.f13239c.f13344d);
                            childAt.setRotation(aVar.f13242f.f13348b);
                            childAt.setRotationX(aVar.f13242f.f13349c);
                            childAt.setRotationY(aVar.f13242f.f13350d);
                            childAt.setScaleX(aVar.f13242f.f13351e);
                            childAt.setScaleY(aVar.f13242f.f13352f);
                            e eVar = aVar.f13242f;
                            if (eVar.f13355i != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(aVar.f13242f.f13355i);
                                if (viewFindViewById != null) {
                                    float top = (viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f;
                                    float left = (viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        float left2 = left - childAt.getLeft();
                                        float top2 = top - childAt.getTop();
                                        childAt.setPivotX(left2);
                                        childAt.setPivotY(top2);
                                    }
                                }
                            } else {
                                if (!Float.isNaN(eVar.f13353g)) {
                                    childAt.setPivotX(aVar.f13242f.f13353g);
                                }
                                if (!Float.isNaN(aVar.f13242f.f13354h)) {
                                    childAt.setPivotY(aVar.f13242f.f13354h);
                                }
                            }
                            childAt.setTranslationX(aVar.f13242f.f13356j);
                            childAt.setTranslationY(aVar.f13242f.f13357k);
                            childAt.setTranslationZ(aVar.f13242f.f13358l);
                            e eVar2 = aVar.f13242f;
                            if (eVar2.f13359m) {
                                childAt.setElevation(eVar2.f13360n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = (a) this.f13236e.get(num);
            if (aVar2 != null) {
                if (aVar2.f13241e.f13301i0 == 1) {
                    C3514a c3514a2 = new C3514a(constraintLayout.getContext());
                    c3514a2.setId(num.intValue());
                    b bVar2 = aVar2.f13241e;
                    int[] iArr2 = bVar2.f13303j0;
                    if (iArr2 != null) {
                        c3514a2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar2.f13305k0;
                        if (str2 != null) {
                            bVar2.f13303j0 = m14297h(c3514a2, str2);
                            c3514a2.setReferencedIds(aVar2.f13241e.f13303j0);
                        }
                    }
                    c3514a2.setType(aVar2.f13241e.f13297g0);
                    c3514a2.setMargin(aVar2.f13241e.f13299h0);
                    ConstraintLayout.C3512b c3512bM14257e = constraintLayout.generateDefaultLayoutParams();
                    c3514a2.m14290o();
                    aVar2.m14315b(c3512bM14257e);
                    constraintLayout.addView(c3514a2, c3512bM14257e);
                }
                if (aVar2.f13241e.f13284a) {
                    View c3520g = new C3520g(constraintLayout.getContext());
                    c3520g.setId(num.intValue());
                    ConstraintLayout.C3512b c3512bM14257e2 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.m14315b(c3512bM14257e2);
                    constraintLayout.addView(c3520g, c3512bM14257e2);
                }
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = constraintLayout.getChildAt(i11);
            if (childAt2 instanceof AbstractC3516c) {
                ((AbstractC3516c) childAt2).mo14285f(constraintLayout);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m14308e(Context context, int i10) {
        m14309f((ConstraintLayout) LayoutInflater.from(context).inflate(i10, (ViewGroup) null));
    }

    /* JADX INFO: renamed from: f */
    public void m14309f(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f13236e.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.C3512b c3512b = (ConstraintLayout.C3512b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f13235d && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f13236e.containsKey(Integer.valueOf(id))) {
                this.f13236e.put(Integer.valueOf(id), new a());
            }
            a aVar = (a) this.f13236e.get(Integer.valueOf(id));
            if (aVar != null) {
                aVar.f13243g = C3515b.m14274a(this.f13234c, childAt);
                aVar.m14314d(id, c3512b);
                aVar.f13239c.f13342b = childAt.getVisibility();
                aVar.f13239c.f13344d = childAt.getAlpha();
                aVar.f13242f.f13348b = childAt.getRotation();
                aVar.f13242f.f13349c = childAt.getRotationX();
                aVar.f13242f.f13350d = childAt.getRotationY();
                aVar.f13242f.f13351e = childAt.getScaleX();
                aVar.f13242f.f13352f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar.f13242f;
                    eVar.f13353g = pivotX;
                    eVar.f13354h = pivotY;
                }
                aVar.f13242f.f13356j = childAt.getTranslationX();
                aVar.f13242f.f13357k = childAt.getTranslationY();
                aVar.f13242f.f13358l = childAt.getTranslationZ();
                e eVar2 = aVar.f13242f;
                if (eVar2.f13359m) {
                    eVar2.f13360n = childAt.getElevation();
                }
                if (childAt instanceof C3514a) {
                    C3514a c3514a = (C3514a) childAt;
                    aVar.f13241e.f13313o0 = c3514a.getAllowsGoneWidget();
                    aVar.f13241e.f13303j0 = c3514a.getReferencedIds();
                    aVar.f13241e.f13297g0 = c3514a.getType();
                    aVar.f13241e.f13299h0 = c3514a.getMargin();
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m14310g(int i10, int i11, int i12, float f10) {
        b bVar = m14299j(i10).f13241e;
        bVar.f13258A = i11;
        bVar.f13259B = i12;
        bVar.f13260C = f10;
    }

    /* JADX INFO: renamed from: k */
    public void m14311k(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarM14298i = m14298i(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarM14298i.f13241e.f13284a = true;
                    }
                    this.f13236e.put(Integer.valueOf(aVarM14298i.f13237a), aVarM14298i);
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: l */
    public void m14312l(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            a aVarM14298i = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case -2025855158:
                            if (!name.equals("Layout")) {
                                continue;
                            } else {
                                if (aVarM14298i == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarM14298i.f13241e.m14322b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1984451626:
                            if (!name.equals("Motion")) {
                                continue;
                            } else {
                                if (aVarM14298i == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarM14298i.f13240d.m14324b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                continue;
                            } else {
                                aVarM14298i = m14298i(context, Xml.asAttributeSet(xmlPullParser), true);
                            }
                            break;
                        case -1269513683:
                            if (!name.equals("PropertySet")) {
                                continue;
                            } else {
                                if (aVarM14298i == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarM14298i.f13239c.m14326b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1238332596:
                            if (!name.equals("Transform")) {
                                continue;
                            } else {
                                if (aVarM14298i == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarM14298i.f13242f.m14328b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -71750448:
                            if (!name.equals("Guideline")) {
                                continue;
                            } else {
                                aVarM14298i = m14298i(context, Xml.asAttributeSet(xmlPullParser), false);
                                b bVar = aVarM14298i.f13241e;
                                bVar.f13284a = true;
                                bVar.f13286b = true;
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                continue;
                            }
                            break;
                        case 1331510167:
                            if (!name.equals("Barrier")) {
                                continue;
                            } else {
                                aVarM14298i = m14298i(context, Xml.asAttributeSet(xmlPullParser), false);
                                aVarM14298i.f13241e.f13301i0 = 1;
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                continue;
                            }
                            break;
                        case 1803088381:
                            if (!name.equals("Constraint")) {
                                continue;
                            } else {
                                aVarM14298i = m14298i(context, Xml.asAttributeSet(xmlPullParser), false);
                            }
                            break;
                        default:
                            continue;
                    }
                    if (aVarM14298i == null) {
                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                    }
                    C3515b.m14275b(context, xmlPullParser, aVarM14298i.f13243g);
                } else if (eventType == 3) {
                    String lowerCase = xmlPullParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (!lowerCase.equals("guideline")) {
                                break;
                            }
                            break;
                        case -190376483:
                            if (!lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (!lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (!lowerCase.equals("constraintset")) {
                                continue;
                            } else {
                                return;
                            }
                            break;
                        default:
                            continue;
                    }
                    this.f13236e.put(Integer.valueOf(aVarM14298i.f13237a), aVarM14298i);
                    aVarM14298i = null;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }
}
