package com.facebook.soloader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.facebook.soloader.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5074y implements InterfaceC5073x {

    /* JADX INFO: renamed from: a */
    private final Runtime f20182a = null;

    /* JADX INFO: renamed from: b */
    private final Method f20183b = null;

    /* JADX INFO: renamed from: c */
    private final String f20184c = null;

    /* JADX INFO: renamed from: d */
    private final String f20185d = null;

    /* JADX INFO: renamed from: b */
    private String m22214b(String str) {
        try {
            File file = new File(str);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i10 = fileInputStream.read(bArr);
                    if (i10 <= 0) {
                        String str2 = String.format("%32x", new BigInteger(1, messageDigest.digest()));
                        fileInputStream.close();
                        return str2;
                    }
                    messageDigest.update(bArr, 0, i10);
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException | SecurityException | NoSuchAlgorithmException e10) {
            return e10.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (r2 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
    
        com.facebook.soloader.AbstractC5065p.m22182b("SoFileLoaderImpl", "Error when loading library: " + r2 + ", library hash is " + m22214b(r7) + ", LD_LIBRARY_PATH is " + r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
    
        return;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x00ac, please report this as an issue */
    @Override // com.facebook.soloader.InterfaceC5073x
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo22180a(String str, int i10) throws Throwable {
        String str2;
        Throwable th;
        Object e10;
        if (this.f20183b == null) {
            System.load(str);
            return;
        }
        String str3 = (i10 & 4) == 4 ? this.f20184c : this.f20185d;
        String str4 = null;
        try {
            try {
                try {
                    try {
                        synchronized (this.f20182a) {
                            try {
                                String str5 = (String) this.f20183b.invoke(this.f20182a, str, SoLoader.class.getClassLoader(), str3);
                                if (str5 != null) {
                                    str4 = "nativeLoad() returned error for " + str + ": " + str5;
                                    throw new C5044C(str, str4);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    try {
                        throw th;
                    } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e11) {
                        e10 = e11;
                        str4 = "nativeLoad() error during invocation for " + str + ": " + e10;
                        throw new RuntimeException(str4);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (str2 != null) {
                        AbstractC5065p.m22182b("SoFileLoaderImpl", "Error when loading library: " + str2 + ", library hash is " + m22214b(str) + ", LD_LIBRARY_PATH is " + str3);
                    }
                    throw th;
                }
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e12) {
                e10 = e12;
            }
        } catch (Throwable th5) {
            str2 = str4;
            th = th5;
            if (str2 != null) {
                AbstractC5065p.m22182b("SoFileLoaderImpl", "Error when loading library: " + str2 + ", library hash is " + m22214b(str) + ", LD_LIBRARY_PATH is " + str3);
            }
            throw th;
        }
    }
}
