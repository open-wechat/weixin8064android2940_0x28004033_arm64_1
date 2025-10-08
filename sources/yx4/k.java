package yx4;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.activity.ImageQueryMainUI;
import dz0.ua;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;
import vj.a8;

/* loaded from: classes4.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f440293d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f440294e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(o oVar, Continuation continuation) {
        super(2, continuation);
        this.f440294e = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k kVar = new k(this.f440294e, continuation);
        kVar.f440293d = obj;
        return kVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k kVar = (k) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        kVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x0 x0Var = (x0) this.f440293d;
        b bVar = b.f440276a;
        o oVar = this.f440294e;
        bVar.a(oVar.f440301b);
        b.f440278c = "";
        b.f440279d = oVar.f440307h;
        if (y0.h(x0Var)) {
            oVar.f440311l = true;
            a8 a8Var = (a8) n0.c(a8.class);
            Context context = oVar.f440300a;
            ((ua) a8Var).getClass();
            kotlin.jvm.internal.o.g(context, "context");
            m2.j("MicroMsg.ImageQueryPlugin", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
            yo.p.f438033b = bVar;
            yo.o.f438024b = b.f440277b;
            Intent intent = new Intent(context, (Class<?>) ImageQueryMainUI.class);
            intent.putExtra("KEY_IS_INIT", true);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/ImageQueryPlugin", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Landroid/content/Context;Lcom/tencent/mm/api/IImageQueryComposeOp;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/ImageQueryPlugin", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Landroid/content/Context;Lcom/tencent/mm/api/IImageQueryComposeOp;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return f0.f319900a;
    }
}
