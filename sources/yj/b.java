package yj;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes9.dex */
public class b {

    /* renamed from: a */
    public a f437124a;

    /* renamed from: b */
    public final c f437125b;

    public b(c cVar) {
        this.f437125b = null;
        this.f437125b = cVar;
    }

    public static boolean a(String str) throws Throwable {
        c cVar;
        FileInputStream fileInputStream;
        if (str == null) {
            return false;
        }
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        b bVarB = b(str);
        if (bVarB == null || (cVar = bVarB.f437125b) == null) {
            return true;
        }
        try {
            byte[] bArr = {0, 0};
            File file2 = new File(str);
            if (file2.exists()) {
                String str2 = cVar.f437126d;
                int length = (int) ((file.length() - (bVarB.f437124a.f437123a + 8)) - 2);
                String str3 = null;
                str3 = null;
                str3 = null;
                str3 = null;
                FileInputStream fileInputStream2 = null;
                str3 = null;
                if (file2.exists() && length > 0) {
                    try {
                        fileInputStream = new FileInputStream(file2);
                    } catch (Exception unused) {
                        fileInputStream = null;
                    } catch (Throwable th6) {
                        th = th6;
                    }
                    try {
                        String strC = k.c(fileInputStream, 102400, 0, length, bArr);
                        fileInputStream.close();
                        try {
                            fileInputStream.close();
                        } catch (IOException unused2) {
                        }
                        str3 = strC;
                    } catch (Exception unused3) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused4) {
                            }
                        }
                        return str2.equalsIgnoreCase(str3);
                    } catch (Throwable th7) {
                        th = th7;
                        fileInputStream2 = fileInputStream;
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (IOException unused5) {
                            }
                        }
                        throw th;
                    }
                }
                return str2.equalsIgnoreCase(str3);
            }
        } catch (Exception unused6) {
        }
        return false;
    }

    public static b b(String str) {
        a aVarA;
        int i16;
        int length = 0;
        if (str != null) {
            try {
                File file = new File(str);
                if (file.exists()) {
                    length = (int) file.length();
                }
            } catch (Exception unused) {
            }
        }
        if (length >= 8 && (aVarA = a.a(c(str, length - 8, 8))) != null && (i16 = aVarA.f437123a) >= 0) {
            c cVar = new c();
            cVar.parseFrom(c(str, (length - i16) - 8, i16));
            b bVar = new b(cVar);
            bVar.f437124a = aVarA;
            return bVar;
        }
        return null;
    }

    public static byte[] c(String str, int i16, int i17) throws IOException {
        byte[] bArr = null;
        if (str == null) {
            return null;
        }
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        if (i17 == -1) {
            i17 = (int) file.length();
        }
        if (i16 < 0 || i17 <= 0) {
            return null;
        }
        if (i16 + i17 > ((int) file.length())) {
            i17 = ((int) file.length()) - i16;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
            bArr = new byte[i17];
            randomAccessFile.seek(i16);
            randomAccessFile.readFully(bArr);
            randomAccessFile.close();
            return bArr;
        } catch (Exception unused) {
            return bArr;
        }
    }
}
