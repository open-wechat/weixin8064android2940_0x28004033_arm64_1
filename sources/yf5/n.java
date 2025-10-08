package yf5;

import android.webkit.ValueCallback;
import gg5.w3;

/* loaded from: classes6.dex */
public class n implements ValueCallback {
    public n(a1 a1Var) {
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        w3.b("XWebNativeInterface", "xwebToJS, videoPause, result:" + ((String) obj));
    }
}
