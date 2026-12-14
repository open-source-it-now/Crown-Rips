package p544s3;

import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p024C.AbstractC0225d;
import p110J1.AbstractC1026a;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: s3.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8942k extends C8957z {

    /* JADX INFO: renamed from: q */
    public static final a f33520q = new a(null);

    /* JADX INFO: renamed from: r */
    private static final Pattern f33521r;

    /* JADX INFO: renamed from: i */
    private final double[] f33522i;

    /* JADX INFO: renamed from: j */
    private Object f33523j;

    /* JADX INFO: renamed from: k */
    private b f33524k;

    /* JADX INFO: renamed from: l */
    private String f33525l;

    /* JADX INFO: renamed from: m */
    private final String f33526m;

    /* JADX INFO: renamed from: n */
    private final String f33527n;

    /* JADX INFO: renamed from: o */
    private C8957z f33528o;

    /* JADX INFO: renamed from: p */
    private Object f33529p;

    /* JADX INFO: renamed from: s3.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: d */
        private final int m38231d(double d10, double[] dArr) {
            int i10 = 1;
            while (i10 < dArr.length - 1 && dArr[i10] < d10) {
                i10++;
            }
            return i10 - 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public final double[] m38232e(ReadableArray readableArray) {
            if (readableArray == null) {
                return new double[0];
            }
            int size = readableArray.size();
            double[] dArr = new double[size];
            for (int i10 = 0; i10 < size; i10++) {
                dArr[i10] = readableArray.getDouble(i10);
            }
            return dArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public final int[] m38233f(ReadableArray readableArray) {
            if (readableArray == null) {
                return new int[0];
            }
            int size = readableArray.size();
            int[] iArr = new int[size];
            for (int i10 = 0; i10 < size; i10++) {
                iArr[i10] = readableArray.getInt(i10);
            }
            return iArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public final double[][] m38234g(ReadableArray readableArray) {
            int size = readableArray.size();
            double[][] dArr = new double[size][];
            Pattern pattern = C8942k.f33521r;
            String string = readableArray.getString(0);
            if (string == null) {
                string = "";
            }
            Matcher matcher = pattern.matcher(string);
            ArrayList arrayList = new ArrayList();
            while (matcher.find()) {
                String strGroup = matcher.group();
                Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                arrayList.add(Double.valueOf(Double.parseDouble(strGroup)));
            }
            int size2 = arrayList.size();
            double[] dArr2 = new double[size2];
            int size3 = arrayList.size();
            for (int i10 = 0; i10 < size3; i10++) {
                dArr2[i10] = ((Number) arrayList.get(i10)).doubleValue();
            }
            dArr[0] = dArr2;
            for (int i11 = 1; i11 < size; i11++) {
                double[] dArr3 = new double[size2];
                Pattern pattern2 = C8942k.f33521r;
                String string2 = readableArray.getString(i11);
                if (string2 == null) {
                    string2 = "";
                }
                Matcher matcher2 = pattern2.matcher(string2);
                for (int i12 = 0; matcher2.find() && i12 < size2; i12++) {
                    String strGroup2 = matcher2.group();
                    Intrinsics.checkNotNullExpressionValue(strGroup2, "group(...)");
                    dArr3[i12] = Double.parseDouble(strGroup2);
                }
                dArr[i11] = dArr3;
            }
            return dArr;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
        
            if (r21.equals("extend") != false) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0078, code lost:
        
            if (r22.equals("extend") != false) goto L38;
         */
        /* JADX INFO: renamed from: h */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final double m38235h(double d10, double d11, double d12, double d13, double d14, String str, String str2) {
            if (d10 < d11) {
                if (str != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -1289044198) {
                        if (iHashCode != -135761730) {
                            if (iHashCode == 94742715 && str.equals("clamp")) {
                                d10 = d11;
                            }
                        } else if (str.equals("identity")) {
                            return d10;
                        }
                    }
                }
                throw new JSApplicationIllegalArgumentException("Invalid extrapolation type " + str + "for left extrapolation");
            }
            if (d10 > d12) {
                if (str2 != null) {
                    int iHashCode2 = str2.hashCode();
                    if (iHashCode2 != -1289044198) {
                        if (iHashCode2 != -135761730) {
                            if (iHashCode2 == 94742715 && str2.equals("clamp")) {
                                d10 = d12;
                            }
                        } else if (str2.equals("identity")) {
                            return d10;
                        }
                    }
                }
                throw new JSApplicationIllegalArgumentException("Invalid extrapolation type " + str2 + "for right extrapolation");
            }
            if (d13 == d14) {
                return d13;
            }
            if (d11 == d12) {
                return d10 <= d11 ? d13 : d14;
            }
            return d13 + (((d14 - d13) * (d10 - d11)) / (d12 - d11));
        }

        /* JADX INFO: renamed from: i */
        public final double m38236i(double d10, double[] inputRange, double[] outputRange, String str, String str2) {
            Intrinsics.checkNotNullParameter(inputRange, "inputRange");
            Intrinsics.checkNotNullParameter(outputRange, "outputRange");
            int iM38231d = m38231d(d10, inputRange);
            int i10 = iM38231d + 1;
            return m38235h(d10, inputRange[iM38231d], inputRange[i10], outputRange[iM38231d], outputRange[i10], str, str2);
        }

        /* JADX INFO: renamed from: j */
        public final int m38237j(double d10, double[] inputRange, int[] outputRange) {
            Intrinsics.checkNotNullParameter(inputRange, "inputRange");
            Intrinsics.checkNotNullParameter(outputRange, "outputRange");
            int iM38231d = m38231d(d10, inputRange);
            int i10 = outputRange[iM38231d];
            int i11 = iM38231d + 1;
            int i12 = outputRange[i11];
            if (i10 != i12) {
                double d11 = inputRange[iM38231d];
                double d12 = inputRange[i11];
                if (d11 != d12) {
                    return AbstractC0225d.m879c(i10, i12, (float) ((d10 - d11) / (d12 - d11)));
                }
                if (d10 > d11) {
                    return i12;
                }
            }
            return i10;
        }

        /* JADX INFO: renamed from: k */
        public final String m38238k(String pattern, double d10, double[] dArr, double[][] outputRange, String str, String str2) {
            double[] inputRange = dArr;
            Intrinsics.checkNotNullParameter(pattern, "pattern");
            Intrinsics.checkNotNullParameter(inputRange, "inputRange");
            Intrinsics.checkNotNullParameter(outputRange, "outputRange");
            a aVar = this;
            double d11 = d10;
            int iM38231d = aVar.m38231d(d11, inputRange);
            StringBuffer stringBuffer = new StringBuffer(pattern.length());
            Matcher matcher = C8942k.f33521r.matcher(pattern);
            int i10 = 0;
            while (matcher.find()) {
                double[] dArr2 = outputRange[iM38231d];
                if (i10 >= dArr2.length) {
                    break;
                }
                StringBuffer stringBuffer2 = stringBuffer;
                int i11 = i10;
                int i12 = iM38231d + 1;
                double dM38235h = aVar.m38235h(d11, inputRange[iM38231d], inputRange[i12], dArr2[i11], outputRange[i12][i11], str, str2);
                int i13 = (int) dM38235h;
                matcher.appendReplacement(stringBuffer2, ((double) i13) == dM38235h ? String.valueOf(i13) : String.valueOf(dM38235h));
                i10 = i11 + 1;
                aVar = this;
                d11 = d10;
                stringBuffer = stringBuffer2;
                inputRange = dArr;
            }
            StringBuffer stringBuffer3 = stringBuffer;
            matcher.appendTail(stringBuffer3);
            String string = stringBuffer3.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: s3.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum b {
        Number,
        Color,
        String;


        /* JADX INFO: renamed from: e */
        private static final /* synthetic */ EnumEntries f33534e = AbstractC8800a.m37687a(m38239a());
    }

    /* JADX INFO: renamed from: s3.k$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33535a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.Color.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.String.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f33535a = iArr;
        }
    }

    static {
        Pattern patternCompile = Pattern.compile("[+-]?(\\d+\\.?\\d*|\\.\\d+)([eE][+-]?\\d+)?");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        f33521r = patternCompile;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8942k(ReadableMap config) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(config, "config");
        a aVar = f33520q;
        this.f33522i = aVar.m38232e(config.getArray("inputRange"));
        this.f33526m = config.getString("extrapolateLeft");
        this.f33527n = config.getString("extrapolateRight");
        ReadableArray array = config.getArray("outputRange");
        if (Intrinsics.m34617b("color", config.getString("outputType"))) {
            this.f33524k = b.Color;
            this.f33523j = aVar.m38233f(array);
            return;
        }
        if ((array != null ? array.getType(0) : null) == ReadableType.String) {
            this.f33524k = b.String;
            this.f33523j = aVar.m38234g(array);
            this.f33525l = array.getString(0);
        } else {
            if (array == null || array.size() <= 0 || array.getType(0) == ReadableType.Number) {
                this.f33524k = b.Number;
                this.f33523j = aVar.m38232e(array);
                return;
            }
            AbstractC1026a.m3959j("InterpolationAnimatedNode", "Unsupported value type in interpolation outputRange: expected Number but got " + array.getType(0) + ". This may indicate PlatformColor or other unsupported values are being used. Interpolation will not work correctly.");
            this.f33524k = b.Number;
            this.f33523j = new double[array.size()];
        }
    }

    @Override // p544s3.AbstractC8933b
    /* JADX INFO: renamed from: c */
    public void mo38212c(AbstractC8933b parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.f33528o != null) {
            throw new IllegalStateException("Parent already attached");
        }
        if (!(parent instanceof C8957z)) {
            throw new IllegalArgumentException("Parent is of an invalid type");
        }
        this.f33528o = (C8957z) parent;
    }

    @Override // p544s3.AbstractC8933b
    /* JADX INFO: renamed from: d */
    public void mo38213d(AbstractC8933b parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (parent != this.f33528o) {
            throw new IllegalArgumentException("Invalid parent node provided");
        }
        this.f33528o = null;
    }

    @Override // p544s3.C8957z, p544s3.AbstractC8933b
    /* JADX INFO: renamed from: e */
    public String mo38209e() {
        return "InterpolationAnimatedNode[" + this.f33484d + "] super: " + super.mo38209e();
    }

    @Override // p544s3.AbstractC8933b
    /* JADX INFO: renamed from: h */
    public void mo38210h() {
        String str;
        C8957z c8957z = this.f33528o;
        if (c8957z != null) {
            double dM38296l = c8957z.m38296l();
            b bVar = this.f33524k;
            int i10 = bVar == null ? -1 : c.f33535a[bVar.ordinal()];
            if (i10 == 1) {
                a aVar = f33520q;
                double[] dArr = this.f33522i;
                Object obj = this.f33523j;
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.DoubleArray");
                this.f33603f = aVar.m38236i(dM38296l, dArr, (double[]) obj, this.f33526m, this.f33527n);
                return;
            }
            if (i10 == 2) {
                a aVar2 = f33520q;
                double[] dArr2 = this.f33522i;
                Object obj2 = this.f33523j;
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.IntArray");
                this.f33529p = Integer.valueOf(aVar2.m38237j(dM38296l, dArr2, (int[]) obj2));
                return;
            }
            if (i10 == 3 && (str = this.f33525l) != null) {
                a aVar3 = f33520q;
                double[] dArr3 = this.f33522i;
                Object obj3 = this.f33523j;
                Intrinsics.m34620e(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.DoubleArray>");
                this.f33529p = aVar3.m38238k(str, dM38296l, dArr3, (double[][]) obj3, this.f33526m, this.f33527n);
            }
        }
    }

    @Override // p544s3.C8957z
    /* JADX INFO: renamed from: k */
    public Object mo38227k() {
        return this.f33529p;
    }
}
