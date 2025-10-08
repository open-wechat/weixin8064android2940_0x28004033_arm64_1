package z22;

import android.app.Activity;
import android.content.Intent;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f441193d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f441194e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f441195f;

    public k(ImageView imageView, di5.a aVar, Activity activity, Intent intent) {
        this.f441193d = aVar;
        this.f441194e = activity;
        this.f441195f = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u.f441242d.getClass();
        this.f441193d.invoke();
        this.f441194e.overridePendingTransition(0, 0);
        this.f441195f.removeExtra("key_intent_animating_flag");
    }
}
