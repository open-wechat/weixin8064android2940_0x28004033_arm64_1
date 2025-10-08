package yd2;

import android.content.res.Resources;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f434944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f434945e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f434946f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f434947g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f434948h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f434949i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(s sVar, boolean z16, com.tencent.mm.protobuf.g gVar, List list, List list2, List list3, Continuation continuation) {
        super(2, continuation);
        this.f434944d = sVar;
        this.f434945e = z16;
        this.f434946f = gVar;
        this.f434947g = list;
        this.f434948h = list2;
        this.f434949i = list3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f434944d, this.f434945e, this.f434946f, this.f434947g, this.f434948h, this.f434949i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        q qVar = (q) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        qVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x027d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x01d8 A[EDGE_INSN: B:187:0x01d8->B:81:0x01d8 BREAK  A[LOOP:5: B:68:0x019d->B:79:0x01ce], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0312 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0312 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ce A[LOOP:5: B:68:0x019d->B:79:0x01ce, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0262  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1105
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yd2.q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
