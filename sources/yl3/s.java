package yl3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class s implements i {

    /* renamed from: b */
    public static final k f437697b = new k(null);

    /* renamed from: c */
    public static final Map f437698c = new LinkedHashMap();

    /* renamed from: d */
    public static final Map f437699d = new LinkedHashMap();

    /* renamed from: a */
    public final List f437700a = new ArrayList();

    /* JADX WARN: Removed duplicated region for block: B:35:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(java.util.List r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof yl3.m
            if (r0 == 0) goto L13
            r0 = r10
            yl3.m r0 = (yl3.m) r0
            int r1 = r0.f437687i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f437687i = r1
            goto L18
        L13:
            yl3.m r0 = new yl3.m
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f437685g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f437687i
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L47
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r9 = r0.f437682d
            java.util.List r9 = (java.util.List) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L9b
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            java.lang.Object r9 = r0.f437684f
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r2 = r0.f437683e
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r6 = r0.f437682d
            yl3.s r6 = (yl3.s) r6
            kotlin.ResultKt.throwOnFailure(r10)
            goto L75
        L47:
            kotlin.ResultKt.throwOnFailure(r10)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            kotlinx.coroutines.flow.n r2 = new kotlinx.coroutines.flow.n
            r2.<init>(r9)
            yl3.p r6 = new yl3.p
            r6.<init>(r5)
            r7 = 0
            kotlinx.coroutines.flow.j r2 = kotlinx.coroutines.flow.l.l(r2, r7, r6, r4, r5)
            yl3.q r6 = new yl3.q
            r6.<init>(r10)
            r0.f437682d = r8
            r0.f437683e = r9
            r0.f437684f = r10
            r0.f437687i = r4
            java.lang.Object r2 = r2.a(r6, r0)
            if (r2 != r1) goto L72
            return r1
        L72:
            r6 = r8
            r2 = r9
            r9 = r10
        L75:
            int r10 = r9.size()
            if (r10 <= r4) goto L83
            yl3.l r10 = new yl3.l
            r10.<init>(r2)
            ph5.g0.t(r9, r10)
        L83:
            kotlinx.coroutines.o0 r10 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r10 = kotlinx.coroutines.internal.b0.f293133a
            yl3.r r2 = new yl3.r
            r2.<init>(r6, r9, r5)
            r0.f437682d = r9
            r0.f437683e = r5
            r0.f437684f = r5
            r0.f437687i = r3
            java.lang.Object r10 = kotlinx.coroutines.l.g(r10, r2, r0)
            if (r10 != r1) goto L9b
            return r1
        L9b:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: yl3.s.c(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void d(int i16, Object holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Map map = f437699d;
        Integer numValueOf = Integer.valueOf(i16);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object linkedHashSet = linkedHashMap.get(numValueOf);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
            linkedHashMap.put(numValueOf, linkedHashSet);
        }
        Set set = (Set) linkedHashSet;
        set.remove(holder);
        if (set.isEmpty()) {
            f437698c.remove(Integer.valueOf(i16));
        }
        m2.j("MicroMsg.RingtoneDataLoader", "release type:" + i16 + ", holder:" + holder + ", refCount:" + set.size(), null);
    }
}
