package y91;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.appbrand.media.encode.Mp3EncodeJni;
import com.tencent.mm.plugin.appbrand.media.record.m0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes11.dex */
public class f extends c {

    /* renamed from: f, reason: collision with root package name */
    public byte[] f432964f;

    /* renamed from: g, reason: collision with root package name */
    public OutputStream f432965g;

    /* renamed from: h, reason: collision with root package name */
    public int f432966h = 2;

    @Override // y91.e
    public boolean a(boolean z16, byte[] bArr, int i16) throws IOException {
        int i17 = this.f432960b;
        if (i17 <= 0) {
            m2.e("MicroMsg.Record.MP3AudioEncoder", "mMinBufferSize %d is invalid", Integer.valueOf(i17));
            return false;
        }
        if (this.f432965g == null) {
            m2.e("MicroMsg.Record.MP3AudioEncoder", "mFileOutputStream is null", null);
            return false;
        }
        if (this.f432964f == null) {
            int i18 = (int) ((i17 * r2 * 1.25d) + 7200.0d);
            m2.j("MicroMsg.Record.MP3AudioEncoder", "channelCnt:%d, mMinBufferSize:%d, size:%d, ", Integer.valueOf(this.f432966h), Integer.valueOf(this.f432960b), Integer.valueOf(i18));
            this.f432964f = new byte[i18];
        }
        int i19 = i16 / 2;
        short[] sArr = new short[i19];
        for (int i26 = 0; i26 < i19; i26++) {
            int i27 = i26 * 2;
            sArr[i26] = (short) (((bArr[i27 + 1] & 255) << 8) | (bArr[i27] & 255));
        }
        int iEncode = Mp3EncodeJni.encode(sArr, sArr, i19, this.f432964f);
        if (iEncode <= 0) {
            m2.e("MicroMsg.Record.MP3AudioEncoder", "Mp3EncodeJni encode fail, encodedSize:%d", Integer.valueOf(iEncode));
            return false;
        }
        try {
            this.f432965g.write(this.f432964f, 0, iEncode);
            b(this.f432964f, iEncode, false);
            return true;
        } catch (IOException e16) {
            m2.n("MicroMsg.Record.MP3AudioEncoder", e16, "encode write", new Object[0]);
            m0.a(20);
            return false;
        }
    }

    @Override // y91.e
    public void close() throws IOException {
        m2.j("MicroMsg.Record.MP3AudioEncoder", "close", null);
        Mp3EncodeJni.close();
        OutputStream outputStream = this.f432965g;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e16) {
                m2.n("MicroMsg.Record.MP3AudioEncoder", e16, "close", new Object[0]);
                m0.a(20);
            }
            this.f432965g = null;
        }
    }

    @Override // y91.e
    public void flush() throws IOException {
        byte[] bArr;
        m2.j("MicroMsg.Record.MP3AudioEncoder", "flush", null);
        if (this.f432965g == null || (bArr = this.f432964f) == null) {
            m2.e("MicroMsg.Record.MP3AudioEncoder", "flush, mFileOutputStream or mMp3Buffer is null", null);
            return;
        }
        int iFlush = Mp3EncodeJni.flush(bArr);
        if (iFlush <= 0) {
            m2.e("MicroMsg.Record.MP3AudioEncoder", "flush fail, flushResult:%d", Integer.valueOf(iFlush));
            return;
        }
        try {
            this.f432965g.write(this.f432964f, 0, iFlush);
            b(this.f432964f, iFlush, true);
        } catch (IOException e16) {
            m2.n("MicroMsg.Record.MP3AudioEncoder", e16, "flush write", new Object[0]);
            m0.a(20);
        }
    }

    @Override // y91.e
    public boolean init(String str, int i16, int i17, int i18) {
        m2.j("MicroMsg.Record.MP3AudioEncoder", "init, filePath:%s, sampleRate:%d, channelCount:%d, bitRate:%d", str, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        this.f432966h = i17;
        int iInit = Mp3EncodeJni.init(i16, i17, i16, i18 / 1000, 5);
        m2.j("MicroMsg.Record.MP3AudioEncoder", "Mp3EncodeJni.init ret :%d", Integer.valueOf(iInit));
        if (iInit == -1) {
            m0.a(17);
            return false;
        }
        m2.j("MicroMsg.Record.MP3AudioEncoder", "lame MPEG version:%d", Integer.valueOf(Mp3EncodeJni.getVersion()));
        try {
            this.f432965g = w6.L(str, false);
            return true;
        } catch (FileNotFoundException e16) {
            m2.n("MicroMsg.Record.MP3AudioEncoder", e16, APMidasPluginInfo.LAUNCH_INTERFACE_INIT, new Object[0]);
            m0.a(18);
            return false;
        }
    }
}
