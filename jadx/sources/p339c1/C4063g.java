package p339c1;

import android.util.Pair;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p378f1.AbstractC6407e;

/* JADX INFO: renamed from: c1.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4063g {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4061e f16700a;

    public C4063g(InterfaceC4061e interfaceC4061e) {
        this.f16700a = interfaceC4061e;
    }

    /* JADX INFO: renamed from: b */
    private static String m18360b(String str, EnumC4059c enumC4059c, boolean z10) {
        String strM18359b = z10 ? enumC4059c.m18359b() : enumC4059c.f16699a;
        String strReplaceAll = str.replaceAll("\\W+", "");
        int length = 242 - strM18359b.length();
        if (strReplaceAll.length() > length) {
            strReplaceAll = m18362d(strReplaceAll, length);
        }
        return "lottie_cache_" + strReplaceAll + strM18359b;
    }

    /* JADX INFO: renamed from: c */
    private File m18361c(String str) {
        File file = new File(m18363e(), m18360b(str, EnumC4059c.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(m18363e(), m18360b(str, EnumC4059c.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(m18363e(), m18360b(str, EnumC4059c.GZIP, false));
        if (file3.exists()) {
            return file3;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private static String m18362d(String str, int i10) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArrDigest) {
                sb2.append(String.format("%02x", Byte.valueOf(b10)));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException unused) {
            return str.substring(0, i10);
        }
    }

    /* JADX INFO: renamed from: e */
    private File m18363e() {
        File fileMo8846a = this.f16700a.mo8846a();
        if (fileMo8846a.isFile()) {
            fileMo8846a.delete();
        }
        if (!fileMo8846a.exists()) {
            fileMo8846a.mkdirs();
        }
        return fileMo8846a;
    }

    /* JADX INFO: renamed from: a */
    Pair m18364a(String str) {
        EnumC4059c enumC4059c;
        try {
            File fileM18361c = m18361c(str);
            if (fileM18361c == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileM18361c);
            if (fileM18361c.getAbsolutePath().endsWith(".zip")) {
                enumC4059c = EnumC4059c.ZIP;
            } else {
                enumC4059c = fileM18361c.getAbsolutePath().endsWith(".gz") ? EnumC4059c.GZIP : EnumC4059c.JSON;
            }
            AbstractC6407e.m27304a("Cache hit for " + str + " at " + fileM18361c.getAbsolutePath());
            return new Pair(enumC4059c, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    void m18365f(String str, EnumC4059c enumC4059c) {
        File file = new File(m18363e(), m18360b(str, enumC4059c, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        AbstractC6407e.m27304a("Copying temp file to real file (" + file2 + ")");
        if (zRenameTo) {
            return;
        }
        AbstractC6407e.m27306c("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
    }

    /* JADX INFO: renamed from: g */
    File m18366g(String str, InputStream inputStream, EnumC4059c enumC4059c) throws IOException {
        File file = new File(m18363e(), m18360b(str, enumC4059c, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[UserVerificationMethods.USER_VERIFY_ALL];
                while (true) {
                    int i10 = inputStream.read(bArr);
                    if (i10 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i10);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }
}
