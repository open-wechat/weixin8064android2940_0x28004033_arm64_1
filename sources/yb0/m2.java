package yb0;

import android.content.Intent;
import java.util.Map;

/* loaded from: classes6.dex */
public interface m2 {
    static /* synthetic */ void k(m2 m2Var, String str, Map map, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadUrl");
        }
        if ((i16 & 2) != 0) {
            map = null;
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        ((com.tencent.mm.plugin.webview.core.c3) m2Var).x1(str, map, z16);
    }

    String i();

    void j(Intent intent);
}
