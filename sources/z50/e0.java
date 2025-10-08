package z50;

import bv4.n0;
import com.tencent.mm.autogen.events.MusicActionEvent;
import com.tencent.mm.sdk.event.IEvent;
import rd5.t0;

/* loaded from: classes9.dex */
public class e0 extends com.tencent.mm.sdk.event.n {
    public e0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        MusicActionEvent musicActionEvent = (MusicActionEvent) iEvent;
        ((t93.e) n0.c(t93.e.class)).getClass();
        int i16 = musicActionEvent.f51854g.f212806a;
        if (i16 != 0) {
            if (i16 == 14) {
                if (((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).f21337c != 2) {
                    return false;
                }
                ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).C();
                return false;
            }
            if (i16 != 15 || ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).f21337c != 2) {
                return false;
            }
            ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).D();
            return false;
        }
        y50.i0 i0Var = (y50.i0) n0.c(y50.i0.class);
        iv0.r rVar = musicActionEvent.f51854g.f212807b;
        a60.h hVar = (a60.h) i0Var;
        hVar.getClass();
        if (rVar != null && rVar.f272607d == 15) {
            return false;
        }
        ((t0) t0.f344539d).p(new a60.g(hVar, rVar));
        return false;
    }
}
