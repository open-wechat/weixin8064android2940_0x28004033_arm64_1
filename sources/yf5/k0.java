package yf5;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import gg5.w3;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public class k0 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f436255d;

    public k0(a1 a1Var) {
        this.f436255d = a1Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        WeakReference weakReference;
        a1 a1Var = this.f436255d;
        if (activity == a1Var.z() || ((weakReference = a1Var.f436173e) != null && weakReference.get() == activity)) {
            w3.f("XWebNativeInterface", "onActivityDestroyed");
            WebChromeClient.CustomViewCallback customViewCallback = a1Var.f436171J;
            if (customViewCallback != null) {
                customViewCallback.onCustomViewHidden();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        a1 a1Var = this.f436255d;
        if (activity == a1Var.z()) {
            w3.f("XWebNativeInterface", "onActivityPaused");
            a1Var.f436206z1 = false;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        a1 a1Var = this.f436255d;
        if (activity == a1Var.z()) {
            w3.f("XWebNativeInterface", "onActivityResumed");
            a1Var.f436206z1 = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (activity == this.f436255d.z()) {
            w3.f("XWebNativeInterface", "onActivityStarted");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        a1 a1Var = this.f436255d;
        if (activity == a1Var.z()) {
            w3.f("XWebNativeInterface", "onActivityStopped");
            a1Var.f436206z1 = false;
        }
    }
}
