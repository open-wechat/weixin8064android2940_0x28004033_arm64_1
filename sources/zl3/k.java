package zl3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.ringtone.uic.b3;
import d05.z;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import q80.z0;

/* loaded from: classes9.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f446177d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f446178e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(LinkedList linkedList, AppCompatActivity appCompatActivity, Continuation continuation) {
        super(2, continuation);
        this.f446177d = linkedList;
        this.f446178e = appCompatActivity;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f446177d, this.f446178e, continuation);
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
        for (c75.x0 x0Var : this.f446177d) {
            AppCompatActivity activity = this.f446178e;
            kotlin.jvm.internal.o.g(activity, "activity");
            Object objA = z.f207384a.a(activity).a(b3.class);
            kotlin.jvm.internal.o.f(objA, "get(...)");
            z0 z0Var = (z0) objA;
            int i16 = x0Var.f20474c;
            c75.c cVar = x0Var.f20472a;
            z0.M0(z0Var, 1L, i16, cVar instanceof vl3.g ? (vl3.g) cVar : null, 0L, 8, null);
        }
        return f0.f319900a;
    }
}
