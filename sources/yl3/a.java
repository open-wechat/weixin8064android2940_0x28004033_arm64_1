package yl3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import tl3.i0;

/* loaded from: classes9.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f437645d;

    /* renamed from: e, reason: collision with root package name */
    public Object f437646e;

    /* renamed from: f, reason: collision with root package name */
    public Object f437647f;

    /* renamed from: g, reason: collision with root package name */
    public int f437648g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ vl3.a f437649h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ cm3.i f437650i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f437651m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(vl3.a aVar, cm3.i iVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f437649h = aVar;
        this.f437650i = iVar;
        this.f437651m = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f437649h, this.f437650i, this.f437651m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        cm3.i iVar;
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f437648g;
        vl3.a aVar2 = this.f437649h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            xl3.b bVar = xl3.b.f424698a;
            long itemId = aVar2.getItemId();
            this.f437648g = 1;
            obj = bVar.b(itemId, this.f437650i, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iVar = (cm3.i) this.f437647f;
                aVar2 = (vl3.a) this.f437646e;
                str = (String) this.f437645d;
                ResultKt.throwOnFailure(obj);
                i0.l(str, iVar, aVar2.f384297d.f438760g);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        cm3.i iVar2 = (cm3.i) obj;
        if (iVar2 != null) {
            i0 i0Var = i0.f365530a;
            String str2 = this.f437651m;
            this.f437645d = str2;
            this.f437646e = aVar2;
            this.f437647f = iVar2;
            this.f437648g = 2;
            if (i0Var.a(str2, iVar2, true, this) == aVar) {
                return aVar;
            }
            iVar = iVar2;
            str = str2;
            i0.l(str, iVar, aVar2.f384297d.f438760g);
        }
        return f0.f319900a;
    }
}
