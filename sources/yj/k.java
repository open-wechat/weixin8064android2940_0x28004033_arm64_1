package yj;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes8.dex */
public abstract class k {
    public static final String a(InputStream inputStream, int i16) throws NoSuchAlgorithmException, IOException {
        int i17;
        if (inputStream != null && i16 > 0) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                StringBuilder sb6 = new StringBuilder(32);
                byte[] bArr = new byte[i16];
                while (true) {
                    int i18 = inputStream.read(bArr);
                    if (i18 == -1) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i18);
                }
                for (byte b16 : messageDigest.digest()) {
                    sb6.append(Integer.toString((b16 & 255) + 256, 16).substring(1));
                }
                return sb6.toString();
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static String b(String str) throws Throwable {
        FileInputStream fileInputStream;
        long length;
        FileInputStream fileInputStream2 = null;
        if (str == null) {
            return null;
        }
        File file = new File(str);
        if (!file.exists() || !file.exists()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
            length = 102400;
        } catch (Exception unused) {
            fileInputStream = null;
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            if (length > file.length()) {
                length = file.length();
            }
            String strA = a(fileInputStream, (int) length);
            fileInputStream.close();
            try {
                fileInputStream.close();
            } catch (IOException unused2) {
            }
            return strA;
        } catch (Exception unused3) {
            if (fileInputStream == null) {
                return null;
            }
            try {
                fileInputStream.close();
                return null;
            } catch (IOException unused4) {
                return null;
            }
        } catch (Throwable th7) {
            fileInputStream2 = fileInputStream;
            th = th7;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused5) {
                }
            }
            throw th;
        }
    }

    public static final String c(InputStream inputStream, int i16, int i17, int i18, byte[] bArr) throws NoSuchAlgorithmException, IOException {
        if (inputStream != null && i16 > 0 && i17 >= 0 && i18 > 0) {
            long j16 = i17;
            try {
                if (inputStream.skip(j16) < j16) {
                    return null;
                }
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                StringBuilder sb6 = new StringBuilder(32);
                byte[] bArr2 = new byte[i16];
                int i19 = 0;
                while (true) {
                    int i26 = inputStream.read(bArr2);
                    if (i26 == -1 || i19 >= i18) {
                        break;
                    }
                    int i27 = i19 + i26;
                    if (i27 <= i18) {
                        messageDigest.update(bArr2, 0, i26);
                        i19 = i27;
                    } else {
                        messageDigest.update(bArr2, 0, i18 - i19);
                        i19 = i18;
                    }
                }
                if (bArr != null && bArr.length > 0) {
                    messageDigest.update(bArr);
                }
                for (byte b16 : messageDigest.digest()) {
                    sb6.append(Integer.toString((b16 & 255) + 256, 16).substring(1));
                }
                return sb6.toString();
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static final String d(byte[] bArr) throws NoSuchAlgorithmException {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr2 = new char[bArrDigest.length * 2];
            int i16 = 0;
            for (byte b16 : bArrDigest) {
                int i17 = i16 + 1;
                cArr2[i16] = cArr[(b16 >>> 4) & 15];
                i16 = i17 + 1;
                cArr2[i17] = cArr[b16 & 15];
            }
            return new String(cArr2);
        } catch (Exception unused) {
            return null;
        }
    }
}
