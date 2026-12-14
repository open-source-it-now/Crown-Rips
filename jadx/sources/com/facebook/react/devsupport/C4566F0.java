package com.facebook.react.devsupport;

import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.File;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p016B3.InterfaceC0150k;

/* JADX INFO: renamed from: com.facebook.react.devsupport.F0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4566F0 {

    /* JADX INFO: renamed from: a */
    public static final C4566F0 f18442a = new C4566F0();

    /* JADX INFO: renamed from: b */
    private static final Pattern f18443b;

    /* JADX INFO: renamed from: c */
    private static final Pattern f18444c;

    static {
        Pattern patternCompile = Pattern.compile("^(?:(.*?)@)?(.*?)\\:([0-9]+)\\:([0-9]+)$");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        f18443b = patternCompile;
        Pattern patternCompile2 = Pattern.compile("\\s*(?:at)\\s*(.+?)\\s*[@(](.*):([0-9]+):([0-9]+)[)]$");
        Intrinsics.checkNotNullExpressionValue(patternCompile2, "compile(...)");
        f18444c = patternCompile2;
    }

    private C4566F0() {
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC0150k[] m20228a(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        StackTraceElement[] stackTrace = exception.getStackTrace();
        int length = stackTrace.length;
        InterfaceC0150k[] interfaceC0150kArr = new InterfaceC0150k[length];
        for (int i10 = 0; i10 < length; i10++) {
            String className = stackTrace[i10].getClassName();
            String fileName = stackTrace[i10].getFileName();
            String methodName = stackTrace[i10].getMethodName();
            Intrinsics.checkNotNullExpressionValue(methodName, "getMethodName(...)");
            interfaceC0150kArr[i10] = new a(className, fileName, methodName, stackTrace[i10].getLineNumber(), -1, false, 32, null);
        }
        return interfaceC0150kArr;
    }

    /* JADX INFO: renamed from: b */
    public static final JavaOnlyMap m20229b(ReactJsExceptionHandler.ProcessedError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        for (ReactJsExceptionHandler.ProcessedError.StackFrame stackFrame : error.getStack()) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            Integer column = stackFrame.getColumn();
            if (column != null) {
                javaOnlyMap.putDouble("column", column.intValue());
            }
            Integer lineNumber = stackFrame.getLineNumber();
            if (lineNumber != null) {
                javaOnlyMap.putDouble("lineNumber", lineNumber.intValue());
            }
            javaOnlyMap.putString("file", stackFrame.getFile());
            javaOnlyMap.putString("methodName", stackFrame.getMethodName());
            javaOnlyArray.pushMap(javaOnlyMap);
        }
        JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
        javaOnlyMap2.putString("message", error.getMessage());
        String originalMessage = error.getOriginalMessage();
        if (originalMessage != null) {
            javaOnlyMap2.putString("originalMessage", originalMessage);
        }
        String name = error.getName();
        if (name != null) {
            javaOnlyMap2.putString(AppMeasurementSdk.ConditionalUserProperty.NAME, name);
        }
        String componentStack = error.getComponentStack();
        if (componentStack != null) {
            javaOnlyMap2.putString("componentStack", componentStack);
        }
        javaOnlyMap2.putArray("stack", javaOnlyArray);
        javaOnlyMap2.putInt("id", error.getId());
        javaOnlyMap2.putBoolean("isFatal", error.isFatal());
        javaOnlyMap2.putMap("extraData", error.getExtraData());
        return javaOnlyMap2;
    }

    /* JADX INFO: renamed from: c */
    public final String m20230c(InterfaceC0150k frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(frame.getFileName());
        int iMo616a = frame.mo616a();
        if (iMo616a > 0) {
            sb2.append(":");
            sb2.append(iMo616a);
            int column = frame.getColumn();
            if (column > 0) {
                sb2.append(":");
                sb2.append(column);
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.F0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC0150k {

        /* JADX INFO: renamed from: a */
        private final String f18445a;

        /* JADX INFO: renamed from: b */
        private final String f18446b;

        /* JADX INFO: renamed from: c */
        private final String f18447c;

        /* JADX INFO: renamed from: d */
        private final int f18448d;

        /* JADX INFO: renamed from: e */
        private final int f18449e;

        /* JADX INFO: renamed from: f */
        private final boolean f18450f;

        public a(String str, String str2, String method, int i10, int i11, boolean z10) {
            Intrinsics.checkNotNullParameter(method, "method");
            this.f18445a = str;
            this.f18446b = str2;
            this.f18447c = method;
            this.f18448d = i10;
            this.f18449e = i11;
            this.f18450f = z10;
        }

        @Override // p016B3.InterfaceC0150k
        /* JADX INFO: renamed from: a */
        public int mo616a() {
            return this.f18448d;
        }

        @Override // p016B3.InterfaceC0150k
        /* JADX INFO: renamed from: b */
        public boolean mo617b() {
            return this.f18450f;
        }

        @Override // p016B3.InterfaceC0150k
        public int getColumn() {
            return this.f18449e;
        }

        @Override // p016B3.InterfaceC0150k
        public String getFile() {
            return this.f18445a;
        }

        @Override // p016B3.InterfaceC0150k
        public String getFileName() {
            return this.f18446b;
        }

        @Override // p016B3.InterfaceC0150k
        public String getMethod() {
            return this.f18447c;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ a(String str, String str2, String str3, int i10, int i11, boolean z10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i12 & 2) != 0) {
                str2 = str != null ? new File(str).getName() : null;
            }
            this(str, str2, str3, i10, i11, (i12 & 32) != 0 ? false : z10);
        }
    }
}
