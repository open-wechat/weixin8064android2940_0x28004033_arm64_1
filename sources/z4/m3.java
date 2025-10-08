package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class m3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f441644d;

    /* renamed from: e */
    public Object f441645e;

    /* renamed from: f */
    public int f441646f;

    /* renamed from: g */
    public final /* synthetic */ l1 f441647g;

    /* renamed from: h */
    public final /* synthetic */ n3 f441648h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(l1 l1Var, Continuation continuation, n3 n3Var) {
        super(2, continuation);
        this.f441647g = l1Var;
        this.f441648h = n3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        return new m3(this.f441647g, completion, this.f441648h);
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        m3 m3Var = (m3) create(obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x037a  */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v48 */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 927
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.m3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
