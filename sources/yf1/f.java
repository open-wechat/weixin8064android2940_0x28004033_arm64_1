package yf1;

import bv4.n0;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import oh5.f0;
import r53.i3;
import rg0.j1;
import wq4.uc4;

/* loaded from: classes7.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final f f435301d = new f();

    public f() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ct4.z state = (ct4.z) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof d)) {
            d dVar2 = (d) dVar;
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) n0.c(rt.a0.class))).getClass();
            q0 q0VarQ0 = b1.ma().q0(dVar2.f435299b);
            String str = dVar2.f435299b;
            if (q0VarQ0 == null) {
                d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
                byte[] bArrS = ((u1) ((i3) j1.s(i3.class))).fa().s(str);
                if (bArrS != null) {
                    com.tencent.mm.protobuf.f from = new uc4().parseFrom(bArrS);
                    kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ModContact");
                    q0VarQ0 = com.tencent.mm.modelavatar.g.e(str, (uc4) from, d3VarN);
                }
            }
            if (q0VarQ0 == null) {
                q0VarQ0 = new q0();
                q0VarQ0.f66418i = -1;
                q0VarQ0.f66410a = str;
                q0VarQ0.f66411b = 3;
                q0VarQ0.f66415f = 1;
                m2.j("MicroMsg.Avatar.AvatarImgFlagPPC", "imgFlag is null and create username:" + str + " result:" + b1.ma().x0(q0VarQ0), null);
            }
            state.l("Avatar_ImgFlag", q0VarQ0);
        }
        return f0.f319900a;
    }
}
