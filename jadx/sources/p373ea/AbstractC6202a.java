package p373ea;

import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ea.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6202a {

    /* JADX INFO: renamed from: a */
    public static final File[] f23649a = new File[0];

    /* JADX INFO: renamed from: a */
    public static void m26595a(File file) throws IOException {
        if (!file.exists()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(file);
            stringBuffer.append(" does not exist");
            throw new IllegalArgumentException(stringBuffer.toString());
        }
        if (!file.isDirectory()) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(file);
            stringBuffer2.append(" is not a directory");
            throw new IllegalArgumentException(stringBuffer2.toString());
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("Failed to list contents of ");
            stringBuffer3.append(file);
            throw new IOException(stringBuffer3.toString());
        }
        IOException e10 = null;
        for (File file2 : fileArrListFiles) {
            try {
                m26604j(file2);
            } catch (IOException e11) {
                e10 = e11;
            }
        }
        if (e10 != null) {
            throw e10;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m26596b(File file, File file2) throws IOException {
        m26598d(file, file2, true);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX INFO: renamed from: c */
    public static void m26597c(File file, File file2, FileFilter fileFilter, boolean z10) throws IOException {
        ArrayList arrayList;
        if (file == null) {
            throw new NullPointerException("Source must not be null");
        }
        if (file2 == null) {
            throw new NullPointerException("Destination must not be null");
        }
        if (!file.exists()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Source '");
            stringBuffer.append(file);
            stringBuffer.append("' does not exist");
            throw new FileNotFoundException(stringBuffer.toString());
        }
        if (!file.isDirectory()) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Source '");
            stringBuffer2.append(file);
            stringBuffer2.append("' exists but is not a directory");
            throw new IOException(stringBuffer2.toString());
        }
        if (file.getCanonicalPath().equals(file2.getCanonicalPath())) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("Source '");
            stringBuffer3.append(file);
            stringBuffer3.append("' and destination '");
            stringBuffer3.append(file2);
            stringBuffer3.append("' are the same");
            throw new IOException(stringBuffer3.toString());
        }
        if (file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
            File[] fileArrListFiles = fileFilter == null ? file.listFiles() : file.listFiles(fileFilter);
            if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(fileArrListFiles.length);
                for (File file3 : fileArrListFiles) {
                    arrayList.add(new File(file2, file3.getName()).getCanonicalPath());
                }
            }
        } else {
            arrayList = null;
        }
        m26602h(file, file2, fileFilter, z10, arrayList);
    }

    /* JADX INFO: renamed from: d */
    public static void m26598d(File file, File file2, boolean z10) throws IOException {
        m26597c(file, file2, null, z10);
    }

    /* JADX INFO: renamed from: e */
    public static void m26599e(File file, File file2) throws IOException {
        m26600f(file, file2, true);
    }

    /* JADX INFO: renamed from: f */
    public static void m26600f(File file, File file2, boolean z10) throws IOException {
        if (file == null) {
            throw new NullPointerException("Source must not be null");
        }
        if (file2 == null) {
            throw new NullPointerException("Destination must not be null");
        }
        if (!file.exists()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Source '");
            stringBuffer.append(file);
            stringBuffer.append("' does not exist");
            throw new FileNotFoundException(stringBuffer.toString());
        }
        if (file.isDirectory()) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Source '");
            stringBuffer2.append(file);
            stringBuffer2.append("' exists but is a directory");
            throw new IOException(stringBuffer2.toString());
        }
        if (file.getCanonicalPath().equals(file2.getCanonicalPath())) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("Source '");
            stringBuffer3.append(file);
            stringBuffer3.append("' and destination '");
            stringBuffer3.append(file2);
            stringBuffer3.append("' are the same");
            throw new IOException(stringBuffer3.toString());
        }
        if (file2.getParentFile() != null && !file2.getParentFile().exists() && !file2.getParentFile().mkdirs()) {
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append("Destination '");
            stringBuffer4.append(file2);
            stringBuffer4.append("' directory cannot be created");
            throw new IOException(stringBuffer4.toString());
        }
        if (!file2.exists() || file2.canWrite()) {
            m26603i(file, file2, z10);
            return;
        }
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append("Destination '");
        stringBuffer5.append(file2);
        stringBuffer5.append("' exists but is read-only");
        throw new IOException(stringBuffer5.toString());
    }

    /* JADX INFO: renamed from: g */
    public static void m26601g(File file) throws IOException {
        if (file.exists()) {
            m26595a(file);
            if (file.delete()) {
                return;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Unable to delete directory ");
            stringBuffer.append(file);
            stringBuffer.append(".");
            throw new IOException(stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m26602h(File file, File file2, FileFilter fileFilter, boolean z10, List list) throws IOException {
        if (!file2.exists()) {
            if (!file2.mkdirs()) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Destination '");
                stringBuffer.append(file2);
                stringBuffer.append("' directory cannot be created");
                throw new IOException(stringBuffer.toString());
            }
            if (z10) {
                file2.setLastModified(file.lastModified());
            }
        } else if (!file2.isDirectory()) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Destination '");
            stringBuffer2.append(file2);
            stringBuffer2.append("' exists but is not a directory");
            throw new IOException(stringBuffer2.toString());
        }
        if (!file2.canWrite()) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("Destination '");
            stringBuffer3.append(file2);
            stringBuffer3.append("' cannot be written to");
            throw new IOException(stringBuffer3.toString());
        }
        File[] fileArrListFiles = fileFilter == null ? file.listFiles() : file.listFiles(fileFilter);
        if (fileArrListFiles == null) {
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append("Failed to list contents of ");
            stringBuffer4.append(file);
            throw new IOException(stringBuffer4.toString());
        }
        for (int i10 = 0; i10 < fileArrListFiles.length; i10++) {
            File file3 = new File(file2, fileArrListFiles[i10].getName());
            if (list == null || !list.contains(fileArrListFiles[i10].getCanonicalPath())) {
                if (fileArrListFiles[i10].isDirectory()) {
                    m26602h(fileArrListFiles[i10], file3, fileFilter, z10, list);
                } else {
                    m26603i(fileArrListFiles[i10], file3, z10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m26603i(File file, File file2, boolean z10) throws IOException {
        if (file2.exists() && file2.isDirectory()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Destination '");
            stringBuffer.append(file2);
            stringBuffer.append("' exists but is a directory");
            throw new IOException(stringBuffer.toString());
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                AbstractC6203b.m26607c(fileInputStream, fileOutputStream);
                AbstractC6203b.m26606b(fileOutputStream);
                AbstractC6203b.m26605a(fileInputStream);
                if (file.length() == file2.length()) {
                    if (z10) {
                        file2.setLastModified(file.lastModified());
                    }
                } else {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("Failed to copy full contents from '");
                    stringBuffer2.append(file);
                    stringBuffer2.append("' to '");
                    stringBuffer2.append(file2);
                    stringBuffer2.append("'");
                    throw new IOException(stringBuffer2.toString());
                }
            } catch (Throwable th) {
                AbstractC6203b.m26606b(fileOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            AbstractC6203b.m26605a(fileInputStream);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m26604j(File file) throws IOException {
        if (file.isDirectory()) {
            m26601g(file);
            return;
        }
        boolean zExists = file.exists();
        if (file.delete()) {
            return;
        }
        if (zExists) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Unable to delete file: ");
            stringBuffer.append(file);
            throw new IOException(stringBuffer.toString());
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("File does not exist: ");
        stringBuffer2.append(file);
        throw new FileNotFoundException(stringBuffer2.toString());
    }
}
