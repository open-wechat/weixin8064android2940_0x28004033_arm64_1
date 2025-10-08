package zc;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes6.dex */
public abstract class w {

    /* renamed from: a */
    public Class f443456a;

    /* renamed from: b */
    public final Context f443457b;

    /* renamed from: c */
    public final FrameLayout f443458c;

    /* renamed from: e */
    public final f f443460e;

    /* renamed from: f */
    public final ue.h f443461f;

    /* renamed from: g */
    public g0 f443462g;

    /* renamed from: d */
    public final v f443459d = new v(this, null);

    /* renamed from: h */
    public Integer f443463h = null;

    /* renamed from: i */
    public Class f443464i = null;

    /* renamed from: j */
    public final x f443465j = new u(this);

    public w(Activity activity) {
        this.f443457b = activity;
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setBackgroundColor(-1);
        this.f443458c = frameLayout;
        this.f443460e = new f();
        this.f443462g = new t(this);
        this.f443461f = ue.h.a(activity);
    }

    public void a() {
        Iterator<E> it = this.f443459d.iterator();
        while (it.hasNext()) {
            ((k) it.next()).a();
        }
        Integer num = this.f443463h;
        o0 o0Var = null;
        this.f443463h = null;
        Context context = this.f443457b;
        o0 o0VarA = q0.a(context, num);
        if (o0VarA != null) {
            if (o0VarA.f443427g.equals(c())) {
                o0Var = o0VarA;
            }
        }
        if (o0Var != null) {
            o0Var.a();
        }
        ue.h.b(context);
    }

    public k b() {
        v vVar = this.f443459d;
        if (vVar.size() > 0) {
            return (k) vVar.peek();
        }
        return null;
    }

    public final Class c() {
        if (this.f443464i == null) {
            Class<com.tencent.luggage.webview.default_impl.f> cls = this.f443456a;
            if (cls == null) {
                cls = com.tencent.luggage.webview.default_impl.f.class;
            }
            this.f443464i = cls;
        }
        return this.f443464i;
    }

    public abstract void d();

    public boolean e() {
        k kVarB = b();
        if (kVarB == null) {
            return false;
        }
        if (kVarB.f443407e.a(z.class) || kVarB.c()) {
            return true;
        }
        if (this.f443459d.size() <= 1) {
            return false;
        }
        f(true);
        return true;
    }

    public boolean f(boolean z16) {
        v vVar = this.f443459d;
        if (vVar.size() <= 1) {
            return false;
        }
        k kVar = (k) vVar.pop();
        if (z16) {
            o oVar = new o(this, kVar);
            kVar.getClass();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(((u0) kVar).f443450h, "translationX", 0.0f, r10.getWidth());
            objectAnimatorOfFloat.setDuration(250L);
            objectAnimatorOfFloat.addListener(new i(kVar, oVar));
            objectAnimatorOfFloat.start();
        } else {
            j(kVar);
        }
        if (z16) {
            k kVar2 = (k) vVar.peek();
            p pVar = new p(this);
            kVar2.getClass();
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(((u0) kVar2).f443450h, "translationX", -(r1.getWidth() * 0.25f), 0.0f);
            objectAnimatorOfFloat2.setDuration(250L);
            objectAnimatorOfFloat2.addListener(new i(kVar2, pVar));
            objectAnimatorOfFloat2.start();
        } else {
            ((k) vVar.peek()).h();
        }
        return true;
    }

    public boolean g(String str, Bundle bundle) {
        return h(str, bundle, !this.f443459d.isEmpty());
    }

    public boolean h(String str, Bundle bundle, boolean z16) {
        k kVarA = this.f443462g.a(str, bundle);
        if (kVarA == null) {
            m2.e("LuggagePageContainer", "No page specified for url %s", str);
            return false;
        }
        com.tencent.mm.plugin.game.luggage.page.f fVar = (com.tencent.mm.plugin.game.luggage.page.f) this;
        com.tencent.mm.plugin.game.luggage.page.e eVar = fVar.f131470l;
        if (!(eVar != null ? eVar.a() : true)) {
            m2.j("LuggagePageContainer", "Pushing page is banned", null);
            return false;
        }
        FrameLayout frameLayout = this.f443458c;
        View view = ((u0) kVarA).f443450h;
        frameLayout.addView(view, 0);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/luggage/container/LuggagePageContainer", FlattProperty.PROC_PUSH, "(Ljava/lang/String;Landroid/os/Bundle;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/luggage/container/LuggagePageContainer", FlattProperty.PROC_PUSH, "(Ljava/lang/String;Landroid/os/Bundle;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m mVar = new m(this, z16, kVarA);
        kVarA.f443407e.f443395a.put(new n(this, mVar), Boolean.TRUE);
        com.tencent.mm.plugin.game.luggage.page.e eVar2 = fVar.f131470l;
        if (eVar2 != null) {
            eVar2.c();
        }
        kVarA.b(str, bundle);
        frameLayout.postDelayed(mVar, 300L);
        if (z16) {
            return true;
        }
        mVar.run();
        return true;
    }

    public boolean i(String str, Bundle bundle) {
        k kVarA = this.f443462g.a(str, bundle);
        if (kVarA == null) {
            m2.e("LuggagePageContainer", "No page specified for url %s", str);
            return false;
        }
        FrameLayout frameLayout = this.f443458c;
        frameLayout.addView(((u0) kVarA).f443450h, 0);
        this.f443459d.add(kVarA);
        kVarA.b(str, bundle);
        kVarA.h();
        if (this.f443463h != null) {
            return true;
        }
        frameLayout.postDelayed(new s(this), 200L);
        return true;
    }

    public final void j(k kVar) {
        this.f443458c.post(new r(this, kVar));
        kVar.e();
        kVar.a();
    }
}
