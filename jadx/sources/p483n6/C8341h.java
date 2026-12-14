package p483n6;

import android.content.ContentResolver;
import android.content.Context;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.provider.Settings;
import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8034p;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import kotlin.reflect.InterfaceC8075o;
import kotlin.reflect.KTypeProjection;
import p268W3.AbstractC2751a;
import p345c7.C4078a;
import p345c7.EnumC4082e;
import p370e7.C6186r;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.AbstractC6748f;
import p409h8.AbstractC6749g;
import p409h8.AbstractC6765w;
import p409h8.C6753k;
import p409h8.InterfaceC6758p;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p523q7.AbstractC8761T;
import p523q7.C8760S;
import p523q7.C8762U;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8749G;
import p523q7.InterfaceC8764W;
import p524q8.AbstractC8800a;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: n6.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 /2\u00020\u0001:\u000201B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JC\u0010\u001d\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00162\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0016H\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010*R\u0016\u0010.\u001a\u0004\u0018\u00010\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00062"}, m34231d2 = {"Ln6/h;", "Lh7/c;", "<init>", "()V", "", "v", "()Z", "", "B", "Ln6/h$b;", "feedback", "Landroid/os/Vibrator;", "x", "(Ln6/h$b;)Landroid/os/Vibrator;", "C", "()Ln6/h$b;", "device", "Landroid/os/VibrationEffect;", "effect", "touch", "w", "(Landroid/os/Vibrator;Landroid/os/VibrationEffect;Z)V", "", "", "primitives", "", "scales", "", "delaysMs", "t", "(Landroid/os/Vibrator;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Landroid/os/VibrationEffect;", AppMeasurementSdk.ConditionalUserProperty.NAME, "A", "(Ljava/lang/String;)Ljava/lang/Integer;", "z", "(Ljava/lang/String;)I", "Lh7/e;", "e", "()Lh7/e;", "d", "Landroid/os/Vibrator;", "cachedVibrator", "Ljava/lang/Boolean;", "cachedHasVibrator", "u", "()Landroid/os/Vibrator;", "vibrator", "f", "b", "a", "haptic-player_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C8341h extends AbstractC6740c {

    /* JADX INFO: renamed from: f */
    private static final a f31578f = new a(null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Vibrator cachedVibrator;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Boolean cachedHasVibrator;

    /* JADX INFO: renamed from: n6.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: n6.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum b {
        ON,
        OFF,
        UNKNOWN;


        /* JADX INFO: renamed from: e */
        private static final /* synthetic */ EnumEntries f31585e = AbstractC8800a.m37687a(m35906a());
    }

    /* JADX INFO: renamed from: n6.h$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final c f31586a = new c();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34610m(List.class, KTypeProjection.INSTANCE.m34730d(C8010F.m34609l(String.class)));
        }
    }

    /* JADX INFO: renamed from: n6.h$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final d f31587a = new d();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34610m(List.class, KTypeProjection.INSTANCE.m34730d(C8010F.m34609l(Double.TYPE)));
        }
    }

    /* JADX INFO: renamed from: n6.h$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final e f31588a = new e();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34610m(List.class, KTypeProjection.INSTANCE.m34730d(C8010F.m34609l(Integer.TYPE)));
        }
    }

    /* JADX INFO: renamed from: n6.h$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final f f31589a = new f();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: n6.h$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g implements Function1 {
        public g() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Object obj3 = objArr[2];
            String str = (String) objArr[3];
            List list = (List) obj3;
            List list2 = (List) obj2;
            List list3 = (List) obj;
            Vibrator vibratorM35904y = C8341h.m35904y(C8341h.this, null, 1, null);
            if (vibratorM35904y == null) {
                C8341h.this.m35890B();
            } else {
                VibrationEffect vibrationEffectM35899t = Build.VERSION.SDK_INT >= 30 ? C8341h.this.m35899t(vibratorM35904y, list3, list2, list) : null;
                C8341h c8341h = C8341h.this;
                if (vibrationEffectM35899t == null) {
                    vibrationEffectM35899t = VibrationEffect.createPredefined(c8341h.m35905z(str));
                    Intrinsics.checkNotNullExpressionValue(vibrationEffectM35899t, "createPredefined(...)");
                }
                c8341h.m35902w(vibratorM35904y, vibrationEffectM35899t, true);
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: n6.h$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final h f31591a = new h();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34610m(List.class, KTypeProjection.INSTANCE.m34730d(C8010F.m34609l(Integer.TYPE)));
        }
    }

    /* JADX INFO: renamed from: n6.h$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final i f31592a = new i();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34610m(List.class, KTypeProjection.INSTANCE.m34730d(C8010F.m34609l(Integer.TYPE)));
        }
    }

    /* JADX INFO: renamed from: n6.h$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class j implements Function1 {
        public j() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            List list = (List) objArr[1];
            List list2 = (List) obj;
            b bVarM35891C = C8341h.this.m35891C();
            Vibrator vibratorM35903x = C8341h.this.m35903x(bVarM35891C);
            if (vibratorM35903x == null) {
                C8341h.this.m35890B();
            } else if (list2.isEmpty() || list2.size() != list.size()) {
                vibratorM35903x.cancel();
            } else {
                C8341h c8341h = C8341h.this;
                ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(AbstractC8056f.m34708c(((Number) it.next()).intValue(), 0)));
                }
                long[] jArrU0 = CollectionsKt.m34264U0(arrayList);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Integer.valueOf(AbstractC8056f.m34716k(((Number) it2.next()).intValue(), 0, JfifUtil.MARKER_FIRST_BYTE)));
                }
                VibrationEffect vibrationEffectCreateWaveform = VibrationEffect.createWaveform(jArrU0, CollectionsKt.m34261S0(arrayList2), -1);
                Intrinsics.checkNotNullExpressionValue(vibrationEffectCreateWaveform, "createWaveform(...)");
                c8341h.m35902w(vibratorM35903x, vibrationEffectCreateWaveform, bVarM35891C == b.UNKNOWN);
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: n6.h$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class k implements Function1 {
        public k() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(C8341h.this.m35901v());
        }
    }

    /* JADX INFO: renamed from: n6.h$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class l implements Function1 {
        public l() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C8341h.this.m35890B();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: n6.h$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class m implements Function0 {
        public m() {
        }

        /* JADX INFO: renamed from: a */
        public final void m35917a() {
            C8341h.this.m35890B();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m35917a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: n6.h$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class n implements Function0 {
        public n() {
        }

        /* JADX INFO: renamed from: a */
        public final void m35918a() {
            C8341h.this.m35890B();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m35918a();
            return Unit.f30640a;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: A */
    private final Integer m35889A(String name) {
        switch (name.hashCode()) {
            case 3559427:
                return (name.equals("thud") && Build.VERSION.SDK_INT >= 31) ? 2 : null;
            case 3559837:
                if (name.equals("tick")) {
                    return 7;
                }
                return null;
            case 94750088:
                if (name.equals("click")) {
                    return 1;
                }
                return null;
            case 356491025:
                return (name.equals("lowTick") && Build.VERSION.SDK_INT >= 31) ? 8 : null;
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public final void m35890B() {
        Vibrator vibratorM35900u = m35900u();
        if (vibratorM35900u != null) {
            vibratorM35900u.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final b m35891C() {
        ContentResolver contentResolver;
        Context contextM10378z = mo29572a().m10378z();
        if (contextM10378z == null || (contentResolver = contextM10378z.getContentResolver()) == null) {
            return b.OFF;
        }
        if (Settings.System.getInt(contentResolver, "haptic_feedback_enabled", 1) == 0) {
            return b.OFF;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                if (Settings.System.getInt(contentResolver, "haptic_feedback_intensity", -1) == 0) {
                    return b.OFF;
                }
            } catch (SecurityException unused) {
                return b.UNKNOWN;
            }
        }
        return b.ON;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public final VibrationEffect m35899t(Vibrator device, List primitives, List scales, List delaysMs) {
        if (primitives.isEmpty() || primitives.size() != scales.size() || primitives.size() != delaysMs.size()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(primitives, 10));
        Iterator it = primitives.iterator();
        while (it.hasNext()) {
            Integer numM35889A = m35889A((String) it.next());
            if (numM35889A == null) {
                return null;
            }
            arrayList.add(numM35889A);
        }
        int[] iArrS0 = CollectionsKt.m34261S0(arrayList);
        if (!device.areAllPrimitivesSupported(Arrays.copyOf(iArrS0, iArrS0.length))) {
            return null;
        }
        VibrationEffect.Composition compositionStartComposition = VibrationEffect.startComposition();
        Intrinsics.checkNotNullExpressionValue(compositionStartComposition, "startComposition(...)");
        int length = iArrS0.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            compositionStartComposition.addPrimitive(iArrS0[i10], AbstractC8056f.m34715j((float) ((Number) scales.get(i11)).doubleValue(), 0.0f, 1.0f), AbstractC8056f.m34708c(((Number) delaysMs.get(i11)).intValue(), 0));
            i10++;
            i11++;
        }
        return compositionStartComposition.compose();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX INFO: renamed from: u */
    private final Vibrator m35900u() {
        Vibrator defaultVibrator;
        Vibrator vibrator = this.cachedVibrator;
        if (vibrator != null) {
            return vibrator;
        }
        Context contextM10378z = mo29572a().m10378z();
        if (contextM10378z == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            Object systemService = contextM10378z.getSystemService("vibrator_manager");
            VibratorManager vibratorManagerM10681a = AbstractC8340g.m35888a(systemService) ? AbstractC2751a.m10681a(systemService) : null;
            if (vibratorManagerM10681a != null) {
                defaultVibrator = vibratorManagerM10681a.getDefaultVibrator();
            } else {
                defaultVibrator = null;
            }
        } else {
            Object systemService2 = contextM10378z.getSystemService("vibrator");
            if (systemService2 instanceof Vibrator) {
                defaultVibrator = (Vibrator) systemService2;
            } else {
                defaultVibrator = null;
            }
        }
        if (defaultVibrator == null) {
            return null;
        }
        this.cachedVibrator = defaultVibrator;
        return defaultVibrator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public final boolean m35901v() {
        Boolean bool = this.cachedHasVibrator;
        if (bool != null) {
            return bool.booleanValue();
        }
        Vibrator vibratorM35900u = m35900u();
        if (vibratorM35900u == null) {
            return false;
        }
        boolean zHasVibrator = vibratorM35900u.hasVibrator();
        this.cachedHasVibrator = Boolean.valueOf(zHasVibrator);
        return zHasVibrator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public final void m35902w(Vibrator device, VibrationEffect effect, boolean touch) {
        device.cancel();
        if (Build.VERSION.SDK_INT >= 33) {
            device.vibrate(effect, VibrationAttributes.createForUsage(touch ? 18 : 19));
        } else {
            device.vibrate(effect, new AudioAttributes.Builder().setUsage(touch ? 13 : 1).build());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final Vibrator m35903x(b feedback) {
        Vibrator vibratorM35900u = m35900u();
        if (vibratorM35900u == null || !m35901v() || feedback == b.OFF) {
            return null;
        }
        return vibratorM35900u;
    }

    /* JADX INFO: renamed from: y */
    static /* synthetic */ Vibrator m35904y(C8341h c8341h, b bVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bVar = c8341h.m35891C();
        }
        return c8341h.m35903x(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final int m35905z(String name) {
        int iHashCode = name.hashCode();
        if (iHashCode == -1643834313) {
            return !name.equals("doubleClick") ? 0 : 1;
        }
        if (iHashCode != 3559837) {
            return (iHashCode == 1302612225 && name.equals("heavyClick")) ? 5 : 0;
        }
        return name.equals("tick") ? 2 : 0;
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Object objM35233b;
        C8770b c8770b;
        Object objM35233b2;
        C8770b c8770b2;
        C6741d c6741d;
        Object objM35233b3;
        C8770b c8770b3;
        Object objM35233b4;
        Object objM35233b5;
        C8770b c8770b4;
        Object objM35233b6;
        C6753k c6753kM29590a;
        C6753k c6753kM29590a2;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d2 = new C6741d(this);
            c6741d2.m29562r("HapticPlayer");
            C8770b[] c8770bArr = new C8770b[0];
            C8762U c8762u = C8762U.f32813a;
            C8760S c8760s = (C8760S) c8762u.m37531a().get(Object.class);
            if (c8760s == null) {
                InterfaceC8749G interfaceC8749GM37529a = AbstractC8761T.m37529a(Object.class);
                if (interfaceC8749GM37529a == null) {
                    interfaceC8749GM37529a = AbstractC8761T.m37530b(Object.class, null);
                }
                C8760S c8760s2 = new C8760S(interfaceC8749GM37529a);
                c8762u.m37531a().put(Object.class, c8760s2);
                c8760s = c8760s2;
            }
            c6741d2.m29955p().put("isSupported", new C6186r("isSupported", c8770bArr, c8760s, new k()));
            InterfaceC8764W interfaceC8764WM29952m = c6741d2.m29952m();
            C8770b c8770b5 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(List.class), Boolean.FALSE));
            if (c8770b5 != null) {
                c8770b = c8770b5;
            } else {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    Intrinsics.m34625j(6, "P0");
                    InterfaceC6758p interfaceC6758pM29616a = AbstractC6765w.m29616a();
                    AbstractC8034p.m34674a("io.github.lukmccall.pika.typeDescriptorOf");
                    objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(interfaceC6758pM29616a), c.f31586a));
                } catch (Throwable th) {
                    C8208m.a aVar2 = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                }
                if (C8208m.m35237f(objM35233b)) {
                    objM35233b = null;
                }
                C8884d c8884dM38013c = (C8884d) objM35233b;
                if (c8884dM38013c == null) {
                    c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34610m(List.class, KTypeProjection.INSTANCE.m34730d(C8010F.m34609l(String.class))));
                }
                c8770b = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
            }
            C8770b c8770b6 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(List.class), Boolean.FALSE));
            if (c8770b6 != null) {
                c8770b2 = c8770b6;
            } else {
                try {
                    C8208m.a aVar3 = C8208m.f31136b;
                    Intrinsics.m34625j(6, "P1");
                    InterfaceC6758p interfaceC6758pM29616a2 = AbstractC6765w.m29616a();
                    AbstractC8034p.m34674a("io.github.lukmccall.pika.typeDescriptorOf");
                    objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(interfaceC6758pM29616a2), d.f31587a));
                } catch (Throwable th2) {
                    C8208m.a aVar4 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                }
                if (C8208m.m35237f(objM35233b2)) {
                    objM35233b2 = null;
                }
                C8884d c8884dM38013c2 = (C8884d) objM35233b2;
                if (c8884dM38013c2 == null) {
                    c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34610m(List.class, KTypeProjection.INSTANCE.m34730d(C8010F.m34609l(Double.TYPE))));
                }
                c8770b2 = new C8770b(c8884dM38013c2, interfaceC8764WM29952m);
            }
            C8770b c8770b7 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(List.class), Boolean.FALSE));
            Class cls = Integer.TYPE;
            if (c8770b7 != null) {
                c6741d = c6741d2;
                c8770b3 = c8770b7;
            } else {
                try {
                    C8208m.a aVar5 = C8208m.f31136b;
                    Intrinsics.m34625j(6, "P2");
                    InterfaceC6758p interfaceC6758pM29616a3 = AbstractC6765w.m29616a();
                    AbstractC8034p.m34674a("io.github.lukmccall.pika.typeDescriptorOf");
                    c6741d = c6741d2;
                    try {
                        objM35233b3 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(interfaceC6758pM29616a3), e.f31588a));
                    } catch (Throwable th3) {
                        th = th3;
                        C8208m.a aVar6 = C8208m.f31136b;
                        objM35233b3 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                    c6741d = c6741d2;
                }
                if (C8208m.m35237f(objM35233b3)) {
                    objM35233b3 = null;
                }
                C8884d c8884dM38013c3 = (C8884d) objM35233b3;
                if (c8884dM38013c3 == null) {
                    c8884dM38013c3 = AbstractC8887g.m38013c(C8010F.m34610m(List.class, KTypeProjection.INSTANCE.m34730d(C8010F.m34609l(cls))));
                }
                c8770b3 = new C8770b(c8884dM38013c3, interfaceC8764WM29952m);
            }
            C8770b c8770b8 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b8 == null) {
                try {
                    C8208m.a aVar7 = C8208m.f31136b;
                    Intrinsics.m34625j(6, "P3");
                    InterfaceC6758p interfaceC6758pM29616a4 = AbstractC6765w.m29616a();
                    AbstractC8034p.m34674a("io.github.lukmccall.pika.typeDescriptorOf");
                    objM35233b4 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(interfaceC6758pM29616a4), f.f31589a));
                } catch (Throwable th5) {
                    C8208m.a aVar8 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(AbstractC8209n.m35241a(th5));
                }
                if (C8208m.m35237f(objM35233b4)) {
                    objM35233b4 = null;
                }
                C8884d c8884dM38013c4 = (C8884d) objM35233b4;
                if (c8884dM38013c4 == null) {
                    c8884dM38013c4 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b8 = new C8770b(c8884dM38013c4, interfaceC8764WM29952m);
            }
            C8770b[] c8770bArr2 = {c8770b, c8770b2, c8770b3, c8770b8};
            C8762U c8762u2 = C8762U.f32813a;
            C8760S c8760s3 = (C8760S) c8762u2.m37531a().get(Unit.class);
            if (c8760s3 == null) {
                InterfaceC8749G interfaceC8749GM37529a2 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a2 == null) {
                    Intrinsics.m34625j(6, "R");
                    boolean zM29591a = AbstractC6749g.m29591a();
                    AbstractC8034p.m34674a("io.github.lukmccall.pika.isIntrospectable");
                    if (zM29591a) {
                        Intrinsics.m34625j(6, "R");
                        c6753kM29590a2 = AbstractC6748f.m29590a();
                        AbstractC8034p.m34674a("io.github.lukmccall.pika.introspectionOf");
                    } else {
                        c6753kM29590a2 = null;
                    }
                    interfaceC8749GM37529a2 = AbstractC8761T.m37530b(Unit.class, c6753kM29590a2);
                }
                C8760S c8760s4 = new C8760S(interfaceC8749GM37529a2);
                c8762u2.m37531a().put(Unit.class, c8760s4);
                c8760s3 = c8760s4;
            }
            c6741d.m29955p().put("playTap", new C6186r("playTap", c8770bArr2, c8760s3, new g()));
            InterfaceC8764W interfaceC8764WM29952m2 = c6741d.m29952m();
            C8770b c8770b9 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(List.class), Boolean.FALSE));
            if (c8770b9 != null) {
                c8770b4 = c8770b9;
            } else {
                try {
                    C8208m.a aVar9 = C8208m.f31136b;
                    Intrinsics.m34625j(6, "P0");
                    InterfaceC6758p interfaceC6758pM29616a5 = AbstractC6765w.m29616a();
                    AbstractC8034p.m34674a("io.github.lukmccall.pika.typeDescriptorOf");
                    objM35233b5 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(interfaceC6758pM29616a5), h.f31591a));
                } catch (Throwable th6) {
                    C8208m.a aVar10 = C8208m.f31136b;
                    objM35233b5 = C8208m.m35233b(AbstractC8209n.m35241a(th6));
                }
                if (C8208m.m35237f(objM35233b5)) {
                    objM35233b5 = null;
                }
                C8884d c8884dM38013c5 = (C8884d) objM35233b5;
                if (c8884dM38013c5 == null) {
                    c8884dM38013c5 = AbstractC8887g.m38013c(C8010F.m34610m(List.class, KTypeProjection.INSTANCE.m34730d(C8010F.m34609l(cls))));
                }
                c8770b4 = new C8770b(c8884dM38013c5, interfaceC8764WM29952m2);
            }
            C8770b c8770b10 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(List.class), Boolean.FALSE));
            if (c8770b10 == null) {
                try {
                    C8208m.a aVar11 = C8208m.f31136b;
                    Intrinsics.m34625j(6, "P1");
                    InterfaceC6758p interfaceC6758pM29616a6 = AbstractC6765w.m29616a();
                    AbstractC8034p.m34674a("io.github.lukmccall.pika.typeDescriptorOf");
                    objM35233b6 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(interfaceC6758pM29616a6), i.f31592a));
                } catch (Throwable th7) {
                    C8208m.a aVar12 = C8208m.f31136b;
                    objM35233b6 = C8208m.m35233b(AbstractC8209n.m35241a(th7));
                }
                if (C8208m.m35237f(objM35233b6)) {
                    objM35233b6 = null;
                }
                C8884d c8884dM38013c6 = (C8884d) objM35233b6;
                if (c8884dM38013c6 == null) {
                    c8884dM38013c6 = AbstractC8887g.m38013c(C8010F.m34610m(List.class, KTypeProjection.INSTANCE.m34730d(C8010F.m34609l(cls))));
                }
                c8770b10 = new C8770b(c8884dM38013c6, interfaceC8764WM29952m2);
            }
            C8770b[] c8770bArr3 = {c8770b4, c8770b10};
            C8762U c8762u3 = C8762U.f32813a;
            C8760S c8760s5 = (C8760S) c8762u3.m37531a().get(Unit.class);
            if (c8760s5 == null) {
                InterfaceC8749G interfaceC8749GM37529a3 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a3 == null) {
                    Intrinsics.m34625j(6, "R");
                    boolean zM29591a2 = AbstractC6749g.m29591a();
                    AbstractC8034p.m34674a("io.github.lukmccall.pika.isIntrospectable");
                    if (zM29591a2) {
                        Intrinsics.m34625j(6, "R");
                        c6753kM29590a = AbstractC6748f.m29590a();
                        AbstractC8034p.m34674a("io.github.lukmccall.pika.introspectionOf");
                    } else {
                        c6753kM29590a = null;
                    }
                    interfaceC8749GM37529a3 = AbstractC8761T.m37530b(Unit.class, c6753kM29590a);
                }
                C8760S c8760s6 = new C8760S(interfaceC8749GM37529a3);
                c8762u3.m37531a().put(Unit.class, c8760s6);
                c8760s5 = c8760s6;
            }
            c6741d.m29955p().put("playWaveform", new C6186r("playWaveform", c8770bArr3, c8760s5, new j()));
            C8770b[] c8770bArr4 = new C8770b[0];
            C8760S c8760s7 = (C8760S) c8762u3.m37531a().get(Object.class);
            if (c8760s7 == null) {
                InterfaceC8749G interfaceC8749GM37529a4 = AbstractC8761T.m37529a(Object.class);
                if (interfaceC8749GM37529a4 == null) {
                    interfaceC8749GM37529a4 = AbstractC8761T.m37530b(Object.class, null);
                }
                C8760S c8760s8 = new C8760S(interfaceC8749GM37529a4);
                c8762u3.m37531a().put(Object.class, c8760s8);
                c8760s7 = c8760s8;
            }
            c6741d.m29955p().put("stop", new C6186r("stop", c8770bArr4, c8760s7, new l()));
            Map mapM29566v = c6741d.m29566v();
            EnumC4082e enumC4082e = EnumC4082e.ACTIVITY_ENTERS_BACKGROUND;
            mapM29566v.put(enumC4082e, new C4078a(enumC4082e, new m()));
            Map mapM29566v2 = c6741d.m29566v();
            EnumC4082e enumC4082e2 = EnumC4082e.MODULE_DESTROY;
            mapM29566v2.put(enumC4082e2, new C4078a(enumC4082e2, new n()));
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th8) {
            AbstractC9476a.m40300d();
            throw th8;
        }
    }
}
