package zu1;

import com.tencent.mm.sdk.platformtools.m2;
import hj3.v1;

/* loaded from: classes10.dex */
public final class b extends v1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String videoPath, gk3.b emojiFrameRetriever, int i16) {
        super(videoPath, emojiFrameRetriever);
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        kotlin.jvm.internal.o.g(emojiFrameRetriever, "emojiFrameRetriever");
        int i17 = i16 * 20;
        this.f262252k = i17;
        if (i17 > 30) {
            this.f262252k = 30;
        }
        float f16 = this.f262253l / i16;
        this.f262253l = f16;
        float f17 = 1000.0f / this.f262252k;
        this.f262254m = f17;
        if (f17 < f16) {
            this.f262254m = f16;
        }
        this.f262250i = (int) ((this.f262246e / i16) / this.f262254m);
        this.f262251j = 0;
        m2.j("MicroMsg.EmojiMixFrameSyncMgr", "init MixFrameSyncMgr,videoPath:" + videoPath + ", videoPlayRate:" + i16 + ", fps:" + this.f262245d + ", duration:" + this.f262246e + ", frameCount:" + this.f262244c + ", frameDuration:" + this.f262253l + ", targetFrameRate:" + this.f262252k + ", targetFrameCount:" + this.f262250i + ", targetFrameDuration:" + this.f262254m, null);
    }
}
