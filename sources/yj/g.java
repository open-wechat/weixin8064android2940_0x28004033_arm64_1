package yj;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;

/* loaded from: classes11.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f437141a = {77, 105, 99, 114, 111, 77, 115, 103};

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f437142b = {66, 83, 68, 73, 70, 70, 52, 48};

    public static int a(RandomAccessFile randomAccessFile, int i16, byte[] bArr, int i17, File file, int i18) throws IOException {
        boolean z16;
        int i19;
        if (randomAccessFile == null || i16 <= 0) {
            return 3;
        }
        if (file == null) {
            return 4;
        }
        if (bArr == null || i17 <= 0) {
            return 2;
        }
        int i26 = (i16 - i18) - 2;
        if (i26 <= 2) {
            return 3;
        }
        byte b16 = 0;
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr, 0, i17));
        byte[] bArr2 = new byte[8];
        dataInputStream.readFully(bArr2);
        if (Arrays.equals(f437141a, bArr2)) {
            z16 = false;
        } else {
            if (!Arrays.equals(f437142b, bArr2)) {
                throw new IOException("Unknown diff file magic: " + Arrays.toString(bArr2));
            }
            z16 = true;
        }
        long jD = i.d(dataInputStream, z16);
        long jD2 = i.d(dataInputStream, z16);
        int i27 = i26;
        int iD = (int) i.d(dataInputStream, z16);
        dataInputStream.close();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr, 0, i17);
        byteArrayInputStream.skip(32L);
        try {
            em5.c cVar = em5.c.f222167b;
            DataInputStream dataInputStream2 = new DataInputStream(cVar.a(byteArrayInputStream));
            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArr, 0, i17);
            byteArrayInputStream2.skip(jD + 32);
            try {
                em5.b bVarA = cVar.a(byteArrayInputStream2);
                ByteArrayInputStream byteArrayInputStream3 = new ByteArrayInputStream(bArr, 0, i17);
                byteArrayInputStream3.skip(jD2 + jD + 32);
                try {
                    em5.b bVarA2 = cVar.a(byteArrayInputStream3);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    int[] iArr = new int[3];
                    int i28 = 0;
                    int i29 = 0;
                    while (i28 < iD) {
                        if (z16) {
                            i19 = 2;
                            for (int i36 = b16; i36 <= 2; i36++) {
                                iArr[i36] = (int) i.d(dataInputStream2, z16);
                            }
                        } else {
                            i19 = 2;
                            for (int i37 = b16; i37 <= 2; i37++) {
                                iArr[i37] = i.c(dataInputStream2, z16);
                            }
                        }
                        int i38 = iArr[b16];
                        if (i28 + i38 > iD) {
                            fileOutputStream.close();
                            return i19;
                        }
                        byte[] bArr3 = new byte[i38];
                        if (!i.b(bVarA, bArr3, b16, i38)) {
                            fileOutputStream.close();
                            return i19;
                        }
                        int i39 = iArr[b16];
                        byte[] bArr4 = new byte[i39];
                        if (randomAccessFile.read(bArr4, b16, i39) < iArr[b16]) {
                            fileOutputStream.close();
                            return i19;
                        }
                        int i46 = b16;
                        while (i46 < iArr[b16]) {
                            int i47 = i29 + i46;
                            int i48 = i27;
                            if (i47 == i48) {
                                bArr4[i46] = b16;
                                bArr4[i46 + 1] = b16;
                            }
                            if (i47 >= 0 && i47 < i16) {
                                bArr3[i46] = (byte) (bArr3[i46] + bArr4[i46]);
                            }
                            i46++;
                            i27 = i48;
                            b16 = 0;
                        }
                        int i49 = i27;
                        fileOutputStream.write(bArr3);
                        int i56 = iArr[0];
                        int i57 = i28 + i56;
                        int i58 = i29 + i56;
                        int i59 = iArr[1];
                        if (i57 + i59 > iD) {
                            fileOutputStream.close();
                            return 2;
                        }
                        byte[] bArr5 = new byte[i59];
                        if (!i.b(bVarA2, bArr5, 0, i59)) {
                            fileOutputStream.close();
                            return 2;
                        }
                        fileOutputStream.write(bArr5);
                        fileOutputStream.flush();
                        i28 = i57 + iArr[1];
                        i29 = i58 + iArr[2];
                        randomAccessFile.seek(i29);
                        b16 = 0;
                        i27 = i49;
                    }
                    dataInputStream2.close();
                    bVarA.close();
                    bVarA2.close();
                    randomAccessFile.close();
                    fileOutputStream.close();
                    return 1;
                } catch (em5.a e16) {
                    throw new IOException(e16);
                }
            } catch (em5.a e17) {
                throw new IOException(e17);
            }
        } catch (em5.a e18) {
            throw new IOException(e18);
        }
    }

    public static int b(RandomAccessFile randomAccessFile, File file, File file2, int i16) throws IOException {
        if (randomAccessFile == null || randomAccessFile.length() <= 0) {
            return 3;
        }
        if (file == null) {
            return 4;
        }
        if (file2 == null || file2.length() <= 0) {
            return 2;
        }
        int length = (int) file2.length();
        byte[] bArr = new byte[length];
        FileInputStream fileInputStream = new FileInputStream(file2);
        try {
            i.b(fileInputStream, bArr, 0, length);
            int iA = a(randomAccessFile, (int) randomAccessFile.length(), bArr, length, file, i16);
            fileInputStream.close();
            return iA;
        } catch (Throwable th6) {
            try {
                fileInputStream.close();
            } catch (Throwable th7) {
                th6.addSuppressed(th7);
            }
            throw th6;
        }
    }
}
