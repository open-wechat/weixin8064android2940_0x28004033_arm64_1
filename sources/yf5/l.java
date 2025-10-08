package yf5;

import android.webkit.ValueCallback;
import gg5.w3;

/* loaded from: classes6.dex */
public class l implements ValueCallback {
    public l(a1 a1Var) {
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        w3.f("XWebNativeInterface", "evaluteJavascript, onReceiveValue:" + ((String) obj));
    }
}
