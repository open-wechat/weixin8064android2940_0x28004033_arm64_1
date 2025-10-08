package yt;

import android.content.Context;
import android.os.Bundle;
import gf5.vc0;

/* loaded from: classes9.dex */
public interface j2 {
    static void a(j2 j2Var, Context context, Bundle bundle, vc0 vc0Var, vj.a aVar, x74.e eVar, Boolean bool, di5.a aVar2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToBizAudioFlutterActivity");
        }
        Bundle bundle2 = (i16 & 2) != 0 ? null : bundle;
        vc0 enterScene = (i16 & 4) != 0 ? vc0.TingScene_UnDefined : vc0Var;
        vj.a aVar3 = (i16 & 8) != 0 ? vj.a.f382938d : aVar;
        Boolean bool2 = (i16 & 32) != 0 ? Boolean.FALSE : bool;
        di5.a aVar4 = (i16 & 64) != 0 ? null : aVar2;
        cf1.a0 a0Var = (cf1.a0) j2Var;
        a0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAudioRouter", "goToBizAudioFlutterActivity, enterScene: " + enterScene, null);
        kotlinx.coroutines.l.d(a0Var, null, null, new cf1.v(a0Var, enterScene, bool2, aVar3, context, bundle2, aVar4, null), 3, null);
    }
}
