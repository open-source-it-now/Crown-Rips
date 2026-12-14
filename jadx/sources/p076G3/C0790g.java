package p076G3;

import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.uimanager.InterfaceC4830W;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p064F3.C0609h;
import p064F3.C0614m;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p593w4.C9295a;

/* JADX INFO: renamed from: G3.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0790g implements InterfaceC0784a {

    /* JADX INFO: renamed from: g */
    public static final a f2587g = new a(null);

    /* JADX INFO: renamed from: a */
    private final int f2588a;

    /* JADX INFO: renamed from: b */
    private final int[] f2589b;

    /* JADX INFO: renamed from: c */
    private final Object[] f2590c;

    /* JADX INFO: renamed from: d */
    private final int f2591d;

    /* JADX INFO: renamed from: e */
    private final int f2592e;

    /* JADX INFO: renamed from: f */
    private final int f2593f;

    /* JADX INFO: renamed from: G3.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final String m3137b(int i10) {
            if (i10 == 2) {
                return "CREATE";
            }
            if (i10 == 4) {
                return "DELETE";
            }
            if (i10 == 8) {
                return "INSERT";
            }
            if (i10 == 16) {
                return "REMOVE";
            }
            if (i10 == 32) {
                return "UPDATE_PROPS";
            }
            if (i10 == 64) {
                return "UPDATE_STATE";
            }
            if (i10 == 128) {
                return "UPDATE_LAYOUT";
            }
            if (i10 == 256) {
                return "UPDATE_EVENT_EMITTER";
            }
            if (i10 != 512) {
                return i10 != 1024 ? "UNKNOWN" : "UPDATE_OVERFLOW_INSET";
            }
            return "UPDATE_PADDING";
        }

        private a() {
        }
    }

    public C0790g(int i10, int[] intBuffer, Object[] objBuffer, int i11) {
        Intrinsics.checkNotNullParameter(intBuffer, "intBuffer");
        Intrinsics.checkNotNullParameter(objBuffer, "objBuffer");
        this.f2588a = i10;
        this.f2589b = intBuffer;
        this.f2590c = objBuffer;
        this.f2591d = i11;
        this.f2592e = intBuffer.length;
        this.f2593f = objBuffer.length;
    }

    /* JADX INFO: renamed from: b */
    private final void m3134b(String str) {
        C9295a.m39818b(0L, "IntBufferBatchMountItem::" + str);
        int i10 = this.f2591d;
        if (i10 > 0) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_START, null, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m3135c() {
        int i10 = this.f2591d;
        if (i10 > 0) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_END, null, i10);
        }
        C9295a.m39822f(0L);
    }

    @Override // p076G3.InterfaceC0784a
    /* JADX INFO: renamed from: a */
    public boolean mo3130a() {
        return this.f2592e == 0;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public void execute(C0609h mountingManager) {
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(mountingManager, "mountingManager");
        C0614m c0614mM2431e = mountingManager.m2431e(this.f2588a);
        if (c0614mM2431e == null) {
            AbstractC1026a.m3961l("IntBufferBatchMountItem", "Skipping batch of MountItems; no SurfaceMountingManager found for [%d].", Integer.valueOf(this.f2588a));
            return;
        }
        if (c0614mM2431e.m2468A()) {
            AbstractC1026a.m3961l("IntBufferBatchMountItem", "Skipping batch of MountItems; was stopped [%d].", Integer.valueOf(this.f2588a));
            return;
        }
        if (C1212b.m4554m()) {
            AbstractC1026a.m3952c("IntBufferBatchMountItem", "Executing IntBufferBatchMountItem on surface [%d]", Integer.valueOf(this.f2588a));
        }
        m3134b("mountViews");
        int i12 = 0;
        int i13 = 0;
        while (i12 < this.f2592e) {
            int[] iArr = this.f2589b;
            int i14 = i12 + 1;
            int i15 = iArr[i12];
            int i16 = i15 & (-2);
            if ((i15 & 1) != 0) {
                int i17 = iArr[i14];
                i14 = i12 + 2;
                i10 = i17;
            } else {
                i10 = 1;
            }
            int i18 = 2;
            C9295a.m39819c(0L, "IntBufferBatchMountItem::mountInstructions::" + f2587g.m3137b(i16), new String[]{"numInstructions", String.valueOf(i10)}, 2);
            int i19 = 0;
            int i20 = i13;
            while (i19 < i10) {
                if (i16 == i18) {
                    int i21 = i20 + 1;
                    String str = (String) this.f2590c[i20];
                    if (str == null) {
                        str = "";
                    }
                    String strM3133a = C0789f.m3133a(str);
                    int i22 = this.f2589b[i14];
                    Object obj = this.f2590c[i21];
                    Intrinsics.m34620e(obj, "null cannot be cast to non-null type com.facebook.react.bridge.ReadableMap");
                    ReadableMap readableMap = (ReadableMap) obj;
                    Object[] objArr = this.f2590c;
                    int i23 = i20 + 3;
                    InterfaceC4830W interfaceC4830W = (InterfaceC4830W) objArr[i20 + 2];
                    i20 += 4;
                    int i24 = i14 + 2;
                    c0614mM2431e.m2491l(strM3133a, i22, readableMap, interfaceC4830W, (EventEmitterWrapper) objArr[i23], this.f2589b[i14 + 1] == 1);
                    i14 = i24;
                } else if (i16 == 4) {
                    c0614mM2431e.m2492n(this.f2589b[i14]);
                    i14++;
                } else if (i16 == 8) {
                    int[] iArr2 = this.f2589b;
                    int i25 = iArr2[i14];
                    int i26 = i14 + 2;
                    int i27 = iArr2[i14 + 1];
                    i14 += 3;
                    c0614mM2431e.m2488h(i27, i25, iArr2[i26]);
                } else if (i16 == 16) {
                    int[] iArr3 = this.f2589b;
                    int i28 = iArr3[i14];
                    int i29 = i14 + 2;
                    int i30 = iArr3[i14 + 1];
                    i14 += 3;
                    c0614mM2431e.m2474L(i28, i30, iArr3[i29]);
                } else if (i16 == 32) {
                    int i31 = i14 + 1;
                    int i32 = this.f2589b[i14];
                    Object obj2 = this.f2590c[i20];
                    Intrinsics.m34620e(obj2, "null cannot be cast to non-null type com.facebook.react.bridge.ReadableMap");
                    c0614mM2431e.m2485Y(i32, (ReadableMap) obj2);
                    i14 = i31;
                    i20++;
                } else if (i16 == 64) {
                    c0614mM2431e.m2487b0(this.f2589b[i14], (InterfaceC4830W) this.f2590c[i20]);
                    i14++;
                    i20++;
                } else if (i16 == 128) {
                    int[] iArr4 = this.f2589b;
                    c0614mM2431e.m2482V(iArr4[i14], iArr4[i14 + 1], iArr4[i14 + 2], iArr4[i14 + 3], iArr4[i14 + 4], iArr4[i14 + 5], iArr4[i14 + 6], iArr4[i14 + 7]);
                    i14 += 8;
                } else if (i16 != 256) {
                    if (i16 == 512) {
                        int[] iArr5 = this.f2589b;
                        i11 = i14 + 5;
                        c0614mM2431e.m2484X(iArr5[i14], iArr5[i14 + 1], iArr5[i14 + 2], iArr5[i14 + 3], iArr5[i14 + 4]);
                    } else {
                        if (i16 != 1024) {
                            throw new IllegalArgumentException("Invalid type argument to IntBufferBatchMountItem: " + i16 + " at index: " + i14);
                        }
                        int[] iArr6 = this.f2589b;
                        i11 = i14 + 5;
                        c0614mM2431e.m2483W(iArr6[i14], iArr6[i14 + 1], iArr6[i14 + 2], iArr6[i14 + 3], iArr6[i14 + 4]);
                    }
                    i14 = i11;
                } else {
                    i20++;
                    EventEmitterWrapper eventEmitterWrapper = (EventEmitterWrapper) this.f2590c[i20];
                    if (eventEmitterWrapper != null) {
                        c0614mM2431e.m2481U(this.f2589b[i14], eventEmitterWrapper);
                        i14++;
                    }
                }
                i19++;
                i18 = i18;
            }
            C9295a.m39822f(0L);
            i12 = i14;
            i13 = i20;
        }
        m3135c();
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public int getSurfaceId() {
        return this.f2588a;
    }

    public String toString() {
        int i10;
        int i11;
        int i12;
        String str = "";
        try {
            StringBuilder sb2 = new StringBuilder();
            C8014J c8014j = C8014J.f30729a;
            int i13 = 1;
            String str2 = String.format(Locale.ROOT, "IntBufferBatchMountItem [surface:%d]:\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.f2588a)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            sb2.append(str2);
            int i14 = 0;
            int i15 = 0;
            while (i14 < this.f2592e) {
                int[] iArr = this.f2589b;
                int i16 = i14 + 1;
                int i17 = iArr[i14];
                int i18 = i17 & (-2);
                if ((i17 & i13) != 0) {
                    int i19 = i14 + 2;
                    i10 = iArr[i16];
                    i16 = i19;
                } else {
                    i10 = i13;
                }
                i14 = i16;
                int i20 = 0;
                while (i20 < i10) {
                    if (i18 != 2) {
                        if (i18 == 4) {
                            str = str;
                            C8014J c8014j2 = C8014J.f30729a;
                            i11 = i14 + 1;
                            String str3 = String.format(Locale.ROOT, "DELETE [%d]\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.f2589b[i14])}, 1));
                            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                            sb2.append(str3);
                        } else if (i18 == 8) {
                            str = str;
                            C8014J c8014j3 = C8014J.f30729a;
                            Locale locale = Locale.ROOT;
                            Integer numValueOf = Integer.valueOf(this.f2589b[i14]);
                            int i21 = i14 + 2;
                            Integer numValueOf2 = Integer.valueOf(this.f2589b[i14 + 1]);
                            i14 += 3;
                            String str4 = String.format(locale, "INSERT [%d]->[%d] @%d\n", Arrays.copyOf(new Object[]{numValueOf, numValueOf2, Integer.valueOf(this.f2589b[i21])}, 3));
                            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                            sb2.append(str4);
                        } else if (i18 != 16) {
                            String string = "<hidden>";
                            if (i18 == 32) {
                                i12 = i15 + 1;
                                Object obj = this.f2590c[i15];
                                if (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT && (obj == null || (string = obj.toString()) == null)) {
                                    string = "<null>";
                                }
                                C8014J c8014j4 = C8014J.f30729a;
                                i11 = i14 + 1;
                                String str5 = String.format(Locale.ROOT, "UPDATE PROPS [%d]: %s\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.f2589b[i14]), string}, 2));
                                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                                sb2.append(str5);
                            } else if (i18 == 64) {
                                i12 = i15 + 1;
                                InterfaceC4830W interfaceC4830W = (InterfaceC4830W) this.f2590c[i15];
                                if (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT && (interfaceC4830W == null || (string = interfaceC4830W.toString()) == null)) {
                                    string = "<null>";
                                }
                                C8014J c8014j5 = C8014J.f30729a;
                                i11 = i14 + 1;
                                String str6 = String.format(Locale.ROOT, "UPDATE STATE [%d]: %s\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.f2589b[i14]), string}, 2));
                                Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                                sb2.append(str6);
                            } else if (i18 == 128) {
                                str = str;
                                C8014J c8014j6 = C8014J.f30729a;
                                Locale locale2 = Locale.ROOT;
                                Integer numValueOf3 = Integer.valueOf(this.f2589b[i14]);
                                Integer numValueOf4 = Integer.valueOf(this.f2589b[i14 + 1]);
                                Integer numValueOf5 = Integer.valueOf(this.f2589b[i14 + 2]);
                                Integer numValueOf6 = Integer.valueOf(this.f2589b[i14 + 3]);
                                Integer numValueOf7 = Integer.valueOf(this.f2589b[i14 + 4]);
                                Integer numValueOf8 = Integer.valueOf(this.f2589b[i14 + 5]);
                                int i22 = i14 + 7;
                                Integer numValueOf9 = Integer.valueOf(this.f2589b[i14 + 6]);
                                i14 += 8;
                                String str7 = String.format(locale2, "UPDATE LAYOUT [%d]->[%d]: x:%d y:%d w:%d h:%d displayType:%d layoutDirection:%d\n", Arrays.copyOf(new Object[]{numValueOf3, numValueOf4, numValueOf5, numValueOf6, numValueOf7, numValueOf8, numValueOf9, Integer.valueOf(this.f2589b[i22])}, 8));
                                Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                                sb2.append(str7);
                            } else if (i18 == 256) {
                                str = str;
                                i15++;
                                C8014J c8014j7 = C8014J.f30729a;
                                i11 = i14 + 1;
                                String str8 = String.format(Locale.ROOT, "UPDATE EVENTEMITTER [%d]\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.f2589b[i14])}, 1));
                                Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                                sb2.append(str8);
                            } else if (i18 == 512) {
                                str = str;
                                C8014J c8014j8 = C8014J.f30729a;
                                Locale locale3 = Locale.ROOT;
                                Integer numValueOf10 = Integer.valueOf(this.f2589b[i14]);
                                Integer numValueOf11 = Integer.valueOf(this.f2589b[i14 + 1]);
                                Integer numValueOf12 = Integer.valueOf(this.f2589b[i14 + 2]);
                                int i23 = i14 + 4;
                                Integer numValueOf13 = Integer.valueOf(this.f2589b[i14 + 3]);
                                i14 += 5;
                                String str9 = String.format(locale3, "UPDATE PADDING [%d]: top:%d right:%d bottom:%d left:%d\n", Arrays.copyOf(new Object[]{numValueOf10, numValueOf11, numValueOf12, numValueOf13, Integer.valueOf(this.f2589b[i23])}, 5));
                                Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                                sb2.append(str9);
                            } else {
                                if (i18 != 1024) {
                                    AbstractC1026a.m3959j("IntBufferBatchMountItem", "String so far: " + ((Object) sb2));
                                    throw new IllegalArgumentException("Invalid type argument to IntBufferBatchMountItem: " + i18 + " at index: " + i14);
                                }
                                C8014J c8014j9 = C8014J.f30729a;
                                Locale locale4 = Locale.ROOT;
                                Integer numValueOf14 = Integer.valueOf(this.f2589b[i14]);
                                Integer numValueOf15 = Integer.valueOf(this.f2589b[i14 + 1]);
                                Integer numValueOf16 = Integer.valueOf(this.f2589b[i14 + 2]);
                                int i24 = i14 + 4;
                                Integer numValueOf17 = Integer.valueOf(this.f2589b[i14 + 3]);
                                str = str;
                                try {
                                    i14 += 5;
                                    String str10 = String.format(locale4, "UPDATE OVERFLOWINSET [%d]: left:%d top:%d right:%d bottom:%d\n", Arrays.copyOf(new Object[]{numValueOf14, numValueOf15, numValueOf16, numValueOf17, Integer.valueOf(this.f2589b[i24])}, 5));
                                    Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
                                    sb2.append(str10);
                                } catch (Exception e10) {
                                    e = e10;
                                    AbstractC1026a.m3960k("IntBufferBatchMountItem", "Caught exception trying to print", e);
                                    StringBuilder sb3 = new StringBuilder();
                                    for (int i25 = 0; i25 < this.f2592e; i25++) {
                                        sb3.append(this.f2589b[i25]);
                                        sb3.append(", ");
                                    }
                                    AbstractC1026a.m3959j("IntBufferBatchMountItem", sb3.toString());
                                    for (int i26 = 0; i26 < this.f2593f; i26++) {
                                        Object obj2 = this.f2590c[i26];
                                        AbstractC1026a.m3959j("IntBufferBatchMountItem", obj2 != null ? String.valueOf(obj2) : "null");
                                    }
                                    return str;
                                }
                            }
                            i15 = i12;
                        } else {
                            str = str;
                            C8014J c8014j10 = C8014J.f30729a;
                            Locale locale5 = Locale.ROOT;
                            Integer numValueOf18 = Integer.valueOf(this.f2589b[i14]);
                            int i27 = i14 + 2;
                            Integer numValueOf19 = Integer.valueOf(this.f2589b[i14 + 1]);
                            i14 += 3;
                            String str11 = String.format(locale5, "REMOVE [%d]->[%d] @%d\n", Arrays.copyOf(new Object[]{numValueOf18, numValueOf19, Integer.valueOf(this.f2589b[i27])}, 3));
                            Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
                            sb2.append(str11);
                        }
                        i14 = i11;
                    } else {
                        str = str;
                        String str12 = (String) this.f2590c[i15];
                        if (str12 == null) {
                            str12 = str;
                        }
                        String strM3133a = C0789f.m3133a(str12);
                        i15 += 4;
                        C8014J c8014j11 = C8014J.f30729a;
                        Locale locale6 = Locale.ROOT;
                        int i28 = i14 + 1;
                        Integer numValueOf20 = Integer.valueOf(this.f2589b[i14]);
                        i14 += 2;
                        String str13 = String.format(locale6, "CREATE [%d] - layoutable:%d - %s\n", Arrays.copyOf(new Object[]{numValueOf20, Integer.valueOf(this.f2589b[i28]), strM3133a}, 3));
                        Intrinsics.checkNotNullExpressionValue(str13, "format(...)");
                        sb2.append(str13);
                    }
                    i20++;
                    str = str;
                    i13 = 1;
                }
            }
            String string2 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return string2;
        } catch (Exception e11) {
            e = e11;
            str = str;
        }
    }
}
