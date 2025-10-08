package yq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class l extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public n0 f438768d;

    /* renamed from: e, reason: collision with root package name */
    public int f438769e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l)) {
            return false;
        }
        l lVar = (l) fVar;
        return oy0.f.a(this.f438768d, lVar.f438768d) && oy0.f.a(Integer.valueOf(this.f438769e), Integer.valueOf(lVar.f438769e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            n0 n0Var = this.f438768d;
            if (n0Var != null) {
                aVar.i(1, n0Var.computeSize());
                this.f438768d.writeFields(aVar);
            }
            aVar.e(2, this.f438769e);
            return 0;
        }
        if (i16 == 1) {
            n0 n0Var2 = this.f438768d;
            return (n0Var2 != null ? 0 + gl5.a.i(1, n0Var2.computeSize()) : 0) + gl5.a.e(2, this.f438769e);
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
        l lVar = (l) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            lVar.f438769e = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            n0 n0Var3 = new n0();
            if (bArr != null && bArr.length > 0) {
                n0Var3.parseFrom(bArr);
            }
            lVar.f438768d = n0Var3;
        }
        return 0;
    }
}
