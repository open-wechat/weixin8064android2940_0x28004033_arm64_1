package yy0;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.tav.decoder.EncoderWriter;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes6.dex */
public class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f440432d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f440433e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f440434f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f440435g;

    public k1(String str, String str2, boolean z16, int i16) {
        this.f440432d = str;
        this.f440433e = str2;
        this.f440434f = z16;
        this.f440435g = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        String str = this.f440432d;
        boolean zK0 = x8.K0(str);
        String str2 = this.f440433e;
        if (zK0 || x8.K0(str2)) {
            m2.e("MicroMsg.StackReportUploader", "uploadFile param err file:%s  user:%s", str, str2);
            return;
        }
        int iL = (int) w6.l(str);
        if (iL <= 0) {
            m2.e("MicroMsg.StackReportUploader", "uploadFile err len file:%s len:%d", str, Integer.valueOf(iL));
            return;
        }
        boolean z16 = this.f440434f;
        int i16 = this.f440435g;
        if (iL <= 128000) {
            if (l1.b(w6.O(str, 0, -1), str, str2, i16) && z16) {
                w6.f(str);
                return;
            }
            return;
        }
        int i17 = (iL / 127988) + 1;
        byte[] bArr = new byte[EncoderWriter.OUTPUT_AUDIO_BIT_RATE];
        int iCurrentTimeMillis = (int) System.currentTimeMillis();
        InputStream inputStreamF = null;
        try {
            try {
                inputStreamF = w6.F(str);
                int i18 = 0;
                while (true) {
                    if (i18 < i17) {
                        int i19 = inputStreamF.read(bArr, 12, 127988);
                        if (i19 < 0) {
                            m2.e("MicroMsg.StackReportUploader", "uploadFile read failed file:%s", str);
                            break;
                        }
                        l1.a(iCurrentTimeMillis, bArr, 0);
                        l1.a(i18, bArr, 4);
                        l1.a(i19, bArr, 8);
                        if (i19 < 127988) {
                            int i26 = i19 + 12;
                            byte[] bArr2 = new byte[i26];
                            System.arraycopy(bArr, 0, bArr2, 0, i26);
                            l1.b(bArr2, str, str2, i16);
                        } else {
                            l1.b(bArr, str, str2, i16);
                        }
                        i18++;
                    } else {
                        if (z16) {
                            w6.f(str);
                        }
                        if (inputStreamF == null) {
                            return;
                        }
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.StackReportUploader", "exception:%s", c4.c(e16));
                m2.e("MicroMsg.StackReportUploader", "uploadFile read except file:%s", str);
                if (0 == 0) {
                    return;
                }
            }
            try {
                inputStreamF.close();
            } catch (Exception unused) {
            }
        } catch (Throwable th6) {
            if (0 != 0) {
                try {
                    inputStreamF.close();
                } catch (Exception unused2) {
                }
            }
            throw th6;
        }
    }
}
