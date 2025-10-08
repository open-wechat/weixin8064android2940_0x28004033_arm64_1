package yd2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f434918d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f434919e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str, long j16, Continuation continuation) {
        super(2, continuation);
        this.f434918d = str;
        this.f434919e = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f434918d, this.f434919e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j jVar = (j) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        jVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0084 A[Catch: all -> 0x00f6, TryCatch #0 {all -> 0x00f6, blocks: (B:10:0x0065, B:13:0x0071, B:19:0x0084, B:20:0x008f, B:22:0x0095, B:29:0x00a9, B:31:0x00ad, B:33:0x00b1, B:36:0x00bb, B:40:0x00f0, B:16:0x0076), top: B:48:0x0065, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f0 A[Catch: all -> 0x00f6, TRY_LEAVE, TryCatch #0 {all -> 0x00f6, blocks: (B:10:0x0065, B:13:0x0071, B:19:0x0084, B:20:0x008f, B:22:0x0095, B:29:0x00a9, B:31:0x00ad, B:33:0x00b1, B:36:0x00bb, B:40:0x00f0, B:16:0x0076), top: B:48:0x0065, inners: #1 }] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yd2.j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
