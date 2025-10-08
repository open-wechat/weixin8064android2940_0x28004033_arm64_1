package zc1;

import android.content.res.AssetFileDescriptor;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.nio.ByteBuffer;

/* loaded from: classes6.dex */
public abstract class h {
    public static byte[] a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return new byte[0];
        }
        if (!byteBuffer.isDirect()) {
            return byteBuffer.array();
        }
        int iPosition = byteBuffer.position();
        byteBuffer.position(0);
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return bArr;
    }

    public static byte[] b(InputStream inputStream) {
        return c(inputStream, 0L, -1L);
    }

    public static byte[] c(InputStream inputStream, long j16, long j17) throws Throwable {
        Throwable th6;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            try {
                int iAvailable = inputStream.available();
                if (iAvailable < 0) {
                    byte[] bArr2 = new byte[0];
                    try {
                        inputStream.close();
                    } catch (Exception e16) {
                        m2.e("MicroMsg.AppBrandIOUtil", "convertStreamToByteArray close: " + e16, null);
                    }
                    return bArr2;
                }
                if ((j16 + j17) - 1 > iAvailable - 1) {
                    byte[] bArr3 = new byte[0];
                    try {
                        inputStream.close();
                    } catch (Exception e17) {
                        m2.e("MicroMsg.AppBrandIOUtil", "convertStreamToByteArray close: " + e17, null);
                    }
                    return bArr3;
                }
                long j18 = iAvailable;
                if (j17 >= 0) {
                    j18 = j17;
                }
                inputStream.skip(j16);
                int i16 = 0;
                while (true) {
                    long j19 = i16;
                    if (j19 >= j18) {
                        break;
                    }
                    try {
                        int i17 = inputStream.read(bArr, 0, 16384);
                        if (i17 == -1) {
                            break;
                        }
                        int iMin = (int) Math.min(i17, j18 - j19);
                        byteArrayOutputStream.write(bArr, 0, iMin);
                        i16 += iMin;
                    } catch (Exception e18) {
                        e = e18;
                        m2.e("MicroMsg.AppBrandIOUtil", "convertStreamToByteArray: " + e, null);
                        byte[] bArr4 = new byte[0];
                        try {
                            inputStream.close();
                        } catch (Exception e19) {
                            m2.e("MicroMsg.AppBrandIOUtil", "convertStreamToByteArray close: " + e19, null);
                        }
                        return bArr4;
                    }
                }
                byteArrayOutputStream.flush();
                try {
                    inputStream.close();
                } catch (Exception e26) {
                    m2.e("MicroMsg.AppBrandIOUtil", "convertStreamToByteArray close: " + e26, null);
                }
                return byteArrayOutputStream.toByteArray();
            } catch (Exception e27) {
                e = e27;
            } catch (Throwable th7) {
                th = th7;
                th6 = th;
                try {
                    inputStream.close();
                    throw th6;
                } catch (Exception e28) {
                    m2.e("MicroMsg.AppBrandIOUtil", "convertStreamToByteArray close: " + e28, null);
                    throw th6;
                }
            }
        } catch (Throwable th8) {
            th = th8;
            th6 = th;
            inputStream.close();
            throw th6;
        }
    }

    public static String d(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        char[] cArr = new char[16384];
        StringWriter stringWriter = new StringWriter();
        while (true) {
            try {
                try {
                    int i16 = inputStreamReader.read(cArr);
                    if (-1 == i16) {
                        x8.v1(inputStreamReader);
                        x8.v1(inputStream);
                        return stringWriter.toString();
                    }
                    stringWriter.write(cArr, 0, i16);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrandIOUtil", "convertStreamToString: read, %s", e16.getMessage());
                    x8.v1(inputStreamReader);
                    x8.v1(inputStream);
                    return "";
                }
            } catch (Throwable th6) {
                x8.v1(inputStreamReader);
                x8.v1(inputStream);
                throw th6;
            }
        }
    }

    public static String e(String str) throws IOException {
        InputStream inputStreamOpen;
        try {
            inputStreamOpen = a3.f181960a.getAssets().open(str);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.AppBrandIOUtil", "openRead file( %s ) failed, exp = %s", str, c4.c(e16));
            inputStreamOpen = null;
        }
        return inputStreamOpen == null ? "" : d(inputStreamOpen);
    }

    public static String f(AssetFileDescriptor assetFileDescriptor) throws IOException {
        if (assetFileDescriptor == null) {
            return "";
        }
        try {
            FileInputStream fileInputStreamCreateInputStream = assetFileDescriptor.createInputStream();
            try {
                String strD = d(fileInputStreamCreateInputStream);
                if (fileInputStreamCreateInputStream != null) {
                    fileInputStreamCreateInputStream.close();
                }
                return strD;
            } finally {
            }
        } catch (IOException e16) {
            m2.e("MicroMsg.AppBrandIOUtil", "openReadFdAsString(%s) createInputStream get exception %s", assetFileDescriptor, e16);
            return "";
        }
    }
}
