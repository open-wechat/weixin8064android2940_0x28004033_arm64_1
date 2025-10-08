package yf5;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.xwebsdk.BuildConfig;
import gg5.w3;

/* loaded from: classes6.dex */
public class b1 implements a {

    /* renamed from: d, reason: collision with root package name */
    public final gg5.j0 f436209d;

    /* renamed from: e, reason: collision with root package name */
    public final gg5.j0 f436210e;

    /* renamed from: f, reason: collision with root package name */
    public final gg5.j0 f436211f;

    /* renamed from: g, reason: collision with root package name */
    public final gg5.j0 f436212g;

    /* renamed from: h, reason: collision with root package name */
    public final gg5.j0 f436213h;

    /* renamed from: i, reason: collision with root package name */
    public final gg5.j0 f436214i;

    /* renamed from: m, reason: collision with root package name */
    public final gg5.j0 f436215m;

    /* renamed from: n, reason: collision with root package name */
    public final gg5.j0 f436216n;

    /* renamed from: o, reason: collision with root package name */
    public final gg5.j0 f436217o;

    /* renamed from: p, reason: collision with root package name */
    public final gg5.j0 f436218p;

    /* renamed from: q, reason: collision with root package name */
    public final gg5.j0 f436219q;

    /* renamed from: r, reason: collision with root package name */
    public final gg5.j0 f436220r;

    /* renamed from: s, reason: collision with root package name */
    public final Object f436221s;

    public b1(Object obj) {
        this.f436221s = obj;
        this.f436209d = new gg5.j0(obj, APMidasPluginInfo.LAUNCH_INTERFACE_INIT, Activity.class, View.class, View.class, Context.class, String.class);
        this.f436210e = new gg5.j0(obj, "initConfigs", Bundle.class);
        Class cls = Boolean.TYPE;
        this.f436211f = new gg5.j0(obj, "evaluteJavascript", cls, cls);
        this.f436212g = new gg5.j0(obj, "onShowCustomView", View.class, WebChromeClient.CustomViewCallback.class);
        this.f436213h = new gg5.j0(obj, "onHideCustomView", new Class[0]);
        new gg5.j0(obj, "hasEnteredFullscreen", new Class[0]);
        this.f436214i = new gg5.j0(obj, "registerJavascriptInterface", Object.class);
        this.f436215m = new gg5.j0(obj, "disableJsCallback", cls);
        this.f436216n = new gg5.j0(obj, "setVideoJsCallback", Object.class);
        new gg5.j0(obj, "videoChangeStatus", new Class[0]);
        this.f436217o = new gg5.j0(obj, "videoPlay", new Class[0]);
        this.f436218p = new gg5.j0(obj, "videoPause", new Class[0]);
        this.f436219q = new gg5.j0(obj, "videoSeek", Double.TYPE);
        new gg5.j0(obj, "videoMute", cls);
        new gg5.j0(obj, "videoPlaybackRate", Double.TYPE);
        new gg5.j0(obj, "videoExitFullscreen", new Class[0]);
        this.f436220r = new gg5.j0(obj, "supportSetRequestedOrientationCallback", new Class[0]);
    }

    @Override // com.tencent.xweb.o0
    public void a(double d16) {
        try {
            this.f436219q.b(Double.valueOf(d16));
        } catch (Throwable th6) {
            w3.f("VideoNativeInterfaceRuntime", "videoSeek invoke error:" + th6);
        }
    }

    @Override // yf5.a
    public void b(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        try {
            this.f436212g.b(view, customViewCallback);
        } catch (Throwable th6) {
            w3.c("VideoNativeInterfaceRuntime", "onShowCustomView error:" + th6);
        }
    }

    @Override // com.tencent.xweb.o0
    public void c() {
        try {
            this.f436218p.b(new Object[0]);
        } catch (Throwable th6) {
            w3.f("VideoNativeInterfaceRuntime", "videoPause invoke error:" + th6);
        }
    }

    @Override // com.tencent.xweb.o0
    public boolean d() {
        try {
            return ((Boolean) this.f436220r.b(new Object[0])).booleanValue();
        } catch (Throwable th6) {
            w3.f("VideoNativeInterfaceRuntime", "supportSetRequestedOrientationCallback invoke error:" + th6);
            return false;
        }
    }

    @Override // yf5.a
    public void e() {
        try {
            this.f436213h.b(new Object[0]);
        } catch (Throwable th6) {
            w3.c("VideoNativeInterfaceRuntime", "onHideCustomView error:" + th6);
        }
    }

    @Override // yf5.a
    public boolean f(Object obj) {
        hg5.h hVarD = hg5.m.d(BuildConfig.PLUGIN_NAME_FULL_SCREEN_VIDEO);
        if (hVarD == null || hVarD.f261519a < 10) {
            if (hVarD != null) {
                w3.f("VideoNativeInterfaceRuntime", "setVideoJsCallback return false, fullScreenVideoPlugin is not available, version:" + hVarD.f261519a);
            } else {
                w3.f("VideoNativeInterfaceRuntime", "setVideoJsCallback return false, fullScreenVideoPlugin is not available");
            }
            return false;
        }
        try {
            return ((Boolean) this.f436216n.b(obj)).booleanValue();
        } catch (Throwable th6) {
            w3.f("VideoNativeInterfaceRuntime", "setVideoJsCallback invoke error:" + th6);
            return false;
        }
    }

    @Override // yf5.a
    public void g(boolean z16, boolean z17) {
        try {
            this.f436211f.b(Boolean.valueOf(z16), Boolean.valueOf(z17));
        } catch (Throwable th6) {
            w3.c("VideoNativeInterfaceRuntime", "evaluteJavascript error:" + th6);
        }
    }

    @Override // com.tencent.xweb.o0
    public void h() {
        try {
            this.f436217o.b(new Object[0]);
        } catch (Throwable th6) {
            w3.f("VideoNativeInterfaceRuntime", "videoPlay invoke error:" + th6);
        }
    }

    @Override // yf5.a
    public void i(boolean z16) {
        try {
            this.f436215m.b(Boolean.valueOf(z16));
        } catch (Throwable th6) {
            w3.c("VideoNativeInterfaceRuntime", "disableJsCallback error:" + th6);
        }
    }

    @Override // yf5.a
    public void j(Object obj) {
        try {
            this.f436214i.b(obj);
        } catch (Throwable th6) {
            w3.c("VideoNativeInterfaceRuntime", "registerJavascriptInterface error:" + th6);
        }
    }

    public void k(Activity activity, View view, View view2, Context context, String str) throws Exception {
        try {
            this.f436209d.b(activity, view, view2, context, str);
        } catch (Throwable th6) {
            w3.c("VideoNativeInterfaceRuntime", "init error:" + th6);
            throw new Exception(th6);
        }
    }
}
