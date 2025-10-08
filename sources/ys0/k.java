package ys0;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.HashSet;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class k extends vh5.l implements p {

    /* renamed from: d */
    public int f439123d;

    /* renamed from: e */
    public final /* synthetic */ String f439124e;

    /* renamed from: f */
    public final /* synthetic */ int f439125f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String str, int i16, Continuation continuation) {
        super(2, continuation);
        this.f439124e = str;
        this.f439125f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f439124e, this.f439125f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f439123d;
        String str = this.f439124e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            HashSet hashSet = o.f439139d;
            if (hashSet.contains(str)) {
                m2.j("MicroMsg.Maas.CreationSameInfoHolder", str + " was added", null);
                return f0.f319900a;
            }
            m2.j("MicroMsg.Maas.CreationSameInfoHolder", "add " + str + " to pool", null);
            hashSet.add(str);
            o oVar = o.f439136a;
            this.f439123d = 1;
            if (oVar.g(str, this.f439125f, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        o.f439142g.remove(str);
        return f0.f319900a;
    }
}
