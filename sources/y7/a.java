package y7;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import w7.g;

/* loaded from: classes8.dex */
public abstract class a {
    public static ByteBuffer a(InputStream inputStream, boolean z16) throws IOException {
        if (!z16 && !inputStream.markSupported()) {
            if (!inputStream.markSupported()) {
                inputStream = inputStream instanceof FileInputStream ? new b((FileInputStream) inputStream) : new BufferedInputStream(inputStream);
            }
            inputStream.mark(8388608);
        }
        if (inputStream == null) {
            return null;
        }
        byte[] bArr = new byte[10000];
        int iCapacity = 100000;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(100000);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        int i16 = 0;
        int i17 = 0;
        while (true) {
            try {
                try {
                    int i18 = inputStream.read(bArr);
                    i16 += i18;
                    if (i16 > iCapacity) {
                        byteBufferAllocateDirect = b(byteBufferAllocateDirect);
                        iCapacity = byteBufferAllocateDirect.capacity();
                    }
                    if (i18 < 0) {
                        break;
                    }
                    byteBufferAllocateDirect.position(i17);
                    byteBufferAllocateDirect.put(bArr, 0, i18);
                    i17 += i18;
                } catch (IOException e16) {
                    g.c("Ni.ByteBufferUtil", e16, "hy: allocateByteBufferFromStream IOException", new Object[0]);
                    try {
                        if (z16) {
                            inputStream.close();
                        } else {
                            inputStream.reset();
                        }
                    } catch (Exception e17) {
                        g.c("Ni.ByteBufferUtil", e17, "hy: exception in finally!", new Object[0]);
                    }
                    return null;
                } catch (BufferOverflowException e18) {
                    g.c("Ni.ByteBufferUtil", e18, "hy: allocateByteBufferFromStream BufferOverflowException", new Object[0]);
                    try {
                        if (z16) {
                            inputStream.close();
                        } else {
                            inputStream.reset();
                        }
                    } catch (Exception e19) {
                        g.c("Ni.ByteBufferUtil", e19, "hy: exception in finally!", new Object[0]);
                    }
                }
            } catch (Throwable th6) {
                try {
                    if (z16) {
                        inputStream.close();
                    } else {
                        inputStream.reset();
                    }
                } catch (Exception e26) {
                    g.c("Ni.ByteBufferUtil", e26, "hy: exception in finally!", new Object[0]);
                }
                throw th6;
            }
        }
        byteBufferAllocateDirect.position(0);
        try {
            if (z16) {
                inputStream.close();
            } else {
                inputStream.reset();
            }
        } catch (Exception e27) {
            g.c("Ni.ByteBufferUtil", e27, "hy: exception in finally!", new Object[0]);
        }
        return byteBufferAllocateDirect;
    }

    public static ByteBuffer b(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer.capacity() + 100000);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        byteBuffer.position(0);
        byteBufferAllocateDirect.put(byteBuffer);
        return byteBufferAllocateDirect;
    }
}
