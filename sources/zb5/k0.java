package zb5;

import g32.i4;
import i62.r0;
import wq4.a02;
import wq4.al2;
import wq4.i12;
import wq4.kg1;
import wq4.lh1;
import wq4.nu1;
import wq4.qg1;
import wq4.rq0;

/* loaded from: classes3.dex */
public interface k0 extends bv4.m {
    static com.tencent.mm.modelbase.i y3(k0 k0Var, rq0 rq0Var, String str, byte[] bArr, long j16, long j17, String nonceId, int i16, boolean z16, int i17, lh1 lh1Var, int i18, al2 al2Var, String str2, j0 callback, String str3, kg1 kg1Var, a02 a02Var, boolean z17, nu1 nu1Var, i12 i12Var, long j18, qg1 qg1Var, int i19, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createCgiFinderGetLiveMsg");
        }
        int i26 = (i19 & 256) != 0 ? 0 : i17;
        lh1 lh1Var2 = (i19 & 512) != 0 ? null : lh1Var;
        int i27 = (i19 & 1024) != 0 ? 4 : i18;
        al2 contextObj = (i19 & 2048) != 0 ? new al2() : al2Var;
        String str4 = (i19 & 4096) != 0 ? null : str2;
        a02 a02Var2 = (65536 & i19) != 0 ? null : a02Var;
        boolean z18 = (131072 & i19) != 0 ? false : z17;
        nu1 nu1Var2 = (262144 & i19) != 0 ? null : nu1Var;
        i12 i12Var2 = (524288 & i19) != 0 ? null : i12Var;
        qg1 qg1Var2 = (i19 & 2097152) != 0 ? null : qg1Var;
        ((r0) k0Var).getClass();
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(callback, "callback");
        return new i62.c(rq0Var == null ? i4.f235504a.b(3976, contextObj) : rq0Var, str, bArr, j16, j17, nonceId, i16, z16, i26, lh1Var2, i27, contextObj, str4, callback, str3, kg1Var, a02Var2, z18, nu1Var2, i12Var2, j18, qg1Var2);
    }
}
