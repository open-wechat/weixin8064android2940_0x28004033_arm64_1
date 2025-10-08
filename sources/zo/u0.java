package zo;

import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.ps2;
import wq4.qs2;

/* loaded from: classes2.dex */
public final class u0 extends d {

    /* renamed from: o, reason: collision with root package name */
    public final di5.a f446446o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(int i16, String fileMD5, int i17, byte[] readBuf, int i18, di5.a aVar) {
        super(null, 1, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(fileMD5, "fileMD5");
        kotlin.jvm.internal.o.g(readBuf, "readBuf");
        this.f446446o = aVar;
        if (wk5.n0.K(fileMD5)) {
            m2.e("Finder.FinderUploadHeadImgCGI", "upload img file totalLen:" + i17 + " md5:" + fileMD5, null);
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderuploadheadimg";
        lVar.f66577d = 3759;
        ps2 ps2Var = new ps2();
        ps2Var.set(5, Integer.valueOf(i16));
        ps2Var.set(2, Integer.valueOf(i18));
        ps2Var.set(1, Integer.valueOf(i17));
        ps2Var.set(4, fileMD5);
        ps2Var.set(3, new com.tencent.mm.protobuf.g(readBuf, 0, readBuf.length));
        m2.j("Finder.FinderUploadHeadImgCGI", "next upload start:" + i18 + ", len:" + readBuf.length, null);
        ps2Var.set(6, i4.f235504a.a(3759));
        lVar.f66574a = ps2Var;
        lVar.f66575b = new qs2();
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    public void e() {
        super.e();
        di5.a aVar = this.f446446o;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // zo.d, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }
}
