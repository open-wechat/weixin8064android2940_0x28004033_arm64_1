package z91;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.media.record.record_imp.RecordParam;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes12.dex */
public abstract class e {
    public static boolean a(RecordParam recordParam) {
        return !TextUtils.isEmpty(recordParam.f80895h) && recordParam.f80891d >= 0 && recordParam.f80894g > 0 && recordParam.f80892e > 0 && recordParam.f80893f > 0;
    }

    public static void b(RecordParam recordParam) {
        m2.j("MicroMsg.Record.RecordParamCompatibility", "recordParam duration:%d, numberOfChannels:%d, sampleRate:%d, encodeBitRate:%d", Integer.valueOf(recordParam.f80891d), Integer.valueOf(recordParam.f80893f), Integer.valueOf(recordParam.f80892e), Integer.valueOf(recordParam.f80894g));
        int i16 = recordParam.f80891d;
        if (i16 <= 0) {
            recordParam.f80891d = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        } else if (i16 >= 600000) {
            recordParam.f80891d = 600000;
        }
        int i17 = recordParam.f80893f;
        if (i17 < 1 && i17 > 2) {
            recordParam.f80893f = 2;
        }
        int i18 = recordParam.f80892e;
        if (i18 > 48000) {
            recordParam.f80892e = 48000;
        } else if (i18 < 8000) {
            recordParam.f80892e = 8000;
        }
        int i19 = recordParam.f80894g;
        if (i19 > 320000) {
            recordParam.f80894g = 320000;
        } else if (i19 < 16000) {
            recordParam.f80894g = 16000;
        }
    }
}
