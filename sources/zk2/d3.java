package zk2;

import android.widget.LinearLayout;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f445467d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m3 f445468e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedList f445469f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f445470g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(m3 m3Var, LinkedList linkedList, int i16, Continuation continuation) {
        super(2, continuation);
        this.f445468e = m3Var;
        this.f445469f = linkedList;
        this.f445470g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d3(this.f445468e, this.f445469f, this.f445470g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f445467d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m3 m3Var = this.f445468e;
            h2 showBox = m3Var.getShowBox();
            if (showBox != null) {
                String str = m3Var.f445660h;
                LinkedList linkedList = this.f445469f;
                LinearLayout linearLayout = m3Var.f445675z;
                int i17 = this.f445470g;
                c3 c3Var = new c3(m3Var);
                this.f445467d = 1;
                if (showBox.c(str, linkedList, false, linearLayout, i17, c3Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
