package yt2;

/* loaded from: classes3.dex */
public class c0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f439361d;

    /* renamed from: e */
    public String f439362e;

    /* renamed from: f */
    public int f439363f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) fVar;
        return oy0.f.a(this.f439361d, c0Var.f439361d) && oy0.f.a(this.f439362e, c0Var.f439362e) && oy0.f.a(Integer.valueOf(this.f439363f), Integer.valueOf(c0Var.f439363f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f439361d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f439362e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f439363f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f439361d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f439362e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f439363f);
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
        c0 c0Var = (c0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            c0Var.f439361d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            c0Var.f439362e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        c0Var.f439363f = aVar3.g(iIntValue);
        return 0;
    }
}
