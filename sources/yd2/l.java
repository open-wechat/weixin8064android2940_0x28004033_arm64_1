package yd2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.yl;

/* loaded from: classes3.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f434930d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yl f434931e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, yl ylVar, Continuation continuation) {
        super(2, continuation);
        this.f434930d = str;
        this.f434931e = ylVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f434930d, this.f434931e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l lVar = (l) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        lVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0093 A[Catch: all -> 0x013d, TryCatch #1 {all -> 0x013d, blocks: (B:15:0x005e, B:17:0x0064, B:19:0x006c, B:20:0x006f, B:21:0x0072, B:24:0x007f, B:31:0x0093, B:32:0x0098, B:33:0x00a1, B:35:0x00a7, B:43:0x00c3, B:46:0x00c9, B:48:0x00cd, B:51:0x00ef, B:50:0x00d5, B:28:0x0085), top: B:60:0x005e, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7 A[Catch: all -> 0x013d, TryCatch #1 {all -> 0x013d, blocks: (B:15:0x005e, B:17:0x0064, B:19:0x006c, B:20:0x006f, B:21:0x0072, B:24:0x007f, B:31:0x0093, B:32:0x0098, B:33:0x00a1, B:35:0x00a7, B:43:0x00c3, B:46:0x00c9, B:48:0x00cd, B:51:0x00ef, B:50:0x00d5, B:28:0x0085), top: B:60:0x005e, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d5 A[Catch: all -> 0x013d, TryCatch #1 {all -> 0x013d, blocks: (B:15:0x005e, B:17:0x0064, B:19:0x006c, B:20:0x006f, B:21:0x0072, B:24:0x007f, B:31:0x0093, B:32:0x0098, B:33:0x00a1, B:35:0x00a7, B:43:0x00c3, B:46:0x00c9, B:48:0x00cd, B:51:0x00ef, B:50:0x00d5, B:28:0x0085), top: B:60:0x005e, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c2 A[SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yd2.l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
