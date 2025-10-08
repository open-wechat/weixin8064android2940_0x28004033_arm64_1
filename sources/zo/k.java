package zo;

import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.uv0;
import wq4.vv0;

/* loaded from: classes2.dex */
public final class k extends d {

    /* renamed from: o, reason: collision with root package name */
    public final di5.a f446428o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String userName, long j16, al2 al2Var, long j17, long j18, com.tencent.mm.protobuf.g lastBuffer, int i16, long j19, di5.a aVar) {
        super(al2Var);
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(lastBuffer, "lastBuffer");
        this.f446428o = aVar;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6690;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderdelmention";
        uv0 uv0Var = new uv0();
        uv0Var.set(2, userName);
        uv0Var.set(3, Long.valueOf(j16));
        uv0Var.set(4, lastBuffer);
        uv0Var.set(5, Long.valueOf(j17));
        uv0Var.set(6, Long.valueOf(j18));
        uv0Var.set(7, Integer.valueOf(i16));
        uv0Var.set(8, Long.valueOf(j19));
        uv0Var.set(1, i4.f235504a.b(6690, al2Var));
        lVar.f66574a = uv0Var;
        lVar.f66575b = new vv0();
        k(lVar.a());
        m2.j("Finder.FinderDelMessage", "init userName: " + userName + " mentionId:" + j16 + " svrMentionId:" + j19, null);
    }

    @Override // com.tencent.mm.modelbase.i
    public void e() {
        super.e();
        di5.a aVar = this.f446428o;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
