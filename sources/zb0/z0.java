package zb0;

import android.content.Intent;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class z0 extends zh1.h0 {
    @Override // zh1.h0, zh1.a0
    public void M(BallInfo ballInfo) {
    }

    @Override // zh1.a0
    public void k0(BallInfo ballInfo) {
        if (ballInfo == null || ballInfo.G == null) {
            return;
        }
        m2.j("LugWvFloatBallInfoClickedListener", "handleBallInfoClicked, openWebPage ballInfo:%s", ballInfo);
        String str = ballInfo.f87637g;
        String string = ballInfo.G.getString("rawUrl");
        int i16 = ballInfo.G.getInt("minimize_secene", 0);
        Intent intent = new Intent();
        intent.putExtras(ballInfo.G);
        intent.putExtra("rawUrl", string);
        intent.putExtra("minimize_secene", i16);
        intent.putExtra("float_ball_key", str);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, ballInfo.f87651x);
        oq4.l.j(a3.f181960a, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // zh1.a0
    public void w0(BallInfo ballInfo) {
    }
}
