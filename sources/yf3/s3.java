package yf3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import uh5.a;
import wq4.i95;

/* loaded from: classes.dex */
public final class s3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f435921d;

    /* renamed from: e */
    public final /* synthetic */ bg3.c f435922e;

    /* renamed from: f */
    public final /* synthetic */ bg3.f f435923f;

    /* renamed from: g */
    public final /* synthetic */ ContactMoreInfoUI f435924g;

    /* renamed from: h */
    public final /* synthetic */ com.tencent.mm.storage.d3 f435925h;

    /* renamed from: i */
    public final /* synthetic */ List f435926i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(bg3.c cVar, bg3.f fVar, ContactMoreInfoUI contactMoreInfoUI, com.tencent.mm.storage.d3 d3Var, List list, Continuation continuation) {
        super(2, continuation);
        this.f435922e = cVar;
        this.f435923f = fVar;
        this.f435924g = contactMoreInfoUI;
        this.f435925h = d3Var;
        this.f435926i = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s3(this.f435922e, this.f435923f, this.f435924g, this.f435925h, this.f435926i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s3) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        Object objE3;
        MvvmList mvvmList;
        a aVar = a.f373049d;
        int i16 = this.f435921d;
        bg3.c cVar = this.f435922e;
        ContactMoreInfoUI contactMoreInfoUI = this.f435924g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            cVar.getClass();
            bg3.f fVar = this.f435923f;
            kotlin.jvm.internal.o.g(fVar, "<set-?>");
            cVar.f15688q = fVar;
            u70.k2 k2Var = (u70.k2) contactMoreInfoUI.component(u70.k2.class);
            String strH1 = this.f435925h.h1();
            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
            this.f435921d = 1;
            objE3 = k2Var.E3(strH1, this.f435926i, this);
            if (objE3 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objE3 = obj;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) objE3) {
            String string = ((i95) obj2).getString(1);
            if (!(string == null || wk5.n0.K(string))) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(contactMoreInfoUI.getResources().getString(R.string.o3h, ((i95) it.next()).getString(1)));
        }
        if (!arrayList2.isEmpty()) {
            String string2 = contactMoreInfoUI.getString(R.string.o3e);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String string3 = contactMoreInfoUI.getString(R.string.o3c, ph5.n0.e0(arrayList2, string2, null, null, 0, null, null, 62, null));
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            cVar.f15687p = string3;
        } else {
            cVar.f15687p = null;
        }
        pb3.t0 t0Var = contactMoreInfoUI.f144936p;
        if (t0Var != null && (mvvmList = t0Var.H) != null) {
            MvvmList.q(mvvmList, null, 1, null);
        }
        return oh5.f0.f319900a;
    }
}
