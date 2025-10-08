package yj;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipFile;

/* loaded from: classes11.dex */
public abstract class i {
    public static void a(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            if (obj instanceof ZipFile) {
                ((ZipFile) obj).close();
                return;
            }
            if (obj instanceof Closeable) {
                ((Closeable) obj).close();
            } else {
                if (obj instanceof AutoCloseable) {
                    ((AutoCloseable) obj).close();
                    return;
                }
                throw new IllegalArgumentException("Object " + obj + " is not closable.");
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean b(InputStream inputStream, byte[] bArr, int i16, int i17) throws IOException {
        int i18 = 0;
        while (i18 < i17) {
            int i19 = inputStream.read(bArr, i16 + i18, i17 - i18);
            if (i19 < 0) {
                return false;
            }
            i18 += i19;
        }
        return true;
    }

    public static int c(InputStream inputStream, boolean z16) {
        int i16 = inputStream.read() & 255;
        int i17 = inputStream.read() & 255;
        int i18 = inputStream.read() & 255;
        int i19 = inputStream.read() & 255;
        if (!z16) {
            return (i19 << 0) | (i16 << 24) | (i17 << 16) | (i18 << 8);
        }
        int i26 = ((i19 & 127) << 24) | (i18 << 16) | (i17 << 8) | (i16 << 0);
        return (i19 & 128) != 0 ? -i26 : i26;
    }

    public static long d(InputStream inputStream, boolean z16) {
        int i16 = inputStream.read() & 255;
        int i17 = inputStream.read() & 255;
        int i18 = inputStream.read() & 255;
        int i19 = inputStream.read() & 255;
        int i26 = inputStream.read() & 255;
        int i27 = inputStream.read() & 255;
        int i28 = inputStream.read() & 255;
        int i29 = inputStream.read() & 255;
        if (!z16) {
            return (i17 << 48) | (i16 << 56) | (i18 << 40) | (i19 << 32) | (i26 << 24) | (i27 << 16) | (i28 << 8) | (i29 << 0);
        }
        long j16 = (i27 << 40) | ((i29 & 127) << 56) | (i28 << 48) | (i26 << 32) | (i19 << 24) | (i18 << 16) | (i17 << 8) | (i16 << 0);
        return (i29 & 128) != 0 ? -j16 : j16;
    }
}
