package zb0;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class c2 implements i90.t0 {

    /* renamed from: a */
    public final /* synthetic */ Context f443265a;

    /* renamed from: b */
    public final /* synthetic */ Intent f443266b;

    public c2(d2 d2Var, Context context, Intent intent) {
        this.f443265a = context;
        this.f443266b = intent;
    }

    @Override // i90.t0
    public void a() {
    }

    @Override // i90.t0
    public void onSuccess() {
        rg0.j1.u().d().w(147457, Long.valueOf(nt0.w1.k() & (-2097153)));
        Context context = this.f443265a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f443266b);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/webview/extension/WvPluginInterceptor$1", "onSuccess", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/feature/webview/extension/WvPluginInterceptor$1", "onSuccess", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
