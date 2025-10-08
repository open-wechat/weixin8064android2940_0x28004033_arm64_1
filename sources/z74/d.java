package z74;

import com.tencent.mm.audio.mix.decode.IDecodeCallback;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: classes8.dex */
public final class d implements IDecodeCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ByteArrayOutputStream f442433a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f442434b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f442435c;

    public d(ByteArrayOutputStream byteArrayOutputStream, int i16, long j16) {
        this.f442433a = byteArrayOutputStream;
        this.f442434b = i16;
        this.f442435c = j16;
    }

    @Override // com.tencent.mm.audio.mix.decode.IDecodeCallback
    public final boolean onDecodeData(byte[] bArr, int i16, boolean z16) throws IOException {
        long j16 = this.f442435c;
        ByteArrayOutputStream byteArrayOutputStream = this.f442433a;
        if (z16) {
            if (bArr != null) {
                byteArrayOutputStream.write(bArr);
            }
            m2.j("MicroMsg.TingAudioDecoder", "onDecodeData decodeEnd cost:" + (System.currentTimeMillis() - j16) + ", size:" + byteArrayOutputStream.size(), null);
            return true;
        }
        if (bArr != null && i16 != 0) {
            byteArrayOutputStream.write(bArr);
            if (byteArrayOutputStream.size() >= this.f442434b) {
                m2.j("MicroMsg.TingAudioDecoder", "onDecodeData end cost:" + (System.currentTimeMillis() - j16) + ", size:" + byteArrayOutputStream.size(), null);
                return true;
            }
        }
        return false;
    }
}
