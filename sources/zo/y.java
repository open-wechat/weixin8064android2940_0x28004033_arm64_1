package zo;

import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import java.util.HashMap;
import java.util.LinkedList;
import wq4.b31;
import wq4.c31;
import wq4.x94;

/* loaded from: classes2.dex */
public final class y extends d {

    /* renamed from: t */
    public static final x f446449t = new x(null);

    /* renamed from: u */
    public static final HashMap f446450u = new HashMap();

    /* renamed from: o */
    public final int f446451o;

    /* renamed from: p */
    public final int f446452p;

    /* renamed from: q */
    public final Boolean f446453q;

    /* renamed from: r */
    public final LinkedList f446454r;

    /* renamed from: s */
    public x94 f446455s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(int i16, int i17, String username, Boolean bool) {
        Object objValueOf;
        super(null, 1, null);
        kotlin.jvm.internal.o.g(username, "username");
        this.f446451o = i16;
        this.f446452p = i17;
        this.f446453q = bool;
        this.f446454r = new LinkedList();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 978;
        b31 b31Var = new b31();
        b31Var.set(6, Integer.valueOf(i17));
        x xVar = f446449t;
        b31Var.set(4, Integer.valueOf(xVar.a(i16)));
        if (q()) {
            b31Var.set(10, com.tencent.mm.protobuf.g.b(xVar.d(i16, i17, username, true)));
            b31Var.set(9, 1);
        } else {
            b31Var.set(2, com.tencent.mm.protobuf.g.b(xVar.d(i16, i17, username, false)));
            b31Var.set(9, 0);
        }
        b31Var.set(3, username);
        b31Var.set(5, i4.f235504a.a(978));
        lVar.f66574a = b31Var;
        lVar.f66575b = new c31();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetmentionlist";
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("init, scene ");
        sb6.append(i16);
        sb6.append(" type ");
        sb6.append(i17);
        sb6.append(" lastBuf ");
        if (b31Var.getByteString(2) == null) {
            objValueOf = "null";
        } else {
            com.tencent.mm.protobuf.g byteString = b31Var.getByteString(2);
            objValueOf = byteString != null ? Integer.valueOf(byteString.f181696a.length) : null;
        }
        sb6.append(objValueOf);
        sb6.append(", forbidNewMentionMode = ");
        sb6.append(bool);
        m2.j("Finder.FinderGetMentionListCGI", sb6.toString(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04a9  */
    @Override // zo.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p(int r33, int r34, java.lang.String r35, com.tencent.mm.protobuf.f r36, com.tencent.mm.modelbase.n1 r37) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 1351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zo.y.p(int, int, java.lang.String, com.tencent.mm.protobuf.f, com.tencent.mm.modelbase.n1):void");
    }

    public final boolean q() {
        if (kotlin.jvm.internal.o.b(this.f446453q, Boolean.TRUE)) {
            return false;
        }
        return f446449t.b();
    }
}
