package y64;

import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes4.dex */
public final class c0 implements ITPPlayerListener.IOnInfoListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f432401d;

    public c0(f0 f0Var) {
        this.f432401d = f0Var;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnInfoListener
    public final void onInfo(ITPPlayer iTPPlayer, int i16, long j16, long j17, Object obj) {
        f0 f0Var = this.f432401d;
        ITPPlayerListener.IOnInfoListener iOnInfoListener = f0Var.f432411f;
        if (iOnInfoListener != null) {
            iOnInfoListener.onInfo(iTPPlayer, i16, j16, j17, obj);
        }
        if (i16 == 106) {
            f0Var.f432410e = true;
        }
    }
}
