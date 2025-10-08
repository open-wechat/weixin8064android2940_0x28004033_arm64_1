package yh0;

import android.content.Context;
import com.tencent.mm.live.core.core.player.FinderNewLivePlayerDetector;
import f82.j0;
import y00.n0;

/* loaded from: classes13.dex */
public final class x extends i {

    /* renamed from: c, reason: collision with root package name */
    public final sb5.f f436936c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Context context, boolean z16, int i16, xh0.w player) {
        super(context, z16, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(player, "player");
        if (!z16) {
            throw new RuntimeException("must be custom render");
        }
        if (i16 == 1) {
            throw new RuntimeException("VR live can not use this render");
        }
        sb5.f fVar = new sb5.f(player);
        this.f436936c = fVar;
        ((FinderNewLivePlayerDetector) tb5.f.f363403a.b(FinderNewLivePlayerDetector.class)).e(fVar);
        ((p) this.f436889b).i2(new w(this));
    }

    @Override // yh0.i
    public o a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return ((j0) ((n0) bv4.n0.c(n0.class))).q9() ? new z(context) : new u(context);
    }

    @Override // yh0.i, com.tencent.rtmp.TXLivePlayer
    public int startLivePlay(String str, int i16) {
        o oVar;
        if (this.f436888a && (oVar = this.f436889b) != null) {
            ((p) oVar).startPlay();
        }
        return super.startLivePlay(str, i16);
    }
}
