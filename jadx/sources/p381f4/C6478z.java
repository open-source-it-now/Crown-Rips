package p381f4;

import android.view.MotionEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC8021c;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8206k;
import p593w4.C9295a;

/* JADX INFO: renamed from: f4.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6478z {

    /* JADX INFO: renamed from: a */
    public static final C6478z f24999a = new C6478z();

    /* JADX INFO: renamed from: b */
    public static final String f25000b = "target";

    /* JADX INFO: renamed from: f4.z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f25001a;

        static {
            int[] iArr = new int[EnumC6477y.values().length];
            try {
                iArr[EnumC6477y.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6477y.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6477y.MOVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6477y.CANCEL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f25001a = iArr;
        }
    }

    private C6478z() {
    }

    /* JADX INFO: renamed from: a */
    private final WritableMap[] m27571a(C6475w c6475w) {
        MotionEvent motionEventM27559x = c6475w.m27559x();
        WritableMap[] writableMapArr = new WritableMap[motionEventM27559x.getPointerCount()];
        float x10 = motionEventM27559x.getX() - c6475w.m27561z();
        float y10 = motionEventM27559x.getY() - c6475w.m27558A();
        int pointerCount = motionEventM27559x.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            C4878z c4878z = C4878z.f19384a;
            writableMapCreateMap.putDouble("pageX", c4878z.m21289e(motionEventM27559x.getX(i10)));
            writableMapCreateMap.putDouble("pageY", c4878z.m21289e(motionEventM27559x.getY(i10)));
            float x11 = motionEventM27559x.getX(i10) - x10;
            float y11 = motionEventM27559x.getY(i10) - y10;
            writableMapCreateMap.putDouble("locationX", c4878z.m21289e(x11));
            writableMapCreateMap.putDouble("locationY", c4878z.m21289e(y11));
            writableMapCreateMap.putInt("targetSurface", c6475w.m27470k());
            writableMapCreateMap.putInt(f25000b, c6475w.m27472m());
            writableMapCreateMap.putDouble("timestamp", c6475w.m27471l());
            writableMapCreateMap.putDouble("identifier", motionEventM27559x.getPointerId(i10));
            writableMapArr[i10] = writableMapCreateMap;
        }
        return writableMapArr;
    }

    /* JADX INFO: renamed from: b */
    private final WritableArray m27572b(boolean z10, WritableMap[] writableMapArr) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (WritableMap writableMapCopy : writableMapArr) {
            if (writableMapCopy != null) {
                if (z10) {
                    writableMapCopy = writableMapCopy.copy();
                }
                writableArrayCreateArray.pushMap(writableMapCopy);
            }
        }
        return writableArrayCreateArray;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a1 A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:3:0x002d, B:11:0x0051, B:31:0x0097, B:32:0x009b, B:34:0x00a1, B:36:0x00a9, B:39:0x00c6, B:14:0x0059, B:15:0x005e, B:16:0x005f, B:17:0x0062, B:19:0x0065, B:21:0x0069, B:23:0x006f, B:25:0x0076, B:26:0x0083, B:28:0x008b, B:30:0x0091), top: B:45:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9 A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:3:0x002d, B:11:0x0051, B:31:0x0097, B:32:0x009b, B:34:0x00a1, B:36:0x00a9, B:39:0x00c6, B:14:0x0059, B:15:0x005e, B:16:0x005f, B:17:0x0062, B:19:0x0065, B:21:0x0069, B:23:0x006f, B:25:0x0076, B:26:0x0083, B:28:0x008b, B:30:0x0091), top: B:45:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    /* JADX INFO: renamed from: c */
    public static final void m27573c(RCTModernEventEmitter rCTModernEventEmitter, C6475w event) {
        WritableMap[] writableMapArr;
        WritableMap[] writableMapArr2;
        Iterator itM34660a;
        WritableMap writableMap;
        WritableMap writableMap2;
        RCTModernEventEmitter eventEmitter = rCTModernEventEmitter;
        Intrinsics.checkNotNullParameter(eventEmitter, "eventEmitter");
        Intrinsics.checkNotNullParameter(event, "event");
        C9295a.m39818b(0L, "TouchesHelper.sentTouchEventModern(" + event.mo4910j() + ")");
        try {
            EnumC6477y enumC6477yM27560y = event.m27560y();
            MotionEvent motionEventM27559x = event.m27559x();
            WritableMap[] writableMapArrM27571a = f24999a.m27571a(event);
            int i10 = a.f25001a[enumC6477yM27560y.ordinal()];
            if (i10 == 1) {
                WritableMap writableMap3 = writableMapArrM27571a[motionEventM27559x.getActionIndex()];
                writableMapArr = new WritableMap[]{writableMap3 != null ? writableMap3.copy() : null};
            } else {
                if (i10 != 2) {
                    if (i10 == 3) {
                        writableMapArr = new WritableMap[writableMapArrM27571a.length];
                        for (int i11 = 0; i11 < writableMapArrM27571a.length; i11++) {
                            WritableMap writableMap4 = writableMapArrM27571a[i11];
                            writableMapArr[i11] = writableMap4 != null ? writableMap4.copy() : null;
                        }
                    } else {
                        if (i10 != 4) {
                            throw new C8206k();
                        }
                        writableMapArr2 = new WritableMap[0];
                        writableMapArr = writableMapArrM27571a;
                    }
                    itM34660a = AbstractC8021c.m34660a(writableMapArr);
                    while (itM34660a.hasNext()) {
                        writableMap = (WritableMap) itM34660a.next();
                        if (writableMap != null) {
                            WritableMap writableMapCopy = writableMap.copy();
                            C6478z c6478z = f24999a;
                            WritableArray writableArrayM27572b = c6478z.m27572b(true, writableMapArr);
                            WritableArray writableArrayM27572b2 = c6478z.m27572b(true, writableMapArr2);
                            writableMapCopy.putArray("changedTouches", writableArrayM27572b);
                            writableMapCopy.putArray("touches", writableArrayM27572b2);
                            writableMap2 = writableMapCopy;
                        } else {
                            writableMap2 = null;
                        }
                        WritableMap[] writableMapArr3 = writableMapArr2;
                        eventEmitter.receiveEvent(event.m27470k(), event.m27472m(), event.mo4910j(), event.mo18476a(), 0, writableMap2, event.mo27469h(), event.m27471l());
                        eventEmitter = rCTModernEventEmitter;
                        writableMapArr2 = writableMapArr3;
                    }
                    C9295a.m39822f(0L);
                }
                int actionIndex = motionEventM27559x.getActionIndex();
                WritableMap writableMap5 = writableMapArrM27571a[actionIndex];
                writableMapArrM27571a[actionIndex] = null;
                writableMapArr = new WritableMap[]{writableMap5};
            }
            writableMapArr2 = writableMapArrM27571a;
            itM34660a = AbstractC8021c.m34660a(writableMapArr);
            while (itM34660a.hasNext()) {
                writableMap = (WritableMap) itM34660a.next();
                if (writableMap != null) {
                    WritableMap writableMapCopy2 = writableMap.copy();
                    C6478z c6478z2 = f24999a;
                    WritableArray writableArrayM27572b3 = c6478z2.m27572b(true, writableMapArr);
                    WritableArray writableArrayM27572b4 = c6478z2.m27572b(true, writableMapArr2);
                    writableMapCopy2.putArray("changedTouches", writableArrayM27572b3);
                    writableMapCopy2.putArray("touches", writableArrayM27572b4);
                    writableMap2 = writableMapCopy2;
                } else {
                    writableMap2 = null;
                }
                WritableMap[] writableMapArr4 = writableMapArr2;
                eventEmitter.receiveEvent(event.m27470k(), event.m27472m(), event.mo4910j(), event.mo18476a(), 0, writableMap2, event.mo27469h(), event.m27471l());
                eventEmitter = rCTModernEventEmitter;
                writableMapArr2 = writableMapArr4;
            }
            C9295a.m39822f(0L);
        } catch (Throwable th) {
            C9295a.m39822f(0L);
            throw th;
        }
    }
}
