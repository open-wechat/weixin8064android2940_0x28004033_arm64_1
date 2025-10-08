package yb0;

import android.content.Context;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes3.dex */
public interface q2 extends bv4.m {
    static /* synthetic */ com.tencent.mm.plugin.webview.ui.tools.widget.q1 Sc(q2 q2Var, Context context, String str, MMWebView mMWebView, com.tencent.mm.plugin.webview.ui.tools.widget.n1 n1Var, int i16, Object obj) {
        if (obj == null) {
            return ((xb0.o2) q2Var).aa(context, str, (i16 & 4) != 0 ? null : mMWebView, (i16 & 8) != 0 ? new com.tencent.mm.plugin.webview.ui.tools.widget.n1(0.0f, 0.0f, null, false, false, 0, false, false, 0, false, false, 0, false, false, false, null, false, 0, false, 0, false, 2097151, null) : n1Var);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createHalfScreenWebView");
    }
}
