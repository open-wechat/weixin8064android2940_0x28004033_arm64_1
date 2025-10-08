package zz1;

import bv4.n0;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.g0;
import kotlinx.coroutines.x0;
import oh5.f0;
import vz1.g4;

/* loaded from: classes10.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f448393d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f448394e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(a0 a0Var, LinkedList linkedList, Continuation continuation) {
        super(2, continuation);
        this.f448393d = a0Var;
        this.f448394e = linkedList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f448393d, this.f448394e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        g0 g0Var = new g0();
        g0Var.f292780d = -1L;
        a0 a0Var = this.f448393d;
        a0Var.f448326g = 0L;
        ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().G2(new p(this.f448394e, a0Var, g0Var));
        return new Long(g0Var.f292780d);
    }
}
