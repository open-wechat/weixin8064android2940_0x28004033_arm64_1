package y91;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.wxmm.v2encoder;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes11.dex */
public class h extends g {

    /* renamed from: h, reason: collision with root package name */
    public int f432969h;

    /* renamed from: i, reason: collision with root package name */
    public int f432970i;

    @Override // y91.g, y91.e
    public void close() throws IOException {
        super.close();
        try {
            e();
        } catch (IOException e16) {
            m2.o("Luggage.PCMAudioEncoder", "", e16);
        }
    }

    public final void e() throws IOException {
        RandomAccessFile randomAccessFileC = w6.C(this.f432968g.o(), true);
        randomAccessFileC.seek(0L);
        int i16 = this.f432969h;
        int i17 = this.f432970i;
        long jZ = 36 + this.f432968g.z();
        long j16 = i16;
        long j17 = ((i16 * 16) * i17) / 8;
        randomAccessFileC.write(new byte[]{82, 73, 70, 70, (byte) (jZ & 255), (byte) ((jZ >> 8) & 255), (byte) ((jZ >> 16) & 255), (byte) ((jZ >> 24) & 255), 87, 65, 86, 69, 102, 109, 116, 32, v2encoder.enumCODEC_vcodec2, 0, 0, 0, 1, 0, (byte) i17, 0, (byte) (j16 & 255), (byte) ((j16 >> 8) & 255), (byte) ((j16 >> 16) & 255), (byte) ((j16 >> 24) & 255), (byte) (j17 & 255), (byte) ((j17 >> 8) & 255), (byte) ((j17 >> 16) & 255), (byte) ((j17 >> 24) & 255), (byte) (i17 * 2), 0, v2encoder.enumCODEC_vcodec2, 0, 100, 97, 116, 97, (byte) (r5 & 255), (byte) ((r5 >> 8) & 255), (byte) ((r5 >> 16) & 255), (byte) ((r5 >> 24) & 255)});
        randomAccessFileC.close();
    }

    @Override // y91.g, y91.e
    public boolean init(String str, int i16, int i17, int i18) {
        this.f432969h = i16;
        this.f432970i = i17;
        super.init(str, i16, i17, i18);
        return true;
    }
}
