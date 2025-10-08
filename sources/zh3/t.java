package zh3;

import android.media.MediaCodec;
import om0.b1;

/* loaded from: classes13.dex */
public final class t extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f444918d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(a0 a0Var) {
        super(4);
        this.f444918d = a0Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        long jLongValue = ((Number) obj2).longValue();
        ((Boolean) obj4).booleanValue();
        kotlin.jvm.internal.o.g((MediaCodec.BufferInfo) obj3, "<anonymous parameter 2>");
        a0 a0Var = this.f444918d;
        int i16 = a0Var.H + 1;
        a0Var.H = i16;
        long j16 = a0Var.f444833o;
        if (j16 >= 0) {
            jLongValue -= j16 * 1000;
        }
        if (!a0Var.f444829k) {
            b1 b1Var = a0Var.f444839u;
            if (i16 == 1) {
                b1Var.f((-1) * Math.round(1000 / a0Var.f444828j) * 1000);
            }
            b1Var.f(jLongValue);
        }
        return oh5.f0.f319900a;
    }
}
