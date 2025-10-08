package zu1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import oh5.f0;

/* loaded from: classes10.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z f447531d;

    /* renamed from: e */
    public final /* synthetic */ boolean f447532e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(z zVar, boolean z16) {
        super(0);
        this.f447531d = zVar;
        this.f447532e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f447531d;
        long j16 = zVar.f447555o;
        boolean z16 = x8.f182599a;
        zVar.f447554n = System.currentTimeMillis() - j16;
        m2.j("MicroMsg.EmojiMixer", "mix used " + zVar.f447554n + "ms, frame:" + zVar.f447550j, null);
        boolean z17 = this.f447532e;
        if (z17) {
            long j17 = zVar.f447554n;
            StringBuilder sb6 = new StringBuilder("markEmojiMixSucc, costTime:");
            sb6.append(j17);
            sb6.append(", removeBackground:");
            boolean z18 = zVar.f447545e;
            sb6.append(z18);
            m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", sb6.toString(), null);
            g0 g0Var = g0.INSTANCE;
            g0Var.B(1012L, 21L, 1L);
            if (z18) {
                g0Var.B(1012L, 23L, 1L);
            } else {
                g0Var.B(1012L, 22L, 1L);
            }
            if (z18) {
                g0Var.B(1012L, 42L, j17);
            } else {
                g0Var.B(1012L, 39L, j17);
            }
        }
        di5.l lVar = zVar.f447553m;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z17));
        }
        return f0.f319900a;
    }
}
