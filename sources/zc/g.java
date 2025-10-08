package zc;

import android.content.Context;
import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public class g extends l0 {

    /* renamed from: f */
    public final Context f443396f;

    /* renamed from: g */
    public final h f443397g;

    /* renamed from: h */
    public vc.l f443398h;

    public g(Context context, Class cls) {
        this.f443396f = context;
        h hVar = (h) new hn5.b(cls, cls).d(context).f263458b;
        this.f443397g = hVar;
        h("var self = this;", null);
        h("let require = process.mainModule.require;", null);
        this.f443398h = new vc.l(hVar);
        h(zc1.h.e("LuggageBridge.js"), null);
        hVar.injectInitScript();
    }

    @Override // zc.l0
    public void a() {
        this.f443397g.destroy();
    }

    @Override // zc.l0
    public vc.l d() {
        return this.f443398h;
    }

    @Override // zc.l0
    public String e() {
        return this.f443397g.getUserAgent();
    }

    public void h(String str, ValueCallback valueCallback) {
        this.f443397g.evaluateJavascript(str, valueCallback);
    }
}
