package yq4;

/* loaded from: classes2.dex */
public class m0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f438777d;

    /* renamed from: e, reason: collision with root package name */
    public String f438778e;

    /* renamed from: f, reason: collision with root package name */
    public String f438779f;

    /* renamed from: g, reason: collision with root package name */
    public String f438780g;

    /* renamed from: h, reason: collision with root package name */
    public String f438781h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) fVar;
        return oy0.f.a(Boolean.valueOf(this.f438777d), Boolean.valueOf(m0Var.f438777d)) && oy0.f.a(this.f438778e, m0Var.f438778e) && oy0.f.a(this.f438779f, m0Var.f438779f) && oy0.f.a(this.f438780g, m0Var.f438780g) && oy0.f.a(this.f438781h, m0Var.f438781h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f438777d);
            String str = this.f438778e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f438779f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f438780g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f438781h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f438777d) + 0;
            String str5 = this.f438778e;
            if (str5 != null) {
                iA += gl5.a.j(2, str5);
            }
            String str6 = this.f438779f;
            if (str6 != null) {
                iA += gl5.a.j(3, str6);
            }
            String str7 = this.f438780g;
            if (str7 != null) {
                iA += gl5.a.j(4, str7);
            }
            String str8 = this.f438781h;
            return str8 != null ? iA + gl5.a.j(5, str8) : iA;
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
        m0 m0Var = (m0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            m0Var.f438777d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            m0Var.f438778e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            m0Var.f438779f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            m0Var.f438780g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        m0Var.f438781h = aVar3.k(iIntValue);
        return 0;
    }
}
