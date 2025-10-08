package y64;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import i90.p0;

/* loaded from: classes13.dex */
public final class d0 implements ITPPlayerListener.IOnPreparedListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f432402d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ITPPlayerListener.IOnPreparedListener f432403e;

    public d0(f0 f0Var, ITPPlayerListener.IOnPreparedListener iOnPreparedListener) {
        this.f432402d = f0Var;
        this.f432403e = iOnPreparedListener;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
    public final void onPrepared(ITPPlayer iTPPlayer) {
        z64.a aVar = this.f432402d.f432420o;
        if (aVar != null) {
            int propertyLong = (int) iTPPlayer.getPropertyLong(103);
            int propertyLong2 = (int) iTPPlayer.getPropertyLong(105);
            z64.b bVar = (z64.b) aVar;
            bVar.f442095e = ((((propertyLong * propertyLong2) * 20) / 1000) * 16) / 8;
            int iFa = ((up3.t) ((p0) n0.c(p0.class))).fa();
            int iGa = ((up3.t) ((p0) n0.c(p0.class))).ga();
            ((up3.t) ((p0) n0.c(p0.class))).getClass();
            String scene = bVar.f442091a;
            kotlin.jvm.internal.o.g(scene, "scene");
            long jAa = ((up3.t) ((p0) n0.c(p0.class))).aa();
            bVar.f442094d = jAa;
            int iBa = jAa > 0 ? ((up3.t) ((p0) n0.c(p0.class))).Ba(bVar.f442094d, iFa, iGa, bVar.f442092b, propertyLong2, propertyLong) : 0;
            bVar.f442096f = iBa == 0;
            m2.j(bVar.f442093c, "init expectedFrameSize:" + bVar.f442095e + " channel: " + propertyLong + " sampleRate: " + propertyLong2 + ", hearingAid Init ret: " + iBa + ", type: " + iFa + ", device: " + iGa + ", scene: " + scene, null);
        }
        ITPPlayerListener.IOnPreparedListener iOnPreparedListener = this.f432403e;
        if (iOnPreparedListener != null) {
            iOnPreparedListener.onPrepared(iTPPlayer);
        }
    }
}
