package yt2;

/* loaded from: classes2.dex */
public class d0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f439365d;

    /* renamed from: e, reason: collision with root package name */
    public String f439366e;

    /* renamed from: f, reason: collision with root package name */
    public String f439367f;

    /* renamed from: g, reason: collision with root package name */
    public String f439368g;

    /* renamed from: h, reason: collision with root package name */
    public String f439369h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) fVar;
        return oy0.f.a(this.f439365d, d0Var.f439365d) && oy0.f.a(this.f439366e, d0Var.f439366e) && oy0.f.a(this.f439367f, d0Var.f439367f) && oy0.f.a(this.f439368g, d0Var.f439368g) && oy0.f.a(this.f439369h, d0Var.f439369h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f439365d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f439366e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f439367f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f439368g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f439369h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f439365d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f439366e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f439367f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f439368g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f439369h;
            return str10 != null ? iJ + gl5.a.j(5, str10) : iJ;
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
        d0 d0Var = (d0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            d0Var.f439365d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            d0Var.f439366e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            d0Var.f439367f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            d0Var.f439368g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        d0Var.f439369h = aVar3.k(iIntValue);
        return 0;
    }
}
