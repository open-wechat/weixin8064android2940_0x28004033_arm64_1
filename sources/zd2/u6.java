package zd2;

/* loaded from: classes.dex */
public final class u6 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v6 f444114d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6(v6 v6Var) {
        super(2);
        this.f444114d = v6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c5  */
    @Override // di5.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r13, java.lang.Object r14) {
        /*
            r12 = this;
            wq4.t02 r13 = (wq4.t02) r13
            wq4.t02 r14 = (wq4.t02) r14
            zd2.v6 r0 = r12.f444114d
            r0.getClass()
            r0 = 1
            if (r13 == 0) goto Lc5
            if (r14 == 0) goto Lc5
            r1 = 0
            boolean r2 = r13.getBoolean(r1)
            boolean r3 = r14.getBoolean(r1)
            if (r2 != r3) goto Lc5
            long r2 = r13.getLong(r0)
            long r4 = r14.getLong(r0)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto Lc5
            r2 = 2
            long r3 = r13.getLong(r2)
            long r5 = r14.getLong(r2)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto Lc5
            r3 = 6
            java.lang.String r4 = r13.getString(r3)
            java.lang.String r3 = r14.getString(r3)
            boolean r3 = kotlin.jvm.internal.o.b(r4, r3)
            if (r3 == 0) goto Lc5
            r3 = 5
            java.util.LinkedList r13 = r13.getList(r3)
            java.lang.String r4 = "getWish_list(...)"
            kotlin.jvm.internal.o.f(r13, r4)
            java.util.LinkedList r14 = r14.getList(r3)
            kotlin.jvm.internal.o.f(r14, r4)
            int r3 = r13.size()
            int r4 = r14.size()
            if (r3 == r4) goto L5e
            goto Lc5
        L5e:
            java.util.Iterator r14 = r14.iterator()
        L62:
            boolean r3 = r14.hasNext()
            if (r3 == 0) goto Lc6
            java.lang.Object r3 = r14.next()
            wq4.hz3 r3 = (wq4.hz3) r3
            java.util.Iterator r4 = r13.iterator()
        L72:
            boolean r5 = r4.hasNext()
            r6 = 0
            if (r5 == 0) goto Lbe
            java.lang.Object r5 = r4.next()
            r7 = r5
            wq4.hz3 r7 = (wq4.hz3) r7
            com.tencent.mm.protobuf.f r8 = r3.getCustom(r1)
            wq4.jo1 r8 = (wq4.jo1) r8
            if (r8 == 0) goto L8d
            java.lang.String r8 = r8.getString(r1)
            goto L8e
        L8d:
            r8 = r6
        L8e:
            com.tencent.mm.protobuf.f r9 = r7.getCustom(r1)
            wq4.jo1 r9 = (wq4.jo1) r9
            if (r9 == 0) goto L9a
            java.lang.String r6 = r9.getString(r1)
        L9a:
            boolean r6 = kotlin.jvm.internal.o.b(r8, r6)
            if (r6 == 0) goto Lba
            long r8 = r3.getLong(r0)
            long r10 = r7.getLong(r0)
            int r6 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r6 != 0) goto Lba
            long r8 = r3.getLong(r2)
            long r6 = r7.getLong(r2)
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 != 0) goto Lba
            r6 = r0
            goto Lbb
        Lba:
            r6 = r1
        Lbb:
            if (r6 == 0) goto L72
            r6 = r5
        Lbe:
            if (r6 == 0) goto Lc2
            r3 = r0
            goto Lc3
        Lc2:
            r3 = r1
        Lc3:
            if (r3 != 0) goto L62
        Lc5:
            r1 = r0
        Lc6:
            r13 = r1 ^ 1
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.u6.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
