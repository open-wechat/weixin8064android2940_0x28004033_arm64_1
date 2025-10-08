package yl3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f437668d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f437669e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.k f437670f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f437671g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f437672h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(List list, kotlinx.coroutines.flow.k kVar, h hVar, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f437669e = list;
        this.f437670f = kVar;
        this.f437671g = hVar;
        this.f437672h = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f437669e, this.f437670f, this.f437671g, this.f437672h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f437668d;
        ArrayList arrayList = this.f437672h;
        List<vl3.a> list = this.f437669e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.j jVarL = kotlinx.coroutines.flow.l.l(new kotlinx.coroutines.flow.n(list), 0, new d(this.f437671g, null), 1, null);
            e eVar = new e(arrayList);
            this.f437668d = 1;
            if (jVarL.a(eVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        for (vl3.a aVar2 : list) {
            if (arrayList.contains(aVar2)) {
                arrayList2.add(aVar2);
                m2.j("MicroMsg.ExclusiveRemoteDataSource", "avail data receive " + aVar2.f384297d.f438757d, null);
            } else {
                m2.e("MicroMsg.ExclusiveRemoteDataSource", "no avail data receive", null);
            }
        }
        this.f437668d = 2;
        if (this.f437670f.emit(arrayList2, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
