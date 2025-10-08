package z7;

import android.content.Context;
import android.view.OrientationEventListener;

/* loaded from: classes14.dex */
public class n implements b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f442267a;

    /* renamed from: b, reason: collision with root package name */
    public final a f442268b;

    /* renamed from: c, reason: collision with root package name */
    public final m f442269c;

    /* renamed from: d, reason: collision with root package name */
    public OrientationEventListener f442270d;

    /* renamed from: e, reason: collision with root package name */
    public h f442271e = null;

    public n(Context context, a aVar, m mVar) {
        this.f442267a = context;
        this.f442268b = aVar;
        this.f442269c = mVar;
    }

    @Override // z7.b
    public void a() {
        if (this.f442270d != null) {
            this.f442268b.a(this.f442271e);
            return;
        }
        l lVar = new l(this, this.f442267a, this.f442269c.f442266d);
        this.f442270d = lVar;
        if (lVar.canDetectOrientation()) {
            this.f442270d.enable();
        }
    }

    @Override // z7.b
    public void b() {
        OrientationEventListener orientationEventListener = this.f442270d;
        if (orientationEventListener == null) {
            return;
        }
        orientationEventListener.disable();
        this.f442270d = null;
    }
}
