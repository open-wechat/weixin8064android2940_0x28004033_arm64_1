package yt2;

/* loaded from: classes2.dex */
public class h0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f439423d;

    /* renamed from: e, reason: collision with root package name */
    public String f439424e;

    /* renamed from: f, reason: collision with root package name */
    public int f439425f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) fVar;
        return oy0.f.a(Integer.valueOf(this.f439423d), Integer.valueOf(h0Var.f439423d)) && oy0.f.a(this.f439424e, h0Var.f439424e) && oy0.f.a(Integer.valueOf(this.f439425f), Integer.valueOf(h0Var.f439425f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f439423d);
            String str = this.f439424e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f439425f);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f439423d) + 0;
            String str2 = this.f439424e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.e(3, this.f439425f);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        h0 h0Var = (h0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            h0Var.f439423d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            h0Var.f439424e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        h0Var.f439425f = aVar3.g(iIntValue);
        return 0;
    }
}
