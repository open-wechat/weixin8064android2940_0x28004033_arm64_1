package yt2;

/* loaded from: classes2.dex */
public class e extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f439370d;

    /* renamed from: e, reason: collision with root package name */
    public String f439371e;

    /* renamed from: f, reason: collision with root package name */
    public String f439372f;

    /* renamed from: g, reason: collision with root package name */
    public String f439373g;

    /* renamed from: h, reason: collision with root package name */
    public int f439374h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(this.f439370d, eVar.f439370d) && oy0.f.a(this.f439371e, eVar.f439371e) && oy0.f.a(this.f439372f, eVar.f439372f) && oy0.f.a(this.f439373g, eVar.f439373g) && oy0.f.a(Integer.valueOf(this.f439374h), Integer.valueOf(eVar.f439374h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f439370d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f439371e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f439372f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f439373g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f439374h);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f439370d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f439371e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f439372f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f439373g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            return iJ + gl5.a.e(5, this.f439374h);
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
        e eVar = (e) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            eVar.f439370d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            eVar.f439371e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            eVar.f439372f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            eVar.f439373g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        eVar.f439374h = aVar3.g(iIntValue);
        return 0;
    }
}
