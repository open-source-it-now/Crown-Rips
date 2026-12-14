package io.sentry.util;

import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7419f0;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: renamed from: io.sentry.util.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7693o {

    /* JADX INFO: renamed from: a */
    private static final Charset f29837a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: io.sentry.util.o$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends Writer {

        /* JADX INFO: renamed from: a */
        private long f29838a;

        private b() {
            this.f29838a = 0L;
        }

        /* JADX INFO: renamed from: g */
        private static int m33417g(char c10) {
            if (c10 <= 127) {
                return 1;
            }
            return (c10 > 2047 && !Character.isSurrogate(c10)) ? 3 : 2;
        }

        /* JADX INFO: renamed from: c */
        public long m33418c() {
            return this.f29838a;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) {
            for (int i12 = i10; i12 < i10 + i11; i12++) {
                this.f29838a += (long) m33417g(cArr[i12]);
            }
        }

        @Override // java.io.Writer
        public void write(int i10) {
            this.f29838a += (long) m33417g((char) i10);
        }

        @Override // java.io.Writer
        public void write(String str, int i10, int i11) {
            for (int i12 = i10; i12 < i10 + i11; i12++) {
                this.f29838a += (long) m33417g(str.charAt(i12));
            }
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static List m33413a(AtomicIntegerArray atomicIntegerArray) {
        int length = atomicIntegerArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(Integer.valueOf(atomicIntegerArray.get(i10)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static long m33414b(InterfaceC7419f0 interfaceC7419f0, ILogger iLogger, InterfaceC6921B0 interfaceC6921B0) {
        if (interfaceC6921B0 == null) {
            return 0L;
        }
        try {
            b bVar = new b();
            interfaceC7419f0.mo30263a(interfaceC6921B0, bVar);
            return bVar.m33418c();
        } catch (Throwable th) {
            iLogger.mo30529b(EnumC7422f3.ERROR, "Could not calculate size of serializable", th);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m33415c(InterfaceC7419f0 interfaceC7419f0, ILogger iLogger, InterfaceC6921B0 interfaceC6921B0) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f29837a));
                try {
                    interfaceC7419f0.mo30263a(interfaceC6921B0, bufferedWriter);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    bufferedWriter.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        bufferedWriter.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            iLogger.mo30529b(EnumC7422f3.ERROR, "Could not serialize serializable", th5);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static Map m33416d(Calendar calendar) {
        HashMap map = new HashMap();
        map.put("year", Integer.valueOf(calendar.get(1)));
        map.put("month", Integer.valueOf(calendar.get(2)));
        map.put("dayOfMonth", Integer.valueOf(calendar.get(5)));
        map.put("hourOfDay", Integer.valueOf(calendar.get(11)));
        map.put("minute", Integer.valueOf(calendar.get(12)));
        map.put("second", Integer.valueOf(calendar.get(13)));
        return map;
    }
}
