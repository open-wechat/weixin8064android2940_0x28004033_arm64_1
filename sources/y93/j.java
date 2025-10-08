package y93;

import com.tencent.mm.sdk.platformtools.m2;
import iv0.v;

/* loaded from: classes9.dex */
public abstract class j {
    public static boolean a(String str) {
        v vVarC = e.c(h.b(str));
        if (vVarC != null) {
            return i.b(str) && i.c(str) > 0 && vVarC.f272634e == 1;
        }
        m2.e("MicroMsg.Audio.IndexBitMgr", "isQQAudioCacheValid pMusic is null!'", null);
        return false;
    }
}
