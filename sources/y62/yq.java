package y62;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.view.RecyclerHorizontalViewPager;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.wf1;

/* loaded from: classes9.dex */
public final class yq extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f432276d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq(er erVar, Continuation continuation) {
        super(2, continuation);
        this.f432276d = erVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new yq(this.f432276d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        yq yqVar = (yq) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        yqVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        wf1 wf1Var;
        FinderJumpInfo finderJumpInfo;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            er erVar = this.f432276d;
            synchronized (erVar.f430565u) {
                try {
                    if (erVar.f430569y.size() > 0) {
                        int i16 = erVar.f430564t + 1;
                        erVar.f430564t = i16;
                        RecyclerHorizontalViewPager recyclerHorizontalViewPager = erVar.f430558n;
                        if (recyclerHorizontalViewPager != null) {
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList.add(Integer.valueOf(i16));
                            Collections.reverse(arrayList);
                            ie0.a.d(recyclerHorizontalViewPager, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LivePromoteBannerController$startJob$1$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "Undefined", "smoothScrollToPosition", "(I)V");
                            recyclerHorizontalViewPager.b1(((Integer) arrayList.get(0)).intValue());
                            ie0.a.f(recyclerHorizontalViewPager, "com/tencent/mm/plugin/finder/live/controller/LivePromoteBannerController$startJob$1$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "Undefined", "smoothScrollToPosition", "(I)V");
                        }
                        ArrayList arrayList2 = erVar.f430569y;
                        erVar.f430562r = (c75.c) arrayList2.get(erVar.f430564t % arrayList2.size());
                        String str = er.V;
                        StringBuilder sb6 = new StringBuilder("loop index ");
                        sb6.append(erVar.f430564t);
                        sb6.append(", wording: ");
                        c75.c cVar = erVar.f430562r;
                        qb2.h hVar = cVar instanceof qb2.h ? (qb2.h) cVar : null;
                        sb6.append((hVar == null || (finderJumpInfo = hVar.f334415d) == null) ? null : finderJumpInfo.getWording());
                        sb6.append(", time: ");
                        c75.c cVar2 = erVar.f430562r;
                        qb2.h hVar2 = cVar2 instanceof qb2.h ? (qb2.h) cVar2 : null;
                        sb6.append((hVar2 == null || (wf1Var = hVar2.f334419h) == null) ? null : new Integer(wf1Var.getInteger(17)));
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", sb6.toString(), null);
                    }
                } finally {
                }
            }
        } catch (Throwable unused) {
            String str2 = er.V;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "smoothScroll crash", null);
        }
        return oh5.f0.f319900a;
    }
}
