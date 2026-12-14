package p415i1;

import android.content.Context;
import android.util.Log;
import com.facebook.C4322M;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p566u1.C9105h;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: i1.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6812g {

    /* JADX INFO: renamed from: a */
    public static final C6812g f27041a = new C6812g();

    /* JADX INFO: renamed from: b */
    private static final String f27042b = C6812g.class.getName();

    /* JADX INFO: renamed from: i1.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a extends ObjectInputStream {

        /* JADX INFO: renamed from: a */
        public static final C9613a f27043a = new C9613a(null);

        /* JADX INFO: renamed from: i1.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9613a {
            public /* synthetic */ C9613a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C9613a() {
            }
        }

        public a(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.ObjectInputStream
        protected ObjectStreamClass readClassDescriptor() throws ClassNotFoundException, IOException {
            ObjectStreamClass resultClassDescriptor = super.readClassDescriptor();
            if (Intrinsics.m34617b(resultClassDescriptor.getName(), "com.facebook.appevents.AppEventsLogger$AccessTokenAppIdPair$SerializationProxyV1")) {
                resultClassDescriptor = ObjectStreamClass.lookup(C6806a.b.class);
            } else if (Intrinsics.m34617b(resultClassDescriptor.getName(), "com.facebook.appevents.AppEventsLogger$AppEvent$SerializationProxyV2")) {
                resultClassDescriptor = ObjectStreamClass.lookup(C6810e.b.class);
            }
            Intrinsics.checkNotNullExpressionValue(resultClassDescriptor, "resultClassDescriptor");
            return resultClassDescriptor;
        }
    }

    private C6812g() {
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x004d: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:78), block:B:24:0x004d */
    /* JADX INFO: renamed from: a */
    public static final synchronized C6801U m29796a() {
        C6801U c6801u;
        String str;
        C6801U c6801u2;
        Throwable th;
        C9105h.m39157b();
        Context contextM19014m = C4322M.m19014m();
        C6801U c6801u3 = null;
        try {
            try {
                try {
                    FileInputStream fileInputStreamOpenFileInput = contextM19014m.openFileInput("AppEventsLogger.persistedevents");
                    Intrinsics.checkNotNullExpressionValue(fileInputStreamOpenFileInput, "context.openFileInput(PERSISTED_EVENTS_FILENAME)");
                    a aVar = new a(new BufferedInputStream(fileInputStreamOpenFileInput));
                    try {
                        Object object = aVar.readObject();
                        Intrinsics.m34620e(object, "null cannot be cast to non-null type com.facebook.appevents.PersistedEvents");
                        c6801u2 = (C6801U) object;
                        try {
                            Unit unit = Unit.f30640a;
                            AbstractC9148c.m39313a(aVar, null);
                            try {
                                contextM19014m.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                            } catch (Exception e10) {
                                e = e10;
                                str = f27042b;
                                Log.w(str, "Got unexpected exception when removing events file: ", e);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                AbstractC9148c.m39313a(aVar, th);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    try {
                        contextM19014m.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception e11) {
                        Log.w(f27042b, "Got unexpected exception when removing events file: ", e11);
                    }
                    throw th5;
                }
            } catch (FileNotFoundException unused) {
                try {
                    contextM19014m.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                } catch (Exception e12) {
                    Log.w(f27042b, "Got unexpected exception when removing events file: ", e12);
                }
                c6801u2 = c6801u3;
            } catch (IOException e13) {
                c6801u2 = null;
                e = e13;
                Log.w(f27042b, "Got unexpected exception while reading events: ", e);
                try {
                    contextM19014m.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                } catch (Exception e14) {
                    e = e14;
                    str = f27042b;
                    Log.w(str, "Got unexpected exception when removing events file: ", e);
                }
            } catch (ClassNotFoundException e15) {
                c6801u2 = null;
                e = e15;
                Log.w(f27042b, "Got unexpected exception while reading events: ", e);
                try {
                    contextM19014m.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                } catch (Exception e16) {
                    e = e16;
                    str = f27042b;
                    Log.w(str, "Got unexpected exception when removing events file: ", e);
                }
            }
        } catch (FileNotFoundException unused2) {
            c6801u3 = c6801u;
            contextM19014m.getFileStreamPath("AppEventsLogger.persistedevents").delete();
            c6801u2 = c6801u3;
        } catch (IOException e17) {
            e = e17;
            Log.w(f27042b, "Got unexpected exception while reading events: ", e);
            contextM19014m.getFileStreamPath("AppEventsLogger.persistedevents").delete();
        } catch (ClassNotFoundException e18) {
            e = e18;
            Log.w(f27042b, "Got unexpected exception while reading events: ", e);
            contextM19014m.getFileStreamPath("AppEventsLogger.persistedevents").delete();
        }
        if (c6801u2 == null) {
            c6801u2 = new C6801U();
        }
        return c6801u2;
    }

    /* JADX INFO: renamed from: b */
    public static final void m29797b(C6801U c6801u) {
        Context contextM19014m = C4322M.m19014m();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(contextM19014m.openFileOutput("AppEventsLogger.persistedevents", 0)));
            try {
                objectOutputStream.writeObject(c6801u);
                Unit unit = Unit.f30640a;
                AbstractC9148c.m39313a(objectOutputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(objectOutputStream, th);
                    throw th2;
                }
            }
        } catch (IOException e10) {
            Log.w(f27042b, "Got unexpected exception while persisting events: ", e10);
            try {
                contextM19014m.getFileStreamPath("AppEventsLogger.persistedevents").delete();
            } catch (Exception unused) {
            }
        }
    }
}
