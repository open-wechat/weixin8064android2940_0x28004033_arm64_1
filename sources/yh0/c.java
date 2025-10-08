package yh0;

import android.content.Context;
import android.graphics.RectF;
import android.view.Surface;
import com.tencent.rtmp.TXLivePlayer;
import com.tencent.rtmp.ui.TXCloudVideoView;

/* loaded from: classes13.dex */
public class c extends xh0.t {
    public int S;
    public final boolean T;

    public c(Context context, int i16, boolean z16) {
        super(context.getApplicationContext());
        this.T = false;
        this.Q = true;
        this.T = z16;
        this.S = i16;
        this.D = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int R(boolean r27) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yh0.c.R(boolean):int");
    }

    @Override // xh0.t, xh0.w
    public void F(String str) {
        super.F(str);
    }

    public a Q() {
        o oVar = ((i) m()).f436889b;
        if (oVar != null) {
            return oVar.V8();
        }
        return null;
    }

    public void S(RectF rectF) {
        o oVar = ((i) m()).f436889b;
        if (oVar != null) {
            oVar.r7(rectF);
        }
    }

    @Override // xh0.t
    public TXLivePlayer c(Context context) {
        return this.T ? new x(context, this.Q, this.S, this) : new n(context, this.Q, this.S);
    }

    @Override // xh0.t, xh0.w
    public void callExperimentalAPI(String str) {
        super.callExperimentalAPI(str);
    }

    @Override // xh0.t, xh0.w
    public void n(Surface surface, int i16, int i17) {
        o oVar = ((i) m()).f436889b;
        if (oVar != null) {
            oVar.n(surface, i16, i17);
        }
    }

    @Override // xh0.t, xh0.w
    public void q(TXCloudVideoView tXCloudVideoView, int i16, int i17) {
        o oVar = ((i) m()).f436889b;
        if (oVar != null) {
            oVar.q(tXCloudVideoView, i16, i17);
        }
    }

    @Override // xh0.t, xh0.w
    public void r(int i16, int i17) {
        o oVar = ((i) m()).f436889b;
        if (oVar != null) {
            oVar.l(i16, i17);
        }
    }
}
