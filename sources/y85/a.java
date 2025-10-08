package y85;

import bv4.n0;
import com.tencent.mm.plugin.voipmp.platform.f0;
import de4.y;
import kotlin.jvm.internal.q;
import s95.o;

/* loaded from: classes13.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f432919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f432920e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(h hVar, int i16) {
        super(0);
        this.f432919d = hVar;
        this.f432920e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        this.f432919d.getClass();
        int i16 = this.f432920e;
        if (i16 == 2) {
            ((o) n0.c(o.class)).k2();
            ((o) n0.c(o.class)).Lc();
        }
        f0.f167272b.w(i16 != 0 ? i16 != 1 ? i16 != 2 ? null : y.VOIPMP_SYSTEM_CALL_STATUS_OFFHOOK : y.VOIPMP_SYSTEM_CALL_STATUS_RINGING : y.VOIPMP_SYSTEM_CALL_STATUS_IDLE, g.f432926a);
        return oh5.f0.f319900a;
    }
}
