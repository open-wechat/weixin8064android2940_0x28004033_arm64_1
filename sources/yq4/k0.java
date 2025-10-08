package yq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class k0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public d1 f438766d;

    /* renamed from: e, reason: collision with root package name */
    public long f438767e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) fVar;
        return oy0.f.a(this.f438766d, k0Var.f438766d) && oy0.f.a(Long.valueOf(this.f438767e), Long.valueOf(k0Var.f438767e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            d1 d1Var = this.f438766d;
            if (d1Var != null) {
                aVar.i(1, d1Var.computeSize());
                this.f438766d.writeFields(aVar);
            }
            aVar.h(2, this.f438767e);
            return 0;
        }
        if (i16 == 1) {
            d1 d1Var2 = this.f438766d;
            return (d1Var2 != null ? 0 + gl5.a.i(1, d1Var2.computeSize()) : 0) + gl5.a.h(2, this.f438767e);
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
        k0 k0Var = (k0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            k0Var.f438767e = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            d1 d1Var3 = new d1();
            if (bArr != null && bArr.length > 0) {
                d1Var3.parseFrom(bArr);
            }
            k0Var.f438766d = d1Var3;
        }
        return 0;
    }
}
