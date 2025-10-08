package yb3;

import bl4.t;
import bl4.u;
import bv4.n0;
import di5.p;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import me0.i;
import oh5.f0;
import ph5.c0;
import ph5.z;
import vh5.l;
import wq4.ej4;
import wq4.fj4;
import wq4.kj4;

/* loaded from: classes7.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f433614d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f433615e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xb3.d f433616f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f433617g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ LinkedList f433618h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ArrayList arrayList, xb3.d dVar, b bVar, LinkedList linkedList, Continuation continuation) {
        super(2, continuation);
        this.f433615e = arrayList;
        this.f433616f = dVar;
        this.f433617g = bVar;
        this.f433618h = linkedList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f433615e, this.f433616f, this.f433617g, this.f433618h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objG;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f433614d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            i iVar = (i) n0.c(i.class);
            this.f433614d = 1;
            u uVar = (u) iVar;
            uVar.getClass();
            objG = kotlinx.coroutines.l.g(p1.f293216c, new t(this.f433615e, uVar, null), this);
            if (objG == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objG = obj;
        }
        ej4 ej4Var = new ej4();
        int i17 = 0;
        for (Object obj2 : (ArrayList) objG) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            float[] fArr = (float[]) obj2;
            String str = this.f433617g.f433619e;
            z.W(fArr, ", ", null, null, 0, null, null, 62, null);
            LinkedList list = ej4Var.getList(0);
            fj4 fj4Var = new fj4();
            fj4Var.set(0, (String) this.f433618h.get(i17));
            kj4 kj4Var = new kj4();
            kj4Var.getList(1).addAll(z.r0(fArr));
            fj4Var.set(1, kj4Var);
            list.add(fj4Var);
            i17 = i18;
        }
        this.f433616f.a(ej4Var, 0, "");
        return f0.f319900a;
    }
}
