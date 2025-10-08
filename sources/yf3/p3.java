package yf3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import uh5.a;

/* loaded from: classes.dex */
public final class p3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f435819d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ContactMoreInfoUI f435820e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ bg3.c f435821f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(List list, ContactMoreInfoUI contactMoreInfoUI, bg3.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f435819d = list;
        this.f435820e = contactMoreInfoUI;
        this.f435821f = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p3(this.f435819d, this.f435820e, this.f435821f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p3 p3Var = (p3) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ContactMoreInfoUI contactMoreInfoUI;
        MvvmList mvvmList;
        a aVar = a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : this.f435819d) {
            if (!wk5.n0.K((String) obj2)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            contactMoreInfoUI = this.f435820e;
            if (!zHasNext) {
                break;
            }
            arrayList2.add(contactMoreInfoUI.getResources().getString(R.string.o3h, (String) it.next()));
        }
        boolean z16 = !arrayList2.isEmpty();
        bg3.c cVar = this.f435821f;
        if (z16) {
            String string = contactMoreInfoUI.getString(R.string.o3e);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = contactMoreInfoUI.getString(R.string.o3c, ph5.n0.e0(arrayList2, string, null, null, 0, null, null, 62, null));
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            cVar.f15687p = string2;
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
