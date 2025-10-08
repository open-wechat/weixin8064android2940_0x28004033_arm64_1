package yq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class q extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public l0 f438801d;

    /* renamed from: e, reason: collision with root package name */
    public n0 f438802e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q)) {
            return false;
        }
        q qVar = (q) fVar;
        return oy0.f.a(this.f438801d, qVar.f438801d) && oy0.f.a(this.f438802e, qVar.f438802e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            l0 l0Var = this.f438801d;
            if (l0Var != null) {
                aVar.i(1, l0Var.computeSize());
                this.f438801d.writeFields(aVar);
            }
            n0 n0Var = this.f438802e;
            if (n0Var != null) {
                aVar.i(2, n0Var.computeSize());
                this.f438802e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            l0 l0Var2 = this.f438801d;
            int i17 = l0Var2 != null ? 0 + gl5.a.i(1, l0Var2.computeSize()) : 0;
            n0 n0Var2 = this.f438802e;
            return n0Var2 != null ? i17 + gl5.a.i(2, n0Var2.computeSize()) : i17;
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
        q qVar = (q) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                l0 l0Var3 = new l0();
                if (bArr != null && bArr.length > 0) {
                    l0Var3.parseFrom(bArr);
                }
                qVar.f438801d = l0Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            n0 n0Var3 = new n0();
            if (bArr2 != null && bArr2.length > 0) {
                n0Var3.parseFrom(bArr2);
            }
            qVar.f438802e = n0Var3;
        }
        return 0;
    }
}
