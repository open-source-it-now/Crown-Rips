package p523q7;

import android.graphics.Color;
import android.net.Uri;
import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JavaScriptArrayBuffer;
import expo.modules.kotlin.jni.JavaScriptFunction;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.JavaScriptValue;
import expo.modules.kotlin.jni.NativeArrayBuffer;
import expo.modules.kotlin.jni.worklets.Serializable;
import expo.modules.kotlin.jni.worklets.Worklet;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.kotlin.types.C6300d;
import expo.modules.kotlin.types.Either;
import expo.modules.kotlin.types.EitherOfFour;
import expo.modules.kotlin.types.EitherOfThree;
import expo.modules.kotlin.types.InterfaceC6298b;
import expo.modules.kotlin.types.ValueOrUndefined;
import expo.modules.kotlin.views.C6324w;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.C8135a;
import p019B6.InterfaceC0179b;
import p259V6.C2676d;
import p357d7.C6038s;
import p357d7.C6043x;
import p384f7.EnumC6485a;
import p447k7.C7912g;
import p447k7.InterfaceC7910e;
import p462l8.AbstractC8213r;
import p496o7.C8481f;
import p496o7.C8483h;
import p511p7.C8622a;
import p511p7.C8623b;
import p511p7.C8624c;
import p511p7.C8625d;
import p511p7.C8627f;
import p511p7.C8628g;
import p511p7.C8629h;
import p511p7.C8633l;
import p511p7.C8634m;
import p511p7.C8635n;
import p511p7.C8636o;
import p511p7.InterfaceC8631j;
import p535r7.C8884d;
import p559t7.C9055a;
import p559t7.C9056b;
import p572u7.C9143a;
import p572u7.C9144b;
import p572u7.C9145c;
import p584v7.C9249a;
import p584v7.C9250b;

/* JADX INFO: renamed from: q7.X */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8765X implements InterfaceC8764W {

    /* JADX INFO: renamed from: a */
    public static final C8765X f32817a;

    /* JADX INFO: renamed from: b */
    private static final Map f32818b;

    /* JADX INFO: renamed from: c */
    private static final Map f32819c;

    /* JADX INFO: renamed from: d */
    private static final Map f32820d;

    /* JADX INFO: renamed from: q7.X$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC8792s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ExpectedType f32821a;

        public a(ExpectedType expectedType) {
            this.f32821a = expectedType;
        }

        @Override // expo.modules.kotlin.types.InterfaceC6298b
        /* JADX INFO: renamed from: c */
        public ExpectedType mo26963c() {
            return this.f32821a;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: e */
        public Object mo34121e(Object value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return (Integer) value;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: f */
        public Object mo34122f(Dynamic value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return Integer.valueOf((int) value.asDouble());
        }
    }

    /* JADX INFO: renamed from: q7.X$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8792s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ExpectedType f32822a;

        public b(ExpectedType expectedType) {
            this.f32822a = expectedType;
        }

        @Override // expo.modules.kotlin.types.InterfaceC6298b
        /* JADX INFO: renamed from: c */
        public ExpectedType mo26963c() {
            return this.f32822a;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: e */
        public Object mo34121e(Object value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return (Long) value;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: f */
        public Object mo34122f(Dynamic value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return Long.valueOf((long) value.asDouble());
        }
    }

    /* JADX INFO: renamed from: q7.X$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC8792s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ExpectedType f32823a;

        public c(ExpectedType expectedType) {
            this.f32823a = expectedType;
        }

        @Override // expo.modules.kotlin.types.InterfaceC6298b
        /* JADX INFO: renamed from: c */
        public ExpectedType mo26963c() {
            return this.f32823a;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: e */
        public Object mo34121e(Object value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return (Double) value;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: f */
        public Object mo34122f(Dynamic value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return Double.valueOf(value.asDouble());
        }
    }

    /* JADX INFO: renamed from: q7.X$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC8792s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ExpectedType f32824a;

        public d(ExpectedType expectedType) {
            this.f32824a = expectedType;
        }

        @Override // expo.modules.kotlin.types.InterfaceC6298b
        /* JADX INFO: renamed from: c */
        public ExpectedType mo26963c() {
            return this.f32824a;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: e */
        public Object mo34121e(Object value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return (Float) value;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: f */
        public Object mo34122f(Dynamic value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return Float.valueOf((float) value.asDouble());
        }
    }

    /* JADX INFO: renamed from: q7.X$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e extends AbstractC8792s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ExpectedType f32825a;

        public e(ExpectedType expectedType) {
            this.f32825a = expectedType;
        }

        @Override // expo.modules.kotlin.types.InterfaceC6298b
        /* JADX INFO: renamed from: c */
        public ExpectedType mo26963c() {
            return this.f32825a;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: e */
        public Object mo34121e(Object value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return (Boolean) value;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: f */
        public Object mo34122f(Dynamic value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return Boolean.valueOf(value.asBoolean());
        }
    }

    /* JADX INFO: renamed from: q7.X$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f extends AbstractC8792s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ExpectedType f32826a;

        public f(ExpectedType expectedType) {
            this.f32826a = expectedType;
        }

        @Override // expo.modules.kotlin.types.InterfaceC6298b
        /* JADX INFO: renamed from: c */
        public ExpectedType mo26963c() {
            return this.f32826a;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: e */
        public Object mo34121e(Object value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return (String) value;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: f */
        public Object mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws DynamicCastException {
            Intrinsics.checkNotNullParameter(value, "value");
            String strAsString = value.asString();
            if (strAsString != null) {
                return strAsString;
            }
            throw new DynamicCastException(C8010F.m34599b(String.class));
        }
    }

    /* JADX INFO: renamed from: q7.X$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g extends AbstractC8792s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ExpectedType f32827a;

        public g(ExpectedType expectedType) {
            this.f32827a = expectedType;
        }

        @Override // expo.modules.kotlin.types.InterfaceC6298b
        /* JADX INFO: renamed from: c */
        public ExpectedType mo26963c() {
            return this.f32827a;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: e */
        public Object mo34121e(Object value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return (ReadableArray) value;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: f */
        public Object mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws DynamicCastException {
            Intrinsics.checkNotNullParameter(value, "value");
            ReadableArray readableArrayAsArray = value.asArray();
            if (readableArrayAsArray != null) {
                return readableArrayAsArray;
            }
            throw new DynamicCastException(C8010F.m34599b(ReadableArray.class));
        }
    }

    /* JADX INFO: renamed from: q7.X$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h extends AbstractC8792s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ExpectedType f32828a;

        public h(ExpectedType expectedType) {
            this.f32828a = expectedType;
        }

        @Override // expo.modules.kotlin.types.InterfaceC6298b
        /* JADX INFO: renamed from: c */
        public ExpectedType mo26963c() {
            return this.f32828a;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: e */
        public Object mo34121e(Object value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return (ReadableMap) value;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: f */
        public Object mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws DynamicCastException {
            Intrinsics.checkNotNullParameter(value, "value");
            ReadableMap readableMapAsMap = value.asMap();
            if (readableMapAsMap != null) {
                return readableMapAsMap;
            }
            throw new DynamicCastException(C8010F.m34599b(ReadableMap.class));
        }
    }

    /* JADX INFO: renamed from: q7.X$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i extends AbstractC8792s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ExpectedType f32829a;

        public i(ExpectedType expectedType) {
            this.f32829a = expectedType;
        }

        @Override // expo.modules.kotlin.types.InterfaceC6298b
        /* JADX INFO: renamed from: c */
        public ExpectedType mo26963c() {
            return this.f32829a;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: e */
        public Object mo34121e(Object value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return value;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: f */
        public Object mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws C6043x {
            Intrinsics.checkNotNullParameter(value, "value");
            throw new C6043x(C8010F.m34599b(Object.class));
        }
    }

    /* JADX INFO: renamed from: q7.X$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class j extends AbstractC8792s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ExpectedType f32830a;

        public j(ExpectedType expectedType) {
            this.f32830a = expectedType;
        }

        @Override // expo.modules.kotlin.types.InterfaceC6298b
        /* JADX INFO: renamed from: c */
        public ExpectedType mo26963c() {
            return this.f32830a;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: e */
        public Object mo34121e(Object value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return value;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: f */
        public Object mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws C6043x {
            Intrinsics.checkNotNullParameter(value, "value");
            throw new C6043x(C8010F.m34599b(Object.class));
        }
    }

    /* JADX INFO: renamed from: q7.X$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class k extends AbstractC8792s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ExpectedType f32831a;

        public k(ExpectedType expectedType) {
            this.f32831a = expectedType;
        }

        @Override // expo.modules.kotlin.types.InterfaceC6298b
        /* JADX INFO: renamed from: c */
        public ExpectedType mo26963c() {
            return this.f32831a;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: e */
        public Object mo34121e(Object value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return value;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: f */
        public Object mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws C6043x {
            Intrinsics.checkNotNullParameter(value, "value");
            throw new C6043x(C8010F.m34599b(Object.class));
        }
    }

    /* JADX INFO: renamed from: q7.X$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class l extends AbstractC8792s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ExpectedType f32832a;

        public l(ExpectedType expectedType) {
            this.f32832a = expectedType;
        }

        @Override // expo.modules.kotlin.types.InterfaceC6298b
        /* JADX INFO: renamed from: c */
        public ExpectedType mo26963c() {
            return this.f32832a;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: e */
        public Object mo34121e(Object value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return value;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: f */
        public Object mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws C6043x {
            Intrinsics.checkNotNullParameter(value, "value");
            throw new C6043x(C8010F.m34599b(Object.class));
        }
    }

    /* JADX INFO: renamed from: q7.X$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class m extends AbstractC8792s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ExpectedType f32833a;

        public m(ExpectedType expectedType) {
            this.f32833a = expectedType;
        }

        @Override // expo.modules.kotlin.types.InterfaceC6298b
        /* JADX INFO: renamed from: c */
        public ExpectedType mo26963c() {
            return this.f32833a;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: e */
        public Object mo34121e(Object value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return (int[]) value;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: f */
        public Object mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws DynamicCastException {
            Intrinsics.checkNotNullParameter(value, "value");
            ReadableArray readableArrayAsArray = value.asArray();
            if (readableArrayAsArray == null) {
                throw new DynamicCastException(C8010F.m34599b(ReadableArray.class));
            }
            int size = readableArrayAsArray.size();
            int[] iArr = new int[size];
            for (int i10 = 0; i10 < size; i10++) {
                iArr[i10] = readableArrayAsArray.getInt(i10);
            }
            return iArr;
        }
    }

    /* JADX INFO: renamed from: q7.X$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class n extends AbstractC8792s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ExpectedType f32834a;

        public n(ExpectedType expectedType) {
            this.f32834a = expectedType;
        }

        @Override // expo.modules.kotlin.types.InterfaceC6298b
        /* JADX INFO: renamed from: c */
        public ExpectedType mo26963c() {
            return this.f32834a;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: e */
        public Object mo34121e(Object value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return (long[]) value;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: f */
        public Object mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws DynamicCastException {
            Intrinsics.checkNotNullParameter(value, "value");
            ReadableArray readableArrayAsArray = value.asArray();
            if (readableArrayAsArray == null) {
                throw new DynamicCastException(C8010F.m34599b(ReadableArray.class));
            }
            int size = readableArrayAsArray.size();
            long[] jArr = new long[size];
            for (int i10 = 0; i10 < size; i10++) {
                jArr[i10] = (long) readableArrayAsArray.getDouble(i10);
            }
            return jArr;
        }
    }

    /* JADX INFO: renamed from: q7.X$o */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class o extends AbstractC8792s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ExpectedType f32835a;

        public o(ExpectedType expectedType) {
            this.f32835a = expectedType;
        }

        @Override // expo.modules.kotlin.types.InterfaceC6298b
        /* JADX INFO: renamed from: c */
        public ExpectedType mo26963c() {
            return this.f32835a;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: e */
        public Object mo34121e(Object value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return (double[]) value;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: f */
        public Object mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws DynamicCastException {
            Intrinsics.checkNotNullParameter(value, "value");
            ReadableArray readableArrayAsArray = value.asArray();
            if (readableArrayAsArray == null) {
                throw new DynamicCastException(C8010F.m34599b(ReadableArray.class));
            }
            int size = readableArrayAsArray.size();
            double[] dArr = new double[size];
            for (int i10 = 0; i10 < size; i10++) {
                dArr[i10] = readableArrayAsArray.getDouble(i10);
            }
            return dArr;
        }
    }

    /* JADX INFO: renamed from: q7.X$p */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class p extends AbstractC8792s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ExpectedType f32836a;

        public p(ExpectedType expectedType) {
            this.f32836a = expectedType;
        }

        @Override // expo.modules.kotlin.types.InterfaceC6298b
        /* JADX INFO: renamed from: c */
        public ExpectedType mo26963c() {
            return this.f32836a;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: e */
        public Object mo34121e(Object value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return (float[]) value;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: f */
        public Object mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws DynamicCastException {
            Intrinsics.checkNotNullParameter(value, "value");
            ReadableArray readableArrayAsArray = value.asArray();
            if (readableArrayAsArray == null) {
                throw new DynamicCastException(C8010F.m34599b(ReadableArray.class));
            }
            int size = readableArrayAsArray.size();
            float[] fArr = new float[size];
            for (int i10 = 0; i10 < size; i10++) {
                fArr[i10] = (float) readableArrayAsArray.getDouble(i10);
            }
            return fArr;
        }
    }

    /* JADX INFO: renamed from: q7.X$q */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class q extends AbstractC8792s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ExpectedType f32837a;

        public q(ExpectedType expectedType) {
            this.f32837a = expectedType;
        }

        @Override // expo.modules.kotlin.types.InterfaceC6298b
        /* JADX INFO: renamed from: c */
        public ExpectedType mo26963c() {
            return this.f32837a;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: e */
        public Object mo34121e(Object value, C2676d c2676d, boolean z10) {
            Intrinsics.checkNotNullParameter(value, "value");
            return (boolean[]) value;
        }

        @Override // p523q7.AbstractC8792s
        /* JADX INFO: renamed from: f */
        public Object mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws DynamicCastException {
            Intrinsics.checkNotNullParameter(value, "value");
            ReadableArray readableArrayAsArray = value.asArray();
            if (readableArrayAsArray == null) {
                throw new DynamicCastException(C8010F.m34599b(ReadableArray.class));
            }
            int size = readableArrayAsArray.size();
            boolean[] zArr = new boolean[size];
            for (int i10 = 0; i10 < size; i10++) {
                zArr[i10] = readableArrayAsArray.getBoolean(i10);
            }
            return zArr;
        }
    }

    static {
        C8765X c8765x = new C8765X();
        f32817a = c8765x;
        f32818b = c8765x.m37537b();
        f32819c = c8765x.m37538c();
        f32820d = new LinkedHashMap();
    }

    private C8765X() {
    }

    /* JADX INFO: renamed from: b */
    private final Map m37537b() {
        a aVar = new a(new ExpectedType(EnumC6485a.f25041e));
        b bVar = new b(new ExpectedType(EnumC6485a.f25042f));
        c cVar = new c(new ExpectedType(EnumC6485a.f25040d));
        d dVar = new d(new ExpectedType(EnumC6485a.f25043i));
        e eVar = new e(new ExpectedType(EnumC6485a.f25044n));
        C9249a c9249a = new C9249a();
        return AbstractC7944L.m34339o(AbstractC7944L.m34336l(AbstractC8213r.m35247a(Integer.TYPE, aVar), AbstractC8213r.m35247a(Integer.class, aVar), AbstractC8213r.m35247a(Long.TYPE, bVar), AbstractC8213r.m35247a(Long.class, bVar), AbstractC8213r.m35247a(Double.TYPE, cVar), AbstractC8213r.m35247a(Double.class, cVar), AbstractC8213r.m35247a(Float.TYPE, dVar), AbstractC8213r.m35247a(Float.class, dVar), AbstractC8213r.m35247a(Boolean.TYPE, eVar), AbstractC8213r.m35247a(Boolean.class, eVar), AbstractC8213r.m35247a(String.class, new f(new ExpectedType(EnumC6485a.f25045o))), AbstractC8213r.m35247a(ReadableArray.class, new g(new ExpectedType(EnumC6485a.f25048r))), AbstractC8213r.m35247a(ReadableMap.class, new h(new ExpectedType(EnumC6485a.f25049s))), AbstractC8213r.m35247a(byte[].class, new C8783j()), AbstractC8213r.m35247a(JavaScriptValue.class, new i(new ExpectedType(EnumC6485a.f25047q))), AbstractC8213r.m35247a(JavaScriptObject.class, new j(new ExpectedType(EnumC6485a.f25046p))), AbstractC8213r.m35247a(JavaScriptArrayBuffer.class, new k(new ExpectedType(EnumC6485a.f25034F))), AbstractC8213r.m35247a(NativeArrayBuffer.class, new l(new ExpectedType(EnumC6485a.f25035G))), AbstractC8213r.m35247a(Serializable.class, c9249a), AbstractC8213r.m35247a(Worklet.class, new C9250b(c9249a)), AbstractC8213r.m35247a(C8629h.class, new C8747E()), AbstractC8213r.m35247a(C8627f.class, new C8745C()), AbstractC8213r.m35247a(C8628g.class, new C8746D()), AbstractC8213r.m35247a(C8635n.class, new C8773c0()), AbstractC8213r.m35247a(C8636o.class, new C8775d0()), AbstractC8213r.m35247a(C8633l.class, new C8769a0()), AbstractC8213r.m35247a(C8634m.class, new C8771b0()), AbstractC8213r.m35247a(C8624c.class, new C8799z()), AbstractC8213r.m35247a(C8625d.class, new C8743A()), AbstractC8213r.m35247a(C8622a.class, new C8781h()), AbstractC8213r.m35247a(C8623b.class, new C8782i()), AbstractC8213r.m35247a(InterfaceC8631j.class, new C8767Z()), AbstractC8213r.m35247a(URL.class, new C9144b()), AbstractC8213r.m35247a(Uri.class, new C9145c()), AbstractC8213r.m35247a(URI.class, new C9143a()), AbstractC8213r.m35247a(File.class, new C9055a()), AbstractC8213r.m35247a(C8135a.class, new C8791r()), AbstractC8213r.m35247a(Object.class, new C8774d()), AbstractC8213r.m35247a(Color.class, new C8786m()), AbstractC8213r.m35247a(Unit.class, new C8779f0()), AbstractC8213r.m35247a(InterfaceC0179b.class, new C8759Q())), AbstractC7944L.m34336l(AbstractC8213r.m35247a(Path.class, new C9056b()), AbstractC8213r.m35247a(LocalDate.class, new C8789p())));
    }

    /* JADX INFO: renamed from: c */
    private final Map m37538c() {
        ExpectedType.Companion companion = ExpectedType.INSTANCE;
        return AbstractC7944L.m34336l(AbstractC8213r.m35247a(int[].class, new m(companion.m26861e(EnumC6485a.f25041e))), AbstractC8213r.m35247a(long[].class, new n(companion.m26861e(EnumC6485a.f25042f))), AbstractC8213r.m35247a(double[].class, new o(companion.m26861e(EnumC6485a.f25040d))), AbstractC8213r.m35247a(float[].class, new p(companion.m26861e(EnumC6485a.f25043i))), AbstractC8213r.m35247a(boolean[].class, new q(companion.m26861e(EnumC6485a.f25044n))));
    }

    /* JADX INFO: renamed from: d */
    private final InterfaceC6298b m37539d(C8884d c8884d) {
        return (InterfaceC6298b) f32818b.get(c8884d.m38010c().mo38003b());
    }

    /* JADX INFO: renamed from: e */
    private final InterfaceC6298b m37540e(C8884d c8884d) {
        return (InterfaceC6298b) f32819c.get(c8884d.m38010c().mo38003b());
    }

    /* JADX INFO: renamed from: f */
    private final InterfaceC6298b m37541f(C8884d c8884d) {
        Class clsMo38003b = c8884d.m38010c().mo38003b();
        if (!Either.class.isAssignableFrom(clsMo38003b)) {
            return null;
        }
        if (EitherOfFour.class.isAssignableFrom(clsMo38003b)) {
            return new C8793t(this, c8884d);
        }
        return EitherOfThree.class.isAssignableFrom(clsMo38003b) ? new C8794u(this, c8884d) : new C8795v(this, c8884d);
    }

    @Override // p523q7.InterfaceC8764W
    /* JADX INFO: renamed from: a */
    public InterfaceC6298b mo37518a(C8884d typeDescriptor) throws C6038s {
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        InterfaceC6298b interfaceC6298bM37542g = m37542g(typeDescriptor);
        return typeDescriptor.m38010c().mo38002a() ? new C8756N(interfaceC6298bM37542g) : interfaceC6298bM37542g;
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC6298b m37542g(C8884d typeDescriptor) throws C6038s {
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        InterfaceC6298b interfaceC6298bM37539d = m37539d(typeDescriptor);
        if (interfaceC6298bM37539d != null) {
            return interfaceC6298bM37539d;
        }
        Class clsMo38003b = typeDescriptor.m38010c().mo38003b();
        if (clsMo38003b.isArray() || Object[].class.isAssignableFrom(clsMo38003b)) {
            if (!AbstractC8778f.m37633a(typeDescriptor)) {
                return new C8776e(this, typeDescriptor);
            }
            InterfaceC6298b interfaceC6298bM37540e = m37540e(typeDescriptor);
            if (interfaceC6298bM37540e != null) {
                return interfaceC6298bM37540e;
            }
            throw new C6038s(typeDescriptor);
        }
        if (List.class.isAssignableFrom(clsMo38003b)) {
            return new C8753K(this, typeDescriptor);
        }
        if (Map.class.isAssignableFrom(clsMo38003b)) {
            return new C8754L(this, typeDescriptor);
        }
        if (Pair.class.isAssignableFrom(clsMo38003b)) {
            return new C8758P(this, typeDescriptor);
        }
        if (Set.class.isAssignableFrom(clsMo38003b)) {
            return new C8763V(this, typeDescriptor);
        }
        if (clsMo38003b.isEnum()) {
            Intrinsics.m34620e(clsMo38003b, "null cannot be cast to non-null type java.lang.Class<out kotlin.Enum<*>>");
            return new C8798y(clsMo38003b);
        }
        Map map = f32820d;
        InterfaceC6298b interfaceC6298b = (InterfaceC6298b) map.get(clsMo38003b);
        if (interfaceC6298b != null) {
            return interfaceC6298b;
        }
        if (InterfaceC7910e.class.isAssignableFrom(clsMo38003b)) {
            C7912g c7912g = new C7912g(this, typeDescriptor);
            map.put(clsMo38003b, c7912g);
            return c7912g;
        }
        if (View.class.isAssignableFrom(clsMo38003b)) {
            return new C6324w(typeDescriptor);
        }
        if (SharedRef.class.isAssignableFrom(clsMo38003b)) {
            return new C8483h(typeDescriptor);
        }
        if (SharedObject.class.isAssignableFrom(clsMo38003b)) {
            return new C8481f(typeDescriptor);
        }
        if (JavaScriptFunction.class.isAssignableFrom(clsMo38003b)) {
            return new C8752J(typeDescriptor);
        }
        if (ValueOrUndefined.class.isAssignableFrom(clsMo38003b)) {
            return new C6300d(this, typeDescriptor);
        }
        InterfaceC6298b interfaceC6298bM37541f = m37541f(typeDescriptor);
        if (interfaceC6298bM37541f != null) {
            return interfaceC6298bM37541f;
        }
        throw new C6038s(typeDescriptor);
    }
}
