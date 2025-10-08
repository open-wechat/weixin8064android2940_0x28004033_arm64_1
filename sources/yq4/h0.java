package yq4;

/* loaded from: classes9.dex */
public class h0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f438753d;

    /* renamed from: e, reason: collision with root package name */
    public String f438754e;

    /* renamed from: f, reason: collision with root package name */
    public String f438755f;

    /* renamed from: g, reason: collision with root package name */
    public String f438756g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) fVar;
        return oy0.f.a(this.f438753d, h0Var.f438753d) && oy0.f.a(this.f438754e, h0Var.f438754e) && oy0.f.a(this.f438755f, h0Var.f438755f) && oy0.f.a(this.f438756g, h0Var.f438756g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f438753d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f438754e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f438755f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f438756g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f438753d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f438754e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f438755f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f438756g;
            return str8 != null ? iJ + gl5.a.j(4, str8) : iJ;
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
            h0Var.f438753d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            h0Var.f438754e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            h0Var.f438755f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        h0Var.f438756g = aVar3.k(iIntValue);
        return 0;
    }
}
