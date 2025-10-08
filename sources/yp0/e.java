package yp0;

import androidx.lifecycle.j0;
import com.tencent.maas.material.MJMaterialInfo;
import di5.p;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import lo0.i;
import oh5.f0;
import vh5.l;
import vp0.j;

/* loaded from: classes6.dex */
public final class e extends l implements p {

    /* renamed from: d */
    public int f438287d;

    /* renamed from: e */
    public final /* synthetic */ vp0.a f438288e;

    /* renamed from: f */
    public final /* synthetic */ h f438289f;

    /* renamed from: g */
    public final /* synthetic */ vp0.b f438290g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(vp0.a aVar, h hVar, vp0.b bVar, Continuation continuation) {
        super(2, continuation);
        this.f438288e = aVar;
        this.f438289f = hVar;
        this.f438290g = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f438288e, this.f438289f, this.f438290g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        MJMaterialInfo mJMaterialInfo;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f438287d;
        vp0.b bVar = this.f438290g;
        h hVar = this.f438289f;
        vp0.a aVar2 = this.f438288e;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            i iVar = aVar2.f385286b;
            hVar.getClass();
            int i17 = bVar.f385291d;
            vp0.e eVar = (vp0.e) hVar.b(bVar).f298884a;
            Iterator it = eVar.f385298a.iterator();
            int i18 = 0;
            while (true) {
                boolean zHasNext = it.hasNext();
                mJMaterialInfo = aVar2.f385285a;
                if (!zHasNext) {
                    i18 = -1;
                    break;
                }
                if (o.b(((vp0.a) it.next()).f385285a.f29674b, mJMaterialInfo.f29674b)) {
                    break;
                }
                i18++;
            }
            j jVar = j.f385304a;
            List infoList = eVar.f385298a;
            o.g(infoList, "infoList");
            lo0.h hVar2 = new lo0.h(new vp0.e(infoList, i18, jVar));
            vp0.b bVar2 = vp0.b.f385288e;
            j0 j0Var = hVar.f438294d;
            j0 j0Var2 = hVar.f438293c;
            if (i17 == 3) {
                j0Var2.setValue(hVar2);
            } else if (i17 == 2) {
                j0Var.setValue(hVar2);
            }
            if (iVar == i.f298885d) {
                lo0.h hVarE = qo0.e.e(hVar.b(bVar), aVar2, i.f298886e, false);
                int i19 = bVar.f385291d;
                if (i19 == 3) {
                    j0Var2.setValue(hVarE);
                } else if (i19 == 2) {
                    j0Var.setValue(hVarE);
                }
                String str = mJMaterialInfo.f29674b;
                o.f(str, "getMaterialID(...)");
                z16 = true;
                this.f438287d = 1;
                if (hVar.f438291a.S3(str, this) == aVar) {
                    return aVar;
                }
            }
            return f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        hVar.getClass();
        int i26 = bVar.f385291d;
        lo0.h hVarE2 = qo0.e.e(hVar.b(bVar), aVar2, i.f298887f, z16);
        vp0.b bVar3 = vp0.b.f385288e;
        if (i26 == 3) {
            hVar.f438293c.setValue(hVarE2);
        } else if (i26 == 2) {
            hVar.f438294d.setValue(hVarE2);
        }
        return f0.f319900a;
    }
}
