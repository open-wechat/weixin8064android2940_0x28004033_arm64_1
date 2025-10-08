package yq4;

/* loaded from: classes9.dex */
public class f extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f438718d;

    /* renamed from: e */
    public String f438719e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f)) {
            return false;
        }
        f fVar2 = (f) fVar;
        return oy0.f.a(Long.valueOf(this.f438718d), Long.valueOf(fVar2.f438718d)) && oy0.f.a(this.f438719e, fVar2.f438719e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f438718d);
            String str = this.f438719e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f438718d) + 0;
            String str2 = this.f438719e;
            return str2 != null ? iH + gl5.a.j(2, str2) : iH;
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
        f fVar = (f) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fVar.f438718d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        fVar.f438719e = aVar3.k(iIntValue);
        return 0;
    }
}
