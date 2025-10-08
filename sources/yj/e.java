package yj;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.ProtocolException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Properties;

/* loaded from: classes11.dex */
public class e {

    /* renamed from: a */
    public final Properties f437135a = new Properties();

    /* renamed from: b */
    public byte[] f437136b;

    public e(d dVar) {
    }

    public void a(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        o oVar = f.f437137a;
        oVar.a();
        byte[] bArr2 = new byte[4];
        byteBufferWrap.get(bArr2);
        System.out.println("securityPart: " + new o(bArr2).f437152d);
        boolean zEquals = oVar.equals(new o(bArr2));
        o oVar2 = f.f437138b;
        if (!zEquals) {
            if (!oVar2.equals(new o(bArr2))) {
                throw new ProtocolException("unknow protocl [" + Arrays.toString(bArr) + "]");
            }
            oVar2.a();
            if (bArr.length - 4 <= 2) {
                System.err.println("data.length - oriMarkLength <= 2");
                return;
            }
            byte[] bArr3 = new byte[2];
            byteBufferWrap.get(bArr3);
            int i16 = ((bArr3[1] << 8) & 65280) + (bArr3[0] & 255);
            if ((bArr.length - 4) - 2 < i16) {
                System.err.println("data.length - oriMarkLength - 2 < len");
                System.err.println("exit");
                return;
            } else {
                byte[] bArr4 = new byte[i16];
                this.f437136b = bArr4;
                byteBufferWrap.get(bArr4);
                return;
            }
        }
        if (bArr.length - 4 <= 2) {
            System.err.println("data.length - securityMarkLength <= 2");
            return;
        }
        byte[] bArr5 = new byte[2];
        byteBufferWrap.get(bArr5);
        int i17 = ((bArr5[1] << 8) & 65280) + (bArr5[0] & 255);
        if ((bArr.length - 4) - 2 < i17) {
            System.err.println("data.length - securityMarkLength - 2 < len");
            System.err.println("exit");
            return;
        }
        byte[] bArr6 = new byte[i17];
        byteBufferWrap.get(bArr6);
        this.f437135a.load(new ByteArrayInputStream(bArr6));
        int length = ((bArr.length - 4) - i17) - 2;
        if (length > 0) {
            oVar2.a();
            byte[] bArr7 = new byte[4];
            byteBufferWrap.get(bArr7);
            if (oVar2.equals(new o(bArr7))) {
                int i18 = length - 4;
                if (i18 <= 2) {
                    System.err.println("data.length - oriMarkLength <= 2");
                    return;
                }
                byte[] bArr8 = new byte[2];
                byteBufferWrap.get(bArr8);
                int i19 = ((bArr8[1] << 8) & 65280) + (bArr8[0] & 255);
                if (i18 - 2 < i19) {
                    System.err.println("data.length - oriMarkLength - 2 < len");
                    System.err.println("exit");
                } else {
                    byte[] bArr9 = new byte[i19];
                    this.f437136b = bArr9;
                    byteBufferWrap.get(bArr9);
                }
            }
        }
    }

    public byte[] b() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Properties properties = this.f437135a;
        if (properties.size() > 0) {
            byteArrayOutputStream.write(new byte[]{(byte) (84298576 & 255), (byte) ((84298576 & 65280) >> 8), (byte) ((84298576 & 16711680) >> 16), (byte) ((84298576 & 4278190080L) >> 24)});
            String str = "";
            for (Object obj : properties.keySet()) {
                str = str + obj + "=" + properties.getProperty((String) obj) + APLogFileUtil.SEPARATOR_LINE;
            }
            byte[] bytes = str.getBytes();
            int length = bytes.length;
            byteArrayOutputStream.write(new byte[]{(byte) (length & 255), (byte) ((length & 65280) >> 8)});
            byteArrayOutputStream.write(bytes);
        }
        byte[] bArr = this.f437136b;
        if (bArr != null && bArr.length > 0) {
            byteArrayOutputStream.write(new byte[]{(byte) (50613072 & 255), (byte) ((50613072 & 65280) >> 8), (byte) ((50613072 & 16711680) >> 16), (byte) ((50613072 & 4278190080L) >> 24)});
            int length2 = this.f437136b.length;
            byteArrayOutputStream.write(new byte[]{(byte) (length2 & 255), (byte) ((length2 & 65280) >> 8)});
            byteArrayOutputStream.write(this.f437136b);
        }
        return byteArrayOutputStream.toByteArray();
    }
}
