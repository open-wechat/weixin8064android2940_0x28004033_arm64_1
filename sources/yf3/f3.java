package yf3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import uh5.a;
import wq4.i95;

/* loaded from: classes.dex */
public final class f3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f435533d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ContactMoreInfoUI f435534e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f435535f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ bg3.c f435536g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(ContactMoreInfoUI contactMoreInfoUI, com.tencent.mm.storage.d3 d3Var, bg3.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f435534e = contactMoreInfoUI;
        this.f435535f = d3Var;
        this.f435536g = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f3(this.f435534e, this.f435535f, this.f435536g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f3) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        String string;
        Object objF3;
        MvvmList mvvmList;
        a aVar = a.f373049d;
        int i16 = this.f435533d;
        bg3.c cVar = this.f435536g;
        ContactMoreInfoUI contactMoreInfoUI = this.f435534e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            u70.k2 k2Var = (u70.k2) contactMoreInfoUI.component(u70.k2.class);
            String strH1 = this.f435535f.h1();
            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
            CharSequence charSequence = cVar.f15681g;
            if (charSequence == null || (string = charSequence.toString()) == null) {
                string = "";
            }
            this.f435533d = 1;
            objF3 = k2Var.F3(strH1, string, this);
            if (objF3 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objF3 = obj;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) objF3).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String string2 = ((i95) next).getString(0);
            if (!(string2 == null || wk5.n0.K(string2))) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList2.add(contactMoreInfoUI.getResources().getString(R.string.o3h, ((i95) it5.next()).getString(0)));
        }
        if (!arrayList2.isEmpty()) {
            String string3 = contactMoreInfoUI.getString(R.string.o3e);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            String string4 = contactMoreInfoUI.getString(R.string.o3c, ph5.n0.e0(arrayList2, string3, null, null, 0, null, null, 62, null));
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            cVar.f15687p = string4;
        } else {
            cVar.f15687p = null;
        }
        pb3.t0 t0Var = contactMoreInfoUI.f144936p;
        if (t0Var != null && (mvvmList = t0Var.H) != null) {
            MvvmList.z(mvvmList, cVar, false, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
