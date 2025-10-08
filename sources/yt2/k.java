package yt2;

/* loaded from: classes8.dex */
public class k extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f439437d;

    /* renamed from: e, reason: collision with root package name */
    public String f439438e;

    /* renamed from: f, reason: collision with root package name */
    public int f439439f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k)) {
            return false;
        }
        k kVar = (k) fVar;
        return oy0.f.a(this.f439437d, kVar.f439437d) && oy0.f.a(this.f439438e, kVar.f439438e) && oy0.f.a(Integer.valueOf(this.f439439f), Integer.valueOf(kVar.f439439f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f439437d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f439438e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f439439f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f439437d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f439438e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f439439f);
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
        k kVar = (k) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            kVar.f439437d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            kVar.f439438e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        kVar.f439439f = aVar3.g(iIntValue);
        return 0;
    }
}
