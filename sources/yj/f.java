package yj;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.zip.ZipException;

/* loaded from: classes11.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final o f437137a = new o(84298576);

    /* renamed from: b, reason: collision with root package name */
    public static final o f437138b = new o(50613072);

    /* renamed from: c, reason: collision with root package name */
    public static int f437139c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static final o f437140d = new o(101010256);

    public static byte[] a(byte[] bArr) throws IOException {
        if (bArr == null) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        o oVar = f437137a;
        oVar.a();
        byte[] bArr2 = new byte[4];
        byteBufferWrap.get(bArr2);
        if (oVar.equals(new o(bArr2))) {
            return bArr;
        }
        o oVar2 = f437138b;
        if (oVar2.equals(new o(bArr2))) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(oVar2.a());
        int length = bArr.length;
        byteArrayOutputStream.write(new byte[]{(byte) (length & 255), (byte) ((length & 65280) >> 8)});
        byteArrayOutputStream.write(bArr);
        return byteArrayOutputStream.toByteArray();
    }

    public static String b(File file) {
        RandomAccessFile randomAccessFile;
        System.err.println("enter getSecurityCode");
        RandomAccessFile randomAccessFile2 = null;
        if (file == null) {
            return null;
        }
        System.err.println("apkFile filename:" + file.getName());
        try {
            randomAccessFile = new RandomAccessFile(file, "r");
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            byte[] bArrC = c(randomAccessFile);
            if (bArrC == null) {
                System.err.println("null == readComment");
                System.err.println("exit");
                randomAccessFile.close();
                System.err.println("exit getSecurityCode");
                return null;
            }
            e eVar = new e(null);
            eVar.a(bArrC);
            String property = eVar.f437135a.getProperty("apkSecurityCode");
            randomAccessFile.close();
            System.err.println("exit getSecurityCode");
            return property;
        } catch (Throwable th7) {
            th = th7;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                randomAccessFile2.close();
            }
            System.err.println("exit getSecurityCode");
            throw th;
        }
    }

    public static byte[] c(RandomAccessFile randomAccessFile) throws IOException {
        boolean z16;
        long length = randomAccessFile.length() - 22;
        randomAccessFile.seek(length);
        byte[] bArrA = f437140d.a();
        int i16 = randomAccessFile.read();
        while (true) {
            if (i16 == -1) {
                z16 = false;
                break;
            }
            if (i16 == bArrA[0] && randomAccessFile.read() == bArrA[1] && randomAccessFile.read() == bArrA[2] && randomAccessFile.read() == bArrA[3]) {
                z16 = true;
                break;
            }
            length--;
            randomAccessFile.seek(length);
            i16 = randomAccessFile.read();
        }
        if (!z16) {
            System.err.println("archive is not a ZIP archive");
            throw new ZipException("archive is not a ZIP archive");
        }
        long j16 = length + 16 + 4;
        randomAccessFile.seek(j16);
        if (f437139c != j16) {
            f437139c = (int) j16;
        }
        byte[] bArr = new byte[2];
        randomAccessFile.readFully(bArr);
        PrintStream printStream = System.err;
        StringBuilder sb6 = new StringBuilder("readComment:length bytes data = ");
        StringBuilder sb7 = new StringBuilder();
        for (int i17 = 0; i17 < 2; i17++) {
            sb7.append((int) bArr[i17]);
            sb7.append(",");
        }
        sb6.append(sb7.toString());
        printStream.println(sb6.toString());
        int i18 = ((bArr[1] << 8) & 65280) + (bArr[0] & 255);
        if (i18 == 0) {
            return null;
        }
        byte[] bArr2 = new byte[i18];
        randomAccessFile.read(bArr2);
        return bArr2;
    }

    public static void d(File file, String str) throws Throwable {
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            try {
                byte[] bArrA = a(c(randomAccessFile2));
                e eVar = new e(null);
                eVar.a(bArrA);
                eVar.f437135a.setProperty("apkSecurityCode", str);
                byte[] bArrB = eVar.b();
                randomAccessFile2.seek(f437139c);
                int length = bArrB.length;
                randomAccessFile2.write(new byte[]{(byte) (length & 255), (byte) ((length & 65280) >> 8)});
                randomAccessFile2.write(bArrB);
                randomAccessFile2.setLength(f437139c + bArrB.length + 2);
                System.err.println("file length is = " + randomAccessFile2.length());
                randomAccessFile2.close();
                System.err.println("exit writeSecurityCode");
            } catch (Throwable th6) {
                th = th6;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                System.err.println("exit writeSecurityCode");
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }
}
