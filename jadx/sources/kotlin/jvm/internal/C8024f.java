package kotlin.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.InterfaceC8064d;
import kotlin.text.StringsKt;
import p462l8.AbstractC8213r;
import p462l8.C8199d;
import p597w8.AbstractC9303a;
import p597w8.C9304b;
import p610x8.InterfaceC9337a;
import p610x8.InterfaceC9338b;
import p610x8.InterfaceC9339c;
import p610x8.InterfaceC9340d;
import p610x8.InterfaceC9341e;
import p610x8.InterfaceC9342f;
import p610x8.InterfaceC9343g;
import p610x8.InterfaceC9344h;
import p610x8.InterfaceC9345i;
import p610x8.InterfaceC9346j;
import p610x8.InterfaceC9347k;
import p610x8.InterfaceC9348l;
import p610x8.InterfaceC9349m;
import p610x8.InterfaceC9350n;
import p610x8.InterfaceC9351o;
import p610x8.InterfaceC9352p;
import p610x8.InterfaceC9353q;
import p610x8.InterfaceC9354r;
import p610x8.InterfaceC9355s;
import p610x8.InterfaceC9356t;

/* JADX INFO: renamed from: kotlin.jvm.internal.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8024f implements InterfaceC8064d, InterfaceC8023e {

    /* JADX INFO: renamed from: b */
    public static final a f30749b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final Map f30750c;

    /* JADX INFO: renamed from: a */
    private final Class f30751a;

    /* JADX INFO: renamed from: kotlin.jvm.internal.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to clean up code after switch over string restore
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v1 int, still in use, count: 3, list:
  (r8v1 int) from 0x0017: SWITCH (r8v1 int)
 case -1811142716: goto B:118:0x0140
 case -1811142715: goto B:113:0x0133
 case -1811142714: goto B:108:0x0126
 case -1811142713: goto B:103:0x0119
 case -1811142712: goto B:98:0x010c
 case -1811142711: goto B:93:0x00ff
 case -1811142710: goto B:88:0x00f2
 case -1811142709: goto B:83:0x00e5
 case -1811142708: goto B:78:0x00d8
 case -1811142707: goto B:73:0x00cb
 default: goto B:5:0x001a A[RegionRef:SW:4] (LINE:24)
  (r8v1 int) from 0x001a: SWITCH (r8v1 int)
 case -1811142685: goto B:68:0x00be
 case -1811142684: goto B:63:0x00b1
 case -1811142683: goto B:58:0x00a4
 default: goto B:6:0x001d A[RegionRef:SW:5] (LINE:27)
  (r8v1 int) from 0x001d: SWITCH (r8v1 int)
 case 80123371: goto B:53:0x0097
 case 80123372: goto B:48:0x008a
 case 80123373: goto B:43:0x007d
 case 80123374: goto B:38:0x0070
 case 80123375: goto B:33:0x0063
 case 80123376: goto B:28:0x0056
 case 80123377: goto B:23:0x0049
 case 80123378: goto B:18:0x003c
 case 80123379: goto B:13:0x002f
 case 80123380: goto B:8:0x0022
 default: goto B:323:? A[RegionRef:SW:6] (LINE:30)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
        	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: a */
        private final String m34664a(String str) {
            switch (str) {
                case "kotlin.jvm.internal.DoubleCompanionObject":
                    return "kotlin.Double.Companion";
                case "java.lang.Integer":
                    return "kotlin.Int";
                case "java.lang.Cloneable":
                    return "kotlin.Cloneable";
                case "java.lang.annotation.Annotation":
                    return "kotlin.Annotation";
                case "java.lang.Comparable":
                    return "kotlin.Comparable";
                case "java.util.Map":
                    return "kotlin.collections.Map";
                case "java.util.Set":
                    return "kotlin.collections.Set";
                case "double":
                    return "kotlin.Double";
                case "kotlin.jvm.internal.ByteCompanionObject":
                    return "kotlin.Byte.Companion";
                case "java.lang.CharSequence":
                    return "kotlin.CharSequence";
                case "java.util.Collection":
                    return "kotlin.collections.Collection";
                case "java.lang.Float":
                    return "kotlin.Float";
                case "java.lang.Short":
                    return "kotlin.Short";
                case "kotlin.jvm.internal.CharCompanionObject":
                    return "kotlin.Char.Companion";
                case "kotlin.jvm.internal.LongCompanionObject":
                    return "kotlin.Long.Companion";
                case "java.util.Map$Entry":
                    return "kotlin.collections.Map.Entry";
                case "int":
                    return "kotlin.Int";
                case "byte":
                    return "kotlin.Byte";
                case "char":
                    return "kotlin.Char";
                case "long":
                    return "kotlin.Long";
                case "boolean":
                    return "kotlin.Boolean";
                case "java.util.List":
                    return "kotlin.collections.List";
                case "kotlin.jvm.internal.ShortCompanionObject":
                    return "kotlin.Short.Companion";
                case "float":
                    return "kotlin.Float";
                case "short":
                    return "kotlin.Short";
                case "java.lang.Character":
                    return "kotlin.Char";
                case "kotlin.jvm.internal.EnumCompanionObject":
                    return "kotlin.Enum.Companion";
                case "java.lang.Boolean":
                    return "kotlin.Boolean";
                case "java.lang.Byte":
                    return "kotlin.Byte";
                case "java.lang.Enum":
                    return "kotlin.Enum";
                case "java.lang.Long":
                    return "kotlin.Long";
                case "kotlin.jvm.internal.FloatCompanionObject":
                    return "kotlin.Float.Companion";
                case "java.util.Iterator":
                    return "kotlin.collections.Iterator";
                case "java.util.ListIterator":
                    return "kotlin.collections.ListIterator";
                case "kotlin.jvm.internal.StringCompanionObject":
                    return "kotlin.String.Companion";
                case "java.lang.Double":
                    return "kotlin.Double";
                case "java.lang.Number":
                    return "kotlin.Number";
                case "java.lang.Object":
                    return "kotlin.Any";
                case "java.lang.String":
                    return "kotlin.String";
                case "java.lang.Iterable":
                    return "kotlin.collections.Iterable";
                case "kotlin.jvm.internal.BooleanCompanionObject":
                    return "kotlin.Boolean.Companion";
                case "java.lang.Throwable":
                    return "kotlin.Throwable";
                case "kotlin.jvm.internal.IntCompanionObject":
                    return "kotlin.Int.Companion";
                default:
                    switch (str) {
                        case -1811142716:
                            if (str.equals("kotlin.jvm.functions.Function10")) {
                                return "kotlin.Function10";
                            }
                            return null;
                        case -1811142715:
                            if (str.equals("kotlin.jvm.functions.Function11")) {
                                return "kotlin.Function11";
                            }
                            return null;
                        case -1811142714:
                            if (str.equals("kotlin.jvm.functions.Function12")) {
                                return "kotlin.Function12";
                            }
                            return null;
                        case -1811142713:
                            if (str.equals("kotlin.jvm.functions.Function13")) {
                                return "kotlin.Function13";
                            }
                            return null;
                        case -1811142712:
                            if (str.equals("kotlin.jvm.functions.Function14")) {
                                return "kotlin.Function14";
                            }
                            return null;
                        case -1811142711:
                            if (str.equals("kotlin.jvm.functions.Function15")) {
                                return "kotlin.Function15";
                            }
                            return null;
                        case -1811142710:
                            if (str.equals("kotlin.jvm.functions.Function16")) {
                                return "kotlin.Function16";
                            }
                            return null;
                        case -1811142709:
                            if (str.equals("kotlin.jvm.functions.Function17")) {
                                return "kotlin.Function17";
                            }
                            return null;
                        case -1811142708:
                            if (str.equals("kotlin.jvm.functions.Function18")) {
                                return "kotlin.Function18";
                            }
                            return null;
                        case -1811142707:
                            if (str.equals("kotlin.jvm.functions.Function19")) {
                                return "kotlin.Function19";
                            }
                            return null;
                        default:
                            switch (str) {
                                case -1811142685:
                                    if (str.equals("kotlin.jvm.functions.Function20")) {
                                        return "kotlin.Function20";
                                    }
                                    return null;
                                case -1811142684:
                                    if (str.equals("kotlin.jvm.functions.Function21")) {
                                        return "kotlin.Function21";
                                    }
                                    return null;
                                case -1811142683:
                                    if (str.equals("kotlin.jvm.functions.Function22")) {
                                        return "kotlin.Function22";
                                    }
                                    return null;
                                default:
                                    switch (str) {
                                        case 80123371:
                                            if (str.equals("kotlin.jvm.functions.Function0")) {
                                                return "kotlin.Function0";
                                            }
                                            return null;
                                        case 80123372:
                                            if (str.equals("kotlin.jvm.functions.Function1")) {
                                                return "kotlin.Function1";
                                            }
                                            return null;
                                        case 80123373:
                                            if (str.equals("kotlin.jvm.functions.Function2")) {
                                                return "kotlin.Function2";
                                            }
                                            return null;
                                        case 80123374:
                                            if (str.equals("kotlin.jvm.functions.Function3")) {
                                                return "kotlin.Function3";
                                            }
                                            return null;
                                        case 80123375:
                                            if (str.equals("kotlin.jvm.functions.Function4")) {
                                                return "kotlin.Function4";
                                            }
                                            return null;
                                        case 80123376:
                                            if (str.equals("kotlin.jvm.functions.Function5")) {
                                                return "kotlin.Function5";
                                            }
                                            return null;
                                        case 80123377:
                                            if (str.equals("kotlin.jvm.functions.Function6")) {
                                                return "kotlin.Function6";
                                            }
                                            return null;
                                        case 80123378:
                                            if (str.equals("kotlin.jvm.functions.Function7")) {
                                                return "kotlin.Function7";
                                            }
                                            return null;
                                        case 80123379:
                                            if (str.equals("kotlin.jvm.functions.Function8")) {
                                                return "kotlin.Function8";
                                            }
                                            return null;
                                        case 80123380:
                                            if (str.equals("kotlin.jvm.functions.Function9")) {
                                                return "kotlin.Function9";
                                            }
                                            return null;
                                        default:
                                            return null;
                                    }
                            }
                    }
            }
        }

        /* JADX WARN: Failed to clean up code after switch over string restore
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v1 int, still in use, count: 3, list:
  (r9v1 int) from 0x0019: SWITCH (r9v1 int)
 case -1811142716: goto B:118:0x0142
 case -1811142715: goto B:113:0x0135
 case -1811142714: goto B:108:0x0128
 case -1811142713: goto B:103:0x011b
 case -1811142712: goto B:98:0x010e
 case -1811142711: goto B:93:0x0101
 case -1811142710: goto B:88:0x00f4
 case -1811142709: goto B:83:0x00e7
 case -1811142708: goto B:78:0x00da
 case -1811142707: goto B:73:0x00cd
 default: goto B:5:0x001c A[RegionRef:SW:4] (LINE:26)
  (r9v1 int) from 0x001c: SWITCH (r9v1 int)
 case -1811142685: goto B:68:0x00c0
 case -1811142684: goto B:63:0x00b3
 case -1811142683: goto B:58:0x00a6
 default: goto B:6:0x001f A[RegionRef:SW:5] (LINE:29)
  (r9v1 int) from 0x001f: SWITCH (r9v1 int)
 case 80123371: goto B:53:0x0099
 case 80123372: goto B:48:0x008c
 case 80123373: goto B:43:0x007f
 case 80123374: goto B:38:0x0072
 case 80123375: goto B:33:0x0065
 case 80123376: goto B:28:0x0058
 case 80123377: goto B:23:0x004b
 case 80123378: goto B:18:0x003e
 case 80123379: goto B:13:0x0031
 case 80123380: goto B:8:0x0024
 default: goto B:313:? A[RegionRef:SW:6] (LINE:32)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
        	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: e */
        private final String m34665e(String str) {
            switch (str) {
                case "kotlin.jvm.internal.DoubleCompanionObject":
                    return "Companion";
                case "java.lang.Integer":
                    return "Int";
                case "java.lang.Cloneable":
                    return "Cloneable";
                case "java.lang.annotation.Annotation":
                    return "Annotation";
                case "java.lang.Comparable":
                    return "Comparable";
                case "java.util.Map":
                    return "Map";
                case "java.util.Set":
                    return "Set";
                case "double":
                    return "Double";
                case "kotlin.jvm.internal.ByteCompanionObject":
                    return "Companion";
                case "java.lang.CharSequence":
                    return "CharSequence";
                case "java.util.Collection":
                    return "Collection";
                case "java.lang.Float":
                    return "Float";
                case "java.lang.Short":
                    return "Short";
                case "kotlin.jvm.internal.CharCompanionObject":
                    return "Companion";
                case "kotlin.jvm.internal.LongCompanionObject":
                    return "Companion";
                case "java.util.Map$Entry":
                    return "Entry";
                case "int":
                    return "Int";
                case "byte":
                    return "Byte";
                case "char":
                    return "Char";
                case "long":
                    return "Long";
                case "boolean":
                    return "Boolean";
                case "java.util.List":
                    return "List";
                case "kotlin.jvm.internal.ShortCompanionObject":
                    return "Companion";
                case "float":
                    return "Float";
                case "short":
                    return "Short";
                case "java.lang.Character":
                    return "Char";
                case "kotlin.jvm.internal.EnumCompanionObject":
                    return "Companion";
                case "java.lang.Boolean":
                    return "Boolean";
                case "java.lang.Byte":
                    return "Byte";
                case "java.lang.Enum":
                    return "Enum";
                case "java.lang.Long":
                    return "Long";
                case "kotlin.jvm.internal.FloatCompanionObject":
                    return "Companion";
                case "java.util.Iterator":
                    return "Iterator";
                case "java.util.ListIterator":
                    return "ListIterator";
                case "kotlin.jvm.internal.StringCompanionObject":
                    return "Companion";
                case "java.lang.Double":
                    return "Double";
                case "java.lang.Number":
                    return "Number";
                case "java.lang.Object":
                    return "Any";
                case "java.lang.String":
                    return "String";
                case "java.lang.Iterable":
                    return "Iterable";
                case "kotlin.jvm.internal.BooleanCompanionObject":
                    return "Companion";
                case "java.lang.Throwable":
                    return "Throwable";
                case "kotlin.jvm.internal.IntCompanionObject":
                    return "Companion";
                default:
                    switch (str) {
                        case -1811142716:
                            if (str.equals("kotlin.jvm.functions.Function10")) {
                                return "Function10";
                            }
                            return null;
                        case -1811142715:
                            if (str.equals("kotlin.jvm.functions.Function11")) {
                                return "Function11";
                            }
                            return null;
                        case -1811142714:
                            if (str.equals("kotlin.jvm.functions.Function12")) {
                                return "Function12";
                            }
                            return null;
                        case -1811142713:
                            if (str.equals("kotlin.jvm.functions.Function13")) {
                                return "Function13";
                            }
                            return null;
                        case -1811142712:
                            if (str.equals("kotlin.jvm.functions.Function14")) {
                                return "Function14";
                            }
                            return null;
                        case -1811142711:
                            if (str.equals("kotlin.jvm.functions.Function15")) {
                                return "Function15";
                            }
                            return null;
                        case -1811142710:
                            if (str.equals("kotlin.jvm.functions.Function16")) {
                                return "Function16";
                            }
                            return null;
                        case -1811142709:
                            if (str.equals("kotlin.jvm.functions.Function17")) {
                                return "Function17";
                            }
                            return null;
                        case -1811142708:
                            if (str.equals("kotlin.jvm.functions.Function18")) {
                                return "Function18";
                            }
                            return null;
                        case -1811142707:
                            if (str.equals("kotlin.jvm.functions.Function19")) {
                                return "Function19";
                            }
                            return null;
                        default:
                            switch (str) {
                                case -1811142685:
                                    if (str.equals("kotlin.jvm.functions.Function20")) {
                                        return "Function20";
                                    }
                                    return null;
                                case -1811142684:
                                    if (str.equals("kotlin.jvm.functions.Function21")) {
                                        return "Function21";
                                    }
                                    return null;
                                case -1811142683:
                                    if (str.equals("kotlin.jvm.functions.Function22")) {
                                        return "Function22";
                                    }
                                    return null;
                                default:
                                    switch (str) {
                                        case 80123371:
                                            if (str.equals("kotlin.jvm.functions.Function0")) {
                                                return "Function0";
                                            }
                                            return null;
                                        case 80123372:
                                            if (str.equals("kotlin.jvm.functions.Function1")) {
                                                return "Function1";
                                            }
                                            return null;
                                        case 80123373:
                                            if (str.equals("kotlin.jvm.functions.Function2")) {
                                                return "Function2";
                                            }
                                            return null;
                                        case 80123374:
                                            if (str.equals("kotlin.jvm.functions.Function3")) {
                                                return "Function3";
                                            }
                                            return null;
                                        case 80123375:
                                            if (str.equals("kotlin.jvm.functions.Function4")) {
                                                return "Function4";
                                            }
                                            return null;
                                        case 80123376:
                                            if (str.equals("kotlin.jvm.functions.Function5")) {
                                                return "Function5";
                                            }
                                            return null;
                                        case 80123377:
                                            if (str.equals("kotlin.jvm.functions.Function6")) {
                                                return "Function6";
                                            }
                                            return null;
                                        case 80123378:
                                            if (str.equals("kotlin.jvm.functions.Function7")) {
                                                return "Function7";
                                            }
                                            return null;
                                        case 80123379:
                                            if (str.equals("kotlin.jvm.functions.Function8")) {
                                                return "Function8";
                                            }
                                            return null;
                                        case 80123380:
                                            if (str.equals("kotlin.jvm.functions.Function9")) {
                                                return "Function9";
                                            }
                                            return null;
                                        default:
                                            return null;
                                    }
                            }
                    }
            }
        }

        /* JADX INFO: renamed from: b */
        public final String m34666b(Class jClass) {
            Intrinsics.checkNotNullParameter(jClass, "jClass");
            String str = null;
            if (jClass.isAnonymousClass() || jClass.isLocalClass()) {
                return null;
            }
            if (!jClass.isArray()) {
                String name = jClass.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                String strM34664a = m34664a(name);
                return strM34664a == null ? jClass.getCanonicalName() : strM34664a;
            }
            Class<?> componentType = jClass.getComponentType();
            if (componentType.isPrimitive()) {
                String name2 = componentType.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                String strM34664a2 = m34664a(name2);
                if (strM34664a2 != null) {
                    str = strM34664a2 + "Array";
                }
            }
            return str == null ? "kotlin.Array" : str;
        }

        /* JADX INFO: renamed from: c */
        public final String m34667c(Class jClass) {
            Intrinsics.checkNotNullParameter(jClass, "jClass");
            String str = null;
            if (jClass.isAnonymousClass()) {
                return null;
            }
            if (!jClass.isLocalClass()) {
                if (!jClass.isArray()) {
                    String name = jClass.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    String strM34665e = m34665e(name);
                    return strM34665e == null ? jClass.getSimpleName() : strM34665e;
                }
                Class<?> componentType = jClass.getComponentType();
                if (componentType.isPrimitive()) {
                    String name2 = componentType.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    String strM34665e2 = m34665e(name2);
                    if (strM34665e2 != null) {
                        str = strM34665e2 + "Array";
                    }
                }
                return str == null ? "Array" : str;
            }
            String simpleName = jClass.getSimpleName();
            Method enclosingMethod = jClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                Intrinsics.m34619d(simpleName);
                String strR0 = StringsKt.m34867R0(simpleName, enclosingMethod.getName() + '$', null, 2, null);
                if (strR0 != null) {
                    return strR0;
                }
            }
            Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                Intrinsics.m34619d(simpleName);
                return StringsKt.m34865Q0(simpleName, '$', null, 2, null);
            }
            Intrinsics.m34619d(simpleName);
            return StringsKt.m34867R0(simpleName, enclosingConstructor.getName() + '$', null, 2, null);
        }

        /* JADX INFO: renamed from: d */
        public final boolean m34668d(Object obj, Class jClass) {
            Intrinsics.checkNotNullParameter(jClass, "jClass");
            Map map = C8024f.f30750c;
            Intrinsics.m34620e(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
            Integer num = (Integer) map.get(jClass);
            if (num != null) {
                return C8015K.m34648m(obj, num.intValue());
            }
            if (jClass.isPrimitive()) {
                jClass = AbstractC9303a.m39843c(AbstractC9303a.m39845e(jClass));
            }
            return jClass.isInstance(obj);
        }

        private a() {
        }
    }

    static {
        List listP = CollectionsKt.m34530p(Function0.class, Function1.class, Function2.class, InterfaceC9350n.class, InterfaceC9351o.class, InterfaceC9352p.class, InterfaceC9353q.class, InterfaceC9354r.class, InterfaceC9355s.class, InterfaceC9356t.class, InterfaceC9337a.class, InterfaceC9338b.class, InterfaceC9339c.class, InterfaceC9340d.class, InterfaceC9341e.class, InterfaceC9342f.class, InterfaceC9343g.class, InterfaceC9344h.class, InterfaceC9345i.class, InterfaceC9346j.class, InterfaceC9347k.class, InterfaceC9348l.class, InterfaceC9349m.class);
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listP, 10));
        int i10 = 0;
        for (Object obj : listP) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.m34537w();
            }
            arrayList.add(AbstractC8213r.m35247a((Class) obj, Integer.valueOf(i10)));
            i10 = i11;
        }
        f30750c = AbstractC7944L.m34342r(arrayList);
    }

    public C8024f(Class jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.f30751a = jClass;
    }

    /* JADX INFO: renamed from: k */
    private final Void m34663k() {
        throw new C9304b();
    }

    @Override // kotlin.jvm.internal.InterfaceC8023e
    /* JADX INFO: renamed from: b */
    public Class mo2717b() {
        return this.f30751a;
    }

    @Override // kotlin.reflect.InterfaceC8064d
    /* JADX INFO: renamed from: c */
    public String mo2719c() {
        return f30749b.m34666b(mo2717b());
    }

    public boolean equals(Object obj) {
        return (obj instanceof C8024f) && Intrinsics.m34617b(AbstractC9303a.m39843c(this), AbstractC9303a.m39843c((InterfaceC8064d) obj));
    }

    @Override // kotlin.reflect.InterfaceC8064d
    /* JADX INFO: renamed from: f */
    public Collection mo2721f() {
        m34663k();
        throw new C8199d();
    }

    @Override // kotlin.reflect.InterfaceC8062b
    public List getAnnotations() {
        m34663k();
        throw new C8199d();
    }

    public int hashCode() {
        return AbstractC9303a.m39843c(this).hashCode();
    }

    @Override // kotlin.reflect.InterfaceC8064d
    /* JADX INFO: renamed from: l */
    public String mo2722l() {
        return f30749b.m34667c(mo2717b());
    }

    @Override // kotlin.reflect.InterfaceC8064d
    /* JADX INFO: renamed from: m */
    public boolean mo2723m() {
        m34663k();
        throw new C8199d();
    }

    @Override // kotlin.reflect.InterfaceC8064d
    /* JADX INFO: renamed from: r */
    public boolean mo2724r(Object obj) {
        return f30749b.m34668d(obj, mo2717b());
    }

    public String toString() {
        return mo2717b().toString() + " (Kotlin reflection is not available)";
    }
}
