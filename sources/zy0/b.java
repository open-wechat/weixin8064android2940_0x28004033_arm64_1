package zy0;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import az0.r;
import az0.x;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;

/* loaded from: classes10.dex */
public final class b extends RelativeLayout implements c, a {

    /* renamed from: d */
    public final HashMap f448190d;

    /* renamed from: e */
    public final RelativeLayout f448191e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(context);
        o.g(context, "context");
        this.f448190d = new HashMap();
        this.f448191e = new RelativeLayout(context);
    }

    public x a(Class clazz) {
        o.g(clazz, "clazz");
        HashMap map = this.f448190d;
        String canonicalName = clazz.getCanonicalName();
        o.d(canonicalName);
        Object obj = map.get(canonicalName);
        o.e(obj, "null cannot be cast to non-null type T of com.tencent.mm.player.MMLivePhotoLocalPlayerView.component");
        return (x) obj;
    }

    public void b() {
        Iterator it = this.f448190d.entrySet().iterator();
        while (it.hasNext()) {
            ((x) ((Map.Entry) it.next()).getValue()).h();
        }
    }

    public void c() {
        Iterator it = this.f448190d.entrySet().iterator();
        while (it.hasNext()) {
            ((x) ((Map.Entry) it.next()).getValue()).i();
        }
    }

    public void d() {
        az0.c cVar = (az0.c) a(az0.c.class);
        cVar.f("prepare");
        bz0.c cVar2 = cVar.f10388f;
        if (cVar2 == null) {
            o.o("sourceConfig");
            throw null;
        }
        if (cVar2.f18682b) {
            return;
        }
        cVar.f10389g = l.d(cVar.f10449c, null, null, new az0.b(cVar, null), 3, null);
    }

    public void e() {
        Iterator it = this.f448190d.entrySet().iterator();
        while (it.hasNext()) {
            ((x) ((Map.Entry) it.next()).getValue()).j();
        }
    }

    public Context getPlayerContext() {
        Context context = getContext();
        o.f(context, "getContext(...)");
        return context;
    }

    public View getScaleParent() {
        return this.f448191e;
    }

    public View getTagLayout() {
        return ((r) a(r.class)).f10427i;
    }

    public void setPlayCallback(e callback) {
        o.g(callback, "callback");
    }

    @Override // zy0.g
    public void setTagViewCallback(f callback) {
        o.g(callback, "callback");
        ((r) a(r.class)).f10428j = callback;
    }
}
