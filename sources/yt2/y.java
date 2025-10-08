package yt2;

/* loaded from: classes4.dex */
public class y extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f439506d;

    /* renamed from: e, reason: collision with root package name */
    public int f439507e;

    /* renamed from: f, reason: collision with root package name */
    public String f439508f;

    /* renamed from: g, reason: collision with root package name */
    public int f439509g;

    /* renamed from: h, reason: collision with root package name */
    public int f439510h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y)) {
            return false;
        }
        y yVar = (y) fVar;
        return oy0.f.a(this.f439506d, yVar.f439506d) && oy0.f.a(Integer.valueOf(this.f439507e), Integer.valueOf(yVar.f439507e)) && oy0.f.a(this.f439508f, yVar.f439508f) && oy0.f.a(Integer.valueOf(this.f439509g), Integer.valueOf(yVar.f439509g)) && oy0.f.a(Integer.valueOf(this.f439510h), Integer.valueOf(yVar.f439510h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f439506d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f439507e);
            String str2 = this.f439508f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f439509g);
            aVar.e(5, this.f439510h);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f439506d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f439507e);
            String str4 = this.f439508f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            return iJ + gl5.a.e(4, this.f439509g) + gl5.a.e(5, this.f439510h);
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
        y yVar = (y) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yVar.f439506d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            yVar.f439507e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            yVar.f439508f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            yVar.f439509g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        yVar.f439510h = aVar3.g(iIntValue);
        return 0;
    }
}
